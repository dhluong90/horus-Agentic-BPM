package io.github.dhluong90.bpm.process.postgres;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.concurrent.atomic.AtomicInteger;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.postgresql.ds.PGSimpleDataSource;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

/** PRE-531: a build refuses a schema that a newer build migrated, and starts on an equal or older one. */
@Testcontainers
class ProcessEngineSchemaNewerPostgresIT {

    @Container
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer(TestImages.postgres());

    private static final AtomicInteger DATABASES = new AtomicInteger();
    private static final String HISTORY = "pre_schema_history";

    @Test
    void PRE_531_newer_schema_is_refused_with_the_named_code_and_both_versions() {
        DataSource db = freshDatabase();
        ProcessEngineSchemaMigrator migrator = new ProcessEngineSchemaMigrator(db);
        migrator.migrate();
        JdbcClient jdbc = JdbcClient.create(db);
        String build = jdbc.sql("SELECT version FROM " + HISTORY + " WHERE success ORDER BY installed_rank DESC LIMIT 1")
                .query(String.class).single();
        jdbc.sql("INSERT INTO " + HISTORY + " (installed_rank, version, description, type, script, checksum, "
                + "installed_by, execution_time, success) SELECT max(installed_rank) + 1, '9999', 'from a newer build', "
                + "'SQL', 'V9999__from_a_newer_build.sql', 1, 'test', 1, true FROM " + HISTORY).update();

        assertThatThrownBy(migrator::verifyNotNewer)
                .isInstanceOf(SchemaNewerException.class)
                .hasMessageContaining("HORUS-SCHEMA-NEWER")
                .hasMessageContaining("9999")
                .hasMessageContaining(build)
                .hasMessageContaining("Roll back a release");
        assertThatThrownBy(new ProcessEngineSchemaMigrator(db)::migrate).isInstanceOf(SchemaNewerException.class);
    }

    @Test
    void PRE_531_equal_schema_starts() {
        DataSource db = freshDatabase();
        ProcessEngineSchemaMigrator migrator = new ProcessEngineSchemaMigrator(db);
        migrator.migrate();

        assertThatCode(migrator::verifyNotNewer).doesNotThrowAnyException();
        assertThatCode(migrator::migrate).doesNotThrowAnyException();
    }

    @Test
    void PRE_531_older_schema_with_pending_migrations_is_not_refused_and_migrates_as_before() {
        DataSource db = freshDatabase();
        ProcessEngineSchemaMigrator migrator = new ProcessEngineSchemaMigrator(db);

        assertThatCode(migrator::verifyNotNewer).doesNotThrowAnyException();
        migrator.migrate();
        assertThat(migrator.currentVersion()).isNotNull();

        // History cut back to the baseline: every shipped migration is pending, none is newer
        JdbcClient.create(db).sql("DELETE FROM " + HISTORY + " WHERE version <> '0'").update();
        assertThatCode(migrator::verifyNotNewer).doesNotThrowAnyException();
    }

    private static DataSource freshDatabase() {
        String name = "newer_it_" + DATABASES.incrementAndGet();
        JdbcClient.create(dataSourceFor(POSTGRES.getDatabaseName())).sql("CREATE DATABASE " + name).update();
        return dataSourceFor(name);
    }

    private static DataSource dataSourceFor(String database) {
        PGSimpleDataSource ds = new PGSimpleDataSource();
        ds.setServerNames(new String[] {POSTGRES.getHost()});
        ds.setPortNumbers(new int[] {POSTGRES.getFirstMappedPort()});
        ds.setDatabaseName(database);
        ds.setUser(POSTGRES.getUsername());
        ds.setPassword(POSTGRES.getPassword());
        return ds;
    }
}
