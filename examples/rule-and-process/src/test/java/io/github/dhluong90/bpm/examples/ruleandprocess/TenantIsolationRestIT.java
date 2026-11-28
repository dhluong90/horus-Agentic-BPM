package io.github.dhluong90.bpm.examples.ruleandprocess;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.dhluong90.bpm.host.spi.TenantResolver;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/**
 * TR-TEN-01 across the whole REST surface, in one place (#665, R14): rules, decisions, process definitions,
 * instances, tasks and incidents. {@code bank-a} owns a published rule set, a logged decision, a running
 * instance, an open task and an open incident. A caller of {@code bank-b} who holds every role the demo defines
 * (so no refusal can come from a missing permission) can neither read nor act on any of them: every read by id
 * and every action is {@code 404}, every list is empty of them, and the refused calls write nothing in either
 * tenant. The other way round, {@code bank-b}'s own rule set, decision and definition never appear for
 * {@code bank-a}. A positive control reads the same objects as {@code bank-a}, so a pass cannot mean that the
 * data was never there.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {"HORUS_DEMO_PASSWORD=it-pass"})
@ActiveProfiles("dev")
@Testcontainers
class TenantIsolationRestIT {

    static final JsonMapper JSON = JsonMapper.builder().build();
    static final HttpClient HTTP = HttpClient.newHttpClient();
    static final String PASSWORD = "it-pass";
    static final String RULES = "/api/bpm/rules/v1";
    static final String PROCESSES = "/api/bpm/processes/v1";
    static final String B_ROLES = "ROLE_PRICING_AUTHOR,ROLE_PRICING_APPROVER,ROLE_AUDITOR,ROLE_TELLER,ROLE_CARD_OFFICER,"
            + "ROLE_PROCESS_DEPLOYER,ROLE_PROCESS_APPROVER,ROLE_BRANCH_SUPERVISOR,ROLE_OPERATIONS_OFFICER";
    static final String B_RULE_SET = """
            schemaVersion: 1
            ruleSet: b-only-fee
            description: bank-b's own fee table
            hitPolicy: first
            inputs:
              - { name: tier, type: string }
            outputs:
              - { name: fee, type: money }
            rules:
              - { id: R1, when: {}, then: { fee: "7000 VND" } }
            """;

    @Container
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer(TestImages.postgres());

    @DynamicPropertySource
    static void database(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
    }

    /** A {@code TENANT_<id>} authority names the tenant, otherwise {@code bank-a}. Users zoe and zed work for bank-b. */
    @TestConfiguration(proxyBeanMethods = false)
    static class TenantFromAuthority {
        @Bean
        TenantResolver tenantFromAuthority() {
            return caller -> caller.authorities().stream().filter(a -> a.startsWith("TENANT_"))
                    .map(a -> a.substring(7)).findFirst().or(() -> Optional.of("bank-a"));
        }
    }

    @LocalServerPort
    int port;

    @Autowired
    JdbcClient jdbc;

    @Autowired
    InMemoryUserDetailsManager users;

    /** Ids of what bank-a and bank-b own; created once for the class. */
    private static Fixture fixture;

    record Fixture(String aDecision, String aInstance, String aTask, String aIncident, String aOrderInstance,
            String aVersionHash, String aVersionLock, String bDecision) {
    }

    @BeforeEach
    void fixtures() throws Exception {
        for (String name : List.of("zoe", "zed")) {
            if (!users.userExists(name)) {
                List<String> authorities = new ArrayList<>(List.of(B_ROLES.split(",")));
                authorities.add("TENANT_bank-b");
                users.createUser(User.withUsername(name).password("{noop}" + PASSWORD)
                        .authorities(authorities.toArray(String[]::new)).build());
            }
        }
        if (fixture != null) {
            return;
        }
        // bank-a: a decision on the seeded card-fee rule set, a task waiting for an officer, an incident, an order
        // waiting for a payment message
        JsonNode decision = ok(send("tuan", "POST", RULES + "/decisions/card-fee:evaluate",
                "{\"inputs\":{\"tier\":\"GOLD\",\"txCount\":1}}", Map.of("Content-Type", "application/json")), 200);
        String aDecision = decision.get("decisionId").stringValue();
        String aInstance = submit("ISO-A-1", "C-002");
        String aTask = ok(send("an", "GET", PROCESSES + "/instances/" + aInstance, null, Map.of()), 200)
                .at("/tasks/0/id").stringValue();
        String stuck = submit("ISO-A-STUCK", "C-404");
        String aIncident = null;
        for (JsonNode incident : ok(send("hoa", "GET", PROCESSES + "/incidents?status=OPEN", null, Map.of()), 200).get("data")) {
            if (stuck.equals(incident.get("instanceId").stringValue())) {
                aIncident = incident.get("id").stringValue();
            }
        }
        assertThat(aIncident).as("the open incident of the stuck application").isNotNull();
        String aOrder = ok(send("tuan", "POST", PROCESSES + "/instances",
                "{\"definitionKey\":\"order-payment\",\"businessKey\":\"ISO-ORD-1\",\"variables\":{\"orderId\":\"ISO-ORD-1\","
                        + "\"amount\":\"100\"}}", Map.of("Content-Type", "application/json", "Idempotency-Key", "iso-ord-1")), 201)
                .get("id").stringValue();
        JsonNode version = ok(send("minh", "GET", RULES + "/rule-sets/card-fee/versions/1", null, Map.of()), 200);

        // bank-b: its own rule set, approved by a second person, one decision, and its own process definition
        String source = jdbc.sql("SELECT source_document FROM pre_definition WHERE tenant_id = 'bank-a' "
                + "AND key_name = 'card-fee-review' AND version_num = 1").query(String.class).single();
        assertThat(send("zoe", "POST", RULES + "/rule-sets", B_RULE_SET,
                Map.of("Content-Type", "application/yaml", "Idempotency-Key", "iso-b-rs")).statusCode()).isEqualTo(201);
        JsonNode requested = ok(send("zoe", "POST", RULES + "/rule-sets/b-only-fee/versions/1:request-publish", null,
                Map.of()), 200);
        ok(send("zed", "POST", RULES + "/rule-sets/b-only-fee/versions/1:approve",
                "{\"comment\":\"ok\",\"expectedCanonicalHash\":\"" + requested.get("canonicalHash").stringValue() + "\"}",
                Map.of("Content-Type", "application/json", "If-Match", "\"" + requested.get("lockVersion").asString() + "\"")),
                200);
        String bDecision = ok(send("zoe", "POST", RULES + "/decisions/b-only-fee:evaluate",
                "{\"inputs\":{\"tier\":\"GOLD\"}}", Map.of("Content-Type", "application/json")), 200)
                .get("decisionId").stringValue();
        assertThat(send("zoe", "POST", PROCESSES + "/definitions",
                source.replace("id=\"card-fee-review\"", "id=\"b-only-process\""),
                Map.of("Content-Type", "application/xml")).statusCode()).isEqualTo(201);

        fixture = new Fixture(aDecision, aInstance, aTask, aIncident, aOrder, version.get("canonicalHash").stringValue(),
                version.get("lockVersion").asString(), bDecision);
    }

    // ---- positive control ---------------------------------------------------------------------------------------

    @Test
    void TR_TEN_01_control_bank_a_reads_its_own_objects_so_an_empty_answer_for_bank_b_means_isolation() throws Exception {
        Fixture f = fixture;

        assertThat(send("minh", "GET", RULES + "/rule-sets/card-fee", null, Map.of()).statusCode()).isEqualTo(200);
        assertThat(send("minh", "GET", RULES + "/decisions/" + f.aDecision, null, Map.of()).statusCode()).isEqualTo(200);
        assertThat(send("an", "GET", PROCESSES + "/instances/" + f.aInstance, null, Map.of()).statusCode()).isEqualTo(200);
        assertThat(send("an", "GET", PROCESSES + "/tasks/" + f.aTask, null, Map.of()).statusCode()).isEqualTo(200);
        assertThat(send("hoa", "GET", PROCESSES + "/incidents/" + f.aIncident, null, Map.of()).statusCode()).isEqualTo(200);
        assertThat(send("tuan", "GET", PROCESSES + "/definitions/card-fee-review/versions/1", null, Map.of()).statusCode())
                .isEqualTo(200);
        // and bank-b reads its own
        assertThat(send("zoe", "GET", RULES + "/rule-sets/b-only-fee", null, Map.of()).statusCode()).isEqualTo(200);
        assertThat(send("zoe", "GET", RULES + "/decisions/" + f.bDecision, null, Map.of()).statusCode()).isEqualTo(200);
        assertThat(send("zoe", "GET", PROCESSES + "/definitions/b-only-process/versions/1", null, Map.of()).statusCode())
                .isEqualTo(200);
    }

    // ---- rules --------------------------------------------------------------------------------------------------

    @Test
    void TR_TEN_01_rules_bank_b_cannot_read_evaluate_request_approve_or_retire_a_bank_a_rule_set() throws Exception {
        Fixture f = fixture;
        Counts before = Counts.of(jdbc);
        String v1 = RULES + "/rule-sets/card-fee/versions/1";

        List<HttpResponse<String>> refused = List.of(
                send("zoe", "GET", RULES + "/rule-sets/card-fee", null, Map.of()),
                send("zoe", "GET", RULES + "/rule-sets/card-fee/versions", null, Map.of()),
                send("zoe", "GET", v1, null, Map.of()),
                send("zoe", "GET", v1 + "/export?format=json", null, Map.of()),
                send("zoe", "GET", v1 + "/history", null, Map.of()),
                send("zoe", "GET", RULES + "/rule-sets/card-fee/history", null, Map.of()),
                send("zoe", "POST", RULES + "/decisions/card-fee:evaluate", "{\"inputs\":{\"tier\":\"GOLD\",\"txCount\":1}}",
                        Map.of("Content-Type", "application/json")),
                send("zoe", "POST", v1 + ":request-publish", null, Map.of("Idempotency-Key", "iso-rp", "If-Match", "\"" + f.aVersionLock + "\"")),
                send("zed", "POST", v1 + ":approve", "{\"comment\":\"x\",\"expectedCanonicalHash\":\"" + f.aVersionHash + "\"}",
                        Map.of("Content-Type", "application/json", "Idempotency-Key", "iso-ap", "If-Match", "\"" + f.aVersionLock + "\"")),
                send("zoe", "POST", v1 + ":retire", "{\"reason\":\"not yours\"}",
                        Map.of("Content-Type", "application/json", "Idempotency-Key", "iso-rt", "If-Match", "\"" + f.aVersionLock + "\"")));

        // (A version-pinned evaluation needs rules:pin, which no demo role holds, so it is refused for permission first.)
        for (HttpResponse<String> r : refused) {
            assertThat(r.statusCode()).as("%s %s -> %s", r.request().method(), r.uri().getPath(), r.body()).isEqualTo(404);
            assertThat(r.body()).doesNotContain(f.aVersionHash).doesNotContain("Card fee");
        }
        List<String> names = new ArrayList<>();
        ok(send("zoe", "GET", RULES + "/rule-sets", null, Map.of()), 200).get("data").forEach(n -> names.add(n.get("ruleSet").stringValue()));
        assertThat(names).as("the rule sets bank-b sees").containsExactly("b-only-fee");
        assertThat(Counts.of(jdbc)).as("refused calls write nothing in any tenant").isEqualTo(before);
        assertThat(ok(send("minh", "GET", v1, null, Map.of()), 200).get("status").stringValue()).isEqualTo("PUBLISHED");
    }

    // ---- decisions ----------------------------------------------------------------------------------------------

    @Test
    void TR_TEN_01_decisions_bank_b_cannot_read_explain_replay_or_search_a_bank_a_decision() throws Exception {
        Fixture f = fixture;
        Counts before = Counts.of(jdbc);
        String id = f.aDecision;
        String window = "from=" + Instant.now().minus(1, ChronoUnit.HOURS) + "&to=" + Instant.now().plus(1, ChronoUnit.HOURS);

        for (HttpResponse<String> r : List.of(
                send("zoe", "GET", RULES + "/decisions/" + id, null, Map.of()),
                send("zoe", "GET", RULES + "/decisions/" + id + "/explain", null, Map.of()),
                send("zoe", "POST", RULES + "/decisions/" + id + ":replay", "{}", Map.of("Content-Type", "application/json")))) {
            assertThat(r.statusCode()).as("%s %s -> %s", r.request().method(), r.uri().getPath(), r.body()).isEqualTo(404);
            assertThat(r.body()).doesNotContain("outputs");
        }
        // searches: a refusal or an empty page, never the bank-a decision
        for (HttpResponse<String> r : List.of(
                send("zoe", "GET", RULES + "/decisions?ruleSet=card-fee&" + window, null, Map.of()),
                send("zoe", "GET", RULES + "/decisions?ruleSet=b-only-fee&" + window, null, Map.of()),
                send("zoe", "POST", RULES + "/decisions:find-by-input",
                        "{\"ruleSet\":\"card-fee\",\"input\":\"tier\",\"value\":\"GOLD\",\"from\":\"" + Instant.now().minus(1, ChronoUnit.HOURS)
                                + "\",\"to\":\"" + Instant.now().plus(1, ChronoUnit.HOURS) + "\"}",
                        Map.of("Content-Type", "application/json")))) {
            assertThat(r.statusCode()).as("%s %s -> %s", r.request().method(), r.uri(), r.body()).isIn(200, 400, 404);
            assertThat(r.body()).as("%s", r.uri()).doesNotContain(id);
        }
        // control: the same lookup as bank-a finds the decision, so the refusal above is the tenant and not the input
        String lookup = "{\"ruleSet\":\"card-fee\",\"input\":\"tier\",\"value\":\"GOLD\",\"from\":\"" + Instant.now().minus(1, ChronoUnit.HOURS)
                + "\",\"to\":\"" + Instant.now().plus(1, ChronoUnit.HOURS) + "\"}";
        HttpResponse<String> own = send("minh", "POST", RULES + "/decisions:find-by-input", lookup, Map.of("Content-Type", "application/json"));
        assertThat(own.statusCode()).as(own.body()).isEqualTo(200);
        assertThat(own.body()).contains(id);
        assertThat(Counts.of(jdbc)).isEqualTo(before);
    }

    // ---- processes: definitions and instances ---------------------------------------------------------------------

    @Test
    void TR_TEN_01_processes_bank_b_cannot_read_cancel_or_correlate_into_a_bank_a_instance() throws Exception {
        Fixture f = fixture;
        Counts before = Counts.of(jdbc);
        String instance = PROCESSES + "/instances/" + f.aInstance;

        for (HttpResponse<String> r : List.of(
                send("zoe", "GET", instance, null, Map.of()),
                send("zoe", "GET", instance + "/activities", null, Map.of()),
                send("zoe", "POST", instance + ":cancel", "{\"reason\":\"not mine to cancel\"}",
                        Map.of("Content-Type", "application/json", "If-Match", "\"1\"", "Idempotency-Key", "iso-cancel")),
                send("zoe", "GET", PROCESSES + "/definitions/card-fee-review/versions/1", null, Map.of()),
                send("zoe", "GET", PROCESSES + "/definitions/card-fee-review/versions/1/export?format=bpmn", null, Map.of()),
                send("zoe", "GET", PROCESSES + "/definitions/card-fee-review/versions/1/node-stats", null, Map.of()))) {
            assertThat(r.statusCode()).as("%s %s -> %s", r.request().method(), r.uri().getPath(), r.body()).isEqualTo(404);
        }
        // a start of a bank-a definition by key is refused
        HttpResponse<String> start = send("zoe", "POST", PROCESSES + "/instances",
                "{\"definitionKey\":\"card-fee-review\",\"businessKey\":\"ISO-B-START\",\"variables\":{}}",
                Map.of("Content-Type", "application/json", "Idempotency-Key", "iso-b-start"));
        assertThat(start.statusCode()).as(start.body()).isBetween(400, 499);
        // a payment message for a bank-a order is not delivered
        HttpResponse<String> message = send("zoe", "POST", PROCESSES + "/messages:correlate",
                "{\"messageName\":\"payment-received\",\"correlationKey\":\"ISO-ORD-1\",\"payload\":{\"reference\":\"X\"}}",
                Map.of("Content-Type", "application/json", "Idempotency-Key", "iso-b-msg"));
        assertThat(message.body()).as("%d", message.statusCode()).doesNotContain("DELIVERED");

        assertThat(ok(send("zoe", "GET", PROCESSES + "/instances?status=RUNNING,COMPLETED,CANCELLED", null, Map.of()), 200)
                .get("data").size()).as("instances bank-b sees").isZero();
        List<String> keys = new ArrayList<>();
        ok(send("zoe", "GET", PROCESSES + "/definitions", null, Map.of()), 200).get("data")
                .forEach(d -> keys.add(d.get("key").stringValue()));
        assertThat(keys).as("definitions bank-b sees").containsExactly("b-only-process");
        assertThat(jdbc.sql("SELECT status FROM pre_instance WHERE tenant_id = 'bank-a' AND id = ?").param(f.aInstance)
                .query(String.class).single()).isEqualTo("RUNNING");
        assertThat(jdbc.sql("SELECT status FROM pre_instance WHERE tenant_id = 'bank-a' AND id = ?").param(f.aOrderInstance)
                .query(String.class).single()).isEqualTo("RUNNING");
        assertThat(Counts.of(jdbc)).as("refused calls write nothing in any tenant").isEqualTo(before);
    }

    // ---- tasks --------------------------------------------------------------------------------------------------

    @Test
    void TR_TEN_01_tasks_bank_b_cannot_list_read_claim_reassign_or_complete_a_bank_a_task() throws Exception {
        Fixture f = fixture;
        Counts before = Counts.of(jdbc);
        String task = PROCESSES + "/tasks/" + f.aTask;
        Map<String, String> write = Map.of("Content-Type", "application/json", "If-Match", "\"0\"", "Idempotency-Key", "iso-task");

        for (HttpResponse<String> r : List.of(
                send("zoe", "GET", task, null, Map.of()),
                send("zoe", "GET", task + "/form", null, Map.of()),
                send("zoe", "POST", task + ":claim", null, write),
                send("zoe", "POST", task + ":unclaim", null, write),
                send("zoe", "POST", task + ":reassign", "{\"assignee\":\"zoe\",\"reason\":\"take it\"}", write),
                send("zoe", "POST", task + ":complete", "{\"result\":{\"approved\":true}}", write))) {
            assertThat(r.statusCode()).as("%s %s -> %s", r.request().method(), r.uri().getPath(), r.body()).isEqualTo(404);
        }
        assertThat(ok(send("zoe", "GET", PROCESSES + "/tasks?assignment=any&status=OPEN,CLAIMED", null, Map.of()), 200)
                .get("data").size()).as("tasks bank-b sees").isZero();
        assertThat(jdbc.sql("SELECT status FROM pre_task WHERE tenant_id = 'bank-a' AND id = ?").param(f.aTask)
                .query(String.class).single()).as("the bank-a task is still open").isEqualTo("OPEN");
        assertThat(Counts.of(jdbc)).isEqualTo(before);
    }

    // ---- incidents ----------------------------------------------------------------------------------------------

    @Test
    void TR_TEN_01_incidents_bank_b_cannot_list_read_retry_or_resolve_a_bank_a_incident() throws Exception {
        Fixture f = fixture;
        Counts before = Counts.of(jdbc);
        String incident = PROCESSES + "/incidents/" + f.aIncident;
        Map<String, String> write = Map.of("Content-Type", "application/json", "If-Match", "\"0\"", "Idempotency-Key", "iso-inc");

        for (HttpResponse<String> r : List.of(
                send("zoe", "GET", incident, null, Map.of()),
                send("zoe", "POST", incident + ":retry", "{\"reason\":\"not mine\"}", write),
                send("zoe", "POST", incident + ":resolve", "{\"output\":{},\"reason\":\"not mine\"}", write))) {
            assertThat(r.statusCode()).as("%s %s -> %s", r.request().method(), r.uri().getPath(), r.body()).isEqualTo(404);
        }
        for (String status : List.of("OPEN", "RESOLVED", "RESOLUTION_PENDING")) {
            assertThat(ok(send("zoe", "GET", PROCESSES + "/incidents?status=" + status, null, Map.of()), 200).get("data").size())
                    .as("incidents bank-b sees with status " + status).isZero();
        }
        assertThat(jdbc.sql("SELECT status FROM pre_incident WHERE tenant_id = 'bank-a' AND id = ?").param(f.aIncident)
                .query(String.class).single()).as("the bank-a incident is still open").isEqualTo("OPEN");
        assertThat(Counts.of(jdbc)).isEqualTo(before);
    }

    // ---- the other direction, and the header -----------------------------------------------------------------------

    @Test
    void TR_TEN_01_bank_a_cannot_see_bank_bs_rule_set_decision_or_definition() throws Exception {
        Fixture f = fixture;
        String window = "from=" + Instant.now().minus(1, ChronoUnit.HOURS) + "&to=" + Instant.now().plus(1, ChronoUnit.HOURS);

        assertThat(send("minh", "GET", RULES + "/rule-sets/b-only-fee", null, Map.of()).statusCode()).isEqualTo(404);
        assertThat(send("minh", "POST", RULES + "/decisions/b-only-fee:evaluate", "{\"inputs\":{\"tier\":\"GOLD\"}}",
                Map.of("Content-Type", "application/json")).statusCode()).isEqualTo(404);
        assertThat(send("minh", "GET", RULES + "/decisions/" + f.bDecision, null, Map.of()).statusCode()).isEqualTo(404);
        assertThat(send("minh", "POST", RULES + "/decisions/" + f.bDecision + ":replay", "{}",
                Map.of("Content-Type", "application/json")).statusCode()).isEqualTo(404);
        assertThat(send("minh", "GET", RULES + "/decisions?ruleSet=card-fee&" + window, null, Map.of()).body())
                .contains(f.aDecision).doesNotContain(f.bDecision);
        assertThat(send("tuan", "GET", PROCESSES + "/definitions/b-only-process/versions/1", null, Map.of()).statusCode())
                .isEqualTo(404);
        assertThat(send("tuan", "GET", PROCESSES + "/definitions", null, Map.of()).body()).doesNotContain("b-only-process");
        assertThat(send("minh", "GET", RULES + "/rule-sets", null, Map.of()).body()).doesNotContain("b-only-fee");
    }

    @Test
    void TR_TEN_01_a_tenant_header_naming_the_other_tenant_is_403_on_every_surface() throws Exception {
        Fixture f = fixture;
        Counts before = Counts.of(jdbc);
        // zoe has no allowed-tenants list, so asking for bank-a is not a switch she may make
        for (String path : List.of(RULES + "/rule-sets/card-fee", RULES + "/decisions/" + f.aDecision,
                PROCESSES + "/instances/" + f.aInstance, PROCESSES + "/tasks/" + f.aTask, PROCESSES + "/incidents/" + f.aIncident)) {
            HttpResponse<String> r = send("zoe", "GET", path, null, Map.of("X-Tenant-Id", "bank-a"));
            assertThat(r.statusCode()).as("%s -> %s", path, r.body()).isEqualTo(403);
            assertThat(r.body()).contains("TENANT_NOT_ALLOWED");
        }
        assertThat(Counts.of(jdbc)).isEqualTo(before);
    }

    // ---- helpers ------------------------------------------------------------------------------------------------

    /** Row counts in both tenants of every table a refused call could write. */
    record Counts(Map<String, Long> rows) {
        static final List<String> TABLES = List.of("pre_instance", "pre_token", "pre_task", "pre_history", "pre_idempotency",
                "pre_incident", "rle_rule_set", "rle_version", "rle_version_history", "rle_decision", "event_outbox");

        static Counts of(JdbcClient jdbc) {
            Map<String, Long> rows = new LinkedHashMap<>();
            for (String table : TABLES) {
                for (String tenant : List.of("bank-a", "bank-b")) {
                    rows.put(tenant + "/" + table, jdbc.sql("SELECT count(*) FROM " + table + " WHERE tenant_id = ?")
                            .param(tenant).query(Long.class).single());
                }
            }
            return new Counts(rows);
        }
    }

    private String submit(String applicationId, String customerId) throws Exception {
        HttpResponse<String> response = send("tuan", "POST", "/api/cards/applications",
                "{\"applicationId\":\"" + applicationId + "\",\"customerId\":\"" + customerId + "\"}",
                Map.of("Content-Type", "application/json"));
        return ok(response, 201).get("instanceId").stringValue();
    }

    private static JsonNode ok(HttpResponse<String> response, int status) {
        assertThat(response.statusCode()).as("%s %s", response.uri().getPath(), response.body()).isEqualTo(status);
        return JSON.readTree(response.body());
    }

    private HttpResponse<String> send(String user, String method, String path, String body, Map<String, String> headers)
            throws Exception {
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
                .header("Authorization", "Basic " + Base64.getEncoder()
                        .encodeToString((user + ":" + PASSWORD).getBytes(StandardCharsets.UTF_8)))
                .method(method, body == null ? HttpRequest.BodyPublishers.noBody()
                        : HttpRequest.BodyPublishers.ofString(body));
        headers.forEach(request::header);
        return HTTP.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }
}
