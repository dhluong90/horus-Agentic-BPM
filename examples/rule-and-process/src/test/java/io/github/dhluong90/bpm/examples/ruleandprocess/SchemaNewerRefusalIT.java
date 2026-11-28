package io.github.dhluong90.bpm.examples.ruleandprocess;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.github.dhluong90.bpm.process.postgres.ProcessEngineSchemaMigrator;
import io.github.dhluong90.bpm.rules.postgres.RuleEngineSchemaMigrator;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.sql.DataSource;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

/**
 * RLE-237, PRE-531 with the two database roles of #704. The roles come from {@code deploy/postgres/app-role-grants.sql};
 * the owner runs the migrations, the engines connect as {@code horus_app}. A history row from a newer build is added as
 * the owner. The application role must read the history, and the Spring Boot host itself must stop with
 * {@code HORUS-SCHEMA-NEWER}, not only the checker class.
 */
@Testcontainers
class SchemaNewerRefusalIT {

    static final String DATABASE = "bank_newer";
    static final String OWNER = "horus_owner";
    static final String OWNER_PASSWORD = "owner-pw";
    static final String APP = "horus_app";
    static final String APP_PASSWORD = "app-pw";

    @Container
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer(TestImages.postgres());

    static String url;

    @BeforeAll
    static void roleSetupAndOwnerMigration() throws Exception {
        try (Connection admin = DriverManager.getConnection(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(),
                POSTGRES.getPassword()); Statement statement = admin.createStatement()) {
            statement.execute("CREATE DATABASE " + DATABASE);
        }
        url = POSTGRES.getJdbcUrl().replaceFirst("/[^/?]+(\\?|$)", "/" + DATABASE + "$1");
        try (Connection admin = DriverManager.getConnection(url, POSTGRES.getUsername(), POSTGRES.getPassword());
                Statement statement = admin.createStatement()) {
            statement.execute(script());
        }
        new SpringApplicationBuilder(RuleAndProcessApplication.class).web(WebApplicationType.SERVLET).profiles("dev")
                .run("--server.port=0", "--spring.datasource.url=" + url, "--spring.datasource.username=" + OWNER,
                        "--spring.datasource.password=" + OWNER_PASSWORD, "--HORUS_DEMO_PASSWORD=it-pass",
                        "--horus.bpm.rules.database.app-role=" + APP, "--horus.bpm.processes.database.app-role=" + APP)
                .close();
    }

    private static String script() throws Exception {
        return Files.readString(Path.of("..", "..", "deploy", "postgres", "app-role-grants.sql"))
                .replace(":\"database\"", "\"" + DATABASE + "\"")
                .replace(":\"owner\"", "\"" + OWNER + "\"")
                .replace(":\"app\"", "\"" + APP + "\"")
                .replace(":'owner_password'", "'" + OWNER_PASSWORD + "'")
                .replace(":'app_password'", "'" + APP_PASSWORD + "'");
    }

    private static DataSource as(String user, String password) {
        return new DriverManagerDataSource(url, user, password);
    }

    private static void newerBuildMigrated(String history) {
        JdbcClient.create(as(OWNER, OWNER_PASSWORD)).sql("INSERT INTO " + history + " (installed_rank, version, "
                + "description, type, script, checksum, installed_by, execution_time, success) SELECT max(installed_rank) + 1, "
                + "'9999', 'from a newer build', 'SQL', 'V9999__from_a_newer_build.sql', 1, 'test', 1, true FROM " + history)
                .update();
    }

    private static void rollBackNewerBuild(String history) {
        JdbcClient.create(as(OWNER, OWNER_PASSWORD)).sql("DELETE FROM " + history + " WHERE version = '9999'").update();
    }

    private static String[] serve() {
        return new String[] {"--server.port=0", "--spring.datasource.url=" + url, "--spring.datasource.username=" + APP,
                "--spring.datasource.password=" + APP_PASSWORD, "--spring.flyway.enabled=false",
                "--horus.bpm.rules.migrate-on-start=false", "--horus.bpm.processes.migrate-on-start=false",
                "--horus.bpm.rules.database.role-check=enforce", "--horus.bpm.processes.database.role-check=enforce",
                "--HORUS_DEMO_PASSWORD=it-pass"};
    }

    @Test
    void RLE_237_the_application_role_reads_the_history_and_refuses_a_newer_rule_schema() {
        DataSource app = as(APP, APP_PASSWORD);
        assertThat(JdbcClient.create(app).sql("SELECT current_user").query(String.class).single()).isEqualTo(APP);
        assertThatCode(() -> new RuleEngineSchemaMigrator(app, as(OWNER, OWNER_PASSWORD), APP).verifyNotNewer())
                .doesNotThrowAnyException();
        newerBuildMigrated("rle_schema_history");
        try {
            assertThatThrownBy(() -> new RuleEngineSchemaMigrator(app, as(OWNER, OWNER_PASSWORD), APP).verifyNotNewer())
                    .hasMessageContaining("HORUS-SCHEMA-NEWER").hasMessageContaining("9999");
        } finally {
            rollBackNewerBuild("rle_schema_history");
        }
    }

    @Test
    void PRE_531_the_application_role_reads_the_history_and_refuses_a_newer_process_schema() {
        DataSource app = as(APP, APP_PASSWORD);
        newerBuildMigrated("pre_schema_history");
        try {
            assertThatThrownBy(() -> new ProcessEngineSchemaMigrator(app, as(OWNER, OWNER_PASSWORD), APP).verifyNotNewer())
                    .hasMessageContaining("HORUS-SCHEMA-NEWER").hasMessageContaining("9999");
        } finally {
            rollBackNewerBuild("pre_schema_history");
        }
    }

    @Test
    void RLE_237_the_spring_boot_host_fails_to_start_on_a_newer_rule_schema() {
        newerBuildMigrated("rle_schema_history");
        try {
            assertThatThrownBy(() -> new SpringApplicationBuilder(RuleAndProcessApplication.class)
                    .web(WebApplicationType.SERVLET).profiles("dev").run(serve()).close())
                    .hasStackTraceContaining("HORUS-SCHEMA-NEWER").hasStackTraceContaining("rle_*");
        } finally {
            rollBackNewerBuild("rle_schema_history");
        }
    }

    @Test
    void PRE_531_the_spring_boot_host_fails_to_start_on_a_newer_process_schema() {
        newerBuildMigrated("pre_schema_history");
        try {
            assertThatThrownBy(() -> new SpringApplicationBuilder(RuleAndProcessApplication.class)
                    .web(WebApplicationType.SERVLET).profiles("dev").run(serve()).close())
                    .hasStackTraceContaining("HORUS-SCHEMA-NEWER").hasStackTraceContaining("pre_*");
        } finally {
            rollBackNewerBuild("pre_schema_history");
        }
    }

    @Test
    void RLE_237_an_equal_schema_starts_the_host_as_the_application_role() {
        new SpringApplicationBuilder(RuleAndProcessApplication.class).web(WebApplicationType.SERVLET).profiles("dev")
                .run(serve()).close();
    }
}
