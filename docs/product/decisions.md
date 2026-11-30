# Product Decision Log

| Field | Value |
|---|---|
| Type | Reference (decision record) |
| Owner area | Product |
| Last reviewed | 2026-11-24 |

This log records every product decision about the engines: scope, milestones, priorities, product rules and the acceptance of architecture decisions that change what ships. The product manager writes the question and a recommendation first; the product owner decides (PD-001). Since 2026-11-19 the product manager also decides business and use-case questions under delegated authority, while the product owner keeps release dates, licensing and commercial terms and can overrule any entry (PD-073). Every decision follows the principle "generic by design" (PD-074). A decision is never applied to the roadmap, the feature map, a PRD or a SPEC before its status here is Decided.

Architecture decisions keep their own records in [`../adr/`](../adr/). When an ADR changes scope or a milestone, the scope consequence is recorded here and links the ADR.

## Rules for this log

- Ids are `PD-nnn`, never reused or renumbered.
- A decided entry changes only by a later entry that supersedes it; the old entry gets "Superseded by PD-nnn" and stays.
- Status is one of: Pending product owner, Decided, Superseded.
- Every entry has at least two options with consequences, the product manager's recommendation, who decided and when, and follow-ups with an owner role.
- Owner roles: product manager, architect, maintainers (engineering), documentation, QA.

## Index

| Id | Title | Status |
|---|---|---|
| [PD-001](#pd-001-how-product-decisions-are-made-and-recorded) | How product decisions are made and recorded | Decided |
| [PD-002](#pd-002-where-the-product-roadmap-and-feature-map-live) | Where the product roadmap and feature map live | Decided |
| [PD-003](#pd-003-permission-names-are-moduleaction) | Permission names are `<module>:<action>` | Decided |
| [PD-004](#pd-004-the-decision-log-is-partitioned-monthly-from-the-first-migration) | The decision log is partitioned monthly from the first migration | Decided |
| [PD-005](#pd-005-string-outputs-keep-inner-quotes) | String outputs keep inner quotes | Decided |
| [PD-006](#pd-006-error-type-uris-point-to-the-wiki-error-code-page) | Error `type` URIs point to the wiki error-code page | Decided |
| [PD-007](#pd-007-spring-boot-4x-primary-35x-tested-until-10) | Spring Boot 4.x primary, 3.5.x tested until 1.0 | Decided |
| [PD-008](#pd-008-unique_hit_violation-returns-422) | `UNIQUE_HIT_VIOLATION` returns 422 | Decided |
| [PD-009](#pd-009-licensing-stays-minimal) | Licensing stays minimal | Decided |
| [PD-010](#pd-010-the-engines-and-their-wiki-are-the-first-priority) | The engines and their wiki are the first priority | Decided |
| [PD-011](#pd-011-design-documents-live-in-docs-separate-from-the-user-wiki) | Design documents live in `docs/`, separate from the user wiki | Decided |
| [PD-012](#pd-012-emergency-single-approver-path) | Emergency single-approver path | Decided |
| [PD-013](#pd-013-from-which-milestone-tr-ui-02-gates) | From which milestone `TR-UI-02` gates | Decided |
| [PD-014](#pd-014-model-and-prompt-version-in-agentresult) | Model and prompt version in `AgentResult` | Decided (product manager, delegated, PD-073) |
| [PD-015](#pd-015-autonomy-rung-0-shadow-mode-and-rung-4) | Autonomy rung 0 (shadow mode) and rung 4 | Decided (product manager, delegated, PD-073) |
| [PD-016](#pd-016-cockpit-pulse-strip) | Cockpit pulse strip | Decided (product manager, delegated, PD-073) |
| [PD-017](#pd-017-migration-execution-as-the-first-cut-if-m2-slips) | Migration execution as the first cut if M2 slips | Decided (product manager, delegated, PD-073) |
| [PD-018](#pd-018-replay-simulation-in-m1) | Replay simulation in M1 | Decided (product manager, delegated, PD-073) |
| [PD-019](#pd-019-north-star-metric) | North Star metric | Decided |
| [PD-020](#pd-020-conflict-partitioning-milestone-on-the-roadmap) | Conflict: partitioning milestone on the roadmap | Decided |
| [PD-021](#pd-021-conflict-exit-criteria-omit-musts-tagged-for-the-milestone) | Conflict: exit criteria omit Musts tagged for the milestone | Decided (product manager, delegated, PD-073) |
| [PD-022](#pd-022-conflict-simulation-report-in-cockpit-01-approvals) | Conflict: simulation report in Cockpit 0.1 approvals | Decided (product manager, delegated, PD-073) |
| [PD-023](#pd-023-conflict-milestone-of-the-instance-migration-screen) | Conflict: milestone of the instance migration screen | Decided (product manager, delegated, PD-073) |
| [PD-024](#pd-024-conflict-compensation-runs-view-and-sla-breach-list) | Conflict: compensation runs view and SLA breach list | Decided (product manager, delegated, PD-073) |
| [PD-025](#pd-025-conflict-process-engine-version-label) | Conflict: Process Engine version label | Decided (superseded by PD-087) |
| [PD-026](#pd-026-conflict-should-requirements-used-as-release-gates) | Conflict: Should requirements used as release gates | Decided (product manager, delegated, PD-073) |
| [PD-027](#pd-027-conflict-decision-explanation-in-m1) | Conflict: decision explanation in M1 | Decided (product manager, delegated, PD-073) |
| [PD-028](#pd-028-conflict-agent-chosen-steps-in-m3-or-after-10) | Conflict: agent-chosen steps in M3 or after 1.0 | Decided |
| [PD-029](#pd-029-accept-adr-0008-async-wait-state-for-external-steps) | Accept ADR-0008 (async wait-state for external steps) | Decided |
| [PD-030](#pd-030-accept-adr-0009-cache-coherence) | Accept ADR-0009 (cache coherence) | Decided |
| [PD-031](#pd-031-milestone-dates-and-pre-approved-cuts) | Milestone dates and pre-approved cuts | Decided |
| [PD-032](#pd-032-diagrams-and-a-visual-modeller-in-scope) | Diagrams and a visual modeller in scope | Decided |
| [PD-033](#pd-033-maker-checker-for-process-definitions) | Maker-checker for process definitions | Decided |
| [PD-034](#pd-034-process-notation-own-json-canonical-bpmn-subset-for-import-and-export) | Process notation: own JSON canonical, BPMN subset for import and export | Decided (superseded in part by PD-057 and PD-060) |
| [PD-035](#pd-035-multi-host-cockpit-model) | Multi-host cockpit model | Decided |
| [PD-036](#pd-036-source-of-truth-for-process-definitions) | Source of truth for process definitions | Decided |
| [PD-037](#pd-037-tenant-switching-for-multi-tenant-operators) | Tenant switching for multi-tenant operators | Decided |
| [PD-038](#pd-038-analytics-scope) | Analytics scope | Decided |
| [PD-039](#pd-039-principle-9-wording) | Principle 9 wording | Decided (superseded in part by PD-057) |
| [PD-040](#pd-040-principle-6-extended-to-process-definitions) | Principle 6 extended to process definitions | Decided |
| [PD-041](#pd-041-conflict-vision-non-goal-diagram-modeller) | Conflict: vision non-goal "diagram modeller" | Decided (superseded in part by PD-057) |
| [PD-042](#pd-042-milestone-dates-if-the-cockpit-direction-is-accepted) | Milestone dates if the cockpit direction is accepted | Decided |
| [PD-043](#pd-043-rule-authoring-for-business-users-without-yaml) | Rule authoring for business users without YAML | Decided |
| [PD-044](#pd-044-rpo-and-rto-responsibility-wording) | RPO and RTO responsibility wording | Decided (product manager, delegated, PD-073) |
| [PD-045](#pd-045-capacity-limits-we-publish) | Capacity limits we publish | Decided (product manager, delegated, PD-073) |
| [PD-046](#pd-046-federation-limits-we-support) | Federation limits we support | Decided (product manager, delegated, PD-073) |
| [PD-047](#pd-047-usability-targets) | Usability targets | Decided (product manager, delegated, PD-073) |
| [PD-048](#pd-048-diagram-accessibility) | Diagram accessibility | Decided (product manager, delegated, PD-073) |
| [PD-049](#pd-049-wcag-asvs-and-coverage-as-must-at-10) | WCAG, ASVS and coverage as Must at 1.0 | Decided (product manager, delegated, PD-073) |
| [PD-050](#pd-050-retention-default-for-the-decision-log-and-history) | Retention default for the decision log and history | Decided |
| [PD-051](#pd-051-tenant-exit-export-and-purge) | Tenant exit: export and purge | Decided (product manager, delegated, PD-073) |
| [PD-052](#pd-052-tamper-evidence-beyond-append-only) | Tamper evidence beyond append-only | Decided (product manager, delegated, PD-073) |
| [PD-053](#pd-053-licence-rule-for-test-and-build-tools) | Licence rule for test and build tools | Decided (product manager, delegated, PD-073; jqwik allowance superseded by PD-090) |
| [PD-054](#pd-054-deprecation-length) | Deprecation length | Decided (product manager, delegated, PD-073) |
| [PD-055](#pd-055-postgresql-version-range) | PostgreSQL version range | Decided (product manager, delegated, PD-073) |
| [PD-056](#pd-056-rule-management-ux-direction) | Rule management UX direction | Decided |
| [PD-057](#pd-057-full-bpmn-20-and-dmn-support-no-cmmn) | Full BPMN 2.0 and DMN support, no CMMN | Decided (staging superseded by PD-084 and PD-085) |
| [PD-058](#pd-058-feel-null-semantics-in-the-expression-language-from-m1) | FEEL null semantics in the expression language from M1 | Decided |
| [PD-059](#pd-059-execution-tree-with-scope-tokens-in-m2) | Execution tree with scope tokens in M2 | Decided |
| [PD-060](#pd-060-canonical-model-bpmn-and-dmn-semantic-models) | Canonical model: BPMN and DMN semantic models | Decided |
| [PD-061](#pd-061-horus-built-feel) | HORUS-built FEEL | Decided |
| [PD-062](#pd-062-release-targets-for-the-standards-track) | Release targets for the standards track | Pending product owner (dates superseded by PD-085; announcement of each stage still open) |
| [PD-063](#pd-063-principle-9-wording-and-the-standards-non-goals) | Principle 9 wording and the standards non-goals | Decided (product manager, delegated, PD-073) |
| [PD-064](#pd-064-bpmn-miwg-test-data-licence) | BPMN MIWG test data licence | Decided (product manager, delegated, PD-073) |
| [PD-065](#pd-065-choreography-and-conversation-diagrams-not-targeted) | Choreography and conversation diagrams not targeted | Decided (product manager, delegated, PD-073) |
| [PD-066](#pd-066-feel-error-mode-default) | FEEL error mode default | Decided (product manager, delegated, PD-073) |
| [PD-067](#pd-067-product-roadmap-approved-sprint-planning-starts) | Product roadmap approved; sprint planning starts | Decided |
| [PD-068](#pd-068-human-readable-issues-and-planning-artefacts) | Human-readable issues and planning artefacts | Decided |
| [PD-069](#pd-069-development-starts-on-a-10-sprint-plan-with-reviewed-sprints) | Development starts on a 10-sprint plan with reviewed sprints | Decided |
| [PD-070](#pd-070-maven-groupid-and-java-package-root) | Maven groupId and Java package root | Decided |
| [PD-071](#pd-071-jackson-major-used-inside-the-engine-cores) | Jackson major used inside the engine cores | Decided |
| [PD-072](#pd-072-fixed-or-configurable-rule-engine-table-prefix) | Fixed or configurable Rule Engine table prefix | Decided |
| [PD-073](#pd-073-decision-rights-for-business-and-use-case-questions) | Decision rights for business and use-case questions | Decided |
| [PD-074](#pd-074-product-principle-generic-by-design) | Product principle: generic by design | Decided |
| [PD-075](#pd-075-minimal-cockpit-editing-in-m1-async-decision-log-to-m2) | Minimal cockpit editing in M1, async decision log to M2 | Decided (product manager, delegated, PD-073); async half superseded by PD-122 |
| [PD-076](#pd-076-placement-of-the-condition-builder-lens) | Placement of the condition builder lens | Decided (product manager, delegated, PD-073) |
| [PD-077](#pd-077-fallback-for-plain-language-readings-in-m1) | Fallback for plain-language readings in M1 | Decided (product manager, delegated, PD-073) |
| [PD-078](#pd-078-cockpit-home-screen-in-cockpit-01) | Cockpit home screen in Cockpit 0.1 | Decided (product manager, delegated, PD-073; default landing superseded by PD-092) |
| [PD-079](#pd-079-tenant-resolution-when-the-cockpit-runs-inside-a-host-web-app) | Tenant resolution when the cockpit runs inside a host web app | Decided (product manager, delegated, PD-073) |
| [PD-080](#pd-080-second-approver-for-retiring-a-live-rule-version-by-hand) | Second approver for retiring a live rule version by hand | Decided (product manager, delegated, PD-073) |
| [PD-081](#pd-081-no-branch-protection-on-main-gates-are-advisory) | No branch protection on main; gates are advisory | Decided |
| [PD-082](#pd-082-first-release-reviewed-by-fri-20-nov-shipped-by-sun-22-nov-2026) | First release: reviewed by Fri 20 Nov, shipped by Sun 22 Nov 2026 | Decided (scope and checklist by the product manager, delegated, PD-073) |
| [PD-083](#pd-083-version-label-of-the-first-release) | Version label of the first release | Decided (0.1.0) |
| [PD-084](#pd-084-first-bpmn-and-dmn-subset-in-the-first-release) | First BPMN and DMN subset in the first release | Decided |
| [PD-085](#pd-085-target-full-bpmn-20-and-dmn-by-sun-22-nov-2026) | Target: full BPMN 2.0 and DMN by Sun 22 Nov 2026 | Decided |
| [PD-086](#pd-086-dmn-tck-test-cases-as-build-time-test-data) | DMN TCK test cases as build-time test data | Decided (product manager, delegated, PD-073) |
| [PD-087](#pd-087-release-labels-after-010) | Release labels after 0.1.0 | Decided (product manager, delegated, PD-073) |
| [PD-088](#pd-088-unique-and-collect-follow-dmn-15) | `unique` and `collect` follow DMN 1.5 | Decided (product manager, delegated, PD-073) |
| [PD-089](#pd-089-a-requester-withdraws-their-own-pending-request) | A requester withdraws their own pending request | Decided (product manager, delegated, PD-073) |
| [PD-090](#pd-090-property-tests-without-jqwik) | Property tests without jqwik | Decided |
| [PD-091](#pd-091-no-tag-ruleset-or-immutable-releases-for-now) | No tag ruleset or immutable releases for now | Decided (revisitable) |
| [PD-092](#pd-092-the-cockpit-opens-on-home-for-every-role) | The cockpit opens on Home for every role | Decided (product manager, delegated, PD-073) |
| [PD-093](#pd-093-cockpit-menu-for-authors-and-two-changes-to-the-approved-prototype) | Cockpit menu for authors and two changes to the approved prototype | Decided (product manager, delegated, PD-073) |
| [PD-094](#pd-094-cockpit-draft-editing-is-off-by-default-in-010) | Cockpit draft editing is off by default in 0.1.0 | Decided (product manager, delegated, PD-073; superseded in 0.2.0 by PD-095) |
| [PD-095](#pd-095-cockpit-draft-editing-on-by-default-again-in-020) | Cockpit draft editing on by default again in 0.2.0 | Decided (product manager, delegated, PD-073) |
| [PD-096](#pd-096-the-approver-differs-from-everyone-who-made-the-change) | The approver differs from everyone who made the change | Decided (product manager, delegated, PD-073) |
| [PD-097](#pd-097-process-definitions-follow-the-rule-engine-withdraw-not-self-reject) | Process definitions follow the Rule Engine: withdraw, not self-reject | Decided (product manager, delegated, PD-073) |
| [PD-098](#pd-098-reference-feel-engine-as-a-test-only-oracle) | Reference FEEL engine as a test-only oracle | Decided (product manager, delegated, PD-073) |
| [PD-099](#pd-099-inputs-are-not-masked-unless-declared-or-set-by-the-host) | Inputs are not masked unless declared or set by the host | Decided (product manager, delegated, PD-073) |
| [PD-100](#pd-100-container-images-are-not-on-the-licence-allow-list) | Container images are not on the licence allow-list | Decided (product manager, delegated, PD-073) |
| [PD-101](#pd-101-retiring-the-last-version-in-effect-needs-an-explicit-confirmation) | Retiring the last version in effect needs an explicit confirmation | Decided (product manager, delegated, PD-073) |
| [PD-102](#pd-102-process-definitions-follow-the-rule-engines-retirement-rules) | Process definitions follow the Rule Engine's retirement rules | Decided (product manager, delegated, PD-073) |
| [PD-103](#pd-103-cancelling-a-process-instance-needs-its-own-permission) | Cancelling a process instance needs its own permission | Decided (product manager, delegated, PD-073) |
| [PD-104](#pd-104-approving-a-version-with-personal-data-warnings-needs-an-acknowledgement) | Approving a version with personal-data warnings needs an acknowledgement | Decided (product manager, delegated, PD-073) |
| [PD-105](#pd-105-pending-rule-versions-with-no-recorded-author-cannot-be-approved) | Pending rule versions with no recorded author cannot be approved | Decided (product manager, delegated, PD-073) |
| [PD-106](#pd-106-the-condition-builder-lens-moves-from-10-to-11) | The condition builder lens moves from 1.0 to 1.1 | Decided (product manager, delegated, PD-073) |
| [PD-107](#pd-107-the-spreadsheet-round-trip-is-a-csv-format-of-the-engine) | The spreadsheet round-trip is a CSV format of the engine | Decided (product manager, delegated, PD-073) |
| [PD-108](#pd-108-a-link-to-one-decision-names-the-host-and-the-decision-id-only) | A link to one decision names the host and the decision id only | Decided (product manager, delegated, PD-073) |
| [PD-109](#pd-109-the-30-minute-start-is-measured-with-a-timed-newcomer-protocol) | The 30-minute start is measured with a timed newcomer protocol | Decided (product manager, delegated, PD-073) |
| [PD-110](#pd-110-reassigning-a-task-needs-a-reason-and-the-manage-permission) | Reassigning a task needs a reason and the manage permission | Decided (product manager, delegated, PD-073) |
| [PD-111](#pd-111-overdue-time-is-shown-in-clock-hours-computed-by-the-engine) | Overdue time is shown in clock hours, computed by the engine | Decided (product manager, delegated, PD-073) |
| [PD-112](#pd-112-rule-set-templates-are-served-by-the-engine-and-a-host-can-add-its-own) | Rule set templates are served by the engine and a host can add its own | Decided (product manager, delegated, PD-073) |
| [PD-113](#pd-113-grid-readings-and-cell-checks-come-from-a-non-storing-validate-call) | Grid readings and cell checks come from a non-storing validate call | Decided (product manager, delegated, PD-073) |
| [PD-114](#pd-114-one-operator-runs-a-migration-after-a-fresh-dry-run-with-a-reason) | One operator runs a migration after a fresh dry run, with a reason | Decided (product manager, delegated, PD-073); amended by PD-131 |
| [PD-115](#pd-115-a-simulation-report-is-run-and-stored-by-the-engine-and-bound-to-the-version) | A simulation report is run and stored by the engine and bound to the version | Decided (product manager, delegated, PD-073) |
| [PD-116](#pd-116-evidence-exports-are-produced-by-the-engine-hashed-and-recorded) | Evidence exports are produced by the engine, hashed and recorded | Decided (product manager, delegated, PD-073) |
| [PD-117](#pd-117-the-documentation-site-is-built-from-the-wiki-at-each-release) | The documentation site is built from the wiki at each release | Decided (product manager, delegated, PD-073) |
| [PD-118](#pd-118-business-calendars-are-edited-in-the-cockpit-by-one-person-on-the-record) | Business calendars are edited in the cockpit by one person, on the record | Decided (product manager, delegated, PD-073); amended by PD-131 |
| [PD-119](#pd-119-host-functions-are-pure-calculations-and-a-changed-function-version-warns-by-default) | Host functions are pure calculations, and a changed function version warns by default | Decided (product manager, delegated, PD-073) |
| [PD-120](#pd-120-rule-coverage-reports-by-default-and-fails-the-build-only-when-the-host-asks) | Rule coverage reports by default and fails the build only when the host asks | Decided (product manager, delegated, PD-073) |
| [PD-121](#pd-121-restoring-an-earlier-version-is-allowed-when-cockpit-drafts-are-off) | Restoring an earlier version is allowed when cockpit drafts are off | Decided (product manager, delegated, PD-073) |
| [PD-122](#pd-122-no-decision-log-mode-may-lose-a-decision-asynchronous-writing-moves-out-of-10) | No decision log mode may lose a decision; asynchronous writing moves out of 1.0 | Decided (product manager, delegated, PD-073) |
| [PD-123](#pd-123-explanation-templates-are-written-per-row-with-one-sentence-for-no-match) | Explanation templates are written per row, with one sentence for no match | Decided (product manager, delegated, PD-073) |
| [PD-124](#pd-124-a-what-if-comparison-over-too-large-a-period-is-refused-not-sampled) | A what-if comparison over too large a period is refused, not sampled | Decided (product manager, delegated, PD-073) |
| [PD-125](#pd-125-imported-dmn-tables-keep-the-strict-error-mode-until-stage-s1) | Imported DMN tables keep the strict error mode until stage S1 | Decided (product manager, delegated, PD-073) |
| [PD-126](#pd-126-resolving-an-incident-with-an-operators-output-needs-a-second-person) | Resolving an incident with an operator's output needs a second person | Decided (product manager, delegated, PD-073) |
| [PD-127](#pd-127-a-completed-child-process-is-undone-only-by-its-call-steps-handler) | A completed child process is undone only by its call step's handler | Decided (product manager, delegated, PD-073) |
| [PD-128](#pd-128-offline-replay-covers-guardrail-and-schema-changes-prompt-replay-is-a-host-harness) | Offline replay covers guardrail and schema changes; prompt replay is a host harness | Decided (product manager, delegated, PD-073) |
| [PD-129](#pd-129-the-example-model-adapters-are-openai-compatible-and-anthropic-messages) | The example model adapters are OpenAI-compatible and Anthropic Messages | Decided (product manager, delegated, PD-073) |
| [PD-130](#pd-130-decision-log-retention-is-required-from-10-0x-warns-and-keeps-everything) | Decision log retention is required from 1.0; 0.x warns and keeps everything | Decided (product manager, delegated, PD-073) |
| [PD-131](#pd-131-migrating-running-instances-and-editing-business-calendars-are-four-eyes-by-default) | Migrating running instances and editing business calendars are four-eyes by default | Decided (product manager, delegated, PD-073); amends PD-114 and PD-118 |
| [PD-132](#pd-132-masking-stays-not-masked-unless-declared) | Masking stays not masked unless declared | Decided (maintainer, 2026-11-21) |
| [PD-133](#pd-133-issues-#44-and-#212-are-delivered-by-release-0.1.0) | Issues #44 and #212 are delivered by release 0.1.0 | Decided (maintainer, 2026-11-21) |
| [PD-134](#pd-134-interim-0.x-tags-are-kept-before-1.0) | Interim 0.x tags are kept before 1.0 | Decided (maintainer, 2026-11-21) |
| [PD-135](#pd-135-the-1.0-api-freeze-date-is-5-february-2027) | The 1.0 API freeze date is 5 February 2027 | Decided (maintainer, 2026-11-21); amended by PD-147 |
| [PD-136](#pd-136-isc-licence-is-allowed-for-the-diagram-library-dependencies) | ISC licence is allowed for the diagram library dependencies | Decided (maintainer, 2026-11-21) |
| [PD-137](#pd-137-tag-0.2.0-for-the-process-engine-and-cockpit-0.2-release) | Tag 0.2.0 for the Process Engine and Cockpit 0.2 release | Decided (maintainer, 2026-11-21) |
| [PD-138](#pd-138-a-built-in-shadow-mode-for-agent-steps-is-planned-for-11-the-documented-pattern-covers-10) | A built-in shadow mode for agent steps is planned for 1.1; the documented pattern covers 1.0 | Decided (product manager, delegated, PD-073); revisits PD-015 |
| [PD-139](#pd-139-approvals-require-the-reviewed-content-hash-for-rules-and-process-definitions) | Approvals require the reviewed content hash, for rules and process definitions | Decided (product manager, delegated, PD-073) |
| [PD-140](#pd-140-what-the-10-api-freeze-promises-the-frozen-surface-compatibility-and-deprecation) | What the 1.0 API freeze promises: the frozen surface, compatibility and deprecation | Decided (product manager, delegated, PD-073) |
| [PD-141](#pd-141-both-engines-list-unsupported-standard-elements-as-unsupportedelements-with-one-item-shape) | Both engines list unsupported standard elements as `unsupportedElements`, with one item shape | Decided (product manager, delegated, PD-073) |
| [PD-142](#pd-142-the-spreadsheet-round-trip-stays-a-csv-format-of-the-engine-for-10) | The spreadsheet round-trip stays a CSV format of the engine for 1.0 | Decided (product manager, delegated, PD-073); confirms PD-107 |
| [PD-143](#pd-143-imported-dmn-tables-keep-the-strict-error-mode-through-10) | Imported DMN tables keep the strict error mode through 1.0 | Decided (product manager, delegated, PD-073); confirms PD-125 |
| [PD-144](#pd-144-seven-items-move-to-11-calling-a-child-process-stays-in-10) | Seven items move to 1.1; calling a child process stays in 1.0 | Decided (product manager, delegated, PD-073) |
| [PD-145](#pd-145-recommendation-strict-masking-by-default-outside-dev-before-the-freeze) | Recommendation: strict masking by default outside `dev`, before the freeze | Not adopted (product owner, PD-146) |
| [PD-146](#pd-146-masking-stays-opt-in-the-engine-warns-about-unclassified-fields) | Masking stays opt-in; the engine warns about unclassified fields | Decided (product owner, 2026-11-22); supersedes PD-145, confirms PD-132 |
| [PD-147](#pd-147-the-10-api-freeze-no-longer-gates-the-10-release) | The 1.0 API freeze no longer gates the 1.0 release | Decided (product owner, 2026-11-22); amends PD-135 |
| [PD-148](#pd-148-release-only-after-a-final-demo-and-acceptance-test) | Release only after a final demo and acceptance test | Decided (product owner, 2026-11-22) |
| [PD-149](#pd-149-10-is-one-baseline-release-with-bpmn-common-executable) | 1.0 is one baseline release with BPMN Common Executable | Decided (product owner, 2026-11-23); supersedes PD-057 and PD-062 stage plan |
| [PD-150](#pd-150-process-models-are-imported-a-built-in-modeller-comes-after-10) | Process models are imported; a built-in modeller comes after 1.0 | Decided (product owner, 2026-11-23) |
| [PD-151](#pd-151-lean-engineering-until-the-baseline) | Lean engineering until the baseline | Decided (product owner, 2026-11-23); defers #113 |
| [PD-152](#pd-152-documentation-is-developer-focused-and-four-open-issues-are-settled) | Documentation is developer-focused, and four open issues are settled | Decided (product owner, 2026-11-24); closes #89, completes #119 |

---

## Decided

### PD-001 How product decisions are made and recorded

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Who proposes and who decides product questions, and where is the decision kept? |
| Decision | Decided by the product owner, 2026-11-18 |

**Options considered**

1. The product manager proposes first on every product question; the product owner decides; every decision is recorded in this log in full (chosen). Consequence: one place to find why scope is what it is; a decision costs one entry of writing.
2. Decisions recorded only in the documents they change. Consequence: less writing, but the reason and the rejected options are lost, and conflicting edits are fixed silently.

**Recommendation.** Option 1.

**Rationale.** The engines are a design preview with three PRDs, three SPECs, a requirements list and a wiki that already disagree in places (PD-020 to PD-028). A single decision record makes every scope change visible and reviewable.

**Consequences.** Scope, milestone and priority changes start as an entry here. Architecture decisions remain ADRs; their acceptance is recorded here when it changes what ships.

**Follow-ups.** Product manager: keep the index current; link entries from the feature map and roadmap.

### PD-002 Where the product roadmap and feature map live

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Which document owns milestones, dates and feature scope and status? |
| Decision | Decided by the product owner, 2026-11-18 |

**Options considered**

1. The product roadmap source is [`roadmap.md`](roadmap.md) and feature scope and status are owned by [`feature-map.md`](feature-map.md), both in `docs/product/`, maintained by the product manager; the wiki Roadmap page is a short public view that links to the source (chosen). Consequence: design-level detail (feature ids, TR gates, kill assumptions) lives beside the PRDs; the wiki stays short for users.
2. Keep the wiki Roadmap page as owner and add a wiki Feature Status page. Consequence: users read design detail they do not need, and feature ids would sit in the user documentation.

**Recommendation.** Option 1.

**Rationale.** The wiki is for users of the engines (PD-011). Feature ids, spec gaps and exit gates are design material.

**Consequences.** [`../roadmap.md`](../roadmap.md) points to `docs/product/roadmap.md`. The ownership table in [`../README.md`](../README.md) still names the wiki Roadmap page and a future wiki Feature Status page as owners and must be updated.

**Follow-ups.** Product manager: maintain both files. Maintainers: update the "Who owns which fact" rows for milestones and feature status in `docs/README.md`.

### PD-003 Permission names are `<module>:<action>`

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | How are permission strings named across modules? |
| Decision | Decided by the product owner, 2026-11-18, on the architect's recommendation. Recorded in [ADR-0010](../adr/0010-engine-contract-conventions.md) |

**Options considered**

1. `<module>:<action>`, with `<module>:<resource>:<action>` for sub-resources (chosen). Consequence: no collisions between modules; existing `rules:*` names unchanged; process names change (`tasks:work` becomes `processes:task:work`).
2. `<module>:<resource>:<action>` everywhere. Consequence: fully regular but every `rules:*` name changes.
3. Keep global words (`tasks:work`). Consequence: collisions with the next module that has tasks or incidents.

**Recommendation.** Option 1 (the architect's recommendation, which the product manager supports).

**Rationale.** Hosts hard-code these strings in token mappers; renaming after M1 breaks every adopter.

**Consequences.** Cockpit personas and the Process Engine permission table use the new names. Feature X-F-06.

**Follow-ups.** Architect: update wiki and DESIGN permission tables. Product manager: update [`prd-cockpit.md`](prd-cockpit.md) personas (done 2026-11-18).

### PD-004 The decision log is partitioned monthly from the first migration

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Is `rle_decision` partitioned from the start, optionally by configuration, or never? |
| Decision | Decided by the product owner, 2026-11-18, on the architect's recommendation. Recorded in [ADR-0010](../adr/0010-engine-contract-conventions.md) |

**Options considered**

1. Range-partitioned by month from the first migration; configuration controls retention only (chosen). Consequence: free on an empty table, one schema to test; a little more M1 migration work.
2. Optional partitioning by configuration (the M3 roadmap item). Consequence: two schemas to test; switching later rewrites a populated table under lock.
3. Never partitioned; delete by date. Consequence: row deletes on an append-only audit table, which the audit rule forbids.

**Recommendation.** Option 1.

**Rationale.** Converting a populated audit table later is a long, locking migration for every adopter.

**Consequences.** The partitioned table moves from M3 to M1 (feature RE-F-16). The previous M3 roadmap item "monthly partitioning by configuration" no longer applies; when retention by configuration ships is PD-020 (RE-F-31). `TR-OPS-04` text no longer matches the decision.

**Follow-ups.** Architect: align `TR-OPS-04` and add an `RLE-*` statement for partition creation and retention. Product manager: roadmap and feature map updated (done 2026-11-18).

### PD-005 String outputs keep inner quotes

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Is a bare word in a `then` cell a string literal or an identifier? |
| Decision | Decided by the product owner, 2026-11-18, on the architect's recommendation. Recorded in [ADR-0010](../adr/0010-engine-contract-conventions.md) |

**Options considered**

1. Inner quotes required (`"'UNDER_AGE'"`); a bare word is an identifier (chosen). Consequence: one grammar for every cell; slightly noisier YAML for authors.
2. Auto-quote cells of string-typed outputs. Consequence: shorter YAML, but a cell that names an input changes meaning silently.

**Recommendation.** Option 1.

**Rationale.** A silent change of meaning in a fee or eligibility table is worse than a validation error that names the fix.

**Consequences.** Raises the cost of YAML authoring for analysts slightly; this feeds the red-team assumption on YAML authoring (roadmap kill assumption K3). Validation messages must name the fix (feature RE-F-02).

**Follow-ups.** Architect: authoring wiki examples and schema lint. Product manager: include a quoting error in the M1 analyst authoring sessions.

### PD-006 Error `type` URIs point to the wiki error-code page

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Where do Problem Details `type` URIs resolve? |
| Decision | Decided by the product owner, 2026-11-18, on the architect's recommendation. Recorded in [ADR-0010](../adr/0010-engine-contract-conventions.md) |

**Options considered**

1. `https://github.com/dhluong90/horus-Agentic-BPM/wiki/Common-Error-Codes#<code>` (chosen). Consequence: the link resolves today with no hosting; the wiki page becomes a contract page.
2. A project domain. Consequence: requires a domain and hosting that do not exist.

**Recommendation.** Option 1.

**Rationale.** A `type` URI that does not resolve helps nobody; clients branch on `code`, never on `type`.

**Consequences.** The Common-Error-Codes wiki page must exist before M1 (feature X-F-05).

**Follow-ups.** Architect: create the page and keep anchors stable.

### PD-007 Spring Boot 4.x primary, 3.5.x tested until 1.0

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Which Spring Boot lines do the starters support? |
| Decision | Decided by the product owner, 2026-11-18, on the architect's recommendation. Recorded in [ADR-0011](../adr/0011-spring-boot-4-baseline.md) |

**Options considered**

1. 4.x primary; 3.5.x tested in CI until 1.0 (chosen). Consequence: first releases sit on supported lines; hosts mid-migration can adopt during 0.x; a second CI leg and Jackson 2 and 3 bridging.
2. 3.5.x primary. Consequence: open-source support ended before M1.
3. 4.x only. Consequence: excludes hosts that have not migrated during the period when early adopters choose.

**Recommendation.** Option 1.

**Rationale.** Early adopters are the M3 exit criterion; excluding 3.5 hosts shrinks the pool, while building on 3.5 alone ships on an unsupported line.

**Consequences.** M1 carries a dual CI leg and a Jackson bridging decision before code starts (dependency in the roadmap). `TR-EMB-02` text changes. Feature X-F-02.

**Follow-ups.** Architect: fix the Jackson major in both DESIGN files before M1 code; update `TR-EMB-02`. Product manager: vision and PRD platform lines updated (done 2026-11-18).

### PD-008 `UNIQUE_HIT_VIOLATION` returns 422

Superseded in part by [PD-088](#pd-088-unique-and-collect-follow-dmn-15): zero matches under `unique` is no longer an error; several matches still return `422 UNIQUE_HIT_VIOLATION`.

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Which HTTP status does a `unique` table return when zero or several rows match? |
| Decision | Decided by the product owner, 2026-11-18, on the architect's recommendation. Recorded in [ADR-0010](../adr/0010-engine-contract-conventions.md) |

**Options considered**

1. `422` (chosen). Consequence: `409` stays reserved for state conflicts a client fixes by reloading.
2. `409` (the current `RLE-002` text). Consequence: clients retry or reload, which never fixes an authoring defect.

**Recommendation.** Option 1.

**Rationale.** The error is an authoring defect in the rule set, not a state conflict.

**Consequences.** `RLE-002` still states `409` and must change (feature RE-F-01).

**Follow-ups.** Architect: change `RLE-002` and the error matrix.

### PD-009 Licensing stays minimal

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | What do the public documents say about licensing? |
| Decision | Decided by the product owner, 2026-11-18 |

**Options considered**

1. PolyForm Noncommercial 1.0.0; other use by separate agreement; no further terms published; future licence questions parked (chosen). Consequence: no licence or commercial content in roadmap, PRDs or kill assumptions.
2. Publish commercial terms and test them as a roadmap assumption. Consequence: the roadmap carries commercial assumptions the maintainers do not want to discuss publicly yet.

**Recommendation.** Option 1.

**Rationale.** Product owner's choice; the engineering plan does not depend on licence terms.

**Consequences.** The former roadmap assumption on licensing is removed. No feature in the feature map depends on licensing. `TR-LIC-*` (third-party licences and notices) are unaffected.

**Follow-ups.** None. Licence questions reopen only by a new entry.

### PD-010 The engines and their wiki are the first priority

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | What does the team work on first? |
| Decision | Decided by the product owner, 2026-11-18 |

**Options considered**

1. The engines (Rule Engine, Process Engine, Cockpit) and their wiki first (chosen). Consequence: the roadmap below is the team's primary plan; other work waits or fits around it.
2. Split capacity with other work. Consequence: the M1 to M3 dates would need to move.

**Recommendation.** Option 1.

**Rationale.** Product owner's choice.

**Consequences.** The roadmap dates assume full team focus. Any later change of priority is a reason to revisit PD-031.

**Follow-ups.** None.

### PD-011 Design documents live in `docs/`, separate from the user wiki

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Where do product and technical design documents live? |
| Decision | Decided by the product owner, 2026-11-18 |

**Options considered**

1. In `docs/` of the public repository; the wiki holds only user documentation (chosen). Consequence: users read short pages; contributors and evaluators read `docs/`.
2. Everything in the wiki. Consequence: user pages mix with design material and drift.

**Recommendation.** Option 1.

**Rationale.** Product owner's choice; matches the documentation map in [`../README.md`](../README.md).

**Consequences.** Basis for PD-002. Wiki pages link to `docs/` by full URL.

**Follow-ups.** None.

---

## Pending: open product questions

**Update, 2026-11-19.** PD-014 to PD-018 were decided by the product manager under delegated authority (PD-073). The section keeps its title so that existing links resolve.

### PD-012 Emergency single-approver path

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Is a logged single-approver path for urgent rule changes ever allowed? |
| Decision | Decided by the product owner, 2026-11-19, option 4 (added on 2026-11-19 because no recorded option matched the decision) |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. No emergency path before 1.0; four-eyes is mandatory outside `dev`; document as a non-goal. Urgent changes use the normal flow with an on-call second approver and `effectiveFrom` now. Consequence: differentiator 2 stays absolute; some teams may need a second approver on call.
2. A logged emergency path: one approver, a mandatory reason, an event, and an automatic follow-up approval task for a second identity within N hours. Consequence: covers real urgent cases; adds a new state, permission and tests in M1 or M2, and weakens the claim that the engine enforces four-eyes.
3. A host-configurable switch to disable maker-checker per rule set. Consequence: cheapest to build; makes the control optional, which defeats it.
4. Added 2026-11-19 (chosen). An emergency single-approver path that exists only when the bank turns it on by configuration; it is off by default; every use is logged; every use is reviewed afterwards. Maker-checker itself is never switched off, unlike option 3. Consequence: banks that need an out-of-hours path have one without a fork; the claim that the engine enforces four-eyes holds by default and is weakened only for a bank that turns the path on, and that bank's own configuration and logs show it.

**Recommendation.** Option 1 for 1.0, revisited with evidence. Run the PRD red-team test (three compliance contacts on how an urgent fee change is approved today). If two of three require a single-person path, open an ADR for option 2 targeted after 1.0.

**Rationale.** Engine-enforced four-eyes is one of three differentiators in the [vision](vision.md). Option 2 is a real feature with its own risk and has no evidence behind it yet.

**Consequences.** If option 1: no feature added; non-goal added to [`prd-rule-engine.md`](prd-rule-engine.md). If option 2: new feature in M2 or after 1.0, new `RLE-*` statements, new permission.

**Follow-ups.** Product manager: three compliance conversations during M1 (kill assumption K6).

**Applied, 2026-11-19.** The product owner chose option 4. The architect writes an ADR that sets the milestone and the controls of the path: who may enable it and in which environments, the permission, the mandatory reason, the event and log content, and the form and deadline of the review afterwards. Feature RE-F-48 is added to the [feature map](feature-map.md) as "later", status design preview, until that ADR sets its milestone. Positioning: the [vision](vision.md) differentiator and [`prd-rule-engine.md`](prd-rule-engine.md) now say four-eyes is enforced by default and can be relaxed only by the bank's explicit configuration, with every use logged and reviewed. Kill assumption K6 in the [roadmap](roadmap.md) now tests how many banks would turn the path on. Use case UC-RE-37 in [Rule Engine users and journeys](rule-engine-users-and-journeys.md) points to this decision. Not applied here: the ADR and the `RLE-*` statements (architect).

### PD-013 From which milestone `TR-UI-02` gates

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | `TR-UI-02` (author, validate, simulate, request publication and approve without leaving the cockpit) is a Must with no milestone, while Cockpit 0.1 has no editing. Does it gate M1? |
| Decision | Decided by the product owner, 2026-11-19, option 4 ("Both", added on 2026-11-19): import from the cockpit and authoring in the cockpit both gate M1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. `TR-UI-02` becomes "Must (M2)"; M1 gates on the narrower path: import a draft from the cockpit, validate, simulate, request publication and approve (CKP-002 to CKP-004 plus CK-F-02). Consequence: M1 keeps its scope; full in-cockpit authoring is a gate once the grid editor ships.
2. YAML import from the cockpit counts as authoring, so `TR-UI-02` gates from M1 unchanged. Consequence: no requirement change, but "authoring" means uploading a file, which overstates the M1 user outcome.
3. Bring a minimal editor into Cockpit 0.1. Consequence: reverses the M1 scope choice and risks the 15 Jan date.
4. Added 2026-11-19 (chosen): "Both". Options 2 and 3 together: import from the cockpit counts, and an author can also change a rule in the cockpit itself, so `TR-UI-02` gates M1 for changes to existing rule sets. Consequence: the M1 outcome "business staff change rules" is true inside the cockpit, not only through a file; Cockpit 0.1 gains editing work in a milestone that already absorbed the spreadsheet round-trip (PD-043).

**Recommendation.** Option 1.

**Rationale.** Option 1 states the M1 outcome honestly and keeps the grid editor where the schedule put it.

**Consequences.** Feature CK-F-02 (rule sets list, version view, import and export) becomes an M1 must and needs a `CKP-*` statement. CK-F-10 (grid editor) carries `TR-UI-02` in M2.

**Follow-ups.** Architect: tag `TR-UI-02` "Must (M2)" and add an M1 requirement or `CKP-*` statement for import from the cockpit.

**Applied, 2026-11-19.** The product owner chose option 4 ("Both"). It collides with PD-043, which puts the spreadsheet round-trip in M1 and the grid editor in M2. The product manager's proposal for the smallest M1 editing that satisfies "Both" without a full grid editor follows; it needs the product owner's confirmation before it is counted.

*Proposed minimal M1 editing (CK-F-43).* On a draft of an existing rule set, in the cockpit:

- Edit one cell at a time as plain text. The cell accepts the same shorthand and gives the same plain errors as the spreadsheet round-trip (`GOLD, PLATINUM`, `>= 50000000 VND`, `18 to 65`), because it reuses the CK-F-35 conversion and message catalogue.
- Add a row (blank or as a copy of the selected row), delete a row, and move a row up or down, since row order decides the result for `first` tables.
- Save the draft. The engine validates on save (RE-F-02) and each error is shown on its cell. Then simulate and request approval with the existing M1 screens (CK-F-05, CK-F-04). A draft starts from the effective version or from an earlier one (RE-F-33).
- Not included, all left in M2: typed cell widgets and drop-downs (CK-F-37), templates and new rule sets (CK-F-36), changes to inputs, outputs or hit policy, multi-cell paste, and undo beyond discarding the draft.
- No new engine contract: the cockpit sends the edited table through the existing draft import and validate endpoints. Whether the shorthand conversion runs in the cockpit or the engine is already an architect question under PD-043.

*Effect on 15 Jan 2027* [ASSUMPTION, to be sized by the maintainers]. About 5 to 7 days of cockpit work: the editable table, row actions, dirty state, save, and mapping errors to cells. Add 1 day of QA for keyboard use and the 1440x900 and 1440x1200 checks. This comes on top of about one week already added by PD-043, in a milestone with about five working weeks, so taken alone it is about one week of slip risk, to around 22 Jan 2027. To hold 15 Jan, the product manager recommends moving async decision log writing (RE-F-15, the first item on the M1 cut list, about 3 to 4 days) to M2 now, ahead of the checkpoint, and keeping the decision log filters as the 8 Jan checkpoint cut. If the maintainers size CK-F-43 above 7 days, the decision deep link (CK-F-34) also moves to M2.

*Feature map impact.* A new feature CK-F-43, M1, spec gap, depending on CK-F-35 and RE-F-02, needing a new `CKP-*` statement. It is listed as "M1 if the PD-013 scope is confirmed" and is not counted yet. If it is confirmed together with moving RE-F-15: M1 stays at 56 features (one in, one out), M2 goes from 65 to 66, the M1 cut list keeps only the decision log filters, and the M2 cut list gains RE-F-15 at its head. CK-F-10 (grid editor, M2) then builds on CK-F-43 instead of starting from nothing, which takes about the same number of days out of M2 [ASSUMPTION].

Applied now: the [roadmap](roadmap.md) M1 exit criteria name `TR-UI-02` as gating M1 for changes to existing rule sets; the [feature map](feature-map.md) lists CK-F-43 as not counted; [`prd-cockpit.md`](prd-cockpit.md) section 7.5 records the decision. Not applied here: the `TR-UI-02` milestone tag in [requirements.md](requirements.md) and a `CKP-*` statement (architect).

**Follow-up, 2026-11-19.** The minimal M1 editing proposed above was confirmed by the product manager under delegated authority in [PD-075](#pd-075-minimal-cockpit-editing-in-m1-async-decision-log-to-m2): CK-F-43 is counted in M1 and RE-F-15 moves to M2. The product owner's "Both" is unchanged.

### PD-014 Model and prompt version in `AgentResult`

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Should `AgentResult` carry optional model and prompt version fields recorded in history? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Add optional `modelId` and `promptVersion` strings to `AgentResult` in M2, recorded in history, never interpreted by the engine. Consequence: an additive field now; the M3 offline runner can compare like with like; history rows from M2 are usable for evaluation.
2. Leave it to adopters to put versions inside the output payload. Consequence: no engine change; every adopter does it differently and the offline runner cannot rely on it.
3. Add it in M3 with the offline runner. Consequence: M2 history cannot be compared by model or prompt.

**Recommendation.** Option 1.

**Rationale.** It is a cheap additive field, and evaluation of agent changes is the main reason to keep history. The engine still never calls or stores a model (`TR-AGT-03`).

**Consequences.** Feature PE-F-23 moves from design preview to M2. `TR-AGT-02` gains two recorded fields; `PRE-012` gains an assertion.

**Follow-ups.** Architect: extend `TR-AGT-02` and `PRE-012`; adapter SPI DESIGN.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1, generalised under PD-074. From M2 an agent result can carry optional labels: a small, bounded set of string key-value pairs that the engine records in history and never acts on. Two keys are reserved and documented, `model` and `promptVersion`, so the M3 offline runner can compare like with like; a host may add its own keys, for example a model vendor or a prompt variant. Configurable: yes. Every label is optional and the host decides what to send; the engine still never calls or stores a model (`TR-AGT-03`). Feature PE-F-23 moves to M2 as a spec gap and is counted. Not applied here: `TR-AGT-02`, `PRE-012` and the adapter SPI shape, including the bound on the number and size of labels (architect).

### PD-015 Autonomy rung 0 (shadow mode) and rung 4

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Does the autonomy ladder document a rung 0 (agent observes, humans decide) and a rung 4 (end to end without sampling)? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Document rung 0 as a pattern using M2 capabilities (the agent runs and its output and guardrail result are recorded, but the process follows the human path), published with the M3 offline runner; no rung 4 before 1.0, with rung 3 as the ceiling. Consequence: no engine feature; guidance only.
2. Build a `mode: shadow` flag on `agentTask` in M2. Consequence: a first-class shadow mode; adds engine scope to the most loaded milestone.
3. Document rungs 0 to 4 now. Consequence: rung 4 guidance without the offline runner to back it.

**Recommendation.** Option 1.

**Rationale.** Shadow runs are useful only once there is a way to compare outputs with human decisions, which is the M3 offline runner. Rung 4 contradicts the product position that agent output passes deterministic rules a person can audit.

**Consequences.** Feature PE-F-43 (rung 0 guidance) in M3, documentation only. Non-goal "rung 4 before 1.0" added to [`prd-process-engine.md`](prd-process-engine.md).

**Follow-ups.** Product manager: write the rung 0 pattern with the offline runner in M3.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. Shadow mode (rung 0) is published in M3 as a how-to guide next to the offline runner, using M2 capabilities only: the agent runs, its output and guardrail result are recorded, and the process follows the human path. No rung 4 before 1.0; rung 3 (agent acts, a person samples completed steps) is the ceiling, because every agent output must pass rules a person can audit (principle 7). Configurable: yes, as today. Each agent step's autonomy is set by the host through its guardrail rule set versions, each approved by a second person; PD-074 adds no engine percentage or switch. Feature PE-F-43 moves to M3 as a documentation spec gap and is counted; the non-goal "rung 4 before 1.0" is added to [`prd-process-engine.md`](prd-process-engine.md). Follow-up: product manager writes the rung 0 guide with the offline runner in M3.

### PD-016 Cockpit pulse strip

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The cockpit DESIGN describes a KPI pulse strip that is on no milestone. Schedule it or remove it? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Remove it from the cockpit DESIGN for 0.x; show counts in the headers of the queues that exist (pending approvals, open incidents, SLA breaches). Consequence: no new scope; matches the non-goal "dashboards that replace the host's monitoring".
2. Add it to Cockpit 0.2. Consequence: new aggregate endpoints in both engines and new screens in the most loaded milestone.
3. Leave it in DESIGN, unscheduled. Consequence: DESIGN describes something the PRD does not ask for.

**Recommendation.** Option 1; revisit after 1.0 with adopter requests.

**Rationale.** Metrics belong to the host's monitoring (`TR-OBS-02`); queue header counts give operators the same signal at no extra cost.

**Consequences.** Feature CK-F-21 stays design preview, not scheduled. Queue header counts are part of CK-F-04, CK-F-15 and CK-F-17.

**Follow-ups.** Architect: remove or mark the pulse strip in `cockpit/docs/DESIGN.md`.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. The pulse strip stays off every milestone for 0.x; each queue shows its own count in its header (pending approvals, open incidents, overdue tasks). Configurable: no new setting. Metrics stay in the host's monitoring through Micrometer (`TR-OBS-02`), where each bank already charts what it needs. Feature CK-F-21 stays later as a design preview; the KPI strip of the approved prototype is a candidate after 1.0 if adopters ask. Not applied here: removing or marking the strip in `cockpit/docs/DESIGN.md` (architect).

### PD-017 Migration execution as the first cut if M2 slips

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | If M2 runs late, which scope moves first to protect `agentTask`? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Pre-approve moving batched migration execution (PE-F-30, `PRE-015`, `TR-MIG-02`) to M3 if fewer than 9 of the 17 `PRE-*` statements are green at the end of week 5 of M2; dry run (PE-F-29) stays in M2. Consequence: adopters can plan migrations in M2 but execute in M3; `agentTask` and compensation ship on time.
2. Cut `agentTask` depth instead (HTTP adapter only, no `route-to-human`). Consequence: the M2 outcome loses its differentiator.
3. No pre-approved cut; decide at the time. Consequence: a late decision under pressure, usually a date slip.

**Recommendation.** Option 1, together with the wider cut list in PD-031.

**Rationale.** Few adopters will have running instances to migrate before 1.0; every adopter of M2 needs `agentTask`, idempotency and compensation.

**Consequences.** If the trigger fires: PE-F-30 moves to M3; `TR-MIG-02` is retagged "Must (M3)"; M2 exit drops `TR-MIG-02`.

**Follow-ups.** Maintainers: report the weekly `PRE-*` green count during M2. Product manager: apply the cut on the trigger and record it as a new entry.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. If fewer than 9 of the 17 `PRE-*` statements are green at the 5 Mar 2027 checkpoint, the M2 cut list applies in order. Async decision log writing (RE-F-15, moved to M2 by PD-075) goes first because it is the smallest item and touches no Process Engine contract; batched migration execution (PE-F-30, `TR-MIG-02` retagged Must (M3)) goes second. The dry run (PE-F-29), `agentTask` and compensation stay in M2. Configurable: not applicable (a planning rule). The 26 Mar 2027 date does not change. Follow-ups: maintainers report the weekly green count; the product manager applies the cut on the trigger and records it as a new entry.

### PD-018 Replay simulation in M1

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Should replay of logged decisions through a draft (RE-F-22, CK-F-11) move from M2 into M1? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1; the product owner held it for discussion on 2026-11-19 |

**Options considered**

1. Keep replay in M2; pull it into M1 only if the cockpit red-team test fails (an approver cannot say who is affected from a diff and five samples, in the week 3 session), paying for it by cutting REST list filters. Consequence: M1 scope protected; a defined trigger.
2. Move replay into M1 now. Consequence: stronger approval evidence at launch; adds engine and cockpit work to a six-week milestone that already absorbed partitioning (PD-004) and a dual Spring Boot baseline (PD-007).
3. Defer replay to M3. Consequence: approvers rely on samples for longer.

**Recommendation.** Option 1.

**Rationale.** Replay needs a populated decision log, which a new adopter does not have in its first weeks; samples cover the first adoption period.

**Consequences.** None unless the trigger fires; then RE-F-22 and CK-F-11 move to M1 and REST list filters on decision log query move to M2.

**Follow-ups.** Product manager: run the approver session in week 3 of M1 (kill assumption K7).

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1, read with PD-042: replay (RE-F-22, CK-F-11) stays in M3, where PD-042 placed it; the option text above predates PD-042 and says M2. It moves into M1 only if the week 3 approver session (K7) fails, that is, an approver cannot say who a change affects from the change dossier and five sample customers; the decision log filters beyond rule set and period then move to M2 to pay for it. Configurable: yes, from M3. When replay ships, the period it reads and the maximum number of decisions per run are host settings with safe defaults, so a high-volume bank bounds the load on its own database. The product owner had held this entry for discussion; it is decided under PD-073 and he can overrule it.

### PD-019 North Star metric

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Which single measure tells the maintainers the engines deliver value? |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner |

**Options considered**

1. North Star: governed decisions and process steps executed per week in adopters' services, reported voluntarily by adopters (the engines send no telemetry); tracked from M3. Before M3, track input measures: time to first logged decision for a newcomer, number of external teams running an example host, and number of `agentTask` escalations completed by a person in pilot hosts. Consequence: measures use, not downloads; depends on adopter reports.
2. Repository stars and artifact downloads. Consequence: free to collect; measures interest, not use.
3. No North Star before 1.0; only the M3 adoption exit. Consequence: no signal between milestones.

**Recommendation.** Option 1.

**Rationale.** Governed executions are what the product exists to make safe. The input measures are observable before production use.

**Consequences.** The roadmap lists the input measures per milestone. No telemetry is added (`TR-EMB-05`).

**Follow-ups.** Product manager: ask pilot adopters for a monthly count from their own metrics (`TR-OBS-02`); update [`vision.md`](vision.md) when decided.

**Applied, 2026-11-19.** The product owner accepted option 1: the North Star is governed decisions and process steps executed per week in adopters' services, adopter-reported from M3, with three input measures before that (time to a first logged decision for a newcomer, external teams running an example host, `agentTask` escalations completed by a person in pilot hosts). The [vision](vision.md) and the [roadmap](roadmap.md) measures of M1, M2 and M3 state it. No telemetry is added.

---

## Pending: conflicts between roadmap, SPEC and wiki

Each entry records a disagreement found while writing the PRDs. Nothing is changed in the conflicting documents until the entry is decided.

**Update, 2026-11-19.** PD-021 to PD-027 were decided by the product manager under delegated authority (PD-073) and applied to the conflicting documents.

### PD-020 Conflict: partitioning milestone on the roadmap

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The previous roadmap ships "monthly partitioning by configuration" in M3 and `TR-OPS-04` is a Should, while PD-004 (decided) partitions `rle_decision` from the first migration and `rule-engine/docs/DESIGN.md` already shows the partitioned DDL. Which milestone carries partitioning and retention? |
| Decision | Decided by the product owner, 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner |

**Options considered**

1. Partitioned table and retention by configuration in M1 (with the first migration); M3 keeps only zero-downtime upgrade tests. Consequence: follows PD-004; adds partition creation and retention to M1.
2. Partitioned table in M1, retention configuration in M3. Consequence: smaller M1; the table grows without a purge until M3, which is acceptable in pilot volumes.

**Recommendation.** Option 2.

**Rationale.** PD-004 requires the partitioned table from the start; it does not require the retention purge on day one. Moving retention to M3 removes M1 scope with no adopter impact during pilot.

**Consequences.** RE-F-16 (partitioned table, scheduled partition creation) in M1; RE-F-31 (retention) in M3. The previous M3 roadmap line is replaced.

**Follow-ups.** Architect: `RLE-*` statements for partition creation (M1) and retention (M3); `TR-OPS-04` wording.

**Applied, 2026-11-19.** The product owner accepted option 2: the monthly partitioned table in M1 (January 2027), the retention setting and purge in M3 (May 2027). Read with [PD-050](#pd-050-retention-default-for-the-decision-log-and-history) (retention required, 12-month minimum): the required setting and the start-up refusal outside `dev` arrive with RE-F-31 in M3. Before M3 nothing is ever deleted, which matches the intent of PD-050 that only the bank's explicit choice deletes audit data. The [feature map](feature-map.md) RE-F-31 row, the [roadmap](roadmap.md) and [`prd-rule-engine.md`](prd-rule-engine.md) state it.

### PD-021 Conflict: exit criteria omit Musts tagged for the milestone

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The previous M1 exit lists requirement groups but omits Musts tagged M1 or untagged: `TR-ASY-04`, `TR-PERF-06`, `TR-IDEM-05`, `TR-OPS-05`, `TR-OBS-06`, `TR-SEC-06`, `TR-QA-02`. The M2 exit says "every must" but names only some. Which list gates? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Exit criteria are "every Must that applies to the modules in the milestone, with its milestone tag reached", and the roadmap lists them explicitly per milestone. Consequence: matches [requirements.md](requirements.md); the list is long but unambiguous.
2. Keep the short group list. Consequence: shorter, but a reader can believe M1 ships without the cache bound, idempotency mismatch handling or pooler support.

**Recommendation.** Option 1.

**Rationale.** [requirements.md](requirements.md) already says a Must gates every release from its milestone; the roadmap must not say less.

**Consequences.** The roadmap lists every gating Must per milestone, including `TR-ASY-04`, `TR-PERF-06`, `TR-IDEM-05` and `TR-OPS-05` in M1. Features RE-F-09, RE-F-10, RE-F-20 and X-F-08 are M1 musts.

**Follow-ups.** Architect: `RLE-010` traces `TR-ASY-04` and asserts the 5 s bound behind a pooler; new `RLE-*` statement for `TR-PERF-06`.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. A release ships only when every Must that applies to its modules, with its milestone tag reached, is green, and the roadmap names each one per milestone; the M1 table names `TR-ASY-04`, `TR-PERF-06`, `TR-IDEM-05`, `TR-OPS-05`, `TR-OBS-06`, `TR-SEC-06` and `TR-QA-02`. Configurable: no. Release gates are not a setting. Features RE-F-09, RE-F-10, RE-F-20 and X-F-08 stay M1 musts. Not applied here: `RLE-010` traces `TR-ASY-04` and the pooler case, and a new `RLE-*` statement for `TR-PERF-06` (architect).

### PD-022 Conflict: simulation report in Cockpit 0.1 approvals

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The wiki Cockpit page says the 0.1 approver reads "diff and simulation report"; the roadmap and `CKP-002` put reports attached to publication requests in M3. Which is right? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. M3 for attached reports; in 0.1 the approver reads the diff and runs a sample simulation in the cockpit. Consequence: wiki Cockpit row changes.
2. Attach the sample simulation result to the request in M1. Consequence: new storage and API on the publication request in M1.

**Recommendation.** Option 1.

**Rationale.** An approver with `rules:simulate` can run the same samples; attaching reports needs storage and a contract that M1 does not have time for.

**Consequences.** CK-F-20 stays M3. Wiki Cockpit Approvals row is corrected.

**Follow-ups.** Documentation: correct the wiki Cockpit Approvals row.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. In M1 the approver reads the change dossier and runs the sample simulation herself (`rules:simulate`); a simulation report stored on the request arrives in M3 (RE-F-23, CK-F-20). Configurable: yes, from M3. A host can require a stored report before a publication request is accepted, per rule set; the setting is off by default, so a bank that wants the evidence on every request turns it on. Not applied here: the wiki Cockpit Approvals row (documentation); the setting in the rule engine DESIGN (architect).

### PD-023 Conflict: milestone of the instance migration screen

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The wiki Cockpit page lists "Instance migration" under Cockpit 0.2; the roadmap ships the cockpit migration screen in M3 with `TR-MIG-03` (Should, M3). Which is right? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. M3: migration is by REST in M2; the screen arrives with renamed-step mapping in M3. Consequence: wiki Cockpit row moves.
2. M2: a screen for dry run and execution in Cockpit 0.2. Consequence: more M2 cockpit scope, on a feature that is itself a cut candidate (PD-017).

**Recommendation.** Option 1.

**Rationale.** The screen is most useful with explicit mapping, which is M3; M2 is the most loaded milestone.

**Consequences.** CK-F-19 in M3.

**Follow-ups.** Documentation: mark the wiki Cockpit migration row as M3.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. The cockpit migration screen arrives in M3 with renamed-step mapping (CK-F-19); in M2 engineers run migrations through the REST API. Configurable: not applicable. Not applied here: the wiki Cockpit migration row (documentation).

### PD-024 Conflict: compensation runs view and SLA breach list

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The wiki Cockpit page lists "Compensation runs" and "SLA breaches" in Cockpit 0.2; neither is on the previous roadmap or in the cockpit SPEC. Are they in scope? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. In Cockpit 0.2, kept thin: compensation runs shown as entries in the instance history timeline (CK-F-12), and an SLA breach list as a filter of the task queue on overdue tasks (CK-F-17). Consequence: operators see both with little new UI; needs two `CKP-*` statements.
2. Separate screens in 0.2. Consequence: more scope in M2.
3. Remove both from the wiki until after 1.0. Consequence: operators find failed compensations and breaches only through incidents.

**Recommendation.** Option 1.

**Rationale.** Failed compensations already raise incidents (`TR-COMP-02`); what operators lack is the order of what ran, which the timeline shows. Overdue tasks are a filter on data the queue already has.

**Consequences.** CK-F-16 (compensation runs in the timeline) and CK-F-17 (SLA breach filter) in M2, both spec gaps.

**Follow-ups.** Architect: `CKP-*` statements for both.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. In Cockpit 0.2 compensation runs appear as entries in the instance timeline (CK-F-16), and SLA breaches are a filter of the task queue (CK-F-17). Configurable: yes, through definitions. A breach is measured against the deadline and business calendar declared on each task definition, never against a product constant, so each business sets its own SLA periods. Not applied here: two `CKP-*` statements (architect).

### PD-025 Conflict: Process Engine version label

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The wiki Concepts page says it describes "the 0.2 target (Process Engine terms)"; the roadmap and Release Notes ship Process Engine 0.1 in M2 with Cockpit 0.2. Which label is right? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Process Engine 0.1 in M2; Cockpit 0.2 in M2. Module versions are independent. Consequence: Concepts status note corrected.
2. Align all modules on one version number. Consequence: Process Engine would start at 0.2 with no 0.1, which confuses release notes and tags.

**Recommendation.** Option 1.

Superseded by [PD-087](#pd-087-release-labels-after-010) on 2026-11-19: one project-wide version and one project tag (`v0.1.0`), so module versions are no longer independent.

**Rationale.** Each module is tagged separately (`process-engine/v0.1.0`); Release Notes already say so.

**Consequences.** None to scope.

**Follow-ups.** Documentation: correct the status note on the wiki Concepts page.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. The Process Engine starts at 0.1 in M2, next to Cockpit 0.2; module versions are independent. Configurable: not applicable. Not applied here: the status note on the wiki Concepts page (documentation).

### PD-026 Conflict: Should requirements used as release gates

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The previous M2 exit lists `TR-PERF-04` (a Should) as a gate, and `CKP-009` and `CKP-010` (M1) trace to `TR-UI-03` and `TR-UI-04` (Shoulds) while SPEC statements with a reached milestone gate under `TR-QA-01`. Do these gate? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. `TR-PERF-04` is measured and reported in M2, not a gate. Accessibility and the two languages stay gating through `CKP-009` and `CKP-010`, and `TR-UI-03` and `TR-UI-04` become "Must (M1)" so the requirement matches the SPEC. Consequence: one consistent rule; accessibility is cheap to hold on a new UI and expensive to retrofit.
2. Everything traced to a Should is report-only, including `CKP-009` and `CKP-010`. Consequence: consistent; accessibility may regress.
3. Keep as is. Consequence: two documents disagree on what blocks a release.

**Recommendation.** Option 1.

**Rationale.** Throughput depends on the adopter's database and is a target; accessibility and translation of a new UI are within the maintainers' control.

**Consequences.** M2 exit reports `TR-PERF-04`. CK-F-08 and CK-F-09 are M1 gates.

**Follow-ups.** Architect: retag `TR-UI-03` and `TR-UI-04`.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. Throughput (`TR-PERF-04`) is measured and reported in M2 and does not block. Accessibility and the two languages (`TR-UI-03`, `TR-UI-04`) block from M1 through `CKP-009` and `CKP-010`. Configurable: the language list yes, the accessibility gate no. English and Vietnamese are the shipped and tested message catalogues; under PD-074 the list is not hard-coded, a host can add a catalogue for another language, and a missing text falls back to English and is reported by the catalogue test. Not applied here: retagging `TR-UI-03` and `TR-UI-04` Must (M1) in [requirements.md](requirements.md), and the catalogue format (architect).

### PD-027 Conflict: decision explanation in M1

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The roadmap ships decision log "explain" in M1 and defers "explain templates" to M3; `CKP-005` (M1) renders `/explain` text; no `RLE-*` statement specifies an explanation, and `TR-OBS-05` is a Should. What ships in M1? |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. M1 ships a generated explanation built from the matched row's conditions and the recorded inputs (masked inputs stay masked), from the log alone; M3 adds author-written templates. Consequence: auditors get a readable answer in M1; needs an `RLE-*` statement.
2. M1 shows only matched row ids and inputs; any explanation text in M3. Consequence: smaller M1; `CKP-005` must drop the explanation text.

**Recommendation.** Option 1.

**Rationale.** Reconstructing a decision without SQL is the auditor's job in the PRD; a generated text from the matched conditions is small and deterministic.

**Consequences.** RE-F-18 (generated explanation) M1, spec gap; RE-F-19 (templates) M3.

**Follow-ups.** Architect: `RLE-*` statement for the explain endpoint; consider retagging `TR-OBS-05` "Must (M1)".

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. From M1 each logged decision shows a generated sentence built from the matched row's conditions and the recorded inputs, from the log alone; masked inputs stay masked (RE-F-18). Author-written templates per rule set arrive in M3 (RE-F-19). `TR-OBS-05` gates M1 for the generated explanation. Configurable: yes. The sentence patterns are a message catalogue per language, shared with the plain-language readings (CK-F-44, PD-077), which a host can override or extend without a code change; the engine ships English and Vietnamese. Not applied here: an `RLE-*` statement for the explain endpoint and the `TR-OBS-05` retag to Must (M1) in [requirements.md](requirements.md) (architect).

### PD-028 Conflict: agent-chosen steps in M3 or after 1.0

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The previous roadmap ships "ad-hoc step selection inside a bounded block" in M3 and lists "multi-agent planning with ad-hoc step selection" after 1.0. Is agent-chosen step selection in 1.0? |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner |

**Options considered**

1. Move agent-chosen steps (PE-F-39) to after 1.0, with multi-agent planning; M3 agentic depth is the MCP adapter, reference adapters, bounded agent memory and the offline runner. Consequence: M3 has room for the API freeze; the 1.0 agent story is "guarded, evaluated steps", not planning.
2. Keep single-agent selection among declared steps in M3. Consequence: a more ambitious 1.0; a new execution model (dynamic step order) in the milestone that freezes the API.
3. Pull it into M2. Consequence: M2 cannot absorb it.

**Recommendation.** Option 1.

**Rationale.** M3 holds 19 features, 17 of them without SPEC statements, plus an API freeze in eight weeks. A dynamic step order is the riskiest of them and is not needed for the M3 exit (two adopters, one using `agentTask`). The offline runner directly supports the guardrail story.

**Consequences.** PE-F-39 moves to "later"; [`prd-process-engine.md`](prd-process-engine.md) section 8 follows the decision once made.

**Follow-ups.** Product manager: update the PRD after the decision.

**Applied, 2026-11-19.** Decided together with PD-031 in the product owner's decision session. PE-F-39 moves from M3 to later (status design preview) in the [feature map](feature-map.md); the [roadmap](roadmap.md) M3 agentic depth row no longer lists it and its deferred list states the decision; [`prd-process-engine.md`](prd-process-engine.md) sections 7.4 and 8 place agent-chosen steps after 1.0.

---

## Decided: acceptance of architecture decisions

Both entries were pending until the product owner's decision session of 2026-11-19, which accepted them.

### PD-029 Accept ADR-0008 (async wait-state for external steps)

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Accept [ADR-0008](../adr/0008-async-wait-state-for-external-steps.md), currently "proposed"? |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner (an architecture decision; the product owner accepts it) |

**Options considered**

1. Accept before M1 ends. Consequence: M2 starts with a settled protocol; `PRE-009` and `PRE-017` are buildable; differentiator 3 and kill assumption K1 rest on an accepted decision.
2. Leave proposed until M2 starts. Consequence: no cost now; risk that M2 opens with a protocol debate.

**Recommendation.** Option 1, accept now.

**Rationale.** The lease rule (timeout plus margin) is already reflected in `PRE-017` and the PRD; nothing in the ADR is in dispute.

**Consequences.** No scope change. Features PE-F-16 and PE-F-17.

**Follow-ups.** Architect: set the status to accepted with the date.

**Applied, 2026-11-19.** The product owner accepted ADR-0008 in the decision session; the architect updates the ADR file. The [roadmap](roadmap.md) M0 exit row and M2 dependency row record the acceptance. No feature changes milestone.

### PD-030 Accept ADR-0009 (cache coherence)

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Accept [ADR-0009](../adr/0009-cache-coherence-listen-notify-and-epoch.md), currently "proposed"? |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner (an architecture decision; the product owner accepts it) |

**Options considered**

1. Accept before M1 code starts. Consequence: M1 builds the cache to a settled design; `TR-ASY-04` and `TR-PERF-06` have one implementation path.
2. Defer to M1 exit. Consequence: the M1 cache is built against a proposed design.

**Recommendation.** Option 1, accept now (M0).

**Rationale.** The cache is an M1 must (`TR-ASY-04`, `TR-PERF-06`) and kill assumption K2 depends on it.

**Consequences.** No scope change. Features RE-F-09 and RE-F-10.

**Follow-ups.** Architect: set the status to accepted with the date.

**Applied, 2026-11-19.** The product owner accepted ADR-0009 in the decision session; the architect updates the ADR file. The [roadmap](roadmap.md) M0 exit row and M1 dependency row record the acceptance. No feature changes milestone.

---

## Decided: dates

Pending until the product owner's decision session of 2026-11-19, which accepted option 1 together with PD-028 option 1.

### PD-031 Milestone dates and pre-approved cuts

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Can M0 (4 Dec 2026), M1 (15 Jan 2027), M2 (12 Mar 2027) and M3 (7 May 2027) hold with the scope in the [feature map](feature-map.md)? |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner |

**Update, 2026-11-18.** [PD-042](#pd-042-milestone-dates-if-the-cockpit-direction-is-accepted) (Decided) moves M2 to 26 Mar 2027 and M3 to 21 May 2027 and replaces the M2 and M3 rows of the cut list below; [PD-034](#pd-034-process-notation-own-json-canonical-bpmn-subset-for-import-and-export) (Decided) removes PE-F-41 from the M3 row. What stays open in this entry is the M1 row (date 15 Jan 2027 and its cut list) and the never-cut list. The analysis below is kept as written on 2026-11-18.

**Analysis.**

- M0 (2 weeks) holds if the pending decisions in this log are decided by 2 Dec 2026. Three design questions gate M1 code: the Jackson major (ADR-0011), the Maven `groupId`, and standalone cockpit host switching.
- M1 (6 calendar weeks) contains the year-end holidays, which leaves about 5 working weeks. Since the previous roadmap it has absorbed the partitioned decision log (PD-004), a dual Spring Boot CI leg (PD-007) and four Musts made explicit (PD-021): 46 features, 19 of them spec gaps. It holds only with pre-approved cuts.
- M2 (8 calendar weeks) contains the Lunar New Year holidays (the first half of February 2027), which leaves about 7 working weeks for the largest milestone (44 features, 20 of them spec gaps). It does not hold as scoped; it holds with the cuts below.
- M3 (8 weeks) holds 19 features (17 spec gaps) plus the API freeze, and its exit depends on two external adopters, which is outside the maintainers' control.

**Options considered**

1. Keep all four dates and pre-approve a cut list applied at fixed checkpoints (chosen if accepted). Consequence: dates stay; scope shrinks to the outcome's critical path when a checkpoint fails.
2. Move M2 to 26 Mar 2027 and M3 to 21 May 2027 (two weeks each) and keep full scope. Consequence: full scope; later adoption, and the M3 adopter window shrinks before mid-year.
3. Keep dates and full scope. Consequence: likely silent slippage.

**Pre-approved cut list (option 1)**

| Milestone | Checkpoint | Trigger | Cut, in this order |
|---|---|---|---|
| M1 | 8 Jan 2027 (end of week 5; week 4 is the year-end break) | `examples/rule-engine-only` and the Cockpit 0.1 approval flow do not run end to end | 1. Async decision log mode (RE-F-15) to M2. 2. Batch evaluate (RE-F-26) to M2; version pinning stays. 3. Decision log list filters beyond rule set and period to M2 |
| M2 | End of week 5 (19 Feb 2027) | Fewer than 9 of 17 `PRE-*` statements green | 1. Batched migration execution (PE-F-30) to M3 (PD-017). 2. Business calendar editor screen (CK-F-18) to M3; the SPI and built-in calendar stay. 3. `callProcess` (PE-F-12) to M3. 4. Replay simulation (RE-F-22, CK-F-11) to M3 |
| M3 | End of week 4 (9 Apr 2027) | API freeze candidate not ready, or fewer than two named pilot adopters | 1. BPMN subset import (PE-F-41) after 1.0, unless kill assumption K5 fired. 2. DMN import (RE-F-30) after 1.0. 3. What-if comparison (RE-F-24) after 1.0. 4. Documentation site generator (X-F-17) after 1.0 |

Never cut, in any milestone: tenant isolation, idempotency, maker-checker, append-only audit, masking, the async wait-state protocol and the `agentTask` output gate.

**Recommendation.** Option 1, plus PD-028 (agent-chosen steps after 1.0), which is needed for M3 to hold.

**Rationale.** No adopter depends on a date yet, but a date that moves every milestone teaches readers to ignore the roadmap. The cuts are features off the outcome's critical path.

**Consequences.** The roadmap shows the dates unchanged and the cut list as conditional deferrals. A cut, when triggered, is recorded as a new entry.

**Follow-ups.** Maintainers: report checkpoint status on the dates above. Product manager: record any triggered cut.

**Applied, 2026-11-19.** Decided together with PD-028 option 1. What this entry still decided after PD-042: M1 keeps 15 Jan 2027; the M1 cut list above (RE-F-15, then RE-F-26, then decision log filters beyond rule set and period) is pre-approved at the 8 Jan 2027 checkpoint; the never-cut list holds in every milestone. The M2 and M3 rows stay as replaced by PD-042, and PE-F-41 stays off the M3 list (PD-034). The [roadmap](roadmap.md), the [feature map](feature-map.md) cut list and [README.md](README.md) show the M1 cuts as decided.

---

## Decided: cockpit direction (Camunda-like cockpit)

The product owner asked for a cockpit that works like Camunda's tools (model, operate, work tasks, see where processes slow down) while the engines stay embedded libraries. The architect's review "Embedded engines with a Camunda-like cockpit" (18 Nov 2026) answers that this fits the principles: all replicas of one service share one PostgreSQL database, so each host's REST layer already gives the full picture for that service, and a static cockpit that calls several hosts covers the view across services. The review found three gaps in the current plan: no diagrams anywhere, no maker-checker for process definitions, and no engine read APIs built for a cockpit. It asks for seven decisions before M2 code starts (PD-032 to PD-038). PD-039 to PD-041 record the principle and vision wording those decisions would change. PD-042 records the effect on dates.

The product owner accepted the direction on 2026-11-18 ("add it into the product roadmap"), with the product manager's recommended variant of every entry. The [roadmap](roadmap.md) and the [feature map](feature-map.md) apply it: the 24 new features are in the feature map tables with status "spec gap", M2 ends on 26 Mar 2027 and M3 on 21 May 2027, and kill assumptions K15 to K18 are in the roadmap.

What "Camunda-like" includes and excludes in all eleven entries:

| Camunda tool | Included | Not included |
|---|---|---|
| Modeler | A diagram for every definition (M2); a browser modeller limited to our step types and to steps the host has registered (M3) | Full BPMN 2.0 symbols, a desktop modeller, scripts or expressions typed into the canvas |
| Operate | Definition and instance diagrams with token overlay, node history, live counts per node (M2); migration shown as two diagrams (M3) | Moving a token by hand inside a running instance (deferred; needs its own maker-checker if ever built) |
| Tasklist | Task query by user, role and group, task forms, one inbox across hosts (M2) | A form designer |
| Optimize | Counts, incidents and p50 and p95 durations per node from an in-host rollup (live M2, history M3) | Ad-hoc reports, process mining across services, BI; hosts send engine events to their own warehouse |
| Console and Identity | Host registry, `/meta` and `/me`, tenant switcher (M1 and M2) | A user store, a login of our own, a control plane |

### PD-032 Diagrams and a visual modeller in scope

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Is a visual process modeller in scope before 1.0, and in which form? Today the vision and both PRDs list "a graphical modeller" as a non-goal, definitions carry no layout, and the Cockpit 0.2 instance view is a timeline |
| Raised by | Product owner request; architect's review, decision 1 |
| Decision | Decided by the product owner, 2026-11-18: option 2 as adjusted by the product manager. Read-only diagrams in M2; the modeller canvas (CK-F-32) in M3 as the first M3 cut, fallback 1.1; the engine APIs it needs (PE-F-44, PE-F-46, PE-F-52) before the 1.0 freeze |

**Architect's recommendation.** Yes. Read-only diagrams with a token overlay in M2; a modeller in M3; full BPMN 2.0 stays out.

**Architect's reasons.**

- Operators compare any process tool with Camunda Operate, where the instance is a diagram. A timeline answers "what happened", not "where is it now and where can it go".
- Principle 4 (no code in definitions) makes a browser modeller safe: a business user can only arrange steps the host has registered.
- The diagram needs no engine server. Layout is stored apart from the definition hash, so moving a box needs no approval; if no layout exists, the cockpit lays the graph out automatically, so definitions kept in Git still show as diagrams.
- bpmn-js and diagram-js fail `TR-LIC-01` (the bpmn.io licence requires a visible watermark). React Flow (MIT) with dagre (MIT) passes, with maxGraph (Apache 2.0) as fallback. elkjs (EPL-2.0) and JointJS (MPL-2.0) also fail `TR-LIC-01`.

**Options considered**

1. No diagrams before 1.0 (current plan). Consequence: no extra work; the instance view stays a timeline; the product owner's request is not met; kill assumption K5 (evaluators accept definitions without a modeller) carries the whole bet.
2. Read-only diagrams in M2 (definition view and instance view with token overlay and node history), modeller in M3. Consequence: about 3 extra weeks in M2 (architect's estimate) and an unsized amount in M3; the vision, both PRDs and principle 9 change (PD-039, PD-041).
3. Read-only diagrams in M2, modeller after 1.0. Consequence: the M2 cost of option 2 with no M3 cost; process changes stay a developer task in Git until 1.1.
4. Diagrams and modeller both in M2. Consequence: M2 cannot absorb it; it already needs cuts to hold (PD-031).

**Recommendation (product manager).** Option 2, adjusted: the modeller canvas (CK-F-32) is the first M3 cut candidate, with 1.1 as the fallback, while every engine API it needs (layout storage PE-F-44, step catalogue PE-F-52, graph diff PE-F-46) lands before the 1.0 API freeze. Read-only diagrams in M2 are not a cut candidate.

**Rationale.**

- Personas. The Operator and Auditor (cockpit PRD section 5) get the most from the read-only diagram: "where is this instance and why is it stuck" is their daily question, and the token overlay answers it in one screen. The Author persona for processes does not exist yet; who changes a process in a bank today is unknown (kill assumption K16 in the roadmap). That makes the diagram certain value and the modeller a bet.
- Positioning against Camunda. We will not out-draw a modeller with ten years of polish. We can win on what an embedded engine with governance does that Camunda's modeller does not: the canvas offers only steps the host has registered, validation runs on save, and every change goes through a second approver (PD-033). The modeller should be sold as "governed change to a running service", not as a drawing tool. A read-only diagram removes the most visible gap in an evaluation ("no diagrams") at the lowest cost.
- Scope and dates. M2 is the largest milestone (44 features, about seven working weeks). A modeller in M2 would sink it. In M3 the modeller competes with the API freeze and the adopter exit; keeping the canvas cuttable, but the APIs fixed, protects 1.0 without closing the door.
- The architect's two-day React Flow spike (render `kyc-onboarding` with automatic layout and a token overlay) should run in M0 and feed the K5 architect conversations in M1 with real screenshots.

**Consequences.** New features PE-F-44, PE-F-47, PE-F-48, CK-F-24, CK-F-25, CK-F-26, CK-F-32, CK-F-33 (see the feature map). CK-F-12 keeps its timeline and gains the diagram through CK-F-25. Vision, process PRD and cockpit PRD non-goals change (PD-041). Principle 9 changes (PD-039). ADR-0013 (notation, layout storage, diagram library, bpmn-js licence finding) is needed before M2 code. React Flow and dagre each need a one-paragraph dependency justification and a licence re-check at adoption.

**Follow-ups.** Architect: ADR-0013 and the M0 spike. Product manager: CKP-level journeys for the diagram views in the cockpit PRD after the decision; add K15 to K18 to the roadmap kill assumptions once decided (done 2026-11-18). QA: licence gate test that rejects bpmn-js.

### PD-033 Maker-checker for process definitions

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Do process definitions get the same governed lifecycle as rule sets (draft, request, approve by another identity, effective date, retire)? Today they are deployed directly with `processes:deploy` |
| Raised by | Architect's review, decision 2 |
| Decision | Decided by the product owner, 2026-11-18: option 2 with the product manager's addition. Lifecycle, permissions, events and graph diff in the engine in M2; approval screens in M3; the `dev` profile may auto-approve |

**Architect's recommendation.** Yes. Engine API in M2, before the contract freezes; cockpit screens in M3.

**Architect's reasons.**

- Direct deploy breaks principle 6 for processes. The architect treats this as a blocking gap, independent of the cockpit.
- Changing processes from the cockpit is not safe without it.
- Lifecycle: `DRAFT -> PENDING_APPROVAL -> ACTIVE -> RETIRED`, with `:validate`, `:request-approval`, `:approve` and `:reject`, a check that the approver is a different person, an effective date, and a graph diff (nodes and edges added, removed or changed) for the approver. New permissions `processes:author` and `processes:approve` amend ADR-0010. New events `processes.definition.publish-requested.v1`, `.approved.v1`, `.rejected.v1`, `.retired.v1`.

**Options considered**

1. Keep direct deploy; governance of process changes stays with the host's release process. Consequence: no extra work; differentiator 2 stays rules-only; a business user can never change a process from the cockpit; the deploy contract freezes at 1.0 without a lifecycle.
2. Lifecycle, permissions, events and graph diff in the engine API in M2; cockpit approval screens in M3. Consequence: part of the 3 weeks in PD-032's estimate; M2 approvals happen through REST or the host's tooling until M3.
3. Lifecycle and screens both in M2. Consequence: more M2 UI work; M2 cannot absorb it.
4. Lifecycle in M3 with the screens. Consequence: the deploy API changes shape after M2 adopters start using it, in the milestone that freezes the API.

**Recommendation (product manager).** Option 2, agree, with one addition: the `dev` profile may auto-approve process definitions, exactly as the rule engine starter allows maker-checker to be relaxed only in `dev`. Outside `dev` the starter refuses to start with process approval turned off.

**Rationale.**

- Personas. The Approver's value proposition ("approve only what they understand", "self-approval impossible in UI and API") is written for rules; leaving processes out means the same compliance officer gets a second approver for a fee table but not for the approval flow that decides who signs a loan. That inconsistency is the first thing a bank's risk function would find.
- Positioning. Engine-enforced maker-checker is differentiator 2. Camunda leaves approval of model changes to the customer's deployment pipeline. Extending it to processes widens the gap at moderate cost.
- Scope and dates. The lifecycle changes the deploy contract and the definition table (`status` gains `DRAFT` and `PENDING_APPROVAL`). Doing it in M2 costs less than changing a contract adopters already call. The graph diff is a pure function over two definitions and is what makes an API approval meaningful, so it stays in M2 with the lifecycle. The screens can wait for M3 because pilot approvers in M2 are few and technical.
- The `dev` exception protects the 30-minute Getting Started measure (X-F-16): a newcomer should not need two identities to run a first process.

**Consequences.** New features PE-F-45 (lifecycle, M2), PE-F-46 (graph diff, M2), CK-F-31 (approval screens, M3). PE-F-01 and PE-F-28 change contract: deploy creates a draft. Principle 6 is extended (PD-040). ADR-0012 and an ADR-0010 amendment are needed before M2 code. `TR-SEC-04` applies to process definitions as well as rule sets.

**Follow-ups.** Architect: ADR-0012, ADR-0010 amendment, process OpenAPI changes, `PRE-*` statements for the lifecycle and the self-approval check. Product manager: update the process PRD and requirements after the decision. Maintainers: confirm the `dev`-only relaxation rule.

### PD-034 Process notation: own JSON canonical, BPMN subset for import and export

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | What is the source notation for process definitions once diagrams exist, and what is BPMN's role? |
| Raised by | Architect's review, decision 3 |
| Decision | Decided by the product owner, 2026-11-18: option 1. Own JSON canonical; BPMN subset import (PE-F-41) off the cut list; export (PE-F-53) in M3 as a cut candidate. Superseded in part by [PD-057](#pd-057-full-bpmn-20-and-dmn-support-no-cmmn) (2026-11-18): the subset is the M3 scope, not the end state. Superseded in its notation part by [PD-060](#pd-060-canonical-model-bpmn-and-dmn-semantic-models) (2026-11-19, option 2): the BPMN and DMN semantic models are canonical and our JSON is their canonical serialisation |

**Architect's recommendation.** Our own definition JSON stays canonical, with an optional `diagram` part (node positions, edge waypoints, lanes). A BPMN subset is for import and export only, converted in Java with the JDK's StAX parser (no new dependency) and tested in CI against the schema; anything outside the subset is rejected and named in the error. Take PE-F-41 (BPMN subset import) off the cut list.

**Architect's reasons.** The JSON already has our step types (`agentTask`, `decision`, `saga` and the async wait-state), which BPMN has no native symbols for. Making BPMN canonical would push symbols at users that the engine does not support. Interchange in Java keeps the conversion testable.

**Options considered**

1. Own JSON canonical; BPMN subset import and export; PE-F-41 protected. Consequence: one notation to validate; Camunda users can bring and take models.
2. BPMN 2.0 XML canonical, our step types as extension elements. Consequence: familiar files; full-BPMN expectations; every unsupported element becomes a support question; contradicts principle 9.
3. Own JSON only, no BPMN interchange. Consequence: least work; no migration path from Camunda or Flowable models; the "lock-in" objection has no answer.

**Recommendation (product manager).** Option 1, agree. Import (PE-F-41) leaves the cut list; export (PE-F-53) is new in M3 and is a cut candidate after the modeller canvas, because export answers an objection while import opens a switching path.

**Rationale.**

- Positioning. The best-fit adopter is a Java team that already embeds an engine or hand-codes status columns. Teams on embedded Camunda 7 or Flowable hold BPMN files; import is the cheapest way to let them try us with their own process. That is a switching path, not a compatibility checkbox, so it should not be the first thing cut.
- Personas. The host developer (process PRD S1) evaluates with an existing model; the agent step designer (S3) needs `agentTask` with its schema and guardrail, which only our JSON carries.
- Scope. Keeping the subset documented and rejecting the rest by name keeps support bounded, which is the point of principle 9.

**Consequences.** PE-F-41 is removed from the PD-031 M3 cut list (PD-031 is otherwise unchanged). New feature PE-F-53 (export, M3, cut candidate). The vision's "never a full BPMN 2.0 implementation" stays.

**Follow-ups.** Architect: the subset definition and error codes in ADR-0013. Product manager: update PD-031's cut list wording once decided.

### PD-035 Multi-host cockpit model

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | How does one cockpit show work from several host services when there is no central engine server? This also answers the open M1 gate "standalone cockpit host switching" |
| Raised by | Architect's review, decision 4 |
| Decision | Decided by the product owner, 2026-11-18: option B, with A supported, D documented and C rejected for now. Host registry, `/meta` and `/me` in M1; merged inbox and incident list in M2 |

**Architect's recommendation.** Option B (standalone cockpit federating hosts) as the product, with A (cockpit embedded in each host) still supported. D documented as a reference configuration for the bank's existing API gateway, not built. C after 1.0, and only if a customer pays for fleet analytics. Decide now, because host switching gates M1.

**Architect's reasons.** B keeps ADR-0005 (no server, no state): the browser calls each host and merges tasks and incidents. Load for 10 hosts and 500 operators refreshing every 30 seconds is about 17 requests per second per host, mostly answered by `ETag` and `304`; a merged inbox loads at the slowest host's p99, under about 300 ms with a 150 ms host p99. Above about 15 hosts or 2,000 active operators, an aggregator starts to pay for itself.

**Options considered**

| Option | How it works | Consequence |
|---|---|---|
| A. Cockpit inside each host | The starter serves the UI at `/bpm/cockpit` | Works today; one cockpit per service; operators keep one bookmark per service; no shared inbox |
| B. Standalone cockpit federating hosts | Static bundle with a host list; the browser calls each host and merges tasks and incidents | No server, no state; needs CORS on each host and one IdP whose tokens every host accepts; merging works up to about 10 to 15 hosts; paging across hosts is approximate |
| C. Read-side aggregator fed by engine events | Separate service with its own database | Copies business data and PII into one more store; eventual consistency; its own identity, tenancy and operations; a product's worth of work |
| D. Control plane (registry, token exchange, proxy) | A small gateway in front of the hosts | Solves CORS and discovery, but is a server with identity; breaks ADR-0005 if we build it; most banks already run a gateway that can do this |

**Recommendation (product manager).** Agree: B, with A supported, D documented, C recorded as "rejected for now" and reopened only with a paying customer. Adjusted sequencing: M1 ships only the host registry with one host at a time, plus `/meta` and `/me` (CK-F-23, X-F-22); the merged inbox and incident list (CK-F-28, CK-F-29) ship in M2 with the process screens.

**Rationale.**

- Personas. The Operator persona works queues across several services in any bank that runs more than one process-bearing service. One bookmark per service (option A only) is the main reason operators would keep a vendor tool. B gives them one inbox without adding a server.
- Positioning. "No engine cluster, no separate identity" is differentiator 1. Option C or D built by us would make it false. B keeps the claim and still answers "one view".
- Scope and dates. M1's outcome is about rules, not processes; a merged inbox has nothing to merge until M2. Putting only the registry and the two small endpoints in M1 settles the gate question with a few days of work (an assumption to be sized by the architect) instead of a week.
- Limits stated plainly. Federation above about 15 hosts or 2,000 active operators is outside what B is designed for. The roadmap adds kill assumption K17 to test pilot topology early.

**Consequences.** New features CK-F-23 (M1), X-F-22 (M1), CK-F-28 and CK-F-29 (M2). ADR-0014 amends ADR-0005 and `TR-UI-01` (host registry, sign-in across hosts with OIDC PKCE as a public client, version skew: the cockpit supports the current and previous engine minor version and turns off screens a host cannot serve). `oidc-client-ts` (Apache 2.0) needs a dependency justification. CK-F-01's open design question is closed by this decision.

**Follow-ups.** Architect: ADR-0014 and the `/meta` and `/me` contracts before M1 code; size the M1 part. Maintainers: token audience per host, token lifetime, CORS off by default, ASVS L2 review of the federated mode. Documentation: reference gateway configuration for option D.

### PD-036 Source of truth for process definitions

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Banks promote changes from development to UAT to production. If definitions can be changed both in Git and in the production cockpit, which one is the truth? |
| Raised by | Architect's review, decision 5 |
| Decision | Decided by the product owner, 2026-11-18: option 3, with a per-environment host setting that turns off draft creation from the cockpit (default on) |

**Architect's recommendation.** Both paths are allowed. A Git import arrives as a `DRAFT`; only an approved draft becomes active. The content hash shows whether production matches Git.

**Options considered**

1. Git only; the cockpit is read-only for definitions. Consequence: one truth; the modeller (PD-032) has no purpose in production.
2. Cockpit only; Git receives exports. Consequence: business users own change; breaks the GitOps flow most host teams already run for rules (RE-F-25).
3. Both, with every import arriving as a draft and the content hash shown. Consequence: one approval gate for both paths; drift is visible, not prevented.

**Recommendation (product manager).** Option 3, agree, with a host setting that turns off draft creation from the cockpit per environment (default on). A bank that promotes only through Git sets it off in production and still gets approval and the hash comparison there.

**Rationale.**

- Personas. Host developers (S1) keep their pipeline; process owners get the modeller where the bank allows it. The approval gate is the same for both, so the Approver persona sees one queue.
- Positioning. This mirrors what the rule engine already does for rule sets, so the governance story stays one story.
- Scope. The setting is one flag checked by the engine, not a new feature. A bank's change-management policy differs per environment; a fixed product rule would block some adopters.
- Drift. Showing the hash is enough for 1.0. Blocking divergence would need a link to the bank's Git server, which a library should not hold.

**Consequences.** Part of PE-F-45 (import arrives as draft, content hash exposed, per-environment setting). Approvers in each environment approve the promoted draft; this is stated in the process PRD.

**Follow-ups.** Architect: the setting and the hash in ADR-0012. Product manager: the promotion journey in the process PRD.

### PD-037 Tenant switching for multi-tenant operators

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Today the tenant comes only from the token. How does an operator who serves several tenants work in the cockpit? |
| Raised by | Architect's review, decision 6 |
| Decision | Decided by the product owner, 2026-11-18: option 2, in M2 (X-F-23) |

**Architect's recommendation.** The cockpit may send `X-Tenant-Id`; the host accepts it only if that tenant is in the token's list of allowed tenants. No combined view across tenants; each screen shows one tenant.

**Options considered**

1. Token only (current). Consequence: an operator signs in again per tenant; no change to the tenancy model.
2. Header accepted only within the token's allowed tenants; one tenant per screen. Consequence: one sign-in; the host checks every request; tenant isolation (`TR-TEN-01`) unchanged.
3. Combined views across tenants. Consequence: queries without a single tenant; weakens the tenant-leading index rule and the isolation tests.

**Recommendation (product manager).** Option 2, agree, scheduled for M2 (X-F-23), not M1.

**Rationale.**

- Personas. Shared-service operators in a banking group serve several legal entities; signing in again per tenant is friction that pushes them to SQL. Rule authors in M1 usually work for one tenant.
- Positioning. Tenant isolation is a must-be quality in a regulated service. A cross-tenant view is the kind of feature that fails a bank's security review; we should say no to it plainly.
- Scope and dates. The change is additive to the tenant resolver, so it can wait for M2 without breaking an M1 contract, and M1 has no slack.

**Consequences.** New feature X-F-23 (M2): host check plus the cockpit tenant switcher. The allowed-tenants claim name is documented for host IdP configuration.

**Follow-ups.** Architect: claim name and resolver rule in ADR-0014. Maintainers: tests that a header outside the allowed list is rejected and logged.

### PD-038 Analytics scope

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | How much of Camunda Optimize does the product provide? |
| Raised by | Architect's review, decision 7 |
| Decision | Decided by the product owner, 2026-11-18: option 2. Live counts per node in M2; hourly rollup and heatmap in M3; no aggregator before a paying customer |

**Architect's recommendation.** In-host rollup only: live counts per node, incidents per node, p50 and p95 duration per node from an hourly rollup table filled by the existing scheduler thread with a watermark, SLA breaches. Never `GROUP BY` over history online, and never update counters inside the step transaction. An aggregator after 1.0, and only with a paying customer. Hosts send engine events to their own data warehouse for anything else; the event schemas are the integration point.

**Options considered**

1. No analytics; metrics stay in Micrometer. Consequence: no work; no heatmap on the diagram.
2. In-host rollup (live counts in M2, hourly rollup in M3). Consequence: two engine read models (PE-F-48, PE-F-49) and one table; no copy of data outside the host.
3. A fleet analytics service (option C of PD-035). Consequence: a separate product.

**Recommendation (product manager).** Option 2, agree. Live counts per node in M2 (PE-F-48, CK-F-26, the cockpit part a cut candidate); historical rollup and heatmap in M3 (PE-F-49, CK-F-27, cut candidate). PD-016 keeps its recommendation: no landing-page pulse strip in 0.x; the counts appear on the diagram and in queue headers, where the operator acts.

**Rationale.**

- Personas. The Operator needs "where are instances piling up now"; that is the live count. Process owners want "which step is slow over a month"; that is the rollup, valuable but not needed for the M2 outcome.
- Positioning. Saying no to Optimize keeps the claim "no data copied out of your service" true and avoids a comparison we would lose. The event schemas give BI teams a documented path.
- Scope. The live count needs `definition_id` on `pre_token` and one index; adding the column before the M2 contract settles costs less than adding it later.

**Consequences.** New features PE-F-48, PE-F-49, CK-F-26, CK-F-27. ADR-0015 (operational read models and query limits) and X-F-24 (bounded queries, CI query-plan check) apply. PD-016 is unchanged; if the product owner wants the pulse strip, PD-016 is the place to change it.

**Follow-ups.** Architect: ADR-0015 with DDL, indexes, rollup job and query math. Documentation: event schemas page as the warehouse integration point.

### PD-039 Principle 9 wording

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Principle 9 reads "Standards as vocabulary, not compliance. BPMN and DMN words, a documented subset of their semantics", which readers take as "no diagrams". Change it if PD-032 and PD-034 are accepted? |
| Raised by | Architect's review, section 1 |
| Decision | Decided by the product owner, 2026-11-18: option 2. Superseded in part by [PD-057](#pd-057-full-bpmn-20-and-dmn-support-no-cmmn) (2026-11-18): the limit on BPMN scope no longer holds; new wording pending as PD-063 |

**Options considered**

1. Keep the wording. Consequence: contradicts PD-032 if it is accepted.
2. Reword to: "Our own graph notation is the source of truth and always has a diagram; a BPMN subset is for import and export. DMN words, a documented subset of their semantics." Consequence: the principle states what a user gets and keeps the limit on BPMN scope.

**Recommendation (product manager).** Option 2 if PD-032 and PD-034 are accepted; option 1 otherwise. The "Therefore" column stays: "The engines stay small. What is supported is exactly what is documented."

**Consequences.** Wiki page Principles row 9, the vision table "What the engine will never be" (row on BPMN, which keeps its meaning), wiki Concepts and FAQ ("Does it read DMN or BPMN files?").

**Follow-ups.** Documentation: update the wiki in the same change that records the decision. Architect: reflect it in ADR-0013.

**Applied, 2026-11-18.** Vision table "What the engine will never be", BPMN row. The wiki Principles row 9, Concepts and FAQ are with documentation.

### PD-040 Principle 6 extended to process definitions

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Principle 6 ("Governance built in. Draft, simulate, request, approve by another identity, effective date, retire. The engine enforces each step.") is applied only to rule sets today. State that it covers process definitions? |
| Raised by | Architect's review, section 1 |
| Decision | Decided by the product owner, 2026-11-18: option 2 |

**Options considered**

1. Keep the text and its rules-only practice. Consequence: matches today's plan; conflicts with PD-033 if accepted.
2. Extend the text: "Governance built in, for rule sets and process definitions. Draft, validate or simulate, request, approve by another identity, effective date, retire. The engine enforces each step." Consequence: the principle matches PD-033; "simulate" for processes means validation and graph diff until a dry run with test variables exists.

**Recommendation (product manager).** Option 2 if PD-033 is accepted. Layout changes (PE-F-44) are outside the principle because they never change behaviour, as the architect proposes; the wording should say so in the wiki explanation, not in the principle line.

**Consequences.** Wiki Principles row 6, vision differentiator 2 ("Rule changes by business users with maker-checker" becomes "Rule and process changes"), cockpit PRD Approver persona permissions.

**Follow-ups.** Documentation: wiki update with the decision. Product manager: vision and PRD updates after the decision.

**Applied, 2026-11-18.** Vision differentiator 2 and the cockpit PRD Approver permissions. The wiki Principles row 6 is with documentation.

### PD-041 Conflict: vision non-goal "diagram modeller"

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The vision says the product is not for "teams that need full BPMN 2.0, DMN FEEL, CMMN or a diagram modeller"; the process PRD lists "a graphical modeller" and the cockpit PRD "a BPMN diagram modeller" as non-goals. PD-032 would make these false |
| Raised by | Product manager, from the architect's review |
| Decision | Decided by the product owner, 2026-11-18: option 2. Superseded in part by [PD-057](#pd-057-full-bpmn-20-and-dmn-support-no-cmmn) (2026-11-18): full BPMN 2.0 and DMN are no longer non-goals; CMMN and the modeller limit stay |

**Options considered**

1. Keep the non-goals; reject PD-032. Consequence: documents stay consistent; the product owner's request is not met.
2. Narrow the non-goals: vision "Not for" becomes "Teams that need full BPMN 2.0, DMN FEEL or CMMN, or a general-purpose diagram tool"; both PRDs replace the modeller non-goal with "a full BPMN 2.0 modeller or any canvas element the engine cannot run". Consequence: the non-goal still rules out the comparison we would lose and allows the scoped modeller.
3. Remove the modeller non-goal entirely. Consequence: invites full-BPMN expectations (the positioning risk the architect names).

**Recommendation (product manager).** Option 2 if PD-032 is accepted. Until then, the vision and both PRDs carry a pointer to this entry and keep their text.

**Consequences.** [vision.md](vision.md) "Who it is for, and who it is not for"; [prd-process-engine.md](prd-process-engine.md) and [prd-cockpit.md](prd-cockpit.md) non-goals; wiki Architecture non-goals list (unchanged: it names full BPMN 2.0 only).

**Follow-ups.** Product manager: apply the wording after the decision.

**Applied, 2026-11-18.** [vision.md](vision.md) "Not for" row, [prd-process-engine.md](prd-process-engine.md) and [prd-cockpit.md](prd-cockpit.md) non-goals.

### PD-042 Milestone dates if the cockpit direction is accepted

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | If PD-032 to PD-038 are accepted as recommended, can M2 (12 Mar 2027) and M3 (7 May 2027) hold? |
| Raised by | Product manager, from the architect's estimate |
| Decision | Decided by the product owner, 2026-11-18: option 2. M2 ends 26 Mar 2027, M3 ends 21 May 2027 |

**Analysis.**

- The architect estimates about 3 extra weeks of engine and UI work in M2 for the diagram views, the definition lifecycle, the cockpit read APIs, task forms and the merged inbox. The architect proposes moving the business calendar editor (CK-F-18) and replay simulation (RE-F-22, CK-F-11) out of M2 and keeping the modeller in M3.
- Those three features are already the second and fourth M2 cuts in PD-031. Moving them up front buys back about 1 week (assumption, to be sized by the maintainers). The net M2 gap is about 2 weeks, and the remaining M2 cut list shrinks to PE-F-30 and PE-F-12, plus the new CK-F-26 (live counts on the diagram).
- M1 gains CK-F-23 and X-F-22 (host registry, `/meta`, `/me`): a few days, not in the architect's 3 weeks (assumption). M1 keeps its date and its PD-031 cut list.
- M3 gains 8 new features plus the three moved from M2, with no estimate yet. With the modeller canvas cuttable to 1.1, the engine APIs that freeze at 1.0 are the fixed part.
- Feature counts: M1 48 (from 46), M2 55 (from 44), M3 30 (from 19). Per working week, M2 at 10 calendar weeks (about 9 working weeks) is about 6.1 features, close to today's 6.3 (44 in about 7). M3 at about 4.3 is above today's 2.7, which is why the canvas and the historical heatmap are cut candidates.

**Options considered**

1. Keep 12 Mar and 7 May; apply every remaining M2 cut (PE-F-30, PE-F-12) up front as well. Consequence: dates hold on paper; M2 has no cut left for any slip; migration execution and `callProcess` land in M3 with the modeller and the API freeze.
2. Move M2 by two weeks to 26 Mar 2027 and M3 by two weeks to 21 May 2027; calendar editor and replay move to M3; the modeller canvas is the first M3 cut, with 1.1 as fallback. Consequence: the PD-031 M2 cut list (PE-F-30, PE-F-12) still exists as a buffer; 1.0 lands two weeks later, still before mid-year.
3. Move M2 by two weeks and M3 by four weeks to 4 Jun 2027 with the full modeller in 1.0. Consequence: a complete Camunda-like story at 1.0; adoption window for kill assumption K13 shrinks further.
4. Reject the cockpit direction; keep PD-031. Consequence: no date change; the request is not met.

**Recommendation (product manager).** Option 2.

**Rationale.** PD-031 already says M2 does not hold as scoped without cuts. Adding about 2 net weeks with no date change would spend the whole cut list before the first line of code, which is the silent slippage PD-031 option 3 warns about. Two weeks on M2 and M3 keeps a buffer, keeps the order of work, and keeps 1.0 before mid-year. Option 3 spends adopter time on a canvas whose demand is unproven (K16); the APIs keep that option open for 1.1.

**Consequences.** The roadmap adopts these dates: M2 18 Jan to 26 Mar 2027, M3 29 Mar to 21 May 2027, M2 checkpoint moves from 19 Feb to 5 Mar 2027 (end of week 7), M3 checkpoint from 9 Apr to 23 Apr 2027 (end of week 4). This entry replaces the M2 and M3 rows of PD-031, which stays pending for its M1 row. Wiki Roadmap dates change.

**Follow-ups.** Maintainers: size the moved and new features before 2 Dec 2026 so the plan rests on estimates, not assumptions. Product manager: record the outcome in PD-031 and apply the plan to the roadmap and feature map.

**Applied, 2026-11-18.** Roadmap, wiki Roadmap page and timeline image, feature map (24 features moved into the module tables as spec gaps; CK-F-11, CK-F-18 and RE-F-22 moved to M3), product design review page, and a note in PD-031.

---

## Decided: business-user authoring

### PD-043 Rule authoring for business users without YAML

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Today a business user can only import YAML or JSON in Cockpit 0.1 (M1) and gets the grid editor in Cockpit 0.2 (M2). Which authoring path do pricing managers and credit risk analysts get in M1, and what must "user-friendly" mean in testable terms? |
| Raised by | Product owner review of the Rule Engine product design ("who is the user, how do they interact, do we provide a user-friendly UI so the business user can create rules and rule sets?"); product manager, from the [Rule Engine users and journeys](rule-engine-users-and-journeys.md) catalogue |
| Decision | Decided by the product owner, 2026-11-19, option 3 |
| History | Recorded on 2026-11-18 with the status: Pending product owner |

**What the users need.** From the [personas](rule-engine-users-and-journeys.md#users):

| Persona | Reads YAML | Uses Excel | What they change | How often |
|---|---|---|---|---|
| Pricing manager (fees and pricing) | No | Every day | Values and rows in existing fee and rate tables | A few changes a month, around pricing committee dates |
| Credit risk analyst | With help; does not write it | Every day, large workbooks | Thresholds and rows in eligibility and limit tables; a new rule set a few times a year | Monthly policy cycle |
| Compliance officer (approver) | No | Yes | Nothing; reviews and approves | Per request, a few a week |
| Business analyst (change team) | Yes | Yes | Anything, on behalf of the business | Weekly |

Two facts shape the answer:

- Most business changes are edits to an existing rule set: a value, a threshold, a new row. [ASSUMPTION A1] Test: ask two pricing and two credit risk contacts to list their rule changes of the last 12 months and classify them. Kill criterion: more than one third need a new rule set or a new input.
- A new rule set always needs a developer, because the host service must send its inputs and use its outputs. The business user designs the table; a developer wires it ([journey 2](rule-engine-users-and-journeys.md#journey-2-a-credit-risk-analyst-creates-a-new-eligibility-rule-set)). An editor that creates rule sets helps less than one that changes them.

**What "user-friendly" must mean.** Each criterion is testable in a moderated session or a CI test:

| Id | Criterion | Test |
|---|---|---|
| U1 | No YAML or JSON on any business path: changing a value, adding a row, and (from M2) creating a rule set never show a YAML or JSON document | Moderated session; the screens under test have no YAML view in the path |
| U2 | No expression syntax for common conditions. A cell accepts `GOLD` (equals), `GOLD, PLATINUM` (one of), `not GOLD, PLATINUM`, `>= 50000000 VND`, `< 18`, `18 to 65` (between, inclusive), `empty` (no value), and `-` or a blank cell (any). The product turns these into the expression language using the declared input type. The full language stays available and is marked "advanced" | Conversion tests per declared type; session task with no help text open |
| U3 | Templates: a new rule set starts from a template (fee by tier, eligibility with reason codes, limit by segment, blank) with inputs, outputs and a default row filled in | Session: create from a template |
| U4 | Plain-language validation messages that name the row and the column and say what to do, in English and Vietnamese. Example: "Row R4, column Balance: 50,000,000 has no currency. Write 50000000 VND." Never a parser message or a stack trace | Message catalogue test: every validation code has a text in both languages |
| U5 | Preview with sample data before requesting approval: results for the draft next to the effective version, changed rows flagged | Exists in M1 (CK-F-05) |
| U6 | Typed values: money needs a currency, dates are ISO dates, inputs with allowed values offer only those values (drop-down in the grid; checked on import) | Validation tests per type |
| U7 | Request approval and pick the effective date from the same screen | Session |

Target: an analyst who has not seen the product changes one value and adds one row in an existing rule set, previews it and reaches `PENDING_APPROVAL` in under 15 minutes without help. This replaces the YAML task in kill assumption K3.

**Options considered**

| # | Option | M1 | M2 | Extra cost (assumption, to be sized by the maintainers) | Criteria met in M1 | Date risk |
|---|---|---|---|---|---|---|
| 1 | Keep as is | YAML or JSON import (CK-F-02) | Grid editor (CK-F-10) | None | U5, U7 | None |
| 2 | Basic grid editor in M1: create from a template, add rows, typed cells, validation, request approval | Grid editor and templates | Replay, operations | 2 to 3 weeks of cockpit work | U1, U3 to U7; U2 partly | High. M1 has about 5 working weeks for 48 features; 15 Jan 2027 holds only by moving M1 2 to 3 weeks or cutting the decision explorer filters, batch evaluate and async logging and more |
| 3 | Spreadsheet round-trip in M1; grid with templates and condition shorthand in M2 | Export a rule table as CSV, edit it in Excel, import it back as a draft; cells use the U2 shorthand; plain-language messages | Grid editor with templates, a "new rule set" flow and drop-downs | About 1 week in M1, about 1 week in M2 | U1 for changes to existing rule sets, U2, U4, U5, U6 (checked on import), U7 | Moderate. The M1 part fits if batch evaluate (RE-F-26) moves to M2 up front |
| 4 | Guided "create rule set" wizard (name, hit policy, inputs, outputs, first rows) | Wizard | Grid editor | 1.5 to 2 weeks | U1 and U3 for new rule sets only | High, and it serves the rarest job, which still needs a developer to wire |

Why CSV and not `.xlsx` in option 3: Excel opens and saves CSV; reading `.xlsx` in the browser needs a spreadsheet library that must pass the licence gate (`TR-LIC-01`) and adds bundle weight. Native `.xlsx` stays a later candidate (UC-RE-12).

What a CSV round-trip must handle, because Excel changes data silently: comma or semicolon separators depending on locale, UTF-8 with or without a byte order mark, long numbers turned into scientific notation, leading zeros dropped, dates reformatted, and thousands separators. Each of these must be rejected with a U4 message, never accepted as a different value. [ASSUMPTION A3] Test: round-trip a 50-row `card-fee` table through Excel on Windows and macOS in English and Vietnamese locales, one day in week 1 of M1. Kill criterion: any changed value passes validation.

**Competitors and what banks use today.**

| Alternative | How business users author | What it lacks for this job |
|---|---|---|
| Camunda decision tables | DMN tables in Camunda's modeller; cells are FEEL expressions | Built for developers and technical analysts; a change is a deployment; approval is left to the customer's pipeline |
| Drools | Decision tables written in spreadsheets | No enforced second approver and no decision log in the library |
| Commercial rule management suites | Business rule editors with governance | Licence cost and a separate server to run |
| Excel plus email, the common bank practice [ASSUMPTION A2] | The fee schedule or credit policy lives in a workbook, is approved by email or committee minutes, and IT re-keys it | No validation, no preview, no enforced second approver, no link from a decision to the row that made it |

Test for A2: ask the three compliance contacts of K6 and two pricing contacts how a fee change travels today, during M1.

The position this supports: meet business users in the spreadsheet they already use, and add what the spreadsheet lacks (validation, preview, an enforced second approver, an effective date and a decision log). Do not compete on editor polish in M1.

**Recommendation (product manager).** Option 3.

- M1: spreadsheet round-trip for existing rule sets (CK-F-35), with the U2 shorthand and U4 messages. The CSV changes rows only; inputs and outputs are not editable through it, because changing them breaks the host's call. Batch evaluate (RE-F-26) moves to M2 up front to make room; no business persona depends on it in M1.
- M2: the grid editor (CK-F-10) gains templates and a "new rule set" flow (CK-F-36), which replaces option 4's wizard, and drop-downs plus a plain-language reading of each condition (CK-F-37).
- No grid in M1. Option 2 puts the 15 Jan 2027 date at risk for a screen that option 3 covers for the most frequent job.
- Journey gaps found by the use case catalogue, in the same decision: restore an earlier version as a draft (RE-F-33, M1, makes the documented rollback explicit); open one decision from a link in the bank's own screen (CK-F-34, M1); find decisions by correlation id or an exact input value (RE-F-34, M2, cut candidate); version history with approvers and evidence export (CK-F-38, M3, cut candidate).

**Rationale.**

- Personas. Pricing managers and risk analysts work in Excel every day and change existing tables a few times a month. The round-trip gives them a path without YAML in M1; the grid in M2 gives them typed cells and templates. Business analysts keep YAML and Git.
- Positioning. The claim "business users change rules" is the M1 outcome. With option 1 the first business demo shows a YAML file and the claim is true only through a business analyst.
- Scope and dates. M1 changes by +3 features and -1 moved (RE-F-26), from 48 to 50, at about 1 week of work against about 0.5 week removed. M2 gains 4 (RE-F-26, RE-F-34, CK-F-36, CK-F-37), from 55 to 59; RE-F-26 and RE-F-34 join the M2 cut list after PE-F-12. If the maintainers' sizing shows M2 cannot absorb CK-F-37, its drop-downs move to M3 and grid cells accept the U2 shorthand as typed text only, which still meets U2.
- Where the shorthand conversion runs is an architecture question: in the cockpit (no engine contract change in M1) or in the engine import API (one rule for Git and cockpit). The stored version always holds the canonical expression, so the decision log, the diff and replay do not change.

**Kill criteria if accepted.**

| Id | Claim | Cheapest test | Kill criterion | Then |
|---|---|---|---|---|
| K3 (revised) | Analysts change an existing table through the spreadsheet round-trip without help | Two moderated sessions in week 2 of M1 with the CSV path | Neither analyst reaches `PENDING_APPROVAL` within 15 minutes without help | Move CK-F-10 and CK-F-37 to the start of M2 and protect them; restate the M1 outcome as analyst-mediated |
| A1 | Most business changes edit an existing rule set | Classify 12 months of changes from four contacts | More than one third need a new rule set or input | Raise CK-F-36 (templates) above CK-F-37 in M2 |
| A3 | Excel round-trips do not change values silently | One-day round-trip test, two operating systems, two locales | Any changed value passes validation | Require quoted text cells in the exported CSV and document the Excel import steps; reconsider `.xlsx` |

**Consequences if accepted.** Feature map: CK-F-35, RE-F-33 and CK-F-34 in M1; RE-F-26 to M2; RE-F-34, CK-F-36 and CK-F-37 in M2; CK-F-38 in M3. Roadmap counts M1 50, M2 59, M3 31. Kill assumption K3 is rewritten; A1 and A3 join the roadmap. `TR-UI-02` (authoring in the cockpit) can gate M1 for changes to existing rule sets, which narrows PD-013. The wiki authoring page gains a "change a table in Excel" how-to. Option 1 needs no change; option 2 would also move M1, M2 and M3 by 2 to 3 weeks.

**Follow-ups.** Maintainers: size CK-F-35, CK-F-36 and CK-F-37 before 2 Dec 2026. Architect: where the shorthand conversion runs, and the CSV header and quoting rules. QA: the Excel round-trip test (A3). Product manager: run the A1 and A2 conversations; rewrite K3. Documentation: the Excel how-to page after the decision.

**Applied, 2026-11-19.** The product owner chose option 3: in M1 (January 2027) business users export a rule table to Excel, edit it with the plain shorthand and import it back as a draft with plain errors; the grid editor with templates follows in M2 (March 2027), and batch evaluate (RE-F-26) moves to M2. The [feature map](feature-map.md) counts CK-F-35, RE-F-33 and CK-F-34 in M1, RE-F-26, RE-F-34, CK-F-36 and CK-F-37 in M2, and CK-F-38 in M3: M1 holds 56, M2 65 and M3 31 (the counts in this entry, 50, 59 and 31, predate the cockpit direction and the standards foundations). RE-F-26 leaves the M1 cut list; RE-F-26 and RE-F-34 join the M2 cut list after PE-F-12, and CK-F-38 the M3 list after X-F-17. The [roadmap](roadmap.md) rewrites K3 and adds A1 and A3 as K22 and K23; the PRDs, the [Rule Engine users and journeys](rule-engine-users-and-journeys.md) page and [README.md](README.md) show the decided plan. PD-013, decided the same day with option 4 ("Both"), adds editing in the cockpit to the M1 gate; the minimal editing scope is proposed in that entry. Not applied here: where the shorthand conversion runs and the CSV rules (architect), the Excel how-to page (documentation).

---

## Pending: requirements review (non-functional and developer requirements)

The architect reviewed the technical, non-functional and developer requirements on 18 Nov 2026. The gaps that are product choices are PD-044 to PD-055. The architect's proposals for the rest (availability, failover, read limits, alerts, log content, footprint, Java API, documentation and test kit standards) wait for the product owner's acceptance and are not recorded here. [requirements.md](requirements.md) is not changed until these entries are decided.

**Update, 2026-11-19.** PD-044 to PD-049 and PD-051 to PD-055 were decided by the product manager under delegated authority (PD-073). The requirement changes they name are with the architect and QA.

### PD-044 RPO and RTO responsibility wording

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The engines run inside the host's JVM and database and have no backup or failover of their own. What do we promise about recovery point (RPO) and recovery time (RTO), and in what words? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** A published responsibility matrix. The bank owns backup, point-in-time recovery, replication, RPO and RTO. The engine guarantees three things: a restore needs no engine-specific step; engine start-up adds at most 5 s to the host's RTO; leases left from before the restore are reclaimed automatically. The host owns reconciliation after a restore, because a restore can repeat adapter calls whose second transaction was lost and downstream systems may hold events for state the restore removed. `TR-DR-01` and `TR-DR-02`, Must at 1.0.

**Options considered**

1. Say nothing. Consequence: every bank's architecture review asks, and each adopter gets a different answer.
2. The architect's matrix, Must at 1.0. Consequence: a clear split; the three engine guarantees need a restore test.
3. Publish engine RPO and RTO numbers. Consequence: a library cannot meet them; the numbers would be the host database's, restated as ours.

**Recommendation (product manager).** Option 2, with the wording published with the M2 documentation, when the first pilots start, and the restore test gating 1.0. Proposed wording: "The engines have no recovery point or recovery time of their own; they inherit those of your PostgreSQL database. After a restore the engines need no extra step, add at most 5 seconds to your service's start-up, and reclaim unfinished work automatically. Your service reconciles side effects: adapters must be idempotent by `attemptId`, and consumers must tolerate events for state the restore removed."

**Rationale.** "No separate data store" (principle 2) is a selling point only if the recovery story is as plain as the database's. Pilots in M2 will ask first; the wording costs nothing, the test can wait for 1.0.

**Consequences if accepted.** New `TR-DR-01` (responsibility matrix and post-restore runbook) and `TR-DR-02` (start-up and lease bounds), Must at 1.0. Wiki: a recovery section in the operations documentation. Adapter documentation states the idempotency obligation.

**Follow-ups.** Architect: the bounds and the restore test. Documentation: the wiki section. Product manager: requirements.md after the decision.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2. The engines have no recovery point or recovery time of their own and inherit those of the bank's PostgreSQL database; after a restore they need no extra step, add at most 5 seconds to start-up and reclaim unfinished work by themselves; the bank's service reconciles side effects. The wording proposed above ships with the M2 documentation, and a restore test gates 1.0 (`TR-DR-01`, `TR-DR-02`). Configurable: no. It is a statement of responsibility with two engine guarantees. Not applied here: the requirements and the restore test (architect, QA); the recovery section of the operations documentation (documentation).

### PD-045 Capacity limits we publish

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Which capacity numbers per host do we publish to adopters, and as what: a limit, a tested envelope, or a design target? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** Tested per release: 200 tenants, 100 rule sets per tenant, 1 million active instances, 50 million history rows per month, 1,000 transitions per second, 2,000 decisions per second. Design target 500 tenants. `TR-CAP-01`, Must at 1.0.

**Options considered**

1. Publish nothing until measured. Consequence: bank sizing reviews have no number to start from.
2. Publish only the tested envelope, with the reference hardware stated, as "tested, not a limit", from the first release that measures it; keep design targets internal. Consequence: every published number is reproducible; the first numbers come after the M2 load test.
3. Publish the design targets now. Consequence: unmeasured numbers become promises.

**Recommendation (product manager).** Option 2. The numbers above become the 1.0 tested envelope. Until the M2 load test, the documentation says "design targets, not measured" and points to the published harness so a bank can measure its own hardware. The 500-tenant design target is not published.

**Rationale.** A bank's architecture review needs a starting number, and the harness lets it verify one. A number we have not measured is a liability in a procurement answer. This matches the performance contract the architect proposed for the evaluator: state the conditions, publish the harness, promise nothing beyond them.

**Consequences if accepted.** New `TR-CAP-01` (Must at 1.0) with the envelope above and the reference hardware. The capacity test runs per release on the dedicated runner. The roadmap M2 exit reports the first measured numbers.

**Follow-ups.** Architect and QA: the capacity test design. Product manager: the published wording after the first measurement.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2. Only measured numbers are published, with the test hardware named and marked "tested, not a limit", from the M2 load test on; until then the documentation says "design targets, not measured" and points to the published test kit. The architect's figures become the 1.0 tested envelope (`TR-CAP-01`, Must at 1.0); the 500-tenant design target is not published. Configurable: no for the statement. Under PD-074 none of these figures is a limit coded into the engine; where a bound protects the host (page size, cache entries), it is a setting with a default. Not applied here: `TR-CAP-01` and the capacity test (architect, QA).

### PD-046 Federation limits we support

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | PD-035 made the standalone cockpit federate hosts from the browser. What limit do we support and state to adopters? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** At most 15 hosts and 2,000 active operators per standalone cockpit; merged inbox p95 300 ms. `TR-UI-05`, Must in M2.

**Options considered**

1. No stated limit. Consequence: a bank with 40 services finds the limit in production.
2. State 15 hosts and 2,000 active operators as the supported envelope, tested in M2 with simulated hosts; above it, the documented answers are a cockpit per host (option A) or the bank's gateway (option D). Consequence: a clear boundary; the aggregator (option C) stays a paid-customer decision.
3. State a higher limit to widen the market. Consequence: browser merging and approximate paging stop working well above about 15 hosts (PD-035 analysis).

**Recommendation (product manager).** Option 2. Gate `TR-UI-05` in M2 with a test of 15 simulated hosts (stub hosts with p99 150 ms) and 2,000 operators' refresh load. Revisit the numbers when kill assumption K17 (pilot topology) is answered in M1.

**Rationale.** The limit is the honest edge of a design with no server (differentiator 1). Saying it plainly is better than an evaluator finding it; and the two answers above the limit keep large banks in scope without building a control plane.

**Consequences if accepted.** New `TR-UI-05` (Must, M2). Cockpit documentation states the envelope and the two options above it. K17 links to this entry.

**Follow-ups.** Architect and QA: the simulated-host load test. Product manager: update after K17.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2. 15 hosts and 2,000 active operators per standalone cockpit is the supported and tested envelope (`TR-UI-05`, Must in M2, tested with simulated hosts); above it, the documented answers are a cockpit per host or the bank's own gateway. Configurable: the host list yes, the envelope is a statement. The host registry is configuration and does not refuse a sixteenth host; the envelope is what we test, not a coded limit. The numbers are revisited when K17 is answered in M1. Not applied here: `TR-UI-05` and the load test (architect, QA).

### PD-047 Usability targets

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The only usability number today is "first decision in under 30 minutes" (X-F-16), and it has no requirement id. Which usability targets gate or report a milestone? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 3 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 3 |

**Architect's proposal.** `TR-UI-10` (Should, M2): an operator finds why an instance is stuck in 3 clicks or fewer; 4 of 5 pilot operators finish a task unaided.

**Options considered**

1. No usability targets. Consequence: the outcome claims ("business staff", "operators") have no measure.
2. The architect's `TR-UI-10` only. Consequence: operators get a target; business users and developers do not.
3. `TR-UI-10` as proposed, plus a business-user target and the newcomer target as requirements.

**Recommendation (product manager).** Option 3, all Should and reported at milestone exit: `TR-UI-10` as proposed (M2; if no pilot operators exist by M2, five moderated sessions with stand-in operators); `TR-UI-11` (M1): two analysts who have not seen the product change an existing table and reach `PENDING_APPROVAL` in under 15 minutes unaided (the PD-043 target, on whichever authoring path PD-043 chooses); `TR-UI-12` (M1): a newcomer reaches a first logged decision in under 30 minutes (X-F-16).

**Rationale.** Each milestone outcome names a person; each target measures that person. They are Should, not Must, because they are measured with people in moderated sessions, not in CI; a failure changes the next milestone's priorities, as kill assumption K3 already does.

**Consequences if accepted.** New `TR-UI-10`, `TR-UI-11`, `TR-UI-12` (Should). X-F-16 gets a requirement id. The roadmap M1 and M2 exits report them.

**Follow-ups.** Product manager: session scripts and recruiting. QA: timing protocol.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 3. Three targets, measured in observed sessions and reported at milestone exit, not blocking: `TR-UI-12` (M1), a newcomer reaches a first logged decision in under 30 minutes; `TR-UI-11` (M1), two analysts new to the product change an existing table and reach `PENDING_APPROVAL` in under 15 minutes unaided; `TR-UI-10` (M2), an operator finds why an instance is stuck in 3 clicks or fewer and 4 of 5 operators finish a task unaided. Configurable: no. A miss changes the next milestone's priorities, not its date. Not applied here: the three requirements (architect); session scripts and recruiting (product manager); timing protocol (QA).

### PD-048 Diagram accessibility

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | `TR-UI-03` (WCAG 2.1 AA) covers screens. How do the M2 diagrams and the M3 modeller canvas meet it? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 with two additions |

**Architect's proposal.** Every diagram has a keyboard-usable node list; the modeller canvas is exempt in M3 and says so. Extend `TR-UI-03`.

**Options considered**

1. Exempt diagrams. Consequence: operators who use a keyboard or a screen reader cannot work instances.
2. Node list for every diagram; canvas exempt, stated on screen. Consequence: read paths are accessible; editing on the canvas is not.
3. Full keyboard editing on the canvas in M3. Consequence: canvas work grows in the most loaded milestone, where the canvas is already the first cut.

**Recommendation (product manager).** Option 2 with two additions: token state, incidents and counts are conveyed in text as well as colour (WCAG 1.4.1), and the canvas exemption names an equivalent path, editing the definition as JSON or YAML and importing it as a draft, so no user is blocked from making a change.

**Rationale.** The node list gives the same information as the diagram at small cost. An exemption is acceptable only when an equivalent path exists, which the import path already provides (PD-036).

**Consequences if accepted.** `TR-UI-03` extended to diagrams in M2. Cockpit SPEC statements for the node list and the exemption notice.

**Follow-ups.** Architect: CKP statements. QA: axe-core and keyboard tests on the diagram views.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2, with the two additions recommended above. Every diagram gets a keyboard-usable list of its steps, and token state, incidents and counts are shown in text as well as colour (WCAG 1.4.1). The M3 modeller canvas is exempt and says so on screen, naming the equal path: edit the definition as JSON or YAML and import it as a draft. Configurable: no. Accessibility is never optional. Not applied here: `TR-UI-03` extended to diagrams and the `CKP-*` statements (architect); axe-core and keyboard tests (QA).

### PD-049 WCAG, ASVS and coverage as Must at 1.0

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | `TR-UI-03` (WCAG 2.1 AA), `TR-SEC-07` (OWASP ASVS level 2 review per minor release) and `TR-QA-03` (coverage of 85 percent for core and 95 percent for the evaluator) are Should today. Do they become Must at 1.0? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** Must from 1.0 for all three. The review also lists `TR-OPS-02` (zero-downtime upgrade between adjacent minors) for promotion.

**Options considered**

1. Keep them Should. Consequence: 1.0 can ship without evidence a bank's security and accessibility reviews ask for.
2. Must at 1.0 for all three, and `TR-OPS-02` as well. Consequence: four more 1.0 gates.
3. Must earlier, from M2. Consequence: gates before the API and screens are stable.

**Recommendation (product manager).** Option 2. `TR-UI-03` may already gate earlier if [PD-026](#pd-026-conflict-should-requirements-used-as-release-gates) is decided as recommended (Must from M1); this entry sets the 1.0 floor either way. `TR-OPS-02` is included because the M3 outcome promises upgrades without downtime. Coverage counts line and branch coverage of the core and evaluator modules only, not examples or the cockpit.

**Rationale.** These are the evidence items a bank's vendor review requests for a component in its payment or lending path. At 1.0 the API is frozen, so the cost of meeting them is known.

**Consequences if accepted.** `TR-UI-03`, `TR-SEC-07`, `TR-QA-03` and `TR-OPS-02` become Must at 1.0. The roadmap M3 exit lists them.

**Follow-ups.** QA: coverage scope in CI. Maintainers: ASVS checklist ownership.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2. From 1.0, `TR-UI-03` (WCAG 2.1 AA), `TR-SEC-07` (OWASP ASVS level 2 per minor release), `TR-QA-03` (coverage of the engine core and the rule evaluator only) and `TR-OPS-02` (zero-downtime upgrade between adjacent minor releases) block the release. Configurable: no. Date watch: this adds test and review work to M3 without moving 21 May 2027. If the maintainers' M3 sizing shows it cannot fit, the product manager does not move the date; the date question goes to the product owner with cut options (PD-073). Not applied here: the four retags in [requirements.md](requirements.md) (architect); coverage scope in CI (QA); the ASVS checklist owner (maintainers).

### PD-050 Retention default for the decision log and history

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The decision log and process history are partitioned monthly (PD-004), and retention drops whole partitions when configured (RE-F-31). With no configuration, what happens? Banks keep audit data for 5 to 10 years, often longer for credit decisions. |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product owner, 2026-11-19, option 3, with a minimum period of 12 months |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Architect's proposal.** Choose between keeping everything by default and shipping a default period. Amend `TR-OPS-04`.

**Options considered**

1. Keep forever by default; purge only when configured. Consequence: no audit evidence lost by accident; storage grows (about 43 GB a day of history at a sustained 1,000 transitions per second).
2. A default period, for example 10 years. Consequence: a bank that must keep longer loses data unless it changes a setting it may not know about.
3. No default: outside the `dev` profile the starter refuses to start until retention is set. Consequence: an explicit choice, at the cost of one more required setting.

**Recommendation (product manager).** Option 1, with a start-up warning outside the `dev` profile when retention is not set, the growth per row published (see PD-045), and retention configurable only in whole months, never below 12 months.

**Rationale.** Deleting audit evidence must be a deliberate act by the bank, never a product default. A refusal to start (option 3) would also block the 30-minute Getting Started path in non-dev profiles used for demos. The warning and the published growth figures make the cost visible.

**Consequences if accepted.** `TR-OPS-04` rewritten to match PD-004 and this default. RE-F-31 and the process history retention follow it.

**Follow-ups.** Architect: the warning and the 12-month floor in DESIGN. Documentation: retention guidance in the decision log page.

**Applied, 2026-11-19.** The product owner chose option 3, the stricter option: retention is required. Outside the `dev` profile the engine refuses to start until a retention period is set; the minimum is 12 months, in whole months. The `dev` profile needs no setting, so the 30-minute Getting Started path is unaffected; this answers the objection in the rationale above, which assumed demos run outside `dev`. No audit data is deleted by a product default, because the bank always chooses the period. Feature RE-F-31 in the [feature map](feature-map.md) is reworded. Timing, settled by [PD-020](#pd-020-conflict-partitioning-milestone-on-the-roadmap) (option 2, decided the same day): the setting, the start-up refusal and the purge arrive together with RE-F-31 in M3; before M3 nothing is deleted. Not applied here: `TR-OPS-04` in [requirements.md](requirements.md) (architecture and QA), DESIGN (architect, which now needs the refusal rather than a warning), the decision log wiki page (documentation).

**Amended, 2026-11-20 by [PD-130](#pd-130-decision-log-retention-is-required-from-10-0x-warns-and-keeps-everything).** The requirement stands as the 1.0 rule. Before 1.0, an unset period warns at start-up and keeps everything instead of refusing to start.

### PD-051 Tenant exit: export and purge

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | A shared service that hosts several tenants may need to hand one tenant all its data and then remove it. Purging rows conflicts with append-only storage. Do we support tenant exit, and when? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** `TR-TEN-03` in 1.1: export and purge one tenant. Monthly partitions hold all tenants, so purge means row deletes, which conflicts with append-only. Product decides whether; architecture decides how.

**Options considered**

1. Not supported; a database administrator deletes rows by hand. Consequence: an unaudited bypass of append-only.
2. In 1.1: export of all of one tenant's data (rule sets, versions, decision log, definitions, instances, history) in a documented format, and purge as a governed operation approved by a second identity, leaving a purge record outside the purged data. Consequence: the only exception to append-only is itself audited.
3. Both in 1.0. Consequence: more scope in the most loaded milestone for a need no pilot has stated.

**Recommendation (product manager).** Option 2, in 1.1. Until then the documentation states that tenant exit is not supported and that row deletes outside the engine break the audit guarantee.

**Rationale.** Tenant exit matters for shared-service providers and fintech platforms, not for the single-bank pilots expected before 1.0. When it comes, it should follow the product's own rule: a destructive action needs a second approver and leaves a record.

**Consequences if accepted.** New `TR-TEN-03` (1.1). `TR-OBS-01` gains one named exception: governed tenant purge.

**Follow-ups.** Architect: the purge design against monthly partitions. Product manager: revisit if a pilot is a shared-service provider.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2, targeted 1.1. A full export of one tenant's data in a documented format, and a purge approved by a second identity that leaves its own permanent record outside the purged data. Configurable: yes. The purge exists only when the host turns it on and is off by default; export needs its own permission. Until then the documentation says tenant exit is not supported and that deleting rows by hand breaks the audit guarantee. Feature X-F-29 is added as later (targeted 1.1), design preview; it is counted under Later until the 1.1 content and date are set (PD-062, escalated). Not applied here: `TR-TEN-03`, the named exception in `TR-OBS-01` and the purge design against monthly partitions (architect).

### PD-052 Tamper evidence beyond append-only

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Append-only holds against our code, not against a database administrator. Do we add tamper evidence? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** A per-partition hash chain after 1.0 (`TR-OBS-09`, Should, 1.1).

**Options considered**

1. None; rely on the bank's database audit and privileged access controls. Consequence: no product work; auditors rely on database controls.
2. Tamper evidence in 1.1. Consequence: a check an auditor can run without trusting the database administrator.
3. In 1.0. Consequence: scope and a write-path change in M3.

**Recommendation (product manager).** Option 2 in 1.1, with a preference to evaluate sealing each monthly partition when it closes (a hash manifest the bank can copy to its own write-once storage) rather than a per-row chain, because a chain orders every insert of a partition and could add contention at 2,000 decisions per second. From 1.0 the documentation states the boundary plainly: append-only protects against the engine's code; database audit and privileged access controls protect against administrators.

**Rationale.** Auditors ask "could anyone change a past decision?" The honest 1.0 answer is the boundary statement; the 1.1 answer is a check they can run. Sealing closed months detects later changes without touching the hot insert path; the architect decides which mechanism.

**Consequences if accepted.** New `TR-OBS-09` (Should, 1.1). Documentation of the 1.0 boundary.

**Follow-ups.** Architect: chain or seal, with its cost at 2,000 inserts per second.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2, targeted 1.1, preferring a sealed fingerprint of each monthly partition when it closes over a per-row chain. Configurable: yes. Once shipped, sealing is on by default, since it never touches the insert path; where the sealed manifest goes is an extension point. By default it is kept in the host database, and a bank sends it to its own write-once storage by supplying an implementation. From 1.0 the documentation states the boundary: append-only protects against the engine's code; database audit and privileged access controls protect against administrators. Feature X-F-30 is added as later (targeted 1.1), design preview. Not applied here: `TR-OBS-09`, the mechanism and its cost at 2,000 inserts per second (architect).

### PD-053 Licence rule for test and build tools

The jqwik allowance in this entry is superseded by [PD-090](#pd-090-property-tests-without-jqwik). The rest of the entry stands.

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | `TR-LIC-01` allows only Apache 2.0, MIT and BSD and fails the build otherwise. Our own test stack fails it: JUnit 5 and jqwik are EPL-2.0, JMH is GPL-2.0 with the Classpath Exception. The rule must also cover the npm build. |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** Runtime artifacts stay strict. `*-test` artifacts may declare the JUnit Jupiter API (EPL-2.0) as `provided`. Named build-only tools (jqwik, JMH) are allowed and never shipped. Amend `TR-LIC-01`.

**Options considered**

1. Keep the rule as written. Consequence: `rule-engine-test` (RE-F-28) cannot be built; property tests and benchmarks cannot run.
2. The architect's amendment, with an explicit allow-list. Consequence: runtime artifacts stay permissive; tests and benchmarks work.
3. Allow weak copyleft (EPL, MPL) everywhere. Consequence: a runtime dependency under EPL could reach adopters' services, which some bank legal reviews reject.

**Recommendation (product manager).** Option 2, with the allow-list written into `TR-LIC-01` by name (JUnit Jupiter API as `provided` in `*-test` artifacts only; jqwik and JMH in test and build scopes only); a CI check that inspects the dependency tree of every shipped artifact separately from build tools; and the same rule for npm: the shipped cockpit bundle is strict, and named development tools are allowed.

**Rationale.** Adopters' legal reviews look at what ships into their service. JUnit is already on every Java team's test classpath, and `provided` means the host supplies it. Naming each exception keeps the list short and reviewable.

**Consequences if accepted.** `TR-LIC-01` amended; `TR-LIC-02` notice unchanged. X-F-12 CI gate updated.

**Follow-ups.** QA: CI licence check by scope. Architect: the allow-list in the build.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2. Everything that ships into a host stays Apache 2.0, MIT or BSD. A named allow-list covers test and build tools that never ship: the JUnit Jupiter API as `provided` in `*-test` artifacts only, and jqwik and JMH in test and build scopes only; the same rule covers the cockpit's npm build, whose shipped bundle stays strict. This entry concerns third-party dependency licences; it does not touch the project's own licence (PD-009), so it falls inside PD-073. Configurable: no. X-F-12 is reworded. Not applied here: the `TR-LIC-01` amendment and a CI check that inspects shipped artifacts separately from tools (QA, architect).

### PD-054 Deprecation length

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | X-F-18 and the vision promise that deprecated APIs overlap one minor release. Is that long enough? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** One minor release and at least six months; removal only in a major release. `TR-API-09`.

**Options considered**

1. One minor release (current). Consequence: with a minor every two to three months, an API can disappear before a bank upgrades once.
2. One minor release and at least six months, removal only in a major release. Consequence: adopters on a semi-annual upgrade cycle never meet a removal by surprise; the maintainers carry deprecated code longer.
3. Twelve months. Consequence: longer carrying cost, little gain over option 2 for semi-annual cycles.

**Recommendation (product manager).** Option 2.

**Rationale.** Banks upgrade libraries in their own release windows, often quarterly or semi-annually. The promise has to fit the slowest adopter we target, and removal in a major release only is the convention Java teams expect.

**Consequences if accepted.** New `TR-API-09`. X-F-18 and the vision success measure "deprecations overlap one minor release" change wording.

**Follow-ups.** Product manager: vision and feature map wording after the decision. Architect: deprecation annotations and the API compatibility check.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2. A deprecated API stays for at least one minor release and at least six months, and is removed only in a major release (`TR-API-09`). Configurable: no. It is a promise to adopters. X-F-18 and the vision success measure are reworded. Not applied here: `TR-API-09`, deprecation annotations and the API compatibility check (architect).

### PD-055 PostgreSQL version range

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The engines support PostgreSQL 14 and later. PostgreSQL 14 reaches the end of community support in November 2026 under the five-year policy (the date is to be confirmed on postgresql.org). Which range do we support at 1.0? |
| Raised by | Architect's requirements review (18 Nov 2026), section 4 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 2 |

**Architect's proposal.** PostgreSQL 15 or later from 1.0; 14 tested until 1.0. `TR-EMB-02`.

**Options considered**

1. Keep 14 or later after 1.0. Consequence: we support a version that gets no security fixes upstream.
2. Test 14 until 1.0; 15 or later from 1.0. Consequence: pilots on 14 can start; production adopters move to 15 or later.
3. Drop 14 now. Consequence: a pilot bank on 14 cannot start before it upgrades its database.

**Recommendation (product manager).** Option 2, with two additions: ask the K13 pilot candidates for their PostgreSQL version during M1, and state in the documentation that on 14 we fix engine defects, not database ones.

**Rationale.** Banks upgrade databases slowly, and some run 14 under a cloud provider's paid extended support. Dropping it before 1.0 could cost a pilot; keeping it after 1.0 would tie a frozen API to an unsupported database.

**Consequences if accepted.** `TR-EMB-02` names the range and the CI matrix; X-F-02 and the vision "For" row change wording at 1.0.

**Follow-ups.** Architect: confirm the end-of-life date and the CI matrix. Product manager: the pilot question in M1.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 2. PostgreSQL 14 is tested until 1.0 so pilots can start; 1.0 requires 15 or later. The M1 pilot conversations ask each candidate's version, and the documentation says that on 14 we fix engine defects, not database ones. Configurable: no. X-F-02 is reworded. Not applied here: `TR-EMB-02` and the CI matrix (architect).

## Decided: rule management UX

### PD-056 Rule management UX direction

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Three directions for rule management were published for review: A, a grid that works like a spreadsheet; B, rules read and edited as sentences; C, a change request page that carries the draft, checks, simulation, diff, approval and history, with an assistant that suggests. Which direction does the cockpit build, and in which release does each part land? |
| Raised by | Product manager, from the published rule management directions and the [cockpit UX design](ux-design.md) |
| Decision | Decided by the product owner, 2026-11-19, option 4 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 4. The product owner then asked for a redesigned prototype that shows four paradigms side by side (a spatial canvas with a docked decision table, a quantitative backtest view, a four-eyes governance room, an agentic control tower for escalated agent steps) plus a synthesis view of what lands when. He reviewed the approved cockpit prototype and decided on 2026-11-19, asking for the direction to be applied to the project |

**Options considered**

1. Option A only: the grid is the editor, round-tripped through CSV in 0.1 and editable in the browser in 0.2. Consequence: fastest for pricing and risk staff who change many rows; approvers and support staff read cells, not sentences; the accessible editable grid is the hardest widget to build.
2. Option B only: each row is a sentence edited through guided pickers. Consequence: lowest learning curve for approvers and occasional authors; does not scale past about 30 rows; Vietnamese needs its own sentence templates.
3. Option C with the assistant early: the change request page in 0.1 and the assistant drafting rows by M3. Consequence: strongest evidence for approvers; the assistant needs an evaluation set, a hosting decision and compliance sign-off that cannot be done before 1.0; compliance may refuse AI on governed rules.
4. Hybrid of A, B and C without the assistant before 1.0, split by release (recommended):

| Release | Rules | Processes |
|---|---|---|
| Cockpit 0.1 (M1) | Every change lives on a change request page (C, without the assistant). Rows arrive through the CSV round-trip (A). Every row in the diff, the simulation and the explanation shows its plain-language reading (B), returned by the engine in English and Vietnamese | None (the Process Engine ships in M2) |
| Cockpit 0.2 (M2) | The editable grid (A) opens inside the change request, with a "Read as sentences" switch for approvers, and templates for new rule sets | Definition and instance diagrams with the token overlay, one inbox and one incident list across hosts, task forms, agent task inspector, tenant switcher |
| M3 | Replay of logged decisions in the Impact region, stored simulation report on the request, version history and evidence export | Process definition approval with a graph diff; modeller canvas limited to registered steps (first M3 cut, fallback 1.1); heatmap; migration plan as two diagrams |

**Recommendation (product manager).** Option 4. Each part does the job of one persona: the grid for the author who changes many rows, the sentence for the approver and support staff who must understand one row, and the change request for the approver who needs all evidence on one page. Components are shared, so a later change of direction removes or swaps a region, not a screen ([ux-design.md](ux-design.md#what-is-proposed-and-how-it-adjusts)). It assumes PD-043 is accepted as recommended.

**Sub-questions inside this decision**

| # | Question | Recommendation |
|---|---|---|
| 1 | Plain-language readings in 0.1 or 0.2? The UX design shows them in 0.1; the feature map places the readings with the grid shorthand (CK-F-37) in 0.2 under PD-043 | Read-only readings in 0.1 in the diff, the simulation and the explanation, returned by the engine per language; the shorthand with drop-downs in the grid stays 0.2. The feature map splits CK-F-37 once decided. Effort about 3 to 4 days of front end if the engine returns a reading per row (assumption) |
| 2 | One change request per rule set version, or one request that holds changes to several rule sets that go live together? | One request per version in 0.x, so the engine needs no request object; revisit in M3 with pilot evidence |
| 3 | Is simulation evidence stored with the request in 0.1? | No. Stored evidence lands with the simulation report in M3 (RE-F-23, CK-F-20, PD-022); in 0.1 the Impact stage is skipped and the approver runs the samples |
| 4 | What happens when the requested effective date passes while the request waits for approval (gap G3)? | The engine refuses the approval and the requester chooses a new date; a version is never made effective in the past. The page warns before Approve. The architect confirms the engine rule |
| 5 | When, if ever, does the assistant come? | After 1.0 only, as suggestion only: it never applies a change, every suggestion passes the same checks and the same second approver, and it needs an evaluation set, a hosting decision and compliance sign-off first |
| 6 | Who checks the Vietnamese wording? | A native writer from a bank reviews every Vietnamese message and sentence template before Cockpit 0.2 |

**Kill criterion.** In the week 2 M1 sessions (K3), an approver who reads the change request page cannot say which customers are affected, or an author cannot reach `PENDING_APPROVAL` within 15 minutes: then fall back to option 1 for 0.1 and keep the request page for 0.2.

**Consequences if accepted.** [ux-design.md](ux-design.md) status becomes decided; CK-F-37 splits into a 0.1 reading and a 0.2 editing feature; the cockpit SPEC adds the change request page statements.

**Follow-ups.** Product manager: deliver the four-paradigm prototype for review, then the feature map split. Architect: engine readings per language (UX-API-01) and the G3 rule. Documentation: Vietnamese reviewer.

**Applied, 2026-11-19.** The product owner approved option 4, the hybrid, as shown in the approved cockpit prototype and UX design document ([ux-design.md](ux-design.md)). The prototype refines option 4 into six parts, one per job, sharing one set of components:

| # | Part | Who it serves | Cockpit 0.1 (M1) | Cockpit 0.2 (M2) | M3 (1.0) |
|---|---|---|---|---|---|
| 1 | Process canvas as home, with the decision table docked below | Operator, auditor, author | No Process Engine yet: the cockpit opens on changes and rule sets, and a rule set shows its table in the same docked layout, read only, with readings (CK-F-02, CK-F-44); a step-through trace of one decision (CK-F-06) | The read-only process canvas is home: definition and instance diagrams with tokens and path; selecting a decision node or a guardrail docks its table below (CK-F-24, CK-F-25); live node counts stay a cut candidate (CK-F-26) | Duration heat on nodes (CK-F-27, cut candidate); link to the modeller canvas (CK-F-32, cut candidate, fallback 1.1) |
| 2 | Dense grid or matrix editor for authors | Author | Spreadsheet round-trip (CK-F-35, PD-043); minimal cell and row editing on a draft only if the product owner confirms CK-F-43 (PD-013) | Dense editable matrix with typed cells and drop-downs (CK-F-10, CK-F-37); new rule set from a template (CK-F-36) | |
| 3 | Plain-language policy readings | Approver, support staff, auditor | Read-only reading of every row, in the user's language, in the docked table, the change dossier, the simulation and the decision page (CK-F-44) | Readings update while the author edits (CK-F-37) | |
| 4 | Change dossier with a three-way diff and the four-eyes gate | Approver | One page per change: header, effective date, maker's note, matrix diff of cells (CK-F-03), policy redline of readings (CK-F-44), sample simulation (CK-F-05), Approve unavailable to the requester and a comment required to reject (CK-F-04, RE-F-06) | | Process graph diff as the third lens, for process definition changes (CK-F-31); stored simulation report (CK-F-20); replay on logged decisions (CK-F-11) |
| 5 | Control tower with an agent guardrail inspector | Operator, reviewer of agent steps | | One inbox and one incident list across hosts with SLA state (CK-F-28, CK-F-29, CK-F-17); agent task inspector showing masked inputs, the schema verdict, the guardrail row that fired, and approve or override with a reason (CK-F-14); override rate shown against the autonomy ladder (PE-F-22, PE-F-38) | Offline evaluation results beside the ladder (PE-F-37) |
| 6 | Nested And/Or condition builder lens | Author with complex eligibility conditions | | | One row's conditions edited as nested And, Or and Not groups with typed operators, saved as a draft that the engine validates (CK-F-45, cut candidate) |

Visual rules that every cockpit screen follows from 0.1:

- Uncluttered: specification ids are hidden by default; one view at a time; one language at a time (English or Vietnamese, switched by the user, never mixed on a screen); no raw JSON on business screens.
- The reviewed colour tokens for light and dark themes, recorded in the UX design document. Status colours carry one meaning each; money direction, diff marks and release stages use their own tokens.
- Each screen is checked at 1440x900, where the primary action and its result are visible without scrolling, and at 1440x1200, in both themes.

The six sub-questions are answered as recommended above: read-only readings in 0.1 (sub-question 1); one change request per rule set version in 0.x (2); no stored simulation evidence before M3 (3); the engine refuses an approval whose effective date has passed (4, the architect confirms); no assistant before 1.0, and after 1.0 only as suggestion under the same checks and second approver (5); a native writer from a bank reviews every Vietnamese reading and message before Cockpit 0.2 (6).

*Feature map.* CK-F-37 splits as planned: the read-only reading becomes CK-F-44 (M1, spec gap) and CK-F-37 keeps the editing part in M2. The builder lens is CK-F-45 (M3, spec gap), added at the head of the M3 cut list so a new and unsized lens never displaces scope already decided. CK-F-03, CK-F-04, CK-F-08, CK-F-09, CK-F-10, CK-F-14 and CK-F-24 are reworded to the hybrid; their milestones do not change. M1 goes from 56 to 57 features, M3 from 31 to 32, and the total from 184 to 186; cut candidates go from 14 to 15. Elements the prototype marks as proposed (hit counts per row, an override reason tag, a reject comment pinned to a row, a content hash for rule sets) need an engine API first and are not on the feature map; each becomes a proposal issue.

*Consistency with PD-013 and PD-043.* The spreadsheet round-trip stays the M1 authoring path (PD-043). The minimal M1 editing proposed under PD-013 (CK-F-43) is unchanged and still waits for the product owner's confirmation; if confirmed, it opens inside the change dossier on the matrix, and the readings refresh after each save. The dense matrix (CK-F-10) and the builder lens (CK-F-45) build on it.

*Effect on 15 Jan 2027* [ASSUMPTION, to be sized by the maintainers]. CK-F-44 is about 3 to 4 days of cockpit work if the engine returns a reading per row in each language (UX-API-01), reusing the plain-language text that the decision explanation (RE-F-18) already needs; the engine part is sized by the architect. No date moves. Proposed to the product owner together with the CK-F-43 confirmation, and not applied until confirmed: if the 8 Jan 2027 checkpoint fails, CK-F-44 shows the condition shorthand instead of sentences in M1, and sentences arrive with CK-F-37 in M2.

*Kill criterion.* Unchanged, tested in the week 2 M1 sessions (roadmap K24): an approver who reads the change dossier cannot say which customers are affected, or an author cannot reach `PENDING_APPROVAL` within 15 minutes. Then 0.1 falls back to option 1 (the matrix without the dossier) and the dossier moves to 0.2.

Applied now: [prd-cockpit.md](prd-cockpit.md), the [feature map](feature-map.md), the [roadmap](roadmap.md), [Rule Engine users and journeys](rule-engine-users-and-journeys.md) and [README.md](README.md). Not applied here: `CKP-*` statements for the change dossier, the readings and the builder lens (architect); the engine reading contract UX-API-01 and the G3 rule (architect); how nested And/Or groups map to the canonical decision table, where a row is a conjunction of cells (architect, before CK-F-45 is sized); the UX design document status (frontend); the Vietnamese reviewer (documentation).

**Follow-ups, 2026-11-19.** The three questions this entry left open were decided by the product manager under delegated authority: the builder lens stays the first M3 cut and is off by default when it ships ([PD-076](#pd-076-placement-of-the-condition-builder-lens)); the M1 readings fall back to shorthand if the 8 Jan 2027 checkpoint fails, and the reading style becomes a setting ([PD-077](#pd-077-fallback-for-plain-language-readings-in-m1)); the 0.1 home screen follows the user's role and is a host setting ([PD-078](#pd-078-cockpit-home-screen-in-cockpit-01)). CK-F-43 was confirmed in [PD-075](#pd-075-minimal-cockpit-editing-in-m1-async-decision-log-to-m2).

## Decided: standards direction

### PD-057 Full BPMN 2.0 and DMN support, no CMMN

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Do the engines support BPMN 2.0 and DMN in full, or only the documented subset of PD-034 and principle 9? Is CMMN in scope? |
| Raised by | Product owner |
| Decision | Decided by the product owner, 2026-11-18: BPMN 2.0 and DMN are fully supported on the roadmap; full support is not required for the MVP (M1, M2); the architecture is designed now so the engines reach it without a rewrite; CMMN is out of scope. Recorded as [ADR-0017](../adr/0017-full-bpmn-and-dmn-support-no-cmmn.md) (accepted) |
| Superseded in part | The staging after 1.0 is superseded by [PD-084](#pd-084-first-bpmn-and-dmn-subset-in-the-first-release) (a first subset in the first release) and [PD-085](#pd-085-target-full-bpmn-20-and-dmn-by-sun-22-nov-2026) (full compliance targeted for 22 Nov 2026). The definition of full support, no CMMN and no conformance claim before the suites pass still stand |

**What "full support" means.** BPMN 2.0.2 Process Modeling Conformance and Process Execution Conformance, and DMN 1.5 Conformance Level 3, each with a published deviation register ([standards compliance](../architecture/standards-compliance.md) sections 1 and 12). Proof is the BPMN MIWG round trip, a HORUS executable conformance suite and the DMN TCK (`TR-STD-10`, `TR-STD-11`, `TR-STD-20`, `TR-STD-21`).

**Options considered** (from ADR-0017)

1. Full BPMN 2.0 and DMN, staged after 1.0 in S1 (1.1), S2 (1.2) and S3 (1.3), with foundations in M1 and M2 (chosen). Consequence: standard models in and out; evaluations that require the standards become winnable; about 60 engineer-weeks after 1.0 (assumption) and a small cost in M1 and M2.
2. Keep the subset permanently (PD-034 as decided). Consequence: smallest engines and support surface; every evaluation that requires BPMN or DMN conformance is lost and the lock-in objection stays half answered.
3. Full support within M1 to M3. Consequence: not possible within the PD-042 dates; M2 and M3 are at capacity.
4. Include CMMN. Consequence: a second execution model for little use in the target banks.

**Product manager's view.** Agree, with three conditions that are applied in the roadmap. First, conformance is not a moat: every established BPM and decision vendor already claims it, so it removes a reason to lose rather than adding a reason to win. Positioning keeps leading with governed change inside the host transaction and guarded agent steps; the standards line is "standard models in and out, with a published deviation register". Second, no conformance claim is made before the evidence exists: "BPMN 2.0 and DMN conformance" is said only for the stage whose suites are green (`TR-STD-05`). Third, the demand behind S2 and S3 is tested before they start (kill assumption K20 in the [roadmap](roadmap.md#kill-assumptions)).

**Rationale.**

- Positioning. Bank architecture reviews often carry a checklist line for BPMN and DMN. A documented subset answered the switching path (PD-034) but not the checklist; full support answers both and lets a team take its models away, which is the strongest answer to lock-in.
- Personas. The host developer (process PRD S1) brings BPMN files from existing engines; the rule author (rule PRD S2) may hold DMN models from a modeller. Both can now arrive without rewriting.
- Principles. Full support is implemented inside the principles: library in the host JVM, host-owned data, determinism, no code in definitions, Async Wait-State for every network call, maker-checker. Script tasks run only FEEL or our expression language; service tasks bind only to registered handlers; the host owns every transport.

**Consequences.**

- Supersedes in part [PD-034](#pd-034-process-notation-own-json-canonical-bpmn-subset-for-import-and-export): the BPMN subset is the M3 scope, no longer the end state, and "the vision's 'never a full BPMN 2.0 implementation' stays" no longer holds. Whether the BPMN and DMN semantic models replace our JSON as the canonical model is pending as PD-060.
- Supersedes in part [PD-039](#pd-039-principle-9-wording): the limit on BPMN scope in principle 9 no longer holds. The new wording is pending as PD-063.
- Supersedes in part [PD-041](#pd-041-conflict-vision-non-goal-diagram-modeller): "Teams that need full BPMN 2.0, DMN FEEL or CMMN" is no longer a non-goal; CMMN stays one. The modeller non-goal ("any canvas element the engine cannot run") stays.
- The PD-032 exclusion "full BPMN 2.0 symbols" holds until S1 (1.1), which adds the BPMN and DMN symbol sets to the cockpit.
- New requirements `TR-STD-01` to `TR-STD-27` in [requirements.md](requirements.md). Do-now changes DN-01 to DN-11 are in the M1 and M2 designs; P1 to P9 of the standards compliance page are pending as PD-058 to PD-066.
- Roadmap: a post-1.0 standards track S1 to S3, dates pending PD-062; feature map: 18 standards-track features (design preview), 10 foundation features in M1 to M3 and 3 more pending PD-058 to PD-060.

**Follow-ups.** Product manager: roadmap, feature map, vision and PRDs (applied below). Documentation: wiki Principles row 9, Concepts, FAQ and Roadmap pages, after PD-063. Architect: ADR-0018 to ADR-0020 through PD-058 to PD-061. QA: plans for the MIWG, TCK and executable conformance suites.

**Applied, 2026-11-18.** [roadmap.md](roadmap.md) (standards track, do-now items, gates), [feature-map.md](feature-map.md), [vision.md](vision.md), [prd-rule-engine.md](prd-rule-engine.md), [prd-process-engine.md](prd-process-engine.md), [prd-cockpit.md](prd-cockpit.md), [README.md](README.md).

## Pending: standards foundations and track

The architect's [standards compliance](../architecture/standards-compliance.md) page section 9.2 lists nine larger choices (P1 to P9) that follow from PD-057. Each is one entry below. Gates: PD-058 and PD-060 must be decided before M1 code (7 Dec 2026); PD-059 before M2 code (18 Jan 2027).

**Update, 2026-11-19.** The product owner decided PD-058 (option 1), PD-059 (option 1), PD-060 (option 2) and PD-061 (option 1) and accepted ADR-0018, ADR-0019 and ADR-0020; the code gates above are met. PD-062 to PD-066 stay pending. The section keeps its title so that existing links resolve.

**Update, 2026-11-19 (later).** PD-063 to PD-066 were decided by the product manager under delegated authority (PD-073). PD-062 sets public release dates and was escalated to the product owner; it stays pending.

### PD-058 FEEL null semantics in the expression language from M1

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Should `horus-expr-v1` follow FEEL null logic from M1, so that every v1 expression has a FEEL equivalent with the same result? It changes two cases of `RLE-006`: `x != 'GOLD'` with `x` null becomes true, and `not(x < 5)` with `x` null becomes null (the condition does not match) |
| Raised by | Architect, standards compliance P1 ([ADR-0019](../adr/0019-feel-strategy-horus-built-deterministic-feel.md), proposed) |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner. Gate: before M1 code |

**Options considered**

1. Accept: FEEL three-valued logic from M1, with a differential test against a reference FEEL implementation in test scope (`TR-STD-02`, `RLE-021`). Consequence: about 1 day plus 3 days for the test harness in M1 (assumption); `RLE-006` and the wiki expression page change; every logged decision stays replayable under FEEL.
2. Keep today's null rule and align later. Consequence: logged decisions depend on today's semantics after M1 ships; aligning later breaks replay (`TR-DET-05`) or leaves v1 forever different from FEEL.

**Recommendation (product manager).** Option 1. The cost is four days before any adopter exists; afterwards it is a replay break in a product whose promise is replay. The author-facing change is small: `x != 'GOLD'` matching a missing tier is what FEEL users expect, and the validator can warn on a nullable input used with `!=`.

**Consequences if accepted.** RE-F-41 joins M1; RE-F-03 wording changes; `RLE-006` changes; the wiki expression page changes with the same pull request.

**Follow-ups.** Architect: `RLE-006` and the harness. Documentation: wiki expression page.

**Applied, 2026-11-19.** The product owner accepted option 1 together with [ADR-0019](../adr/0019-feel-strategy-horus-built-deterministic-feel.md). RE-F-41 joins M1 and is counted in the [feature map](feature-map.md); RE-F-03 is reworded; the `RLE-006` correction is listed under "SPEC corrections already decided" in the feature map until the architect changes the SPEC. The [roadmap](roadmap.md) M1 feature table, exit criteria (`TR-STD-02`) and standards effort totals include it. [`prd-rule-engine.md`](prd-rule-engine.md) section 8 lists it as decided. Not applied here: `RLE-006` (architect), `TR-STD-02` wording in [requirements.md](requirements.md) (architecture and QA), the wiki expression page (documentation).

### PD-059 Execution tree with scope tokens in M2

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Should the M2 Process Engine store a root scope token per instance and one per `saga`, with joins and compensation keyed by scope token, instead of a flat text `scope_id`? |
| Raised by | Architect, standards compliance P2 ([ADR-0020](../adr/0020-execution-tree-scopes-and-event-subscriptions.md), proposed for the M2 part) |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner. Gate: before M2 code |

**Options considered**

1. Accept in M2. Consequence: about 4 days in M2 (assumption); subprocesses, event subprocesses and multi-instance in S1 add scopes without changing joins or compensation.
2. Flat scopes in M2, scope tokens in S1. Consequence: joins and compensation are rewritten in S1 and every in-flight instance needs a data migration at 1.1.

**Recommendation (product manager).** Option 1. A data migration of in-flight instances in banks' production databases is the kind of upgrade adopters refuse; four days in M2 avoid it. If M2 slips, this is not on the cut list; the existing cuts (PD-017, PD-042) apply first.

**Consequences if accepted.** PE-F-58 joins M2; process engine DESIGN and the token DDL change before M2 code.

**Follow-ups.** Architect: DESIGN and DDL.

**Applied, 2026-11-19.** The product owner accepted option 1 together with [ADR-0020](../adr/0020-execution-tree-scopes-and-event-subscriptions.md). PE-F-58 joins M2 and is counted in the [feature map](feature-map.md); the [roadmap](roadmap.md) M2 feature table and standards effort totals include it, and it is not on the M2 cut list. [`prd-process-engine.md`](prd-process-engine.md) section 8 lists it as decided. Not applied here: process engine DESIGN and token DDL (architect).

### PD-060 Canonical model: BPMN and DMN semantic models

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Should the canonical internal model be the BPMN 2.0 and DMN semantic models, with our JSON as their canonical serialisation and BPMN and DMN XML as lossless serialisations of the same model? This replaces the notation part of PD-034 |
| Raised by | Architect, standards compliance P3 ([ADR-0018](../adr/0018-canonical-model-bpmn-and-dmn-semantic-models.md), proposed) |
| Decision | Decided by the product owner, 2026-11-19, option 2 |
| History | Recorded on 2026-11-18 with the status: Pending product owner. Gate: before M1 code (the M1 rule set model), and before M2 code (the process model) |

**Options considered**

1. Our model canonical, with a lossless BPMN round trip. Consequence: lowest cost now; every BPMN feature is designed twice, once in our model and once in the mapping, for the life of the product.
2. BPMN and DMN semantic models canonical; our JSON as serialisation; v1 documents stay valid forever as a compact profile (recommended by the architect). Consequence: about 3 days in M1 and 5 days in M2 (assumption); one mapping per serialisation; hash and diff unchanged in kind.
3. BPMN or DMN XML text canonical. Consequence: unstable hashes over XML and a rewrite of the M2 definition handling.

**Recommendation (product manager).** Option 2. Users see no change: JSON and YAML authoring, our step types (`agentTask`, guardrails, async mode) as `horus` extensions, and hashes that never change (`TR-STD-03`). What changes is that the M3 BPMN reader and every later stage build on a model that can hold full BPMN, so S1 is not a rewrite of the definition layer.

**Consequences if accepted.** PD-034 is superseded in its notation part; X-F-28 joins M1 and M2; `TR-DEF-01` drops its "if ADR-0018 is accepted" wording.

**Follow-ups.** Architect: ADR-0018 to accepted; module DESIGN documents.

**Applied, 2026-11-19.** The product owner accepted option 2 together with [ADR-0018](../adr/0018-canonical-model-bpmn-and-dmn-semantic-models.md). [PD-034](#pd-034-process-notation-own-json-canonical-bpmn-subset-for-import-and-export) is superseded in its notation part (our JSON is now the canonical serialisation of the BPMN and DMN semantic models, not the canonical model itself); its subset import and export scope for M3 stands as amended by PD-057. X-F-28 joins M1 (rule set model) and M2 (process model) and is counted once, in M1, in the [feature map](feature-map.md). The [roadmap](roadmap.md) M1 and M2 feature tables and standards effort totals include it. Both PRDs list it as decided. With this decision, the PD-063 recommendation resolves to its option 1 (the ADR-0017 wording); PD-063 itself stays pending. Not applied here: `TR-DEF-01` drops its "if ADR-0018 is accepted" wording in [requirements.md](requirements.md) (architecture and QA); module DESIGN documents (architect).

### PD-061 HORUS-built FEEL

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Is FEEL built here, deterministic and sandboxed, on the same typed tree and evaluator as today's language, rather than embedding an existing FEEL engine? |
| Raised by | Architect, standards compliance P4 ([ADR-0019](../adr/0019-feel-strategy-horus-built-deterministic-feel.md), proposed) |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner. Needed before S1 planning |

**Options considered**

1. HORUS-built FEEL (recommended by the architect). Consequence: about 22 engineer-weeks across S1 to S3 (S-FEEL core 6, full FEEL 12, TCK completion 4; assumption); determinism, money and the 100 us compiled path are designed in; no runtime dependency.
2. Embed an existing Apache 2.0 FEEL engine. Consequence: mature and high TCK score; adds a large runtime to every host classpath, its own value model and clock, interpretation per call that puts the 100 us target at risk, no money type and no fail-closed error mode. It would be the product itself, since the evaluator is the Rule Engine.
3. Keep only `horus-expr-v1` with a FEEL subset translated at import. Consequence: DMN Level 3 is unreachable; contradicts PD-057.

**Recommendation (product manager).** Option 1, with the existing engine used only as a test oracle (`TR-STD-27`). Determinism and fail-closed behaviour are part of what we sell to banks; an evaluator we do not control cannot carry that promise. Kill assumption K21 tests the S-FEEL estimate before full FEEL starts.

**Consequences if accepted.** RE-F-45 to RE-F-47 are built on it; ADR-0019 accepted.

**Follow-ups.** Architect: ADR-0019 to accepted; S1 plan for the S-FEEL core.

**Applied, 2026-11-19.** The product owner accepted option 1 together with [ADR-0019](../adr/0019-feel-strategy-horus-built-deterministic-feel.md). No feature changes milestone: RE-F-45 to RE-F-47 stay on the standards track, built on the HORUS FEEL engine. The [roadmap](roadmap.md) standards gate now waits only on PD-062 (dates) for S1 planning.

### PD-062 Release targets for the standards track

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | When do S1 (1.1), S2 (1.2) and S3 (1.3) ship, and with what capacity? |
| Raised by | Architect, standards compliance P5 |
| Decision | Pending product owner. Escalated by the product manager on 2026-11-19: it sets public release dates, which PD-073 keeps with the product owner |

Effort (assumption): S1 about 24 engineer-weeks (BPMN 12, DMN 8, cockpit 4), S2 about 28 (BPMN 14, DMN 12, cockpit 2), S3 about 8 (BPMN 6, DMN 2); about 60 in total.

**Options considered**

1. Fix dates now. Consequence: a public promise before the team's throughput in M1 to M3 is known.
2. Publish order, content and exit criteria now; fix dates at the M3 exit review (21 May 2027) from measured throughput. Consequence: no dates on the public roadmap for six months.
3. Fix only S1 now. Consequence: one promise to keep; S2 and S3 follow the K20 demand test.

**Recommendation (product manager).** Option 2. Indicative only, at three engineers full time: S1 about 8 weeks, S2 about 9 to 10, S3 about 3, which would put 1.1 around August 2027, 1.2 around November 2027 and 1.3 around December 2027 (assumption, not a target). S2 and S3 start only if K20 holds.

**Consequences if accepted.** The roadmap keeps "dates pending PD-062" until the M3 exit review.

**Follow-ups.** Product manager: dates proposal at the review right after the first release (revised 2026-11-19, see the update below).

**Escalated, 2026-11-19.** This entry sets the public dates of 1.1, 1.2 and 1.3, which stay with the product owner under PD-073. The product manager's recommendation is unchanged (option 2: publish order, content and exit criteria now; set dates at the M3 exit review from measured throughput) and goes to the product owner. Under PD-074 nothing in this entry is a setting. X-F-29 and X-F-30 (PD-051, PD-052) are targeted at 1.1 and wait for this entry to set its content and date.

**Update, 2026-11-19 (later).** The product owner set a target of full BPMN 2.0 and DMN compliance for Sun 22 Nov 2026 ([PD-085](#pd-085-target-full-bpmn-20-and-dmn-by-sun-22-nov-2026)), which supersedes the dates question of this entry. What stays open is how each stage is announced as shipped. The review that sets it is no longer the M3 exit review in May. **Revised recommendation (product manager):** set the announcement dates for the 1.1 to 1.3 stage content at the review right after the first release, from measured speed: the daily conformance pass rates and the merged throughput of the release week. Pending with the product owner.

### PD-063 Principle 9 wording and the standards non-goals

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | Principle 9 (PD-039) still says a BPMN subset is for import and export; ADR-0017 proposes new wording. Which wording do the public documents use? |
| Raised by | Architect, standards compliance P6 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. ADR-0017 wording: "BPMN 2.0 and DMN are the models. Our JSON is their canonical serialisation and always has a diagram. What each release executes is exactly what the standards compliance page lists." Therefore: "Teams bring and take standard models; the engines stay deterministic and code-free; every deviation is published." Consequence: assumes PD-060 option 2.
2. Wording that holds whatever PD-060 decides: "Standard models in and out. BPMN 2.0 and DMN are imported, displayed and exported in full; what each release executes is exactly what the standards compliance page lists, with its deviations. No CMMN." Therefore unchanged in spirit: "Supported is what is published."

**Recommendation (product manager).** Option 1 if PD-060 is accepted, option 2 otherwise. Both keep the useful half of the old principle: what is supported is exactly what is published.

**Update, 2026-11-19.** PD-060 was decided with option 2 (BPMN and DMN semantic models canonical), so the recommendation is now option 1. This entry stays pending until the product owner decides it; the public documents keep the PD-039 wording of principle 9 until then.

**Consequences if accepted.** Wiki Principles row 9, Concepts and FAQ; the vision table row that cites principle 9.

**Follow-ups.** Documentation: wiki pages in the same change as the decision.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. Principle 9 reads: "BPMN 2.0 and DMN are the models. Our JSON is their canonical serialisation and always has a diagram. What each release executes is exactly what the standards compliance page lists." Therefore: "Teams bring and take standard models; the engines stay deterministic and code-free; every deviation is published." Configurable: not applicable. The [vision](vision.md) states it. Not applied here: the wiki Principles row 9, Concepts and FAQ (documentation).

### PD-064 BPMN MIWG test data licence

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | The BPMN MIWG reference models are published under CC BY 3.0, outside the Apache 2.0, MIT and BSD list of `TR-LIC-01`. May they be used as test data under the PD-053 rule for test and build tools? |
| Raised by | Architect, standards compliance P7 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Allow as test data: fetched at build time at a pinned commit, with attribution, never shipped in an artifact. Consequence: `TR-STD-10` can be verified; the licence allow-list of PD-053 names one data set.
2. Refuse. Consequence: no MIWG evidence; the round-trip claim rests on our own models only, which evaluators will not accept as proof.

**Recommendation (product manager).** Option 1, written into the PD-053 allow-list by name. Attribution is the only obligation of CC BY and nothing reaches adopters' services.

**Consequences if accepted.** PD-053 allow-list gains the MIWG data set; X-F-27 can publish MIWG results.

**Follow-ups.** QA: build-time fetch with attribution. Architect: allow-list entry.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. The BPMN MIWG reference models are test data only: fetched at build time at a pinned commit, with attribution, never shipped in an artifact, and named in the PD-053 allow-list. Like PD-053, this concerns third-party material, not the project's own licence. Configurable: no. Not applied here: the allow-list entry and the build-time fetch (QA, architect).

### PD-065 Choreography and conversation diagrams not targeted

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | BPMN choreography and conversation diagrams are part of BPMN 2.0.2 but not of the process conformance types we target. Are they out of scope? |
| Raised by | Architect, standards compliance P8 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. Not targeted: a file that contains them is imported with the choreography kept byte for byte in the stored source document and a warning; listed in the deviation register. Consequence: no work; the claim stays precise.
2. Display them. Consequence: cockpit symbols with no execution meaning and no user we know of.

**Recommendation (product manager).** Option 1. No target bank models choreographies for execution; the source document keeps them, so nothing is lost if a user ever asks.

**Consequences if accepted.** Deviation register row confirmed.

**Follow-ups.** None beyond the register.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1. Choreography and conversation diagrams are not targeted: a file that contains them is imported with that part kept untouched in the stored source document and a warning, and the gap is listed in the deviation register. Configurable: not applicable. Not applied here: the deviation register row (architect).

### PD-066 FEEL error mode default

| Field | Value |
|---|---|
| Date | 2026-11-18 |
| Question | FEEL defines many errors as `null`. Which `errorMode` is the default: `spec` (FEEL semantics, the error recorded as a warning, outcome `OK_WITH_WARNINGS`) or `strict` (today's `EVALUATION_ERROR`)? |
| Raised by | Architect, standards compliance P9 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |
| History | Recorded on 2026-11-18 with the status: Pending product owner; the product manager recommended option 1 |

**Options considered**

1. `strict` for v1 rule sets, `spec` for imported DMN models; guardrails fail closed in both modes (recommended by the architect). Consequence: existing behaviour never changes; imported models behave as their authors expect; the TCK runs in `spec`.
2. `strict` everywhere. Consequence: imported DMN models fail where other engines return `null`, which breaks the "bring your models" promise.
3. `spec` everywhere. Consequence: v1 rule sets change behaviour silently, which breaks replay.

**Recommendation (product manager).** Option 1, with the mode shown per decision model in the cockpit and recorded with each decision, so an auditor sees why a `null` was not an error.

**Consequences if accepted.** `TR-STD-23` wording; cockpit decision view shows the mode.

**Follow-ups.** Architect: rule engine DESIGN.

**Applied, 2026-11-19 (delegated decision, PD-073).** Option 1, made configurable under PD-074. The error mode is a declared property of each decision model, with defaults of `strict` for v1 rule sets and `spec` for imported DMN models. An author who wants another mode for a model sets it in a new version, which passes the same four-eyes approval as any change; past decisions keep the mode recorded with them, so replay is unaffected. The mode is recorded with each decision and shown in the cockpit decision view. Guardrails fail closed in both modes, and that is not a setting. Configurable: yes, per model, with defaults. Not applied here: `TR-STD-23` wording and the rule engine DESIGN (architect).

## Decided: product roadmap approval

### PD-067 Product roadmap approved; sprint planning starts

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Is the product roadmap ready to plan work against, and do sprint planning and the public project board start now? |
| Raised by | Product manager |
| Decision | Decided by the product owner, 2026-11-19: option 1. The roadmap is approved as it stands; sprint planning and the public project board start now, with the first five issues for the product owner's preview |

**What was approved.** [roadmap.md](roadmap.md) as of commit `54a7e95`: milestones M0 to M3 with their outcomes, exit criteria, gates and checkpoints; the standards track 1.1 to 1.3 (S1 to S3) with order and exit criteria, dates still pending PD-062; the do-now items DN-01 to DN-11; and the pre-approved cut lists for each milestone. Feature scope stays owned by the [feature map](feature-map.md) (PD-002).

**Options considered**

1. Approve the roadmap now and start sprint planning, leaving the pending entries to gate the code they affect (chosen). Consequence: work is planned against a fixed order of milestones; the pending entries are decided on their own gates, and a decision that changes scope updates the roadmap through a new entry.
2. Hold approval until every pending entry is decided. Consequence: forty-three open entries block planning; M0 (4 Dec 2026) and the M1 start slip.
3. Approve M0 and M1 only. Consequence: less to revisit if M2 scope changes, but the dependency order across M1 to M3 and the standards foundations in M2 are not fixed when the M1 contracts are designed.

**Recommendation (product manager).** Option 1. The order of work and the outcomes are stable; what remains open changes scope inside a milestone, not the order between milestones, and each open entry already names the gate it must be decided by.

**What starts now.**

- Sprint planning against M0 and M1, five sprints at a time, each sprint ending with a demonstrable result.
- A public GitHub project board for this repository, using the issue templates in `.github/ISSUE_TEMPLATE/` and the labels in `.github/labels.json`.
- The first five issues are drafted for the product owner's preview before more are created.

**Consequences.**

- This approval does not decide any pending entry. PD-058 and PD-060 still gate M1 code (7 Dec 2026); PD-059 still gates M2 code (18 Jan 2027). Sprints that start before those gates plan design, contracts and tests, not the code those entries change.
- PD-031 (M1 date and cut list), PD-043 (business-user authoring) and PD-056 (rule management UX) stay pending; the roadmap keeps showing the scope before each decision, as stated in its header.
- The roadmap changes from here only through a decided entry in this log.

**Follow-ups.** Product manager: set up the project board and draft the first five issues for preview. Maintainers (engineering): size the first issues. Documentation: wiki Roadmap page states the roadmap is approved and links the board once it exists.

## Decided: process

### PD-068 Human-readable issues and planning artefacts

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | How are issues, sprint plan slices, PRD feature names, rule titles, decision issues and the public board written so a person can tell what is being built without knowing our internal ids? |
| Raised by | Product owner, after reviewing the first issues and the M1 sprint plan |
| Decision | Decided by the product owner, 2026-11-19: option 1. The rules below apply to every issue and planning artefact from now on, and to the issues already created |

**What the review found.** Issue titles read like test descriptions of 15 to 20 words and are cut off on the board and the roadmap view. The opening paragraphs are full of internal ids (feature map, requirement, do-now and kill-assumption codes). Issue #1's definition of done asked for work that later slices deliver. The M0 prerequisite and the decisions that gate M1 code had no issue of their own. The public board used internal workflow status names, some referenced labels did not exist, and UI checks named only one screen size.

**Options considered**

1. Adopt writing and planning rules for every artefact the product owner and the public read (chosen). Consequence: titles and summaries are readable on the board; traceability stays complete, one section lower in each issue; existing issues are rewritten once.
2. Keep the current format and add a plain summary only to the project board view. Consequence: no rewrite, but the issue page and the roadmap view stay unreadable, and two descriptions of the same work drift apart.

**Recommendation (product manager).** Option 1. Traceability is not lost, only moved; the cost is a one-time rewrite of the first issues and the sprint plan slice table.

**The rules.**

1. Titles are at most 60 characters, 4 to 7 words after the colon, in the form `<Area>: <Clear Feature Name>`, with no ids. Example: `rule-engine: import a fee table, approve it as a second user and evaluate it with one logged decision` (101 characters) becomes `Rule Engine: End-to-End Rule Lifecycle & Evaluation (MVP)` (57 characters).
2. Every issue opens with three plain-English bullets and no ids: What we're building, Why it matters, What the demo shows. Every traceability id moves to the Acceptance criteria and Technical reference sections. Rule titles are plain names, with the rule id in its own field; acceptance criteria keep their ids.
3. A slice's definition of done covers only that slice; work that a later slice delivers is listed as out of scope for that slice. Every large slice has a dated mid-slice check.
4. A blocking prerequisite exists as an issue before the issues that depend on it. A pending decision that gates work exists as a decision issue the product owner can formally approve, linked from every issue it blocks.
5. Public boards use public-friendly status names (for example "Needs triage", "Ready"), never internal workflow names.
6. A label exists for every module and every gate an issue references, before the issue is created.
7. Every UI demo check runs at 1440x900, with an assertion that the primary action and its result are visible without scrolling, and at 1440x1200.

**Consequences.**

- Issues #1 to #5 are retitled and their summaries rewritten; #1's definition of done drops the items that later slices deliver.
- Planned M1 work uses the new titles; the M0 prerequisite and the PD-058 and PD-060 decision issues are created before the issues they block.
- The issue templates and contribution guide state the title and summary rules.

**Follow-ups.** Product manager: apply the rules to the sprint plan slice titles, the feature names in the PRDs and the roadmap; draft the decision issues for PD-058 and PD-060. Maintainers (engineering): create the M0 prerequisite issue, retitle and rewrite issues #1 to #5, add the missing labels and the public status names. QA: add the two viewports to every UI demo check. Documentation: issue templates and contribution guide.

### PD-069 Development starts on a 10-sprint plan with reviewed sprints

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Does development start now, on what plan, and how is each sprint's work accepted? |
| Raised by | Product manager |
| Decision | Decided by the product owner, 2026-11-19: option 1. Development starts on a 10-sprint plan; each sprint is reviewed by the product manager and accepted by the product owner from a recorded review video |

**Options considered**

1. Start development on a 10-sprint plan; the product manager reviews each sprint feature by feature against its acceptance criteria, and the product owner accepts or rejects each feature from a recorded review video (chosen). Consequence: the product owner reviews one short video per sprint instead of every artefact; features that fail review return to a later sprint before they reach the product owner.
2. Start development on a 5-sprint plan, with the product owner reviewing each sprint demo directly. Consequence: no review step before the product owner, but more of the product owner's time per sprint and a second plan approval after five sprints.

**Recommendation (product manager).** Option 1. Ten sprints cover the path through the next milestones without a pause for a new plan, and a review against acceptance criteria before the product owner sees the work keeps acceptance quick and consistent.

**Consequences.**

- Only the product owner accepts a feature. The product manager's review is a recommendation per feature: accepted, accepted with notes, or rejected with reasons.
- A feature that changes scope from its issue goes to the product owner for a decision, recorded in this log, rather than being accepted or rejected in review.
- Rejected features and review notes are carried into the plan for the following sprint.
- UI features are reviewed at 1440x900, with the primary action and its result visible without scrolling, and at 1440x1200 (PD-068, rule 7).

**Follow-ups.** Product manager: review every sprint and publish the review with each review video. Maintainers (engineering): end every sprint with a recorded demo and per-feature evidence. Documentation: the wiki Roadmap page states that development has started.

## Decided: first publish and core dependencies

The architecture review of the first engine pull request (the Maven skeleton and example host, [#12](https://github.com/dhluong90/horus-Agentic-BPM/pull/12#pullrequestreview-5967480926)) raised three choices that are cheap now and expensive once an artifact is published or Sprint 1 code builds on them. All three are due at the M0 exit (Fri 4 Dec 2026). PD-071 gates the first core pull request that parses definitions (Sprint 1, from 7 Dec 2026); PD-070 and PD-072 gate the first published artifact (M1 release, 15 Jan 2027).

**Update, 2026-11-19.** The product owner decided all three in the decision session of 2026-11-19, ahead of the M0 exit: PD-070 option 1, PD-071 option 1 with its condition, PD-072 option 1.

### PD-070 Maven groupId and Java package root

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Under which Maven `groupId` do the engines publish to Maven Central, and does the Java package root follow it? The code uses `com.horus.bpm` as a literal in 14 places across 7 POMs, and as the package root of every Java class |
| Raised by | Architect, review of pull request #12 (should-fix 9); [rule engine DESIGN](../../rule-engine/docs/DESIGN.md) section 7.2 |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-19 with the status: Pending product owner. Due 4 Dec 2026 (M0 exit). Gate: Maven Central namespace registered before the first publish (M1 release, 15 Jan 2027); package root fixed before Sprint 1 code (7 Dec 2026) |

**Facts.** Maven Central only accepts a `groupId` whose namespace the publisher has verified: a reversed domain proven by a DNS record, or `io.github.<account>` proven through that GitHub account. A WHOIS lookup on 2026-11-19 shows `horus.com` registered since 1995 to an unrelated company, so `com.horus` cannot be verified by this project. `io.github.dhluong90` can be verified today. A `groupId` and the Java package root may differ, but Java convention expects the package root to be a namespace the project controls.

**Options considered**

1. `io.github.dhluong90.bpm` for the `groupId` and the Java package root. Consequence: verifiable today at no cost; one search-and-replace across the POMs and a package rename across 17 Java files, about half a day before Sprint 1. The coordinates name the repository owner's personal account; moving later means a Maven relocation POM for the `groupId` and a breaking package rename for every adopter.
2. A domain the project registers and controls, reversed, for both. Consequence: the most durable coordinates, independent of any personal account; costs a domain registration and a DNS record, about one day of lead time, plus the same rename effort as option 1. Needs a name chosen and checked against existing trademarks by 4 Dec, or option 1 applies.
3. Publish under `io.github.dhluong90.bpm` but keep the `com.horus.bpm` package root. Consequence: no Java rename now; the package root claims a domain owned by another company, which bank reviewers and dependency scanners can flag, and fixing it after the first publish breaks every adopter.
4. Keep `com.horus.bpm` for both. Consequence: Maven Central refuses the namespace, so the M1 publish is blocked. Listed only to close it.

**Recommendation (product manager).** Option 1, applied to the `groupId` and the package root together before Sprint 1 code starts. It is the only option that needs nothing outside the team's control and matches the repository's public address. If the product owner prefers coordinates that do not name a personal account, choose option 2 now, not after the first publish: a later move costs every adopter a breaking change.

**Assumption to test.** [ASSUMPTION] Coordinates under a personal GitHub account are acceptable to bank procurement and dependency review. Cheap test: ask one bank architect in the pilot conversations already planned for M1. If two of three object, apply option 2 before 1.0, while the adopter count is small.

**Consequences if accepted.** The POMs, the BOM, the example host and every Java package change in one pull request before Sprint 1 code; the wiki Technical Stack page and DESIGN section 7.2 are updated; the Maven Central namespace is registered before the release slice of Sprint 3.

**Follow-ups.** Maintainers (engineering): rename and register the namespace. Architect: close DESIGN 7.2 and correct the "one edit" comment in the parent POM. Documentation: wiki Technical Stack and Getting Started coordinates.

**Applied, 2026-11-19.** The product owner accepted option 1: `io.github.dhluong90.bpm`, applied to the Maven `groupId` and the Java package root together, in one pull request before Sprint 1 code (7 Dec 2026). The [roadmap](roadmap.md) M0 exit row records the `groupId` as answered. The pilot-conversation test of the assumption above stays open. Not applied here: POMs, BOM, example host and Java packages (maintainers), DESIGN 7.2 (architect), `TR-API-07` package names in [requirements.md](requirements.md) (architecture and QA), wiki Technical Stack and Getting Started (documentation).

### PD-071 Jackson major used inside the engine cores

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Which Jackson major do `rule-engine-core` and `process-engine-core` use to parse definitions, given that Spring Boot 4 defaults to Jackson 3 and Spring Boot 3.5, tested until 1.0, uses Jackson 2? |
| Raised by | Architect, [ADR-0011](../adr/0011-spring-boot-4-baseline.md) consequences; [rule engine DESIGN](../../rule-engine/docs/DESIGN.md) section 7.1; review of pull request #12 |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-19 with the status: Pending product owner. Due 4 Dec 2026 (M0 exit). Gate: before the first core pull request that parses definitions (Sprint 1, from 7 Dec 2026) |

**Facts.** Jackson 2 and Jackson 3 use different Java packages and can sit on one classpath. ADR-0016 keeps Jackson types out of the public `api` and `spi`, so the choice is internal to the engine and can change in a later minor release. What must not change is the serialised form of definitions and decision log rows, because replay depends on it.

**Options considered**

1. Jackson 3 inside the cores only (recommended by the architect). On a 3.5 host the engine brings Jackson 3 as a private dependency, and the REST module reads request bodies with the engine's own mapper rather than the host's message converters. Consequence: the cores are built on the line Spring Boot 4 uses from now on; a 3.5 host carries both majors; the engine's REST module does not follow the host's JSON settings, which the wiki must say.
2. Jackson 2 inside the cores. Consequence: native on 3.5 hosts; on Spring Boot 4 hosts Jackson 2 is the deprecated line, so the engine adds a second major there instead, and a move to Jackson 3 is still due before or soon after 1.0, with a check that the serialised form does not change.
3. No JSON library in the cores: the cores read a neutral parsed tree through a small port, and each starter supplies an adapter on the host's own Jackson major. Consequence: the cores keep zero compile dependencies (as today) and follow the host's JSON settings; two adapters to build and test, with number and money precision handled in both, about 3 to 5 extra days in M1 [ASSUMPTION], in a six-week milestone that already carries a cut list.

**Recommendation (product manager).** Option 1, with a condition: the Spring Boot 3.5 test leg proves in Sprint 1 that a 3.5 host resolves Jackson 3 next to its own Jackson 2 and parses a definition. If that test fails, the architect returns with option 3 before the parsing pull request merges. Option 1 is the least work in M1 and puts the cores on the line every supported Spring Boot release will use; the choice stays internal, so it is reversible without breaking adopters.

**Assumption to test.** [ASSUMPTION] Jackson 3 runs on a Spring Boot 3.5 host whose dependency management pins Jackson 2 artifacts, including the annotations artifact the two majors share. Cheap test: a dependency-tree check and one parse test in the 3.5 test leg, in the first parsing pull request. Kill criterion: the test fails or needs the host to override its own Jackson versions.

**Consequences if accepted.** DESIGN section 7.1 in both engines is closed; the core module adds Jackson 3 as its only compile dependency, and the core boundary rules allow it explicitly; the wiki Getting Started page states that the engine's REST endpoints use the engine's own JSON settings.

**Follow-ups.** Architect: DESIGN 7.1 in the rule engine and process engine, and the core dependency rules. Maintainers (engineering): the 3.5 coexistence test. Documentation: wiki Getting Started.

**Applied, 2026-11-19.** The product owner accepted option 1 with its condition: Jackson 3 inside the cores only, provided the Spring Boot 3.5 test leg proves in Sprint 1, in the first parsing pull request, that a 3.5 host resolves Jackson 3 next to its own Jackson 2 and parses a definition. If that test fails or needs the host to override its own Jackson versions, the architect returns with option 3 before the parsing pull request merges, and that change is recorded as a new entry. The [roadmap](roadmap.md) M0 exit row and M1 dependency row record the decision and its condition; feature X-F-02 names it. Not applied here: DESIGN 7.1 and the core boundary rules (architect), the coexistence test (maintainers), wiki Getting Started (documentation).

### PD-072 Fixed or configurable Rule Engine table prefix

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Does the Rule Engine keep the documented property `horus.bpm.rules.schema-prefix`, or are its table names fixed at `rle_`? The first migration hard-codes `rle_` in every table name |
| Raised by | Architect, review of pull request #12 (should-fix 4); [rule engine DESIGN](../../rule-engine/docs/DESIGN.md) section 1, line 17 |
| Decision | Decided by the product owner, 2026-11-19, option 1 |
| History | Recorded on 2026-11-19 with the status: Pending product owner. Due 4 Dec 2026 (M0 exit). Gate: before the first published artifact (M1 release, 15 Jan 2027) |

**Facts.** Flyway checks every applied migration against a checksum of its file. If the first migration ships with literal `rle_` names and is later changed to use a placeholder, its checksum changes and every existing install fails validation at start-up. The Flyway history table is already fixed as `rle_schema_history` (`TR-EMB-06`).

**Options considered**

1. Drop the property; table names are fixed at `rle_` (recommended by the architect). Consequence: one code path, simpler SQL and tests, no checksum risk; DESIGN section 1 changes; a host that already has its own `rle_` tables cannot install the engine in the same schema.
2. Keep the property and put a Flyway placeholder in every table name of the first migration now, before any publish. Consequence: the documented promise holds; every migration and every SQL statement in the engine carries the placeholder from now on, the test matrix gains a prefix dimension, and a mistake in any later migration is a checksum or naming defect in the field.
3. Drop the property now and, if an adopter needs isolation, offer a dedicated PostgreSQL schema later as an additive option. Consequence: same as option 1 for M1; a later schema option leaves the migration files unchanged, so no checksum breaks [ASSUMPTION]; it is built only when an adopter asks.

**Recommendation (product manager).** Option 1, recorded with option 3 as the stated path if an adopter needs isolation. The prefix protects against a name clash no adopter has reported, and keeping it costs every future migration a placeholder. Fixed names are what adopters of embedded engines expect.

**Assumption to test.** [ASSUMPTION] No pilot host already uses tables named `rle_` or needs several Rule Engine installs in one schema. Cheap test: one question in the M1 pilot conversations. [ASSUMPTION] A dedicated schema can be added later without changing migration checksums. Cheap test: run the first migration into a non-default schema in a Testcontainers test and compare the checksum.

**Consequences if accepted.** DESIGN section 1 drops the property; `TR-EMB-06` wording is checked; the wiki Rule Engine Configuration page drops the `schema-prefix` row.

**Follow-ups.** Architect: DESIGN section 1 and `TR-EMB-06`. Maintainers (engineering): close should-fix 4 of the pull request #12 review. Documentation: wiki Rule Engine Configuration page.

**Applied, 2026-11-19.** The product owner accepted option 1: the `schema-prefix` property is dropped and Rule Engine table names are fixed at `rle_`; option 3 (a dedicated PostgreSQL schema, additive) is the stated path if an adopter needs isolation. No product document names the property; feature X-F-01 already reads `rle_*` tables. The two assumption tests above stay open for the M1 pilot conversations. Not applied here: DESIGN section 1 and `TR-EMB-06` (architect), the wiki Rule Engine Configuration page, which still shows "Pending PD-072" (documentation).

## Decided: delegated authority and the generic-by-design principle

On 2026-11-19 the product owner delegated business and use-case decisions for the engines to the product manager (PD-073) and set the product principle that every such decision follows (PD-074). The same day the product manager decided the open entries under that authority: PD-014 to PD-018, PD-021 to PD-027, PD-044 to PD-049, PD-051 to PD-055 and PD-063 to PD-066, plus the follow-ups below (PD-075 to PD-079) and the retirement approval mode raised by ADR-0025 (PD-080). PD-062 sets public release dates and was escalated, so it stays pending.

### PD-073 Decision rights for business and use-case questions

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Who decides business and use-case questions for the engines? |
| Raised by | Product owner |
| Decision | Decided by the product owner, 2026-11-19, option 1 |

**Options considered**

1. The product manager decides business and use-case questions for the engines under delegated authority; the product owner keeps release dates, licensing and commercial terms, and can overrule any entry (chosen). Consequence: open product questions close at the pace of the work; the product owner reviews a short summary per batch instead of every entry.
2. Keep PD-001 unchanged: the product owner decides every entry. Consequence: each question waits for a decision session; twenty-eight entries were open on the morning of 2026-11-19.

**Who decides what**

| Decided by | Questions |
|---|---|
| Product manager (delegated) | Use cases and their scope; scope inside a milestone; cut order at checkpoints; defaults and configuration of business behaviour; quality targets and which requirements gate a release; promises in the documentation; third-party dependency licence rules for tools that never ship |
| Product owner (kept) | Public release dates (M1 to M3 and the standards track); the project's own licence and every licensing question; commercial terms; sprint acceptance from the review video (PD-069) |
| Product owner (always) | Overruling any entry decided under this delegation, by a new entry that supersedes it |
| Architect (unchanged) | Architecture decisions and their ADRs; the product manager records their scope consequence here (PD-001) |

**How it is recorded.** An entry decided under this delegation says "Decided by the product manager under delegated authority (PD-073)", with the date and the option. When a question would change a public release date, licensing or commercial terms, the product manager escalates it to the product owner and the entry stays "Pending product owner". The product manager sends the product owner a short summary of every batch.

**Consequences.** PD-001 is amended in part, not superseded: the product manager still writes the question and a recommendation first, and for business and use-case questions now also decides. The log keeps the same statuses.

**Follow-ups.** Product manager: decide the open entries under PD-074 and report the batch. Documentation: none in the wiki, which does not describe how decisions are made.

### PD-074 Product principle: generic by design

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | What rule governs how business behaviour enters the engines, so that one library serves many businesses and contexts? |
| Raised by | Product owner |
| Decision | Decided by the product owner, 2026-11-19, option 1 |

**The principle.** Generic by design. Every business behaviour is optional and configurable per host or tenant, with a safe default. Business logic enters through extension points (SPI interfaces, Spring beans, hooks), not as built-in behaviour. Nothing bank-specific is hard-coded. The core stays small, like Camunda's embeddable engine. Therefore: the same engines serve a bank, a fintech, an insurer or a public agency by configuration, and a customer need becomes a setting or an extension, never a fork.

**How it is applied.** Each rule is checked in design review and in the product manager's sprint review.

| # | Rule | Example |
|---|---|---|
| 1 | A behaviour that differs between businesses is a setting or an extension point, with the safe choice as its default: controls stay on and nothing is deleted | Decision log write mode: synchronous by default, asynchronous by setting (PD-075) |
| 2 | A setting that relaxes a control is off by default, logged when used and visible in the host's `/api/bpm/meta` settings | The emergency approval path (PD-012); tenant purge (PD-051) |
| 3 | Some guarantees are never settings: tenant isolation, append-only audit, determinism, no code in definitions, fail-closed guardrails, and the four-eyes rule itself, which only the PD-012 path relaxes | The FEEL error mode is configurable per model; a guardrail still fails closed in every mode (PD-066) |
| 4 | No business values in engine code: currencies, tiers, fee codes, reason codes, roles, languages, calendars and SLA periods come from definitions, configuration or host extensions. Examples, templates and seed data may use banking data; the engine core may not | SLA breaches are measured against each task definition's own deadline (PD-024) |
| 5 | Every setting has a default, a documented range, a test of the default and a test at each boundary. A setting with no named user is not added | Replay limits arrive with replay, with defaults (PD-018) |
| 6 | New capability goes to an extension point or an optional module before it goes into the core | Sealed audit manifests delivered through an extension point (PD-052) |

**Options considered**

1. Adopt the principle and apply it to every open and future entry (chosen). Consequence: one library for many contexts; each new setting costs a default, a range and tests; some decisions become "configurable, off by default" instead of a fixed behaviour.
2. Build behaviour for each customer into the engine as needs arrive. Consequence: faster first demos, then forks, a test matrix of customer variants and a core that grows with every engagement.

**Recommendation (product manager).** Option 1, with two kill assumptions added to the [roadmap](roadmap.md#kill-assumptions): K25, that the configuration surface stays testable, and K26, that safe defaults keep the newcomer path under 30 minutes, so genericity never makes the engines a toolkit only experts can start.

**Consequences.** The principle is added to the [vision](vision.md) and the [product design review](README.md), and becomes principle 13 on the wiki Principles page. The entries decided under PD-073 on 2026-11-19 apply it; each says whether the decision is configurable.

**Follow-ups.** Documentation: wiki Principles row 13. Architect: propose a requirement that every setting has a default, a range, tests and a row in `/api/bpm/meta`, and add "where is this configurable, and what is its default?" to the design review checklist. Maintainers (engineering): no business value in core code, checked in pull request review. Product manager: check rule 4 in every sprint review.

### PD-075 Minimal cockpit editing in M1, async decision log to M2

The async decision log half is superseded by [PD-122](#pd-122-no-decision-log-mode-may-lose-a-decision-asynchronous-writing-moves-out-of-10); the cockpit editing half stands.

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | How much cockpit editing fits M1 (15 Jan 2027) after the product owner chose "Both" in PD-013? The product manager's proposal (CK-F-43) waited for confirmation |
| Raised by | Product manager, follow-up of [PD-013](#pd-013-from-which-milestone-tr-ui-02-gates) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |

**Options considered**

1. Confirm the minimal editing proposed under PD-013 (CK-F-43): on a draft of an existing rule set, edit cells as plain text with the spreadsheet shorthand, add, copy, delete and move rows, and save with each error shown on its cell, through the existing draft import and validate endpoints. To hold 15 Jan 2027, move async decision log writing (RE-F-15) to M2 now, at the head of the M2 cut list. If the maintainers size CK-F-43 above 7 days, the decision deep link (CK-F-34) also moves to M2 (chosen). Consequence: "business staff change rules in the cockpit" is true in M1 without building the M2 grid early; the moved item was already first on the M1 cut list.
2. Keep everything in M1 and accept about one week of slip, to around 22 Jan 2027. Consequence: high-volume banks keep async logging from M1, but the public M1 date moves, which PD-073 keeps with the product owner.
3. Read-only cockpit in M1, with the spreadsheet round-trip as the only editing path. Consequence: contradicts the product owner's "Both" in PD-013.

**Recommendation and decision.** Option 1. Configurable under PD-074, in two ways. Editing in the cockpit follows the per-environment switch of [PD-036](#pd-036-source-of-truth-for-process-definitions): on by default, and a host that keeps production changes in Git turns cockpit authoring off. The decision log write mode becomes a host setting when RE-F-15 ships in M2: synchronous by default, which keeps the decision in the business transaction, and asynchronous for high-volume hosts.

**Consequences.** CK-F-43 is counted in M1 as a spec gap; RE-F-15 moves to M2 and heads the M2 cut list. M1 stays at 57 features and M2 goes from 65 to 66. The M1 cut list keeps the decision log filters beyond rule set and period, then the sentence readings fallback (PD-077). CK-F-10 (dense matrix, M2) builds on CK-F-43. Kill test: the week 2 M1 sessions (K3, K24) include one change made in the cockpit.

**Follow-ups.** Maintainers (engineering): size CK-F-43 before 7 Dec 2026; if above 7 days, CK-F-34 moves to M2 and the product manager records it. Architect: a `CKP-*` statement for CK-F-43 and the `TR-UI-02` milestone tag; the write-mode setting in the rule engine DESIGN.

### PD-076 Placement of the condition builder lens

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | PD-056 placed the nested And/Or condition builder lens (CK-F-45) at the head of the M3 cut list. Does it stay there, and how does it fit "one view at a time"? |
| Raised by | Product manager, follow-up of [PD-056](#pd-056-rule-management-ux-direction) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |

**Options considered**

1. Keep it in M3 as the first M3 cut. When it ships it is an optional lens that a host turns on by configuration, off by default. Before it is sized, the architect maps nested groups to the canonical decision table; a condition that cannot be expressed in the table is refused with a plain message, never stored in a second format (chosen). Consequence: the lens never displaces decided scope; authors who do not need it never see it.
2. Move it into Cockpit 0.2 with the dense matrix. Consequence: helps credit risk authors earlier, in the most loaded milestone, for an unsized widget.
3. Drop it to after 1.0 now. Consequence: frees M3, but loses the one tool for complex eligibility conditions if M3 has room.

**Recommendation and decision.** Option 1. Configurable: yes, off by default, so the default cockpit keeps one editor per job and the lens stays out of view unless a bank's authors need it.

**Consequences.** CK-F-45 stays M3, first cut, reworded as optional and off by default. No count changes.

**Follow-ups.** Architect: the mapping of nested And, Or and Not groups to table rows, before sizing.

### PD-077 Fallback for plain-language readings in M1

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | PD-056 proposed, without applying it: if the 8 Jan 2027 checkpoint fails, the M1 readings (CK-F-44) show the condition shorthand instead of sentences, and sentences arrive with CK-F-37 in M2. Is that the fallback? |
| Raised by | Product manager, follow-up of [PD-056](#pd-056-rule-management-ux-direction) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |

**Options considered**

1. Accept the fallback, and make the reading style a setting: `sentence` or `shorthand`, chosen by the host, with `sentence` as the default once sentences ship. Sentence patterns are a message catalogue per language, shared with the generated decision explanation ([PD-027](#pd-027-conflict-decision-explanation-in-m1)), that a host can override or extend. If the 8 Jan checkpoint fails, M1 ships the `shorthand` style only (chosen). Consequence: a defined, cheap fallback that keeps the dossier readable; banks with their own wording change the catalogue, not the code.
2. No fallback: sentences are protected in M1 and something else is cut. Consequence: protects the approver experience; takes days from items already decided.
3. Plan shorthand only for M1 and sentences for M2. Consequence: smaller M1, but weakens the approver story before the K24 test has run.

**Recommendation and decision.** Option 1. Configurable: yes, the style and the catalogue.

**Consequences.** CK-F-44 is reworded. The M1 cut list gains "CK-F-44 sentences fall back to shorthand" after the decision log filters. No count changes.

**Follow-ups.** Architect: the reading contract UX-API-01 returns both styles; the catalogue format, shared with RE-F-18. Documentation: the Vietnamese reviewer of PD-056 also reviews the shipped catalogue.

### PD-078 Cockpit home screen in Cockpit 0.1

The role-based default landing area is superseded by [PD-092](#pd-092-the-cockpit-opens-on-home-for-every-role): the cockpit opens on Home, whose content depends on the role. The host setting and the rule that a link always wins stand.

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | PD-056 makes the process canvas the cockpit home from 0.2. What does the cockpit open on in 0.1, when there are no processes, and later for a host that runs only the Rule Engine? |
| Raised by | Product manager, follow-up of [PD-056](#pd-056-rule-management-ux-direction) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |

**Options considered**

1. The landing area is a host setting. Its default follows what the host runs and what the user may do: an approver opens on the Changes queue (pending approvals), an author on Changes filtered to their own drafts and requests, an auditor or support user on Decisions, anyone else on the rule set list. From 0.2 the process canvas is the default only where a Process Engine host is registered. A link into a screen always wins over the landing area (chosen). Consequence: each person opens on the work that needs them; a Rule-Engine-only bank never lands on an empty canvas.
2. One fixed home for everyone: Changes in 0.1, the process canvas from 0.2. Consequence: simplest; auditors and Rule-Engine-only hosts open on a screen that is not theirs.
3. A dashboard home with counts. Consequence: contradicts PD-016, which keeps counts in queue headers.

**Recommendation and decision.** Option 1. Configurable: yes, a host setting read from `/api/bpm/meta`, with the role-based default above.

**Consequences.** CK-F-04 and CK-F-24 are reworded; no new feature and no count change. The cost is small, since the cockpit already reads host settings and permissions from `/api/bpm/meta` and `/api/bpm/me` (X-F-22) [ASSUMPTION, sized with CK-F-04].

**Follow-ups.** Architect: the setting in the cockpit SPEC and `/api/bpm/meta`. Maintainers (engineering): the landing rule in the cockpit shell.

### PD-079 Tenant resolution when the cockpit runs inside a host web app

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | The engine reads the tenant from a bearer token. When the cockpit runs inside a bank's own web application with a server-side login session there is no token. Where does the tenant come from? |
| Raised by | Architect, during the cockpit SPEC work |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1. The architect records it in ADR-0014 |

**Options considered**

1. A configurable resolver extension point with a session-principal default (chosen). The engine asks a tenant resolver bean. The default reads the tenant from the authenticated principal in the host's security context, which covers a server-side login session and a validated token alike; the attribute or claim name is a setting. A host can supply its own resolver, for example one that reads its user directory. The engine never takes the tenant from anything the browser sends, except the PD-037 switch, which is accepted only for a tenant in the user's allowed list. Consequence: one boundary for every login style; a little code for hosts with an unusual identity setup.
2. A trusted header set by the bank's gateway as the default. Consequence: simple for the bank's engineers, but a misconfigured gateway lets one tenant's operator see another tenant's data.
3. Bearer tokens only; an embedded cockpit with a session login is not supported. Consequence: no new work; excludes banks whose web apps use server-side sessions.

**Recommendation and decision.** Option 1. Configurable: yes, a resolver bean with a safe default. A trusted-header resolver is not shipped; a host that writes one owns that risk, and the documentation says so.

**Consequences.** X-F-22 is reworded (M1); no count change. Tenant isolation stays a guarantee that no setting relaxes (PD-074 rule 3).

**Follow-ups.** Architect: record the decision in [ADR-0014](../adr/0014-multi-host-cockpit-federation.md), the resolver interface and a test that a tenant in a request body or header is ignored when the resolver says otherwise. Maintainers: a security review of the default resolver. Documentation: the wiki Multi-Tenancy and Security page.

### PD-080 Second approver for retiring a live rule version by hand

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | [ADR-0025](../adr/0025-rule-set-version-retirement-and-effective-selection.md) lets one holder of `rules:approve` retire a live rule set version by hand, with a mandatory reason, an event and a history row. Retirement takes a decision table out of service, which touches four-eyes. Is a second approver required? |
| Raised by | Architect, ADR-0025 and `RLE-026` |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 3 |

**Options considered**

1. One approver with a reason, always (ADR-0025 as written). Consequence: the fastest way to stop a harmful rule; no bank can require a second person for it.
2. Four-eyes on every manual retirement, always. Consequence: the strongest control and the simplest claim; a new pending state and a second person on call exactly when a rule must stop quickly, and new engine and cockpit work in M1.
3. A host setting for the approval mode of manual retirement: `single` (one `rules:approve` holder with a mandatory reason, the ADR-0025 behaviour) or `four-eyes` (a second identity with `rules:approve`, never the requester, confirms the retirement; until then the version keeps serving). The default is `single`. The mode in force is shown in the host's `/api/bpm/meta` settings and recorded on every retirement event and history row. The `four-eyes` mode ships in M3, before the 1.0 API freeze (chosen). Consequence: M1 keeps the accepted ADR-0025 behaviour and its date; a bank whose policy treats taking a rule out of service as a change gets four-eyes by turning on one setting, without a fork.

**Recommendation and decision.** Option 3, under PD-074. Why `single` is the default:

- A retirement never creates a new outcome. It stops one, and the usual reason is to stop a harmful rule quickly; a second person on call would slow exactly that case.
- Nothing is deleted: a retired version stays readable for explanation and replay, and past-clock evaluation still selects it for its own period.
- The control that four-eyes protects, putting new behaviour live, is unchanged: every publication still needs a second identity.

PD-074 rule 2 (a setting that relaxes a control is off by default) does not apply, because `single` relaxes no existing control; `four-eyes` adds one. Rule 3 holds: the requester can never confirm their own retirement in `four-eyes` mode, as with `SELF_APPROVAL_FORBIDDEN` on publication.

**Separate from PD-012.** The emergency single-approver path of [PD-012](#pd-012-emergency-single-approver-path) relaxes four-eyes on publication and is off by default. This setting governs only manual retirement. Neither setting changes the other, and they have different names.

**Kill criterion.** The three compliance conversations of K6 in M1 also ask: would your bank require a second person to take a pricing or credit rule out of service? If two of three say yes, the default changes to `four-eyes` before 1.0, by a new entry, and the `single` mode stays available by setting.

**Consequences.** Feature RE-F-49 (`four-eyes` mode for manual retirement) is added in M3 as a spec gap and placed last on the M3 cut list; if it is cut, it arrives in 1.1 as an additive state and endpoint. RE-F-07 is reworded. M3 goes from 32 to 33 features, the total from 189 to 190, and cut candidates from 15 to 16. No date changes.

**Follow-ups for the architect.**

- [ADR-0025](../adr/0025-rule-set-version-retirement-and-effective-selection.md): decision 1 names the setting (proposed `lifecycle.retire-approval`, values `single` and `four-eyes`, default `single`) and states that the event and the history row record the mode. Option 2 of "Hand retirement" becomes the `four-eyes` mode of this setting rather than a rejected option. The consequence "if pilots ask for four-eyes on retire, it is added as a host setting by a new ADR" is replaced by a link to this entry, with the `four-eyes` mode in M3: a pending-retirement state, confirmation by a second `rules:approve` holder, `SELF_APPROVAL_FORBIDDEN` on the confirmation, the version serving until confirmed, a history row for the request and for the confirmation, and the mode in `/api/bpm/meta`. The ADR also states that the PD-012 path does not apply to retirement.
- `RLE-026`: the Given adds "`lifecycle.retire-approval` is `single`, the default"; the Then replaces "No second approver is needed (ADR-0025)" with "No second approver is needed in the default `single` mode (ADR-0025, PD-080); the event and the history row record the mode `single`".
- A new M3 statement for the `four-eyes` mode: a retire request leaves the version `PUBLISHED` and serving; the requester's confirmation is refused with `403 SELF_APPROVAL_FORBIDDEN`; a second holder's confirmation retires it with the same effects as `RLE-026`; a retire request with an empty reason is refused as today.
- The rule engine DESIGN and the wiki Rule Engine Configuration page (documentation) list the setting and its default.

## Decided: the first release

On 2026-11-19 the product owner set the first release: no branch protection on `main` (PD-081), a reliable, deployable first release reviewed by Fri 20 Nov 2026 and shipped by Sun 22 Nov 2026 (PD-082), a first BPMN and DMN subset in it (PD-084) and a target of full BPMN 2.0 and DMN for the same Sunday (PD-085). The product manager defined the release scope, the cut order and the readiness checklist under delegated authority (PD-073). The product owner decided the version label `0.1.0` (PD-083); the later labels follow (PD-087). PD-062 is superseded in part. The DMN TCK licence question raised by the conformance work is decided under delegated authority (PD-086).

```mermaid
flowchart LR
  A["Release scope frozen<br/>Thu 19 Nov"]:::host --> B["Readiness checklist met<br/>by Fri 20 Nov"]:::host
  B --> C{"Go or no-go review<br/>product owner, Fri 20 Nov"}:::external
  C -- "go" --> D["Tag and GitHub Release<br/>no later than Sun 22 Nov"]:::client
  C -- "no-go" --> E["Apply the cut order<br/>or the product owner sets a new date"]:::obs
  E --> C
  F["Conformance pass rates<br/>reported daily (PD-085)"]:::obs -. "informs, does not gate" .-> C
  classDef client fill:#E3F2FD,stroke:#1565C0,color:#16231F
  classDef host fill:#E8F5E9,stroke:#2E7D32,color:#16231F
  classDef external fill:#F3E5F5,stroke:#6A1B9A,color:#16231F
  classDef obs fill:#ECEFF1,stroke:#546E7A,color:#16231F
```

### PD-081 No branch protection on main; gates are advisory

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Is `main` protected so that a pull request cannot merge until every CI gate is green and a review is approved? |
| Raised by | Maintainers (engineering), release preparation |
| Decision | Decided by the product owner, 2026-11-19, option 2 |

**Options considered**

1. Turn on branch protection: required status checks for every CI job and one approving review. Consequence: a red gate cannot be merged by mistake; every merge waits for the slowest leg of the matrix, and a flaky leg blocks the release path until someone with admin rights intervenes.
2. No branch protection. Gates stay advisory; whoever merges checks by hand that every CI job is green at the head commit and that a reviewer other than the author approved (chosen). Consequence: merges stay fast in the release week; a red gate can reach `main` if the merger skips the check, so the check moves into the merge routine and the release review.

**Recommendation (product manager).** Either option keeps the definition of done; option 2 is acceptable for this week only if the manual check leaves evidence. Every merge comment links the green CI run at the merged head commit, and the release readiness checklist (PD-082) checks that every pull request in the release has that link.

**Kill criterion.** If a red gate reaches `main` twice before 1.0, the product manager brings option 1 back to the product owner.

**Consequences.** `CONTRIBUTING.md` and the pull request template say that the merger confirms green CI at the head commit and links the run. No setting changes on the repository.

**Follow-ups.** Maintainers (engineering): the merge routine and the template line. Product manager: the merged-with-green-CI item on the PD-082 checklist.

### PD-082 First release: reviewed by Fri 20 Nov, shipped by Sun 22 Nov 2026

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | When does the first public release ship, what is in it, and what must be true before it ships? |
| Raised by | Product owner |
| Decision | Decided by the product owner, 2026-11-19: the first release ships by the end of this week, Sun 22 Nov 2026, reliable and deployable; the release review takes place at the latest on Fri 20 Nov 2026, and the release ships right after the product owner accepts it. Scope, cut order and readiness checklist decided by the product manager under delegated authority (PD-073), 2026-11-19 |

**The product owner's words.** "The launch version must be out by the end of this week: highly reliable and deployable, like Camunda." Then: "The review for the launch is on Friday at the latest."

**What this release is.** A small, reliable, deployable first release of the Rule Engine with the host contract, the embedded cockpit, the Spring Boot starter and an example host that runs with Docker Compose, plus the first BPMN and DMN subset of PD-084. It is not Camunda parity: the Process Engine beyond the subset, the full cockpit of Cockpit 0.1 and the rest of M1 follow. The fuller M1 release stays on 15 Jan 2027 as `0.2.0` (PD-087). The label of this release is `0.1.0` (PD-083).

**Options considered**

1. Ship on Sun 22 Nov with the scope below and a go or no-go review by Fri 20 Nov (chosen). Consequence: a public, installable artifact two months earlier than M1; the scope is cut to what can be reviewed in two days.
2. Keep the first public release on 15 Jan 2027 (M1) and show a demo build this week. Consequence: no reliability risk to the public name; nothing an evaluator can install before January.

**Scope (product manager, delegated).** Only work that is merged or in review today, plus the PD-084 subset, is in. Everything else moves to `0.2.0` on 15 Jan 2027 (PD-087).

Committed: the release does not ship without these.

| Issue | What ships | Feature map |
|---|---|---|
| #1 (pull request #87) | Import a rule set from YAML, request publication, approval by a second person (self-approval refused through Java and REST), evaluation in the host transaction with the `first` hit policy, one decision log row per evaluation, tenant from the resolver only, idempotency keys on import and evaluate | RE-F-25 (YAML import only), RE-F-38, RE-F-01 (`first` only), RE-F-06, RE-F-11, RE-F-14, RE-F-20 (Java API and the lifecycle endpoints) |
| #4 (merged) | `/api/bpm/meta` and `/api/bpm/me`, role to permission mapping | X-F-22, X-F-06 (rules) |
| #133 | One permission seam for every engine endpoint; no-store and the tenant resolver always on. Merges before #87 | X-F-06 |
| #27 | `Cache-Control: no-store` on every engine answer, verified with #133 | CK-F-01 security headers, `TR-SEC-09` |
| #131 | Development tenant refused beside any other profile and for real tokens; safe example defaults | X-F-22 |
| #5 (pull request #17) | Embedded cockpit shell with host, tenant and user in the header, security headers, errors with code and `correlationId` | CK-F-01 (embedded only) |
| #21 | Maven `groupId` and package root `io.github.dhluong90.bpm` before the first artifact (PD-070) | |
| #6, #7, #8, #9, #116, #127 (merged) | Build skeleton and example host, licence and vulnerability gates with a bill of materials, spec-to-test gate, Java 21 and 25 with Spring Boot 4.x and 3.5.x, health check on 3.5 | X-F-01, X-F-12, X-F-13, X-F-02, X-F-03 |
| #26 (pull request #126) | Release build from a clean checkout with the cockpit bundle built from source and npm packages in the bill of materials | X-F-12 |
| New issue: Docker Compose example | The example host and PostgreSQL start with one command from a fresh clone | X-F-14 (deployable part) |
| New issue: release review and GitHub Release | The go or no-go review and the GitHub Release with artifacts, checksums, bill of materials and release notes | X-F-09, X-F-19 |

**Added to the committed scope, 2026-11-19 (product manager, delegated, on the product owner's feedback).** The product owner found the cockpit empty, with no menu, and the sign-in page unattractive. The release review is visual, so the cockpit navigation shell, a non-empty Home and a branded sign-in page for the example host are committed for the Fri 20 Nov review (#180). The shell follows the approved prototype (PD-056): Home, Rules, Approvals, and Decisions and Processes labelled Preview. Home shows only pending approvals and recent rule sets (PD-078). Decisions has no read API in 0.1.0, and logged decisions may hold personal data until masking arrives, so the Decisions area shows a one-line "comes in 0.2.0" empty state and no decision data. Sign-in stays the host's page; the cockpit library has no login of its own.

**Scope notes, 2026-11-19 (product manager, delegated).**
- The rule set and version lists, reject and field errors (#147, pull request #152, merged) are in 0.1.0. The cockpit's Home and Rules pages need them.
- Withdraw (#162) is not in 0.1.0 and ships in 0.2.0. The cockpit hides the action, and a requester asks an approver to reject instead.
- Display names on the version API (`createdByName`, `requestedByName`, `approvedByName`) are not in 0.1.0. Rows show the identity recorded in the audit trail. Display names come in 0.2.0 from a host extension point that resolves names when they are read, rather than from names copied into engine tables.

Pulled in by PD-084: in the release only if each meets the same readiness bar at the Fri 20 Nov review; otherwise cut in the order below.

| Issue | What ships | Feature map |
|---|---|---|
| #121 (extended to export), #20 | DMN 1.5 decision table import and export with a FEEL subset; anything outside the subset refused by name; regular expressions in FEEL run only with the time limit of #20 | RE-F-30 (subset), RE-F-04 |
| #111 with #46, #48, #63, #49 | BPMN 2.0 XML import of `startEvent`, `serviceTask`, `businessRuleTask`, `userTask`, `exclusiveGateway` and `endEvent`, and a process that runs them: a local service step, a rule decision, a human task completed through the API, one exclusive gateway | PE-F-41 (subset), PE-F-01, PE-F-02, PE-F-04, PE-F-07, PE-F-08 (local only), PE-F-09 |
| #42 | Cockpit editing of a draft rule table (cells and rows), saved as a draft that still needs a second approver | CK-F-43 |

Moves to `0.2.0` on 15 Jan 2027: #2, #3, #10, #11, #13, #18, #19, #22, #23, #24, #25, #28 to #41, #43, #44, #134 and CK-F-44. Process Engine features beyond the subset keep their M2 and M3 milestones.

**Cut order at the Fri 20 Nov review (product manager, delegated).** Applied in this order until every remaining item meets the checklist. The committed scope is never cut; a committed item that fails moves the date, which is the product owner's call.

1. The BPMN subset and the process that runs it (#111, #46, #48, #63, #49): ships later, or in the release as a preview module that is off by default and named so in the release notes.
2. Cockpit editing of a draft (#42): the release keeps import through the API.
3. DMN export (#121, export half): the release keeps DMN import.
4. DMN import (#121): the release keeps YAML import.

**Readiness checklist.** Every item is met, with linked evidence, before the Fri 20 Nov review.

- [ ] Every issue in the release is merged into `main` through a pull request approved by a reviewer other than the author.
- [ ] No BLOCKING finding from the architecture, security or QA reviews is open; each one closed with a test that fails without the fix. Every open SHOULD-FIX is listed in the release notes as a known limit.
- [ ] Each merged pull request links a green CI run at its head commit (PD-081), and the last run on `main` at the release commit is green on every leg: Java 21 and 25, Spring Boot 4.x, 4.0.x and 3.5.x, PostgreSQL 14 and 18.
- [ ] The spec-to-test gate, the licence gate and the vulnerability scan are green at the release commit; no high or critical finding.
- [ ] The package rename (#21) is merged before the `v0.1.0` tag, and the search for `com.horus` in the repository returns nothing (PD-070). The tag guard of the release workflow (#126) refuses the tag otherwise.
- [ ] The DMN extension namespace uses `v1` (#186) before the `v0.1.0` tag. Exported DMN files carry that namespace for good, so it cannot change after the first release.
- [ ] The release workflow builds from a clean checkout of the release commit; the cockpit bundle is built from source; the bill of materials lists the Java and npm packages; `shasum -c SHA256SUMS` verifies every artifact.
- [ ] From a fresh clone on a clean machine with Docker only, `docker compose up` reaches a first logged decision by following the README; done by someone other than the author, with the time and every deviation recorded.
- [ ] The security behaviour is shown by tests in CI: another tenant's rule set answers `404`; self-approval answers `403` through Java and REST; a reused idempotency key with another body answers `422`; no-store holds with the metadata endpoints switched off; the development tenant is refused beside a production profile; the container runs as a non-root user and holds no secret.
- [ ] The cockpit screens in the release are checked at 1440x900, with the primary action and its result visible without scrolling, and at 1440x1200, in one language.
- [ ] Every BPMN element and DMN feature outside the subset is refused at import with its name; the release notes list the supported subset.
- [ ] The README, Getting Started and release notes claim only what ships: "first BPMN and DMN subset", no conformance claim (`TR-STD-05`), unsupported features named as later, the forward-only migrations listed (X-F-09), and no compatibility promise before 1.0.
- [x] The version label is decided: `0.1.0` (PD-083, 2026-11-19).
- [ ] A recorded walkthrough of the release journey exists for the review.
- [ ] Cockpit draft editing is off unless the host turns it on (PD-094), and the release notes state its known limit.
- [x] The GitHub Release upload workflow (#153) is merged; it runs when the tag is pushed. The upload itself is done by Sun 22 Nov 2026: artifacts, `SHA256SUMS`, bill of materials and release notes attached to the release of the `v0.1.0` tag, the one project tag for 0.1.0 (PD-087, #163).
- [ ] The release notes call the Process Engine a preview (ADR-0027, process DESIGN 5.8): outside `dev`, imports stay drafts, activation is by the development auto-approve setting only, and there is no claim step.

**Assumption to test.** [ASSUMPTION] Pull requests #87, #17 and #126 and issues #133, #131 and #21 can all be reviewed and merged by Fri 20 Nov without a new BLOCKING finding. Cheap test: a merge-order check on Thu 19 Nov evening (#133, then #87, then #21, then #17 and #126) with the count of open findings; if more than two BLOCKING findings are open on Fri 20 Nov 08:00 ICT, the product manager tells the product owner before the review, not at it.

**Consequences.** The [roadmap](roadmap.md) adds the release on 22 Nov 2026 before M1; the [feature map](feature-map.md) marks the features in it; the README states the release scope. Maven Central waits for the namespace registration on the owner's account; the GitHub Release is the distribution channel for this release.

**Follow-ups.** Maintainers (engineering): the two new issues, the merge order and the release build. Security and QA: close or downgrade every open BLOCKING finding by Fri 20 Nov. Documentation: release notes, Getting Started and the wiki Roadmap page. Product manager: run the readiness review with the product owner.

### PD-083 Version label of the first release

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | The product owner called the first release "version 1.0". Is it published as 1.0 or as 0.1.0? |
| Raised by | Product manager |
| Decision | Decided by the product owner, 2026-11-19, option 1: the first release is `0.1.0` |

**Facts.** On this roadmap 1.0 means a frozen API with a deprecation policy (X-F-18) and every Must requirement green; most M1 Musts, for example masking, cache refresh across replicas and decision log search, are not in this release. Under semantic versioning a version below 1.0 makes no compatibility promise.

**Options considered**

1. Publish as `0.1.0`. Consequence: honest for the scope; breaking changes before 1.0 remain allowed; the 15 Jan 2027 release becomes 0.2 and 1.0 keeps its meaning (frozen API, May 2027). Evaluators may read 0.x as early.
2. Publish as `1.0.0`. Consequence: bank reviewers and dependency tools read it as production-ready with a stable API; every breaking change after it needs a new major version, so January and May become 2.0 and 3.0, or breaking changes are blocked for a year; the roadmap, the requirements tied to 1.0 and the public wiki must be renumbered; a later gap between the label and the content costs trust in the name.

**Recommendation (product manager).** Option 1, `0.1.0`, announced as "the first release". It keeps the reliability promise of PD-082 credible and keeps 1.0 for the frozen API.

**Decided, 2026-11-19.** The product owner: "0.1.0 is fine too." The first release is `0.1.0`. 1.0 keeps its meaning on the roadmap: a frozen API with a deprecation policy and every Must requirement green. The labels of the later releases follow in PD-087.

**Consequences if decided.** Option 1: no document changes beyond this release. Option 2: the product manager renumbers the roadmap and the feature map, and the architect re-states the 1.0 API freeze for the next major version.

### PD-084 First BPMN and DMN subset in the first release

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Does the first release include any BPMN or DMN support, which PD-057 staged after 1.0? |
| Raised by | Product owner |
| Decision | Decided by the product owner, 2026-11-19: the release reviewed on Fri 20 Nov includes a first BPMN and DMN subset. Supersedes in part the staging of PD-057 |

**The product owner's words.** "Put the whole code line, every ticket and the project on track to finish on schedule tomorrow. A first BPMN and DMN version."

**What is in the subset.**

- BPMN 2.0 XML import for a process made of `startEvent`, `serviceTask`, `businessRuleTask`, `userTask`, `exclusiveGateway` and `endEvent`.
- DMN 1.5 decision table import and export with a FEEL subset.
- Every other element or feature is refused at import with its name. Nothing is claimed beyond the subset.

**Options considered**

1. Pull the subset into the first release (chosen). Consequence: evaluators can bring a simple standard model on day one; the release carries two new import paths and a first Process Engine, which raises the delivery risk of PD-082; the cut order in PD-082 applies.
2. Keep PD-057 as staged: no BPMN or DMN before 1.0. Consequence: the smallest release; the "standard models in" message waits.

**What it supersedes.** PD-057 staged BPMN import in M3 (PE-F-41) and DMN import in M3 (RE-F-30), with the rest after 1.0. The subset of these two features moves to the first release; the rest of PD-057 stands, including no CMMN and no conformance claim before the suites pass (`TR-STD-05`).

**Consequences.** Issues #111, #46, #48, #49, #63, #121 and #20 are in the first release, subject to the PD-082 cut order; #20 comes with the FEEL work because a regular expression without a time limit is never shipped. The roadmap and the feature map say "first BPMN and DMN subset", never "BPMN 2.0 and DMN support". [Standards compliance](../architecture/standards-compliance.md) records the subset as an early stage.

**Follow-ups.** Architect: the subset boundary, the refusal list and its tests. Maintainers (engineering): extend #121 to export rather than open a second issue. Documentation: the supported subset page and the release notes.

### PD-085 Target: full BPMN 2.0 and DMN by Sun 22 Nov 2026

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | When is full BPMN 2.0 and DMN compliance targeted, and with what capacity? |
| Raised by | Product owner |
| Decision | Decided by the product owner, 2026-11-19: full BPMN 2.0 and DMN compliance is targeted for Sun 22 Nov 2026; more agents and teams are authorised. Supersedes the staging of PD-057 and the dates question of PD-062 |

**The product owner's words.** "The whole system, fully compliant with the standards, must be done on Sunday. If needed, add more agents and more teams."

**How it is stated.** A target, not a claim. Progress is measured by the DMN TCK and BPMN MIWG pass rates, plus the executable conformance suite, and reported daily. No document, release note or page says "BPMN 2.0 conformant" or "DMN conformant" until the suites of that level pass (`TR-STD-05` stays). Full compliance means what PD-057 defined: BPMN 2.0.2 process modelling and execution conformance and DMN 1.5 Conformance Level 3, each with a published deviation register.

**Options considered**

1. Target full compliance for Sun 22 Nov with added capacity, measured by pass rates (chosen). Consequence: the work runs in parallel streams now; the earlier estimate was about 60 engineer-weeks after 1.0 [ASSUMPTION], so the daily pass rates show quickly how far the target is from the evidence.
2. Keep PD-057 staging with dates set later (PD-062). Consequence: no change to the plan; the standards work waits for 1.0.

**Product manager's view.** Recorded as decided. Two conditions protect PD-082: the conformance streams do not gate the Fri 20 Nov review or the reliability checklist, and whatever passes on Sunday ships only behind the same checklist. Conformance is still not a moat; positioning keeps leading with governed change inside the host transaction.

**Consequences.** The architect's work breakdown becomes one issue per stream on the project board with the release set to the first release. The roadmap shows the standards track as a target for 22 Nov, with daily pass rates as its measure, and keeps the S1 to S3 stage content as the order of work. PD-062 is superseded for the dates; how each stage is announced is set at the review right after the first release.

**Architect's estimate for Sunday 18:00 (19 Nov, ranges, not commitments).** DMN TCK Level 2 about 75 percent of test cases (55 to 90); Level 3 about 40 percent (25 to 55); all 151 TCK models read (140 to 151); BPMN MIWG 18 of 22 models on all three checks (14 to 22); BPMN execution of the first stage's element groups in memory only, reported as the project's own scenarios, not an industry suite; persistence of the new elements not by Sunday. On this estimate Sunday shows BPMN modelling conformance close to complete and DMN at a measured partial score. It is not full compliance, and no document says it is.

**Effect on work in flight.** The conformance streams take most engineering capacity until Sunday. M1 work outside the first release pauses and keeps its release value, `0.2.0` on 15 Jan 2027: #2, #3, #10, #11, #13, #19, #22 to #25, #28 to #41, #43, #44 and #134. #18 (pull request #132) lands in the first release only if it merges with its definition of done met. Committed first-release work keeps review priority over stream pull requests (roadmap kill assumption K28).

**Follow-ups.** Architect: the stream breakdown, the conformance harness that produces the daily pass rates, and the amendment of ADR-0017 decision 3 (staging) to link this entry. QA: the daily report. Product manager: one issue per stream on the project board with the release set to the first release, and the roadmap update.

### PD-086 DMN TCK test cases as build-time test data

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | The DMN TCK is the measure for the PD-085 target, but it is not on the `TR-LIC-01` allow-list, so the licence gate would reject it. May its test cases be used as test data under the PD-053 rule, as the BPMN MIWG models are (PD-064)? |
| Raised by | Architect, conformance work breakdown |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |

**Facts.** The TCK repository root holds an Apache 2.0 licence file, while its README offers the test cases under a Creative Commons share-alike licence with attribution. The two statements disagree, so the stricter reading is applied.

**Options considered**

1. Allow the test cases as build-time test data only, on the stricter reading (chosen): fetched at build time at a pinned commit, the archive checked against a recorded SHA-256, never committed to this repository, never in any artifact, with attribution in the conformance module's README; the harness code is the project's own. Consequence: the DMN pass rates of PD-085 can be measured in CI; share-alike has nothing to attach to, because nothing derived from the test cases is distributed.
2. Refuse until the TCK maintainers clarify the licence. Consequence: no DMN evidence in CI; the PD-085 target cannot be measured, and any DMN claim rests on our own tests only.

**Recommendation and decision.** Option 1, written into the `TR-LIC-01` allow-list by name, on the PD-053 and PD-064 pattern. Like those entries, this concerns third-party material, not the project's own licence. Configurable: no.

**Kill criterion.** If the TCK maintainers state that the test cases may not be used in automated test runs, or if any test case file is found committed or inside an artifact, the CI job is turned off until the entry is revisited.

**Consequences.** The conformance CI job can run on `main` once the allow-list entry exists. Published results use the TCK results format and carry the attribution.

**Follow-ups.** Architect: add the DMN TCK test cases to `TR-LIC-01` in [requirements](requirements.md) and to the allow-list file in the build. QA: the pinned fetch, the hash check, a check that no TCK file is committed or packaged, and the attribution. Open, not decided here: the licence of the BPMN 2.0.2 schema files used to validate exports (the architect checks it; if it is not permissive, it comes back here).

### PD-087 Release labels after 0.1.0

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | With the first release labelled `0.1.0` (PD-083), the January release can no longer be called "Rule Engine 0.1, Cockpit 0.1", and "Cockpit 0.2" in March would clash with a project-wide 0.2. What are the labels of the next releases? |
| Raised by | Product manager, after PD-083 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1. The dates do not change; the product owner can overrule |

**Options considered**

1. One project-wide semantic version for every module, published together under one BOM (chosen): `0.1.0` on 22 Nov 2026, `0.2.0` on 15 Jan 2027 (the fuller Rule Engine and Cockpit release, milestone M1), `0.3.0` on 26 Mar 2027 (Process Engine with agent steps and the operations cockpit, milestone M2), `1.0.0` on 21 May 2027 (milestone M3: frozen API, every Must green). Consequence: one number tells an adopter which engine and cockpit versions work together; milestone names M1 to M3 stay as working names, and the module versions in their titles ("Rule Engine 0.1", "Cockpit 0.2") are no longer release labels.
2. Separate versions per module (Rule Engine, Process Engine, Cockpit). Consequence: modules could move at their own pace, but adopters need a compatibility table, and the first release already numbered all modules `0.1.0`.

**Recommendation and decision.** Option 1. The modules share one build, one BOM and one release workflow, so one version is the honest description. 1.0 keeps its meaning (PD-083).

**Consequences.** The roadmap and feature map name the releases `0.2.0`, `0.3.0` and `1.0.0` next to M1, M2 and M3. The project board's Release options are renamed: "Rule Engine 0.1 / Cockpit 0.1 (Jan)" to "0.2.0 (15 Jan)" and "Process Engine 0.1 / Cockpit 0.2 (Mar)" to "0.3.0 (26 Mar)"; renaming an option keeps every value already set. The GitHub milestones keep their titles until the maintainers rename them. The release tag is one project tag, `vX.Y.Z`, starting with `v0.1.0` (#163). PD-025 (independent module versions and per-module tags) is superseded.

**Follow-ups.** Maintainers (engineering): rename the two board options and, if wanted, the milestone titles. Documentation: the wiki Roadmap page uses the new labels.

### PD-088 `unique` and `collect` follow DMN 1.5

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | The v1 hit policies differ from DMN 1.5 in two places. Under `unique`, zero matches is an error (`RLE-002`), while DMN `U` returns null. Under `collect`, null outputs are dropped, while DMN `C` keeps them, so the output lists fall out of step with `matchedRuleIds`. Adopt DMN behaviour now, or keep v1 and record deviations? |
| Raised by | Architect and QA, review of pull request #132 (the `collect` point is a blocking QA finding) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1. Supersedes PD-008 in part |

**Options considered**

1. Adopt DMN 1.5 behaviour now, before 0.1.0 writes v1 behaviour into logged decisions (chosen). `unique` with zero matches is no match with null outputs, exactly as `first`: `DecisionResult.NoMatch` in Java, `matched: false` over REST, and a decision log row with outcome `OK` and `matched_rule_ids = []`; `unique` with several matches stays `UNIQUE_HIT_VIOLATION` (`422`, no partial outputs). `collect` keeps a null output as a null entry, so every output list has one entry per matched rule, in the order of `matchedRuleIds`. Aggregations follow DMN 1.5 over all matched rules, not distinct values: `count` counts every matched rule, nulls included; `sum`, `min` and `max` meeting a null value give `EVALUATION_ERROR` for v1 rule sets, which evaluate in `errorMode: strict` (PD-066), and null with a warning only for models in `errorMode: spec`; no match gives null for every output. Consequence: one behaviour for YAML and DMN tables; exported tables mean the same thing in other DMN engines; no logged decision ever carries the v1 behaviour.
2. Keep the v1 behaviour, record both differences in the deviation register and map them on export (`TR-STD-25`). Consequence: two behaviours to explain and test forever; replaying a 0.1.0 decision under a DMN table could differ; the `collect` lists stay out of step with the matched rules, which QA found misleading for auditors.

**Recommendation and decision.** Option 1, under PD-074 and PD-085: the product targets the standard, nothing is logged yet with either behaviour, and later the change would break replay of logged decisions. Not a setting: a hit policy has one meaning. A host that wants "no match is an error" adds a catch-all row or checks for no match.

**Consequences.** RE-F-01 is reworded. `RLE-002` changes: zero matches is no match with null outputs, logged as outcome `OK` with `matched_rule_ids = []`, so the decision log schema does not change; several matches are unchanged. `RLE-003` states the DMN 1.5 rules: null entries kept and aligned with `matchedRuleIds`; `count` includes nulls; a null under `sum`, `min` or `max` is `EVALUATION_ERROR` in strict mode; no match is `NoMatch` with null outputs, logged as outcome `OK` with `matched_rule_ids = []`, exactly as for `first`. Pull request #132 implements both before it merges. The deviation register gets no entry for either point.

**Follow-ups.** Architect: `RLE-002` and `RLE-003` in the rule engine SPEC (applied in this change), the error matrix (ADR-0010), and the `collect` aggregation rules, checked against DMN 1.5 sections 8.2.11, 10.3.2.10 and 10.3.4.4 and applied to `RLE-003` in this change. Maintainers (engineering): pull request #132 and its tests. Documentation: the wiki hit policy page.

### PD-089 A requester withdraws their own pending request

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Only a holder of `rules:approve` can reject a pending version (rule engine DESIGN 3.3). An author who holds only `rules:author` cannot take back their own publication request, and sees no action on it. Should the requester be able to withdraw it? |
| Raised by | Maintainers (engineering), review of the reject slice (pull request #152) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1 |

**Options considered**

1. The requester withdraws their own pending request with `rules:author`, as a separate action named withdraw (chosen). The version returns to `DRAFT`, nothing is published, the effective version is unchanged, and a history row and an event record the withdrawal with who and when; a reason is optional. Only the identity that requested publication may withdraw it. Consequence: an author fixes a mistake without asking an approver to reject it; four-eyes is untouched, because withdrawing publishes nothing; the audit trail keeps "the author took it back" apart from "an approver refused it".
2. Keep it approver-only: the author asks an approver to reject. Consequence: no new action; approvers spend time on requests the author already knows are wrong, and the log records a rejection that was really a withdrawal.

**Recommendation and decision.** Option 1. It is the common maker-checker pattern and it relaxes no control, so under PD-074 it is not a setting. Reject stays the approver's action, with a mandatory comment.

**Rules for the specification.**
- Withdraw is allowed only on a `PENDING_APPROVAL` version, only by its requester, and needs `rules:author`. Anyone else, an approver included, gets `403`; an approver uses reject.
- A withdrawn version is a `DRAFT` again: editable, and it can be requested again, which starts a new approval.
- Withdraw accepts an idempotency key like every mutation, and a stale `If-Match` gets the usual conflict.
- The cockpit shows Withdraw to the requester on their own pending version and never shows Approve to them.

**Consequences.** RE-F-35 moves from later to M1 as a spec gap (feature map M1 from 57 to 58, later from 13 to 12). It reaches 0.1.0 only if it meets the readiness bar. Otherwise it ships in 0.2.0. It is not on any cut list.

**Follow-ups.** Architect: a new SPEC statement for withdraw, the state transition `PENDING_APPROVAL` to `DRAFT` in DESIGN 3.3, the endpoint `:withdraw` in `openapi.yaml`, and the event and history row. Maintainers (engineering): an issue for the withdraw action, separate from reject in pull request #152. Documentation: the wiki approval how-to.

**Applied, 2026-11-19 (pull request #161).** `RLE-046` specifies withdraw as decided above. The same change also refuses a requester's reject of their own request with `403 SELF_APPROVAL_FORBIDDEN`, with a detail pointing to `:withdraw` (`RLE-025`). This reverses the earlier design answer (rule engine DESIGN Q5), which allowed self-reject. The product manager accepts the reversal under this entry. With withdraw available, a self-reject would record an author taking a request back as an approver's refusal, which is the audit confusion this decision removes. Reject therefore stays the action of a second person, like approve. A requester who holds `rules:approve` but not `rules:author` cannot take their own request back and asks another approver to reject it, an accepted edge case.

### PD-090 Property tests without jqwik

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | jqwik is the property-testing library on the PD-053 allow-list. Version 1.10.2 ships a notice that restricts how the library may be used. Does the project keep it? |
| Raised by | Maintainers (engineering) |
| Decision | Decided by the product owner, 2026-11-19, option 1. Supersedes the jqwik allowance of PD-053 |

**Options considered**

1. Remove jqwik and add no other property-testing library (chosen). Property tests are written in plain JUnit 5 with a small seeded generator kept in the project's test sources. Consequence: the notice is respected, and one test-scope dependency fewer is on the allow-list. The project now maintains its own generators, shrinking and seed reporting, so a failure must print its seed and be reproducible from it.
2. Replace jqwik with another property-testing library. Consequence: less code to maintain; a new dependency to review under `TR-LIC-01`, and test changes all the same.
3. Keep jqwik at a version before the notice. Consequence: no test changes now; the project stays pinned to an old release.

**Consequences.** Every property test keeps its specification id in its name and its coverage (`TR-QA-01`); only the generator changes. Each run uses a recorded seed, and a failing case prints it. The PD-053 allow-list keeps the JUnit Jupiter API and JMH. Nothing that ships changes.

**Follow-ups.** Maintainers (engineering): the removal and the in-house generator. Architect: remove jqwik from `TR-LIC-01` in [requirements](requirements.md), the allow-list in the build and the test plans that name it. Documentation: wiki pages that mention jqwik.

### PD-091 No tag ruleset or immutable releases for now

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | Should release tags (`v*`) be protected by a repository ruleset, and should published GitHub Releases be made immutable? |
| Raised by | Security review of the release workflow |
| Decision | Decided by the product owner, 2026-11-19, option 2. Revisitable |

**The product owner's words.** "Not needed for now; team velocity and self-operation come first."

**Options considered**

1. A tag ruleset for `v*` (only the release workflow or named maintainers may create release tags) and immutable releases. Consequence: a release tag and its assets cannot be created or replaced by mistake; every release needs an admin-configured path, which slows the team in the release week.
2. Neither, for now (chosen). Consequence: the team tags and publishes on its own; the protection rests on the release workflow's checks and on the rule below, not on repository settings.

**Residual risk (security review).** Anyone with write access can push a `v*` tag and publish a Release, and the assets of a published Release can be replaced.

**Mitigations, in place once #166 and #168 merge, before the `v0.1.0` tag.**
- The tag guard of the release workflow (#166) refuses a tag that is not on `main`, is not of the form `vX.Y.Z`, does not match every module's version, or builds a group id other than `io.github.dhluong90.bpm`.
- Verification before publishing (#168): the publishing job checks the checksums and the build information before the Release is published; the bill of materials is validated earlier, by the release build.
- A bad release is fixed with a new patch release (`v0.1.1`); a published tag is never moved, deleted and re-created, and published assets are never replaced.

**Revisit when** any of these happens: an outside contributor gets write access; a tag or Release asset is created or changed outside the release workflow; or an adopter or bank review asks for tamper-evident releases. The product manager then brings option 1 back to the product owner. Same pattern as PD-081 for branch protection.

**Follow-ups.** Maintainers (engineering): the "never re-tag, release a patch" rule in `CONTRIBUTING.md` and the release runbook. Security: confirm the guard and the verification cover the risk above at the Fri 20 Nov review.

### PD-092 The cockpit opens on Home for every role

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | PD-078 and `CKP-031` open the cockpit on a different area per role (approvers on Changes, authors on their own requests, auditors on Decisions). The cockpit shell of 0.1.0 (#180) adds a Home page, and Decisions is a preview without data in 0.1.0. Which area does the cockpit open on by default? |
| Raised by | Architect, review of the cockpit shell (pull request #183) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1. Supersedes the default of PD-078 |

**Options considered**

1. Home for every role, with Home's content depending on the role (chosen). An approver sees the requests waiting for them first, an author their own drafts and requests, and anyone else the recently changed rule sets. A user whose permissions show nothing sees one line saying so, never a blank page. The host setting stays: `cockpit.landing` is `home` by default, or `rules` or `approvals`; `decisions` becomes a value from 0.2.0, when Decisions has data. A link into a screen always wins. Consequence: one start page to explain and demo; each role still sees its own work first; no one lands on an empty Decisions preview in 0.1.0.
2. Keep the role-based landing of PD-078 and add Home to the menu only. Consequence: no specification change; an auditor would land on the Decisions preview, which has no data in 0.1.0, which is the "empty cockpit" the product owner rejected.

**Recommendation and decision.** Option 1. It answers the product owner's feedback that the cockpit looked empty, keeps "each person opens on the work that needs them" through Home's content, and stays within PD-016, because counts appear only in card headers.

**Consequences.** `CKP-031` changes: the default is `home`, the `by-role` value is retired, and the cases test Home's content per role, including a user with no rule permission. The cockpit DESIGN menu list in section 3 is Home, Rules, Approvals, Decisions (Preview) and Processes (Preview, shown only when a Process Engine host is registered). CK-F-04 is reworded.

**Follow-ups.** Architect: `CKP-031`, the `cockpit.landing` values in `/api/bpm/meta`, and the DESIGN section 3 menu list. Maintainers (engineering): pull request #183. Documentation: the wiki cockpit page.

### PD-093 Cockpit menu for authors and two changes to the approved prototype

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | The designer's critique of the cockpit shell (#183, styleguide #182) asks for three changes. (a) Should an author see the whole menu, or only the items their permissions use? (b) Remove the background grid from the page ground and keep it on diagram canvases only? (c) Write card titles in sentence case instead of upper-case letter-spaced labels? Changes (b) and (c) depart from the approved prototype of PD-056 |
| Raised by | Designer, review of pull request #183 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19: (a) option 1, (b) accepted, (c) accepted |

**(a) Menu for authors. Options considered**

1. An author sees all five items: Home, Rules, Approvals (their own requests, with Withdraw), and the Preview group, Decisions and Processes (chosen). The Preview pages carry no data in 0.1.0, so showing them reveals nothing. The rule "hidden, never disabled" stays for areas that hold data the user may not read: from 0.2.0, Decisions is shown only to users who may read the decision log. Processes appears only when a Process Engine host is registered. A user with no rule permission sees Home only, with one line saying there is nothing for their role. Consequence: authors and approvers see the same menu, so the product reads the same in every demo. Every visible item has a reason to be opened.
2. Hide every item the user's permissions do not use. Consequence: an author's menu has three items and an approver's five, so the menu changes between screens in the review video, and the author never discovers the previews.

**(b) No grid on the page ground: accepted.** The grid stays on diagram canvases, where it helps placement. Behind cards and the sign-in form it made the screens read as a developer tool, which is what the product owner reacted to. This changes the prototype's page background only; tokens and colours are unchanged.

**(c) Sentence-case card titles: accepted.** Upper-case, letter-spaced labels are hard to read in Vietnamese (`CHỜ PHÊ DUYỆT`), and one language at a time must read equally well in both (PD-026, PD-056).

**Also confirmed.** A single count badge on the Approvals menu item (the requests this user can review) is allowed. It is the count of the user's own queue, consistent with PD-016, which keeps counts with their queue and rules out a strip of counts.

**Consequences.** The styleguide (#182) and the cockpit shell (#183) follow (a) to (c). The UX design document records (b) and (c) as changes to the approved prototype. Configurable: no.

**Follow-ups.** Designer: the styleguide menu rule matches (a). Maintainers (engineering): #183. Architect: the cockpit DESIGN section 3 menu list, with the PD-092 changes.

### PD-094 Cockpit draft editing is off by default in 0.1.0

From 0.2.0 the default is on again: superseded by [PD-095](#pd-095-cockpit-draft-editing-on-by-default-again-in-020). The 0.1.0 default and release note stand for 0.1.0.

| Field | Value |
|---|---|
| Date | 2026-11-19 |
| Question | In 0.1.0 the cockpit draft editor (#146) creates a new draft version on every save. Saving a draft in place arrives with #165. Today the cockpit treats a missing `authoring.cockpit-drafts` setting as on. What is the release default? |
| Raised by | Delivery lead, pre-tag gates of 0.1.0 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1. Changes the default of PD-036 and PD-075 for 0.1.0 only |

**Options considered**

1. Off by default; each host turns it on with `authoring.cockpit-drafts: true` (chosen). Consequence: no adopter gets a growing list of draft versions without choosing it. The example host turns it on, so the demo and the review still show editing. The release notes state the limit.
2. Show the editor only under the `dev` profile. Consequence: safe, but a bank cannot try editing in a test environment, and a profile check would decide product behaviour instead of a host setting, which goes against PD-074.
3. On by default, with "each save creates a new draft version" as a known limit. Consequence: the fewest changes, but every adopter gets the limit by default, and approvers see several draft versions for one change.

**Recommendation and decision.** Option 1, under PD-074: a behaviour with a known limit is off until the host chooses it, like the Process Engine preview. Import of a rule set document, approvals and simulation stay available whatever the setting, as rule engine DESIGN section 4.4 already says.

**Release note line.** "Cockpit draft editing is off by default. Turn it on with `authoring.cockpit-drafts: true`. In 0.1.0 each save creates a new draft version; saving a draft in place comes in 0.2.0."

**Revisit.** When #165 (replace a draft) ships, the default returns to on, as PD-036 decided, by a new entry in 0.2.0.

**Consequences.**
- **Cockpit:** a missing setting means off.
- **Example host:** sets the setting to on, so the demo shows editing.
- **Rule engine DESIGN section 4.4:** the default is `false` for 0.1.0.
- **Import button:** the cockpit's "Import rule set" action depends on `rules:author` only, not on this setting.

**Follow-ups.** Maintainers (engineering): the cockpit default, the example host setting and the import action. Architect: DESIGN section 4.4. Documentation: the release notes and the wiki Rule Engine Configuration page.

### PD-095 Cockpit draft editing on by default again in 0.2.0

| Field | Value |
|---|---|
| Date | 2026-11-19 (decided ahead; applies when #165 merges, after the `v0.1.0` tag) |
| Question | PD-094 turned cockpit draft editing off by default in 0.1.0, because each save created a new draft version. #165 (pull request #234) lets an author replace their draft in place, and the engine now enforces `authoring.cockpit-drafts`. Should the default go back to on in 0.2.0? |
| Raised by | Product manager, the revisit named in PD-094 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-19, option 1. Supersedes PD-094 from 0.2.0. Returns to the default of PD-036 and PD-075 |

**Options considered**

1. On by default from 0.2.0 (chosen). A host that keeps production rule changes in Git sets `authoring.cockpit-drafts: false` per environment, as PD-036 intended. Consequence: business users edit a draft in place in the cockpit out of the box. Every change still needs a second approver before it takes effect, so four-eyes is untouched. The engine refuses editing with `403 DRAFT_AUTHORING_DISABLED` where the host turns it off.
2. Keep it off by default. Consequence: safest for Git-driven banks. Every evaluator must find and set one more setting before the cockpit's main business feature works, against the newcomer target (K26).

**Recommendation and decision.** Option 1. The reason for PD-094 was the known limit, which #165 removes. Turning editing on adds no new way to publish, so under PD-074 rule 2 it relaxes no control: approvals, the decision log and the audit trail are unchanged.

**Condition.** This applies only when #165 merges with its definition of done, including the replace-in-place and diff specification statements (proposed as `RLE-047` and `RLE-048`). If #165 slips out of 0.2.0, the 0.1.0 default stays, and this entry is superseded.

**Release note line (0.2.0).** "Cockpit draft editing is on by default again, and a save now replaces your draft instead of creating a new version. Hosts that keep production rule changes in Git set `authoring.cockpit-drafts: false` per environment. Upgrade note: a host on 0.1.0 that relied on the off default and wants to keep editing off must now set the setting explicitly."

**Consequences.**
- **Cockpit:** a missing setting means on again (the reverse of the PD-094 change in `cockpitDraftsOn`).
- **Rule engine DESIGN section 4.4:** the default is `true` again.
- **Example host:** the explicit setting can stay, so the demo does not depend on the default.
- **Wiki Rule Engine Configuration page:** names the default and the upgrade note.

**Follow-ups.** Maintainers (engineering): the cockpit default and its tests, with or right after #234. Architect: DESIGN section 4.4 and the two specification statements. Documentation: the 0.2.0 release notes, the upgrade note and the wiki page.

### PD-096 The approver differs from everyone who made the change

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Under four-eyes, must the approver of a process definition differ only from the requester (process SPEC `PRE-019`, ADR-0012), or from every identity that made the version: the importer, every editor of the draft and the requester (open question 11.2 of #47)? |
| Raised by | Maintainers (engineering), pull request #264 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1, with a host setting whose relaxed value is off by default |

**Context.** In the Rule Engine the approver already differs from the importer and the requester, and only the author may replace a draft. The case of "a second author edits, then approves" therefore cannot arise there. Process definitions will be editable by several people once draft editing and the modeller arrive, so the hole would open there unless the rule names every maker.

**Options considered**

1. The approver differs from every maker of the version: the identity that imported or created it, every identity that edited the draft, and the requester (chosen). Consequence: no one approves a change they shaped, whatever path they used. The engine keeps the set of makers on the version from its history rows, so the check is one lookup. A small team with few approvers may need a second approver more often.
2. The approver differs only from the requester. Consequence: simplest, as written today. Someone who edited a draft and then let a colleague request publication could approve their own work.

**Configuration (PD-074).** Setting `lifecycle.approver-must-differ-from`, shared by both engines:
- `makers` (the default): the approver differs from the importer or creator, every editor and the requester.
- `requester`: the approver differs from the requester only. This relaxes a control, so it is never the default. It is reported in `/api/bpm/meta`, logged at WARN at start-up, and recorded on every approval history row.

The requester can never approve under either value. The refusal is `403 SELF_APPROVAL_FORBIDDEN`, with a detail that names why the caller may not approve.

**Consequences.**
- **Process Engine:** `PRE-019` changes from "the requester cannot approve" to "no maker of the version can approve", with a case for an editor who did not request. Until draft editing exists, the makers are the importer and the requester. #264 adds the importer to the check, which is a small change.
- **Rule Engine:** the behaviour is unchanged. Its makers are the importer, the author and the requester, which `RLE-009` already covers. The setting applies to it too, with the same default.

**Follow-ups.** Architect: `PRE-019`, ADR-0012 (the answer to 11.2), both engines' DESIGN configuration tables and the `/meta` setting.

**Narrowed by the architect, 2026-11-20 (pull request #272), accepted.** The setting affects the Process Engine only. The Rule Engine always applies `makers`. Its database constraint (migration V2) refuses approval by the author. In the Rule Engine the value `requester` would let an author approve their own content, which is a guarantee there, not a business choice (PD-074). The Rule Engine reports `makers` in `/api/bpm/meta` and ignores the setting. Maintainers (engineering): #264, including the importer in the check. QA: the editor case once draft editing lands.

### PD-097 Process definitions follow the Rule Engine: withdraw, not self-reject

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | In #47 a requester may reject their own request for a process definition. The Rule Engine refuses that and offers withdraw instead (PD-089, `RLE-025`, `RLE-046`). Should the engines behave the same? |
| Raised by | Maintainers (engineering), pull request #264 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Align with the Rule Engine (chosen). A requester's reject of their own request is refused with `403 SELF_APPROVAL_FORBIDDEN`, with a detail pointing to withdraw. Withdraw (`processes:author`, the requester only) returns the version to draft, publishes nothing, and writes its own history row and event. Consequence: one governance model across both engines, one approvals screen in the cockpit, and an audit trail that keeps "the author took it back" apart from "an approver refused it".
2. Keep self-reject for processes. Consequence: no new action, but the two engines answer the same request differently, and a bank's auditor reads a rejection that was really a withdrawal.

**Configuration.** None. Withdraw gives the requester the same outcome as a self-reject, so there is no business choice to configure. Under PD-074, one action has one meaning in both engines.

**Timing.** #264 refuses self-reject now. Process withdraw is a separate issue for 0.3.0, the release in which process definition approval ships to adopters. Until then a requester asks an approver to reject, as in the Rule Engine of 0.1.0.

**Follow-ups.** Architect: process DESIGN 3.2 (the reject guard and the withdraw transition) and a `PRE` statement for withdraw. Maintainers (engineering): #264 (reject guard) and the withdraw issue. Documentation: the wiki Process Engine API page.

### PD-098 Reference FEEL engine as a test-only oracle

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Pull request #252 checks the project's own FEEL semantics against a reference implementation, `org.camunda.feel:feel-engine` 1.22.1, in test scope only (ADR-0019 decision 5, `RLE-021`). May it and its runtime be named on the `TR-LIC-01` allow-list? |
| Raised by | Architect, pull request #252 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Facts.** `feel-engine` 1.22.1 is Apache 2.0. Its runtime dependencies, from its published POM, are:
- `scala-library` (Apache 2.0);
- `fastparse` 3.1.1 and its `sourcecode` and `geny` dependencies (MIT);
- `jackson-module-scala` and `java-uuid-generator` (Apache 2.0);
- `slf4j-api` (MIT);
- the Jackson 2 libraries that `jackson-module-scala` brings in: `jackson-databind` and `jackson-core` (Apache 2.0), test scope only;
- `com.thoughtworks.paranamer:paranamer` 2.8.3 (BSD-3-Clause), also brought in by `jackson-module-scala`, test scope only.

`jackson-annotations` is not a test-only entry. It is already a compile dependency of `rule-engine-core` through Jackson 3 (`tools.jackson` databind 3.1.7 uses `com.fasterxml.jackson.core:jackson-annotations` 2.21), and the oracle's copy resolves to that same artifact.

The versions are the ones resolved in the build, recorded in the build's allow-list file, so an unannounced version change fails the licence check. Some of them come from the Spring Boot BOM rather than the `feel-engine` POM, for example `slf4j-api` 2.0.20 and `jackson-module-scala` 2.21.7. Corrected on 2026-11-20 from the resolved dependency tree of #252. The enforcer bans every `org.camunda.feel` and `org.scala-lang` artifact outside test scope, and ArchUnit keeps the oracle out of engine code.

**Options considered**

1. Allow it by name, in test scope only (chosen). Consequence: FEEL behaviour is checked against an independent implementation on generated cases, which catches mistakes our own tests share with our own code. Nothing reaches adopters.
2. Do without an oracle. Consequence: the FEEL semantics rest on our own tests and the TCK cases only.

**Recommendation and decision.** Option 1, on the PD-053 pattern: every licence is permissive, and naming the entries keeps the list reviewable. This concerns third-party test material, not the project's own licence.

**Kill criterion.** If the licence check finds any of these artifacts in a shipped module, or a non-permissive licence appears in their dependency tree on an upgrade, the entry is withdrawn until it is reviewed again.

**Consequences.** `TR-LIC-01` names the oracle and its runtime, in test scope only (applied in this change). The architect notes in #252 that the test classpath now carries a second Jackson major, through `jackson-module-scala`. The Jackson 3 coexistence test (PD-071) covers the engine cores, not this test-only path.

**Follow-ups.** Maintainers (engineering): the allow-list file in the build, and a test that the release bill of materials lists none of these artifacts. Architect: confirm the dependency tree in #252 matches the list.

### PD-099 Inputs are not masked unless declared or set by the host

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Masking (#24, pull request #255) stores an input marked `mask: true` as a keyed fingerprint. Should inputs that are not declared `mask` be masked by default too? |
| Raised by | Architect, pull request #255 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Not masked by default; the host or a tenant can mask every undeclared input with `decision-log.mask-default: true` (chosen). An input declared `mask: true` is always masked, and `mask: false` always opts out. Consequence: auditors and support staff read amounts, tiers and dates in plain form, which the explanations and replays need. A bank that treats every input as sensitive turns one setting on per host or tenant, without a fork.
2. Mask every input by default. Consequence: the safest default for personal data, but most decision inputs (amounts, product codes, tiers) are not personal data. Explanations, decision search by value and the cockpit's decision page would show fingerprints everywhere, and authors would mark most inputs `mask: false` to undo it.

**Recommendation and decision.** Option 1, as the architect recommends. Masking a declared field is a guarantee and is never a setting: a rule set that masks an input in a tenant without a key fails closed (`MASKING_KEY_MISSING`), and start-up stops (`RLE-035`). What to treat as sensitive is a business choice per bank, so it is a setting (PD-074).

**Guidance.** The authoring guide tells authors to mark every input that holds personal data, such as national ids, names, account numbers and contact details, with `mask: true`. The example rule sets do the same. The `/api/bpm/meta` settings show the masking default in force for the tenant.

**Residual risk (security review 5979268169).** The default complies with PD-074. The decision log is append-only, though, so one input holding personal data that an author forgot to mark leaves data that can never be erased. That conflicts with erasure duties under GDPR and Vietnam's Decree 13. A kill criterion that waits for a pilot review acts too late.

**Required mitigations, before the first pilot on real data or 0.2.0, whichever comes first.**
1. **Publish-time warning.** An undeclared input whose name matches a configurable list of personal-data patterns (by default, names such as national id, passport, phone, email, address, date of birth and account number, in English and Vietnamese) gets a warning on the import and on the publication request. The approver sees the warning in the change.
2. **Strict mode.** With the setting `decision-log.require-explicit-mask: true`, per host and tenant, every input must declare `mask: true` or `mask: false`. An undeclared input is a publish error that names the input. It is off by default, because it adds a control rather than relaxing one, and a bank turns it on for production.
3. **Masking in the diff.** The version diff shows each input's masking status and marks any change to it, so an approver sees "national id: masked to not masked" before approving.
4. **Masking default changes are visible.** A change of `decision-log.mask-default` for a host or a tenant is logged at start-up with the old and new value, and the value in force is shown in `/api/bpm/meta`.

**Kill criterion.** If, even with these, a pilot bank finds unmasked personal data in the decision log, strict mode becomes the default outside `dev`, by a new entry.

**Follow-ups.** Maintainers (engineering): #255 as built, and the four mitigations in one issue ("Rule Engine: Guard Against Unmasked Personal Data"). Documentation: the authoring guide and the wiki Rule Engine Configuration page (the setting and its per-tenant override). Architect: the setting in DESIGN section 4.4.

### PD-100 Container images are not on the licence allow-list

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | `TR-LIC-01` names the test-scope libraries, but not the container images that only tests use (PostgreSQL, PgBouncer and the Playwright image). Do test images belong on that list? |
| Raised by | Architect, review of pull request #265 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 2 |

**Facts.** The main software in each test image is under a permissive licence: PostgreSQL under the PostgreSQL License, PgBouncer under ISC, and Playwright under Apache 2.0. Each image also carries an operating system userland with many packages under mixed licences, including GPL. Tests run these images as separate processes; nothing from them is linked into or shipped with an artifact.

**Options considered**

1. List each test image with its licence. Consequence: the list looks complete, but one licence per image misstates what an image contains. Keeping it right would need a per-image package licence scan for something that never ships.
2. Keep images outside the allow-list, which covers libraries on a classpath or in a bundle (chosen). Consequence: one sentence in `TR-LIC-01` says where images are covered:
   - test-only images are never shipped and are to be pinned by digest (#288);
   - the example host image is covered by the image-scan gate and its bill of materials;
   - third-party images that a deployment file references, such as PostgreSQL in the Compose file, are named in the release notes with their licence.

**Recommendation and decision.** Option 2. `TR-LIC-01` protects what reaches an adopter's service. A test image never does, and a deployment image is the adopter's own choice, which the release notes make visible. This concerns third-party material, not the project's own licence.

**Status, 2026-11-20.** Not every test image is pinned yet. On `main` the PostgreSQL test containers use a tag, and so does PgBouncer in #265. The Playwright image of CI and the PostgreSQL image of the Compose file are already pinned by digest. #288 pins the rest.

**Follow-ups.** Documentation: the release notes name the PostgreSQL image of the Compose file and its licence. Maintainers (engineering): pin every test image by digest (#288), and keep new ones pinned.

### PD-101 Retiring the last version in effect needs an explicit confirmation

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | In the default `single` retirement mode (PD-080), may one approver retire the last version in effect and leave a rule set with no version to decide with? |
| Raised by | Security review of pull request #269 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 3, with a host setting |

**Context.** One approver may retire a live version because the usual reason is to stop a harmful rule quickly (PD-080). When the version is the last one in effect, every evaluation of that rule set fails until a new version is approved. That is a fail-closed outage for the host, not a silent wrong decision.

**"Last version in effect", defined.** A retirement leaves no version in effect when no other approved version is in effect at the instant of the retirement. A version approved with a future effective date does not close the gap. If v1 is in effect and v2 takes effect on 1 December, retiring v1 today leaves no version in effect until then, so the rule applies. The refusal detail names when the next version takes effect, if one is scheduled.

**Options considered**

1. Refuse to retire the last version. Consequence: no outage by mistake, but a harmful rule cannot be stopped until a replacement is approved, which is exactly the emergency single mode exists for.
2. Require four-eyes in that case only. Consequence: safer, but a second approver must be on call at the moment the rule must stop.
3. Allow it in `single` mode only with an explicit confirmation (chosen). The request carries `confirmNoVersionInEffect: true` and a reason. Without the confirmation the request is refused with `409 LAST_VERSION_IN_EFFECT`, and the detail names the rule set and what will stop working. The cockpit shows, before the click: "No version of card-fee will be in effect. Evaluations will fail until a new version is approved." The retirement event and the history row record that no version remains in effect.

**Configuration (PD-074).** Setting `lifecycle.retire-last-version`, shared by both engines:
- `confirm` (the default): option 3.
- `four-eyes`: option 2.
- `refuse`: option 1.

The value in force is shown in `/api/bpm/meta`. In the `four-eyes` retirement mode of PD-080, a second approver is needed anyway.

**Until four-eyes retirement ships.** Four-eyes retirement is RE-F-49 (M3, last on the M3 cut list, to 1.1 if cut). Until it ships, a host that sets `four-eyes` in `lifecycle.retire-last-version` or in `lifecycle.retire-approval` fails at start-up with a message that names the setting. A bank cannot set a control that does nothing.

**Recommendation and decision.** Option 3 by default. It keeps the emergency stop, which is the purpose of single mode. It makes the outage a deliberate, recorded choice, not an accident. A bank that prefers to never stop a rule set without a replacement sets `refuse` or `four-eyes`.

**Follow-ups.** Architect: `RLE-026` (a last-version case with and without the confirmation), DESIGN 3.3, the error code and the `/meta` setting. Maintainers (engineering): #269. Cockpit: the warning in the retire dialog.

### PD-102 Process definitions follow the Rule Engine's retirement rules

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Retiring an active process definition is a one-person action in #264. Should it need four-eyes, or follow the Rule Engine's `single` mode? |
| Raised by | Security review of pull request #264 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Follow the Rule Engine: the shared setting `lifecycle.retire-approval` (PD-080), `single` by default and `four-eyes` by setting, together with PD-101 for the last active version (chosen). Consequence: one governance model across both engines. Retiring a definition stops new starts and never stops running instances, which stay on their version. So one person can stop a bad flow quickly without breaking work in progress.
2. Always four-eyes for process definitions. Consequence: stronger, but different from rule sets, and a second approver is needed exactly when a flawed process must stop taking new cases.

**Rules.**
- A retirement needs `processes:approve` and a mandatory reason.
- It writes a history row and an event, both recording the approval mode in force.
- The `four-eyes` mode works as in the Rule Engine: the requester can never confirm their own retirement, and the version keeps serving until a second approver confirms. Until four-eyes retirement ships for process definitions, setting it fails at start-up, as in PD-101. RE-F-49 is extended to cover both engines.
- Retiring the last active version of a definition key follows PD-101: in the default `confirm` mode it needs an explicit confirmation, because new starts of that key will fail until a new version is approved.

**Follow-ups.** Architect: process DESIGN 3.2 and a `PRE` statement for retirement, including the last-version case and running instances that stay on their version. Maintainers (engineering): #264.

### PD-103 Cancelling a process instance needs its own permission

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | In #253 cancelling a running process instance needs only `processes:start`. Should cancel have its own permission? |
| Raised by | Security review of pull request #253 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. A separate permission, `processes:cancel` (chosen). Consequence: starting a case and stopping someone else's case in flight are different duties. Being able to submit a loan application does not mean being able to cancel any running application. Hosts map the new permission to the roles that may cancel, as they do for every `<module>:<action>` permission (PD-003, X-F-06).
2. Keep cancel under `processes:start`. Consequence: simpler, but every user who can start a case can stop every case in their tenant.

**Rules.**
- Cancel needs `processes:cancel` and a mandatory reason, at most 2,000 characters.
- It writes a history row and an event with the actor and the reason. Open tasks, jobs and timers are cancelled as ADR-0020 says. Whether a cancel also runs compensation is not decided here (PE-F-65, 1.2).
- `/api/bpm/me` lists the permission, so the cockpit shows Cancel only to users who hold it.
- `processes:start` no longer grants cancel. Nothing has shipped with the old rule, so there is no migration.

**Configuration.** Through role mapping only. Whether a second person must confirm a cancellation is not decided here. It returns as a decision if a pilot bank asks for it.

**Follow-ups.** Architect: the permission catalogue, the process DESIGN REST row and a `PRE` statement for cancel. Maintainers (engineering): #253, and the `processes:cancel` entry in the module's permission catalogue and in the examples' role mapping.

### PD-104 Approving a version with personal-data warnings needs an acknowledgement

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | A version can carry `UNMASKED_PERSONAL_DATA` warnings (PD-099, mitigation 1): an input looks like personal data and is not masked. The approval screen shows the warning (#312), but the approval record does not say the approver saw and accepted it. Should approval require an explicit acknowledgement? |
| Raised by | Review of pull request #312 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Context.** The decision log is append-only. An approval that lets an unmasked personal-data input go live is the moment a bank accepts that risk, and an auditor must be able to see that someone accepted it knowingly.

**Options considered**

1. Require an explicit acknowledgement, recorded with the approval (chosen).
   - The approve request carries the warning codes the approver accepts, for example `acknowledgedWarnings: ["UNMASKED_PERSONAL_DATA"]`.
   - An approval of a version with an unacknowledged listed warning is refused with `409 WARNINGS_NOT_ACKNOWLEDGED`. The refusal names the warnings and the inputs.
   - The approval history row and the published event record the acknowledged codes and the input names.
   - In the cockpit the approver ticks a box worded "I accept that these inputs are logged without masking: nationalId", and Approve stays unavailable until it is ticked.

   Consequence: the record shows who accepted the risk and for which inputs. One extra click, and only on versions that carry the warning.
2. Show the warning only, as today. Consequence: no friction, but nothing proves the approver read it.

**Configuration (PD-074).** Setting `lifecycle.acknowledge-warnings`, a list of warning codes that need an acknowledgement before approval. The default is `[UNMASKED_PERSONAL_DATA]`.
- A host may add codes as new warnings appear.
- Removing `UNMASKED_PERSONAL_DATA` relaxes a control. It is allowed, logged at WARN at start-up, and shown in `/api/bpm/meta`.
- Strict mode (`decision-log.require-explicit-mask`, PD-099) turns the same case into a publish error, so no acknowledgement is ever needed there.

**Recommendation and decision.** Option 1, in 0.2.0, with the other PD-099 mitigations, before the first pilot on real data. It completes mitigation 1: the warning is not only shown, it is accepted on the record.

**Inputs masked by the tenant default (confirmed with the architect, 2026-11-20).** An undeclared input that the tenant's `decision-log.mask-default: true` masks still raises `UNMASKED_PERSONAL_DATA` (`RLE-049`), because its declaration is missing. Its values are never logged in clear, though, so "logged without masking" would be false for it.
- Such an input needs no acknowledgement. If no input needs one, the approval records an empty list.
- The approval history row records that the input is masked by the tenant default, not by its declaration.
- If the tenant later turns the default off, that change is the moment the risk is accepted. It is logged with the old and new value and shown in `/api/bpm/meta` (PD-099, mitigation 4). That later change does not need a new approval of each version.

The acknowledgement therefore covers exactly the inputs that will be logged in clear under the tenant's masking in force at the approval.

**Amended 2026-11-20 (security finding, architect's ruling).** The approve request carries the exact `{code, input}` pairs the approver was shown, not codes alone. A mismatch with the set the engine recomputes at approval is refused with `409 WARNINGS_NOT_ACKNOWLEDGED`, so a changed pattern list can never let one code cover inputs the approver never saw.

**Follow-ups.** Architect: a statement in the rule engine SPEC for the approve request, the error code and the history and event fields, and the setting in DESIGN 4.4. Maintainers (engineering): the implementation issue (engine and cockpit). Documentation: the approval how-to.

### PD-105 Pending rule versions with no recorded author cannot be approved

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Rule versions written before the author column existed (migration V2) have no recorded author. If one is still pending at upgrade, its importer could approve it, which breaks the four-eyes rule that PD-096 sets: the approver differs from everyone who made the change. Is approval refused, or are such versions given an author at upgrade? |
| Raised by | Maintainers (engineering), issue #320 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Refuse approval of any pending version that has no recorded author (chosen). The refusal states the reason: the author is unknown, so the change must be submitted again. Rejecting or withdrawing such a version stays allowed, and so does importing it again, which records the importer as author. Consequence: four-eyes holds without exception, and no author is invented. The cost falls only on installations that hold a pending version written before V2 at upgrade. 0.1.0 is the first release, so such installations are unlikely, and for them the cost is one re-import.
2. Assign an author to such versions at upgrade. Consequence: the check applies, but the assigned name is a guess presented as a fact in an audit trail. Any choice (a system user, the approver, a host-supplied name) either hides a gap or lets the wrong person pass the check. It also adds an upgrade step that the 0.1.0 adopters do not need.

**Recommendation and decision.** Option 1. A control that cannot identify the maker must fail closed, and an audit trail must not hold a name nobody recorded. The migration cost for adopters is near zero because the first release has no earlier installed base to carry.

**Consequences.** Under the `makers` setting and under any other approver setting, approving a pending version with no recorded author is refused with a clear error. A test with an author-less pending version shows the refusal. The upgrade notes say that pending versions written before V2 must be submitted again. Configurable: no.

**Follow-ups.** Architect: a statement in the rule engine SPEC and the error code. Maintainers (engineering): the test for issue #320. Documentation: a line in the upgrade notes.

### PD-106 The condition builder lens moves from 1.0 to 1.1

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | The condition builder lens (CK-F-45, issue #190) is the first item on the 1.0 cut list. It is sized L, priority P2, blocked by the grid editor (#82) and the plain-language readings (CK-F-44), and has an open design question (nested groups or one level of And per row). Does it stay in 1.0 or move to 1.1? |
| Raised by | Maintainers (engineering), issue #190 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 2 |

**Options considered**

1. Keep it in 1.0. Consequence: the largest, lowest-priority cockpit item competes with the editor and readings it depends on, in the last milestone before the 1.0 candidate. A late or rushed lens risks the 1.0 promise (a frozen API and every Must green) for a feature that is optional and off by default.
2. Move it to 1.1 (chosen). Consequence: 1.0 ships the grid editor, the plain-language readings and the spreadsheet round-trip, which already let a business user read and change a rule row. The lens follows as an addition on the same draft and validation path, so it needs no change to a frozen API.

**Recommendation and decision.** Option 2. The lens adds convenience, not a capability: every condition it can write can already be written in the table, and it is off by default (PD-076). It is the largest item on the cut list, with the lowest priority and an unanswered design question, so its value per week of 1.0 effort is the lowest of the cockpit scope.

**Consequences.** CK-F-45 moves from M3 to after 1.0, targeted 1.1, and leaves the M3 cut list. Issue #190 is retargeted to 1.1 and stays open. The open question (nested groups, Or as rows, or one expression cell) is not decided here and must be decided before the lens is sized for 1.1; the DMN export must stay exact. The roadmap, the feature map and the cockpit PRD follow. PD-076 still holds for placement.

**Follow-ups.** Product manager: the roadmap, feature map and cockpit PRD counts (M3 33 to 32, later 13 to 14). Architect: none for 1.0. Maintainers (engineering): retarget #190.

### PD-107 The spreadsheet round-trip is a CSV format of the engine

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | The spreadsheet round-trip (CK-F-35, issue #39) needs a file layout and a place where the cells are read. Does the cockpit turn the CSV into a rule set document in the browser, or does the engine read and write CSV itself? Which layout and which Excel side effects are accepted? |
| Raised by | Specification of issue #39; open question 7.7 of the rule engine DESIGN |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. The engine reads and writes CSV (chosen). Export gains `format=csv`; importing the next version accepts `text/csv` with a `base` version whose inputs, outputs, hit policy and masks the rows use. The cells go through the same shorthand reader as the cockpit cell editor, so one grammar and one message catalogue serve the file, the editor and the Java API. Consequence: a host that never runs the cockpit gets the same round-trip, and the cockpit never interprets rule content.
2. The cockpit converts CSV to YAML in the browser. Consequence: no engine change, but a second shorthand reader in TypeScript that can drift from the engine's, and errors that name a YAML line instead of the spreadsheet row and column.

**Recommendation and decision.** Option 1. "The engine decides, the cockpit shows" applies to files too, and the error must name the row and column the author sees in Excel.

**Consequences.**
- Layout: one header row, then one line per rule in table order. Columns: `Rule`, each input by name, each output by name, then an optional `Description`. Names, not translated labels, so one file works in both languages.
- Export: UTF-8 with a byte order mark, comma separator, CRLF line ends, RFC 4180 quoting, amounts without thousands separators (`50000000 VND`), dates as ISO dates, `-` for "any". A version with no table form is refused as for DMN export, naming the rule.
- Import: comma or semicolon separator (read from the header line), byte order mark optional, at most 1,048,576 bytes. A blank `Rule` cell gets the next free id; a duplicate id is refused. The header must list exactly the base version's inputs and outputs in its order; any added, missing or renamed column is refused, naming it.
- Excel damage is refused, never read as another value: scientific notation (`5E+07`), thousands separators, dates that are not ISO dates, and text in a number column. Each refusal is a plain message naming the row and column, in English and Vietnamese.
- `.xlsx` stays a later candidate (PD-043). Configurable: no; the format is part of the contract.

**Follow-ups.** Architect: close DESIGN 7.7 with this layout; the rule engine SPEC statements and the OpenAPI change (`format=csv`, `text/csv` with `base`). Maintainers (engineering): the engine and cockpit work in #39. Documentation: the spreadsheet how-to.

### PD-108 A link to one decision names the host and the decision id only

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | A host screen links to one decision in the cockpit (CK-F-34, issue #41). What may the link carry, and what does a user see when the decision is missing, belongs to another tenant, or is not theirs to read? |
| Raised by | Specification of issue #41 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. The link is `<cockpit>/#/decisions/{decisionId}`, with `?host={hostId}` when the registry lists more than one host (chosen). Nothing else is read from it: no tenant, no customer data, no token. The route survives sign-in. A missing decision and another tenant's decision get the same message; a user without `rules:log:read` is told so and no decision is requested.
2. The link also carries the tenant and a case reference, and the cockpit switches tenant on arrival. Consequence: one click fewer for a user with several tenants, but a link that changes the tenant is a way to make a user act in a tenant they did not choose, and a case reference in a URL lands in browser history and proxy logs.

**Recommendation and decision.** Option 1. A deep link must not widen what a user can see or change, and a URL must carry no personal data.

**Consequences.** A user with several allowed tenants who opens a decision of another tenant sees "not found for tenant X" and can switch with the tenant switcher, then reopen the link. A link without `host` while several hosts are registered asks which service logged the decision. An id that is not a decision id is refused before any request. Configurable: no.

**Follow-ups.** Maintainers (engineering): the route and the tests in #41. Documentation: a how-to for host developers on building the link.

### PD-109 The 30-minute start is measured with a timed newcomer protocol

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | X-F-16 promises a first logged decision in under 30 minutes for a newcomer (issue #43). Who counts as a newcomer, when does the clock start and stop, and what counts as a pass? |
| Raised by | Specification of issue #43 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. A moderated, timed protocol (chosen). Three developers who know Java and Spring Boot and have never seen the project. A machine with JDK 21, Docker, Git and an IDE installed; downloads count against the time. The clock starts when the participant opens the getting-started guide and stops when their decision, with its explanation, shows in the cockpit's decision page. No help beyond the guide; the observer stays silent and notes every stall over two minutes. At least one run on macOS and one on Linux or Windows with WSL. Pass: every participant under 30 minutes. A failed run leads to a fix of the guide at the stall and a new run with a new participant.
2. A maintainer times their own run. Consequence: cheap and repeatable, but a maintainer knows every step, so the number says nothing about a newcomer.

**Recommendation and decision.** Option 1. The claim is about people who have never seen the project; only they can test it. An automated run of the guide's commands (in CI) guards the guide between the timed runs.

**Consequences.** The run results (pseudonym, operating system, minutes, stalls) are recorded with the release notes of the milestone. Participants are found among developers outside the project; nothing about them but the pseudonym is recorded. Configurable: no.

**Follow-ups.** Product manager: run the protocol before the M1 release. Maintainers (engineering): the CI job that runs the guide's commands from a fresh clone (#43). Documentation: the guide.

### PD-110 Reassigning a task needs a reason and the manage permission

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | In the task queue (CK-F-13, issue #71), who may hand a task to a colleague, and is a reason recorded? The engine has `reassign` for open tasks and `delegate` for claimed ones, both under `processes:task:manage`, with no reason. |
| Raised by | Specification of issue #71 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. One "Reassign" action for holders of `processes:task:manage`, with a required reason (chosen). The cockpit calls `reassign` for an open task and `delegate` for a claimed one; both take `{ assignee, reason }`, reason 1 to 500 characters, recorded in the task history and the event. An operator without the permission can release a claimed task back to the queue (`unclaim`).
2. Any operator may hand their own task to a colleague, without a reason. Consequence: faster, but work moves without a supervisor and nothing explains why, which an operations audit asks for.

**Recommendation and decision.** Option 1. Moving work between people is a supervisor act in bank operations, and the trail must say who moved it and why. Releasing a task covers the operator who cannot finish it.

**Consequences.** Contract change in the process engine: `reason` required on `:reassign` and `:delegate`, recorded in history and in `processes.task.reassigned.v1` and `processes.task.delegated.v1`; a target the engine refuses (for example the requester of an approval task) is `409 ASSIGNEE_NOT_ALLOWED`. The assignee is entered as a user id; a user directory search is later. Configurable: no.

**Follow-ups.** Architect: the process engine SPEC and OpenAPI change. Maintainers (engineering): #70 and #71.

### PD-111 Overdue time is shown in clock hours, computed by the engine

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | The overdue filter (CK-F-17, issue #81) shows how late each task is. Is "overdue by" measured in clock time or in working hours of the task's calendar, and who computes it? |
| Raised by | Specification of issue #81 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Clock time since the due time, computed by the engine at query time (chosen). Each task item carries `slaState` (`NONE`, `ON_TIME`, `DUE_SOON`, `BREACHED`) and `overdueBy` (an ISO 8601 duration in whole minutes, null unless breached). The deadline itself stays calendar-based (PE-F-11).
2. Working hours since the due time. Consequence: consistent with how the deadline was set, but "overdue by 2 h" on a Monday morning for a task due on Friday afternoon misleads a supervisor about how long a customer waited.

**Recommendation and decision.** Option 1. The deadline uses the calendar; lateness is what the customer feels, which is clock time. The browser never computes either (ux-design section 1).

**Consequences.** Contract change in the process engine task schema (#70): `slaState` and `overdueBy`. The queue header counts overdue tasks. Configurable: no.

**Follow-ups.** Architect: the process engine SPEC and OpenAPI change. Maintainers (engineering): #70 and #81.

### PD-112 Rule set templates are served by the engine and a host can add its own

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | New rule sets start from a template (CK-F-36, issue #83). Where do templates live, and can a bank add its own? |
| Raised by | Specification of issue #83 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. The engine serves templates through `GET /rule-set-templates` (chosen): four built in (fee by tier, eligibility with reason codes, limit by segment, blank) and any the host adds as files in a configured folder. A template is a rule set document without a name, with labels and a description in English and Vietnamese. The cockpit fills the grid from it and saves through the existing `POST /rule-sets`.
2. Templates are built into the cockpit bundle. Consequence: no engine change, but a bank cannot add its own templates without a new cockpit build, which breaks "configure, not hard-code".

**Recommendation and decision.** Option 1. Banks have house patterns (deposit rate by term, limit by channel) that should be one click away, and the same templates serve a host that builds its own screens.

**Consequences.** Contract change in the rule engine: `GET /rule-set-templates` with `rules:author`. The new rule set is draft version 1 and follows the normal four-eyes approval. The screen says a developer connects it to the service before use (PD-043). Configurable: yes, the template folder (`horus.bpm.rules.templates.location`); the built-in four cannot be removed but can be hidden by the host.

**Follow-ups.** Architect: the rule engine SPEC, OpenAPI and template file schema. Maintainers (engineering): #83.

**Applied, 2026-11-22.** The engine side is built: `RLE-197` and `RLE-198` in the Rule Engine SPEC, `GET /rule-set-templates` in its OpenAPI, the template file format in its DESIGN section 4.13, and the settings `horus.bpm.rules.templates.location` and `templates.hidden`. The cockpit screen of #83 is not built yet.

### PD-113 Grid readings and cell checks come from a non-storing validate call

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | In the grid (CK-F-37, issue #84) each row's plain-language reading updates as the author edits. Saving the draft on every cell would write a history entry per keystroke; building the sentence in the browser breaks "the engine decides". How does the reading update? |
| Raised by | Specification of issue #84 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. A non-storing `POST /rule-sets/{name}/versions/{v}:validate` (chosen), the call `CKP-006` already names. The cockpit sends the edited table when a cell is committed (Enter or leaving the cell); the engine returns the cell problems and the readings of each rule in the requested language. Nothing is stored and no history entry is written until Save draft.
2. Save the draft after each cell. Consequence: no new endpoint, but one `DRAFT_UPDATED` history entry per cell change, which buries the real changes in the audit trail.

**Recommendation and decision.** Option 1. The trail stays readable and the browser never writes a reading.

**Consequences.** Contract change in the rule engine: `:validate` with `rules:author`, the same body limit as import, no `Idempotency-Key`. Drop-downs come from the input's existing `allowed` list; no schema change. Configurable: no.

**Follow-ups.** Architect: the rule engine SPEC and OpenAPI change. Maintainers (engineering): #84.

### PD-114 One operator runs a migration after a fresh dry run, with a reason

**Amended, 2026-11-21 by [PD-131](#pd-131-migrating-running-instances-and-editing-business-calendars-are-four-eyes-by-default).** Execution now needs a second holder of `processes:migration:manage` who approves it. Option 2 (four-eyes) is adopted, and `single` is accepted only in the `dev` profile. The fresh dry run and the reason still apply.

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Running cases are moved to a new definition version from the cockpit (CK-F-19, issue #107). Does the execution need a second person, and what must happen before it? |
| Raised by | Specification of issue #107 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. One holder of `processes:migration:manage` executes, only after a successful dry run of the same plan less than an hour old, and with a reason (chosen). The engine refuses an execution without such a dry run (`409 DRY_RUN_REQUIRED`). Every moved instance records who moved it, from which version to which, and why.
2. Four-eyes: a second holder approves each migration. Consequence: stronger control, but a second approval flow in the process engine in the last milestone before 1.0, for an action that the dry run already makes predictable and that a reverse plan can undo.

**Recommendation and decision.** Option 1 for 1.0. The risk of a migration is a surprise, and a fresh dry run of the exact plan removes it; the reason and the per-instance trail answer the audit. A four-eyes mode can follow as an option, as RE-F-49 does for retirement.

**Consequences.** Contract change in the process engine (#106): `GET /migrations/{id}` for progress and per-instance outcomes, `reason` on `:execute`, the dry run bound to the plan's hash, setting `processes.migration.dry-run-validity` (default one hour, may be lowered only). Configurable: the validity period only.

**Follow-ups.** Architect: the process engine SPEC and OpenAPI change. Maintainers (engineering): #106 and #107. Product manager: a four-eyes option as a candidate for 1.1.

### PD-115 A simulation report is run and stored by the engine and bound to the version

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | The approver reads a simulation report attached to a publication request (RE-F-23, CK-F-20, issue #109). Who produces the report, what does the approver see, and when is it required? |
| Raised by | Specification of issue #109 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. The engine runs the simulation and stores the report (chosen). The author asks for a report over sample inputs or a replay window; the engine runs it, stores the summary bound to the version's canonical hash, and the request carries the report id. The approver sees who ran it, when, over what, the counts (changed, unchanged, failed, not replayable because masked) and up to 50 changed rows as readings; the decisions behind them open only for holders of `rules:log:read`. A host can list rule sets that need a report before a request (off by default).
2. The cockpit attaches the result it displayed. Consequence: no new storage, but the approver signs on numbers the browser produced, which a tampered or stale screen could change.

**Recommendation and decision.** Option 1. Evidence an approver relies on must come from the engine and be tied to the exact content approved.

**Consequences.** Contract change in the rule engine: `POST` and `GET .../versions/{v}/simulation-reports`, `simulationReportId` on `:request-publish`, `409 SIMULATION_REPORT_REQUIRED`, setting `rules.lifecycle.require-simulation-report` (list of rule set names, default empty, shown in `/api/bpm/meta`). A report whose hash no longer matches the draft is marked out of date and cannot be attached. Configurable: the list of rule sets.

**Follow-ups.** Architect: the rule engine SPEC and OpenAPI change. Maintainers (engineering): #95 and #109.

**Applied, 2026-11-22.** The engine side is built: `RLE-199` to `RLE-201` in the Rule Engine SPEC, the report endpoints and `simulationReportId` in its OpenAPI, DESIGN section 4.13, migrations `V31` and `V32`, and the setting `lifecycle.require-simulation-report` shown in `/api/bpm/meta` (it replaces the earlier draft name `publication.require-simulation-report`). Reports are immutable, bound to the canonical hash and never store a masked value. The cockpit screen of #109 is not built yet.

### PD-116 Evidence exports are produced by the engine, hashed and recorded

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | An auditor exports a rule set's version history with selected decisions as evidence (CK-F-38, issue #118). Does the cockpit assemble the file from API responses, or does the engine produce it? Is the export itself recorded? |
| Raised by | Specification of issue #118 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. The engine produces the file (chosen): `POST /rule-sets/{name}/evidence` with the chosen versions and at most 100 decision ids, as CSV or JSON. The file states who exported it, when, for which tenant, and its SHA-256, which the response also carries. Masked inputs stay as their keyed hash. The export is recorded in the rule set's history and as an event.
2. The cockpit assembles the file. Consequence: no engine change, but a file anyone could edit before handing it over, and no record that it was produced.

**Recommendation and decision.** Option 1. Evidence must be reproducible and its handover traceable; an export of decision data is itself an act an auditor asks about.

**Consequences.** Contract change in the rule engine: `GET /rule-sets/{name}/history` (all versions, newest first, cursor) and the evidence endpoint; history action `EVIDENCE_EXPORTED`; event `rules.evidence.exported.v1`. CSV is one file with a `Record` column (`version event` or `decision`). Decisions need `rules:log:read`. Configurable: no.

**Follow-ups.** Architect: the rule engine SPEC and OpenAPI change. Maintainers (engineering): #118. Documentation: the audit how-to.

### PD-117 The documentation site is built from the wiki at each release

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Evaluators expect a searchable documentation site (X-F-17, issue #119). What is it built from, when, where is it published, and what does it collect about readers? |
| Raised by | Specification of issue #119 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. A static site built from the wiki at each release tag, one folder per release with a `latest` alias, published on the repository's GitHub Pages address, with search in the page and no analytics or cookies (chosen). English only in 1.0. The generator is the maintainers' choice, if it passes the licence allow-list (`TR-LIC-01`).
2. A hosted documentation service with server-side search. Consequence: richer search, but a third party sees what readers look for, and a service to pay for and keep running.

**Recommendation and decision.** Option 1. It costs nothing to run, needs no account, and keeps the wiki as the one source.

**Consequences.** A wiki page that does not build, or a broken internal link, fails the release. A custom domain is not part of this decision. Configurable: no.

**Follow-ups.** Maintainers (engineering): the release workflow in #119. Documentation: the sidebar order the site follows.

### PD-118 Business calendars are edited in the cockpit by one person, on the record

**Amended, 2026-11-21 by [PD-131](#pd-131-migrating-running-instances-and-editing-business-calendars-are-four-eyes-by-default).** A calendar change now needs a second holder of `processes:calendar:manage` who approves it. Option 2 (four-eyes) is adopted, and `single` is accepted only in the `dev` profile. The record of who, when, old and new value still applies.

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | An administrator edits working hours and holidays per tenant (CK-F-18, issue #125). Does a change need a second person, and what does it change? |
| Raised by | Specification of issue #125 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. One holder of `processes:calendar:manage` edits, and every change is recorded with who, when, the old and the new value (chosen). A change applies to deadlines set after it; existing due times never move (PE-F-11). Past dates are read only. A host that replaces the `BusinessCalendar` extension point shows its calendars read only.
2. Four-eyes on every calendar change. Consequence: a second approval for a public holiday date, a change with low risk and an obvious source; it delays a change that is often needed at short notice, such as an extra Tet day.

**Recommendation and decision.** Option 1. The risk is a wrong deadline on future tasks, which the record makes visible and a second edit corrects.

**Consequences.** Contract change in the process engine: calendar read and edit endpoints with `If-Match` and `Idempotency-Key`, a calendar history, event `processes.calendar.changed.v1`, and the `/meta` feature `processes.calendars.editable`. Creating or deleting a calendar stays configuration. Configurable: no.

**Follow-ups.** Architect: the process engine SPEC and OpenAPI change. Maintainers (engineering): #72 and #125.

### PD-119 Host functions are pure calculations, and a changed function version warns by default

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Host-registered functions in rule cells (RE-F-27, issue #34): may a function look up data, such as a customer segment held in core banking? And when a function's version label changes after a rule set version was approved, does evaluation go on or fail closed? |
| Raised by | Specification of issue #34 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 on both questions |

**Options considered**

1. Pure calculations only; a version change warns by default (chosen). A function sees only its arguments: no tenant, caller, clock, connection or network. Data the host looks up is passed as an input. Setting `evaluation.function-version-change`: `warn` (default; evaluation goes on, start-up logs a WARN naming the function, both labels and the versions that call it, `/api/bpm/meta` shows it, and each decision records the version it used) or `refuse` (evaluation fails closed with `FUNCTION_CHANGED` until a new rule set version is approved under four eyes).
2. Functions may look up data; a version change refuses by default. Consequence: lookups make decisions non-repeatable, put a network call inside the host transaction and break replay; a `refuse` default stops every fee calculation on each redeploy of the host.

**Recommendation and decision.** Option 1. Replay and explanation are what make a decision auditable, and they need pure functions. A function is host code, which passes the host's own change control; the decision row records the exact version used, and a bank that treats a function change as a rule change chooses `refuse`.

**Consequences.** RE-F-27 wording is unchanged ("pure functions"). The `refuse` value and `FUNCTION_CHANGED` ship with the feature. Configurable: yes, `evaluation.function-version-change`.

**Follow-ups.** Architect: `RLE-055` to `RLE-058` in the rule engine SPEC and the setting in DESIGN 4.4. Maintainers (engineering): #34. Documentation: the function how-to states the purity obligation.

### PD-120 Rule coverage reports by default and fails the build only when the host asks

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | The JUnit rule tests and coverage report (RE-F-28, issue #35): what fails the build by default? The wiki says an uncovered row in a `unique` table fails it. |
| Raised by | Specification of issue #35 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Report only by default (`horus.rules.coverage.fail-on: none`); a rule set repository sets `any` to fail on any uncovered row (chosen). Consequence: a new adopter's first build passes, and a bank that wants proof that every row is tested turns it on in one line.
2. Keep the wiki rule: an uncovered row in a `unique` table fails the build. Consequence: a first build breaks for a reason the adopter did not choose, and `first` tables, where a shadowed row is the more common defect, are treated as safer.

**Recommendation and decision.** Option 1. Coverage is a development control a bank chooses for its rule repository; production controls (four eyes, validation, the decision log) do not depend on it.

**Consequences.** The wiki page on rule testing changes in the implementing pull request. Configurable: yes, `horus.rules.coverage.fail-on` (`none`, `unique`, `any`).

**Follow-ups.** Maintainers (engineering): #35 and the wiki page. Documentation: the testing how-to recommends `any` for bank rule repositories.

### PD-121 Restoring an earlier version is allowed when cockpit drafts are off

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Restoring an earlier version as a new draft (`?copyOf=`, RE-F-33, issue #40): is it allowed when `authoring.cockpit-drafts` is `false`, the 0.1.0 default? DESIGN 4.4 refuses it today. |
| Raised by | Specification of issue #40 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Allow `?copyOf=` whatever the setting says (chosen). The restored draft still passes today's import checks and needs four-eyes approval; the restorer counts as its maker. The setting goes on governing in-place editing (`PUT`).
2. Refuse it, as DESIGN 4.4 says. Consequence: a bank on the default cannot roll back from the API without finding and re-importing an old file, at the moment it most needs speed.

**Recommendation and decision.** Option 1. A restore brings in no new authored content: its canonical hash is one the bank approved before, and the second person still approves it.

**Consequences.** The DESIGN 4.4 row changes in the implementing pull request. No approval, effective date or acknowledgement is copied. Configurable: no.

**Follow-ups.** Architect: DESIGN 4.4 and `RLE-062` and `RLE-063`. Maintainers (engineering): #40.

### PD-122 No decision log mode may lose a decision; asynchronous writing moves out of 1.0

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | The asynchronous decision log mode (RE-F-15, issue #45) writes decisions after the host transaction commits, from an in-memory queue. A crash loses what is queued, up to `max-queued` decisions of business transactions that did commit. Is that loss acceptable for rule sets a bank opts in? |
| Raised by | Specification of issue #45 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 2. Supersedes the RE-F-15 half of PD-075 |

**Options considered**

1. Opt-in asynchronous mode per listed rule set, with the loss window documented, a WARN at start-up, the mode in `/api/bpm/meta` and a fall-back to transactional writing when the queue is full. Consequence: the insert leaves the business transaction, but a crash can leave a fee charged or a limit set with no decision record behind it.
2. Ship no mode that can lose a committed decision (chosen). RE-F-15 leaves M2 and 1.0. It returns only as a design that survives a crash, for example a durable local journal written before the host transaction commits, proven by a crash test, and through a new decision. High-volume hosts add replicas: the capacity math gives about 2,000 transactional decisions per second per replica (DESIGN section 6).

**Recommendation and decision.** Option 2. The decision log is the bank's immutable audit trail; a gap after a crash is the moment an auditor or a complaint needs the record. "Opt-in" moves the risk to the bank without removing it, and nothing in the 1.0 pilots needs more than replicas give.

**Consequences.** RE-F-15 moves from M2 (head of the cut list) to later and leaves the cut list; `decision-log.mode` keeps one value, `transactional`, in 1.0. Issue #45 stays open for the lossless design and is retargeted after 1.0. PD-075 keeps its cockpit half. Configurable: no.

**Follow-ups.** Product manager: the feature map row and counts. Architect: DESIGN 4.4 (the `async` value removed) and, when a lossless design exists, its ADR. Maintainers (engineering): retarget #45.

### PD-123 Explanation templates are written per row, with one sentence for no match

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Explanation templates (RE-F-19, issue #97): does the author write one sentence per rule set, or one per row plus a rule-set sentence for no match? |
| Raised by | Specification of issue #97 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. One template per row (`explain`, per language) and `explanations.noMatch` at rule-set level (chosen). A row without a template falls back to the generated sentence. Templates live in the rule set document, so they are versioned, hashed, diffed and approved with the rules.
2. One sentence per rule set. Consequence: it cannot say why a Gold customer pays nothing and a Silver customer pays 10,000 VND, which is the question a customer or an auditor asks.

**Recommendation and decision.** Option 1, with one condition: a placeholder that names a `mask: true` input is refused at import, so a template never prints a masked value or its token.

**Consequences.** RE-F-19 is reworded to "per row, with a sentence for no match". Placeholders are plain names, never expressions. Configurable: no.

**Follow-ups.** Architect: `RLE-072` to `RLE-074` and the masked-placeholder refusal in the rule engine SPEC. Maintainers (engineering): #97. Product manager: the feature map row.

### PD-124 A what-if comparison over too large a period is refused, not sampled

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Comparing two versions over a past period (RE-F-24, issue #120) re-evaluates every logged decision of that period. What happens when the period holds more decisions than one request can re-evaluate? |
| Raised by | Specification of issue #120 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Refuse above a cap (chosen): `simulation.max-history-decisions`, default 50,000, at most 200,000; a larger period is `422 HISTORY_TOO_LARGE` and the committee narrows the period.
2. Take a deterministic sample and scale the totals. Consequence: totals that look exact but are estimates, the wrong failure for a pricing decision.
3. Run an asynchronous job. Consequence: the right route for a full month of a busy table, but a job framework the milestone does not have.

**Recommendation and decision.** Option 1. A pricing committee signs on totals; they must be exact or absent. An asynchronous job can follow after 1.0.

**Consequences.** Configurable: yes, the cap within its ceiling.

**Follow-ups.** Architect: `RLE-075` to `RLE-077` and the setting. Maintainers (engineering): #120.

### PD-125 Imported DMN tables keep the strict error mode until stage S1

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | PD-066 gives imported DMN models the `spec` error mode. The mode is part of the canonical document and its hash, and in the single-table subset no construct behaves differently in the two modes. Which mode does an imported DMN table get before stage S1 (issue #121)? |
| Raised by | Specification of issue #121 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. `strict` until stage S1 brings a construct whose result depends on the mode; from then on a newly imported DMN model gets `spec` as PD-066 decided (chosen). Stored versions keep their recorded mode and hash, never recomputed.
2. `spec` now. Consequence: the same behaviour gets two hashes, one from YAML and one from DMN, breaking the 0.1.0 promise of `RLE-045` for no difference in results.

**Recommendation and decision.** Option 1. It applies PD-066 when the mode starts to matter, without a hash change that carries no meaning.

**Consequences.** PD-066 stands; its start for DMN imports is stage S1. Configurable: no.

**Follow-ups.** Architect: `RLE-078` to `RLE-081`. Maintainers (engineering): #121.

### PD-126 Resolving an incident with an operator's output needs a second person

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Retry or resolve incidents by API (PE-F-25, issue #68). `:resolve` completes the waiting step with an output the operator supplies, or marks an undo done by hand. Does that need a second person? |
| Raised by | Specification of issue #68 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 3 |

**Options considered**

1. One operator resolves, with a required reason; a host setting leaves room for four-eyes later. Consequence: one person can push an output of their choosing, such as an approved limit, into a financial process, or declare a reversal done, with no second check. That is a maker-checker gap.
2. Resolve only closes the incident; the operator then cancels or migrates the instance. Consequence: no output is injected, but the token is stranded and the case cannot finish.
3. Four-eyes from the start (chosen). `:resolve` records a proposed resolution (the output or "undone by hand", and the reason); a second holder of `processes:incident:manage`, never the proposer, approves or rejects it. Only the approval moves the token. Retry stays a one-person action, because it runs the same step again under the same job id.

**Recommendation and decision.** Option 3. Maker-checker is a non-negotiable control: a manual output or a declared manual reversal in a financial process is exactly what a second person must see.

**Consequences.**
- Setting `incidents.resolve-approval`: `four-eyes` by default. `single` is accepted only in the `dev` profile; start-up is refused with it in any other profile.
- The output still passes the step's output schema; the guardrail is not run on a person's answer. History records proposer, approver, reason and output; `processes.incident.resolved.v1` carries both.
- #68 grows by the proposal state and the approve and reject commands. If they miss M2, resolve does not ship in M2 and operators retry or cancel; it never ships without the second person.
- Configurable: only the `dev` relaxation.

**Follow-ups.** Architect: `PRE-078` rewritten for the proposal and approval, the states and error codes in the process engine SPEC and DESIGN. Maintainers (engineering): #68. Product manager: the cockpit incident screen shows a pending resolution (later slice).

### PD-127 A completed child process is undone only by its call step's handler

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | When a parent's saga compensates past a completed `callProcess` step (PE-F-12, issue #92), what happens to the completed child? Open question 11.1 of the process engine DESIGN. |
| Raised by | Specification of issue #92 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 with a condition |

**Options considered**

1. The parent treats the call as one step; the child is undone only by the call step's own `compensate` handler, which may be a service step or another `callProcess` such as `reverse-kyc` (chosen). The child's own stack is not walked.
2. The engine walks the completed child's compensation stack, as BPMN compensation of a subprocess does. Consequence: closer to the standard, but child stacks must outlive the child and the walk locks two instances.
3. Refuse `callProcess` inside a saga until stage S2. Consequence: safest, but it blocks KYC inside onboarding.

**Recommendation and decision.** Option 1, with one condition: a `callProcess` inside a `saga` must declare its undo. Import refuses it without a `compensate` handler unless the author declares the undo manual, which raises `COMPENSATION_MANUAL_REQUIRED` when reached. No completed child is ever left silently in place.

**Consequences.** DESIGN 11.1 closes. Option 2 stays the standards-track target (S2). Configurable: no.

**Follow-ups.** Architect: DESIGN 11.1, `PRE-091` and the import check. Maintainers (engineering): #92.

### PD-128 Offline replay covers guardrail and schema changes; prompt replay is a host harness

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Offline replay of recorded agent traces (PE-F-37, issue #98): does M3 replay prompt or model changes, or only guardrail and output schema changes? |
| Raised by | Specification of issue #98 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. Guardrail and output schema changes only, inside the engine (chosen). Deterministic, no model calls, using only what history holds. A changed prompt is replayed by a documented host harness: the host's adapter re-runs selected cases outside the engine and writes outputs in the replay input format, and the engine runs the same report over them.
2. The engine re-calls the adapter with recorded inputs. Consequence: inputs would have to be kept in plain text, but masked inputs are stored only as keyed hashes (`TR-SEC-05`); it also spends model calls and sends customer data out again.
3. Both in M3. Consequence: the widest scope, with the cost of option 2.

**Recommendation and decision.** Option 1. Masking is a control the engine does not weaken for a test tool, and the host already holds the data and the model access a prompt replay needs.

**Consequences.** PE-F-37 is reworded to "against a changed guardrail or output schema; prompt changes through a host harness". Configurable: no.

**Follow-ups.** Architect: `PRE-092` to `PRE-095` and the `processes:agent:replay` amendment of ADR-0010. Maintainers (engineering): #98. Documentation: the host harness how-to. Product manager: the feature map row.

### PD-129 The example model adapters are OpenAI-compatible and Anthropic Messages

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | Reference adapters for model APIs (PE-F-35, issue #100): which two APIs do the examples target? |
| Raised by | Specification of issue #100 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1 |

**Options considered**

1. An OpenAI-compatible Chat Completions adapter and an Anthropic Messages adapter (chosen). The first serves many hosted vendors and the self-hosted servers banks use for models on their own premises; the second shows a different request shape, which is what a team writing its own adapter needs to see.
2. Two cloud vendors only, such as Azure OpenAI and Google Gemini. Consequence: common in enterprise accounts, but no self-hosted path.
3. One OpenAI-compatible adapter and a local-model demo. Consequence: neutral, but it shows one request shape only.

**Recommendation and decision.** Option 1. The self-hosted path matters most to banks that keep customer data on premises, and two request shapes teach adapter writing better than two similar ones.

**Consequences.** The examples say they are examples, not endorsements or supported artifacts; no vendor SDK is used; keys come from the environment. Configurable: the endpoint and model in each example's configuration.

**Follow-ups.** Maintainers (engineering): #100. Documentation: the adapter how-to.

### PD-130 Decision log retention is required from 1.0; 0.x warns and keeps everything

| Field | Value |
|---|---|
| Date | 2026-11-20 |
| Question | PD-050 requires a host to set decision log retention and refuses start-up outside `dev` without it. The retention change for issue #104 (PR #371) first did that, then was changed so an unset period keeps everything with an INFO line, without checking PD-050. Keep PD-050, or replace it with "keep forever by default"? |
| Raised by | Maintainers (engineering), issue #104 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-20, option 1: keep PD-050 as the 1.0 rule, with a warn-and-keep transition in 0.x |

**Options considered**

1. Keep PD-050 and add an upgrade path (chosen). Consequence: 0.x hosts that upgrade from 0.1.0, which has no retention setting, keep running and lose nothing. Enforcement arrives at 1.0, a major version, with a release note.
2. Replace PD-050 with "keep forever by default". Consequence: no upgrade friction, but a bank can run for years without ever choosing a period. Storage grows without notice, and a later switch to a finite period drops the oldest months in one step.

**Recommendation and decision.** Option 1. Banks must keep decision records for a minimum period set by their regulator and often longer for credit decisions, while data-protection law (GDPR, PDPD) pushes the other way for personal data. Both are the bank's call and neither has a safe product default, so the product must make the bank choose. A dropped partition cannot be undone, so the transition must never delete: an unset period deletes nothing, ever. The audit trail stays immutable between the bank's explicit choices. Retention is not an erasure mechanism for one person's data; that stays with the tenant exit and personal-data decisions.

**Consequences.**

- Until 1.0, with no period set: start-up succeeds outside `dev`, nothing is dropped, and a WARN line (not INFO) says that retention is unset, that everything is kept, the growth per row (PD-045) and the setting name. The line repeats on every start-up.
- From 1.0, outside `dev`: start-up is refused with a message naming the setting, as PD-050 says. The `dev` profile needs no setting.
- The set of valid values stays whole months, minimum 12 (PD-050), plus an explicit `keep-forever` value. An explicit `keep-forever` satisfies the 1.0 requirement, so a bank that must keep everything makes that choice on purpose and is not forced to invent a long number.
- No purge runs unless a period is set. The first purge for a host that sets a period follows the existing drop rules for whole monthly partitions; nothing in this decision changes them.
- The 1.0 release notes and the upgrade guide state the new required setting.

**Follow-ups.** Maintainers (engineering): issue #104 and PR #371 (change the INFO line to WARN, add `keep-forever`, add the 1.0 enforcement as a tracked item, test that an unset period never drops a partition). Architect: DESIGN follows. Product manager: roadmap and feature map RE-F-31 wording. Documentation: retention guidance and the upgrade note.

### PD-131 Migrating running instances and editing business calendars are four-eyes by default

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | PD-126 makes maker-checker non-negotiable for resolving an incident. PD-114 (instance migration) and PD-118 (business calendars) let one person act alone. Both change how money processes run. Do they follow PD-126? |
| Raised by | Product manager, consistency review after PD-107 to PD-129 merged |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21, option 1; amends PD-114 and PD-118 |

**Options considered**

1. Four-eyes by default for both, one person only in the `dev` profile (chosen). Consequence: a second holder confirms every migration and every calendar change. A little more effort for the bank, no new rule to explain.
2. Keep one person for both. Consequence: one person can move live instances to another version, or move a working-day boundary that sets deadlines, with no second check. This is the gap PD-126 closed for incidents.
3. Four-eyes for migration, one person for calendars. Consequence: no exception is needed for calendars that is strong enough to keep. A wrong working day changes the due time of every future task, and an extra holiday is not so urgent that a second holder cannot confirm it. No exception is kept.

**Recommendation and decision.** Option 1. The earlier reasons were speed and low risk. A fresh dry run makes a migration predictable, but it does not replace a second person who reads the plan, and a calendar change is not risk-free just because its source is obvious. No exception is kept, so no reason for one is recorded.

**Consequences.**
- Migration: the holder of `processes:migration:manage` proposes an execution with a reason, against a dry run of the same plan less than an hour old (PD-114). A second holder, never the proposer, approves or rejects it. Only the approval moves instances. The dry run must still be fresh when the second person approves, otherwise `409 DRY_RUN_REQUIRED`. History records proposer, approver, reason and each moved instance.
- Calendars: the holder of `processes:calendar:manage` proposes a change; a second holder, never the proposer, approves or rejects it. Only the approval applies it, to deadlines set after it (PE-F-11). History records proposer, approver, the old and the new value.
- Settings `processes.migration.approval` and `processes.calendar.approval`: `four-eyes` by default. `single` is accepted only in the `dev` profile; start-up is refused with it in any other profile, as in PD-126.
- Contract changes follow in the process engine: proposal state, approve and reject commands, and the events carry both people. The cockpit screens show a pending proposal.
- Configurable: only the `dev` relaxation.

**Follow-ups.** Architect: the process engine SPEC and OpenAPI change for both proposals. Maintainers (engineering): #106 and #107 (migration), #125 (calendars). If four-eyes for migration misses its milestone, migration execution does not ship; it never ships with one person outside `dev`. Product manager: the roadmap and feature map notes for CK-F-18 and CK-F-19.

### PD-132 Masking stays not masked unless declared

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | The question of making strict masking the default outside `dev` (issue #311) is open after PD-099, whose kill criterion has not fired. |
| Raised by | Product manager |
| Decision | Decided (maintainer, 2026-11-21) |

**Decision.** Keep the default off (option 1 of #311); guidance and the publish-time warning stay as the mitigation. `decision-log.require-explicit-mask` stays `false` outside `dev` until a pilot bank finds unmasked personal data in the decision log; that finding reopens this decision.

**Consequences.** Issue #311 closes with a comment pointing here. No change to DESIGN 4.4.

### PD-133 Issues #44 and #212 are delivered by release 0.1.0

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issues #44 and #212 asked for the Rule Engine and Cockpit 0.1 release and for the release review with the 0.1.0 tag. Are they done? |
| Raised by | Product manager |
| Decision | Decided (maintainer, 2026-11-21) |

**Decision.** Yes. Release v0.1.0 (published 2026-11-20) delivers both. Each issue is closed as completed with a pointer to the release.

**Consequences.** None.

### PD-134 Interim 0.x tags are kept before 1.0

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issue #89 asked whether tags between 0.1.0 and 1.0 are kept, or whether only 1.0 is tagged. |
| Raised by | Product manager |
| Decision | Decided (maintainer, 2026-11-21) |

**Decision.** Interim 0.x tags are kept. Each milestone release before 1.0 is tagged and published; 0.x versions may change contracts, as the release notes of each state.

**Consequences.** Issue #89 comment records it.

### PD-135 The 1.0 API freeze date is 5 February 2027

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issue #115 needs a date for the 1.0 API freeze and deprecation policy. |
| Raised by | Product manager |
| Decision | Decided (maintainer, 2026-11-21); amended by PD-147 |

**Amended by PD-147.** The date no longer gates 1.0, and when the freeze happens is left to the product owner.

**Decision.** The API freeze date is 5 February 2027, signed by the architect. After it, changes to the frozen APIs follow the deprecation policy.

**Consequences.** Issue #115 comment records it.

### PD-136 ISC licence is allowed for the diagram library dependencies

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | React Flow, the diagram library, pulls in ISC-licensed d3 packages. Is ISC acceptable? |
| Raised by | Product manager |
| Decision | Decided (maintainer, 2026-11-21) |

**Decision.** Allowed. ISC is a permissive licence equivalent to MIT. The dependency licence check accepts ISC alongside the other permissive licences.

**Consequences.** The licence allow-list in the dependency check includes ISC.

### PD-137 Tag 0.2.0 for the Process Engine and Cockpit 0.2 release

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Does the Process Engine and Cockpit 0.2 release get its own 0.2.0 tag? |
| Raised by | Product manager |
| Decision | Decided (maintainer, 2026-11-21) |

**Decision.** Yes. The release is tagged 0.2.0, following PD-134.

**Consequences.** None beyond the release itself.

### PD-138 A built-in shadow mode for agent steps is planned for 1.1; the documented pattern covers 1.0

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Does 1.0 need a built-in shadow mode, where the agent runs beside the person without blocking the case, agreement is recorded and sampling is available? Or is the documented pattern (an allow-all guardrail version followed by a human task) enough for 1.0? |
| Raised by | Documentation of issue #214 (PR #399) |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21, option 2; revisits option 2 of PD-015 |

**Options considered**

1. Build shadow mode for 1.0. Consequence: the agent step stops blocking the case, the engine compares the agent's answer with the person's, and sampling is built in. About 70 issues remain before the API freeze on 5 Feb 2027; this adds an engine change, a history change and cockpit views to the most loaded stretch.
2. Document the pattern for 1.0 and build shadow mode in 1.1 (chosen). Consequence: banks that want shadow evaluation before an agent acts have a working route today, with four stated gaps, and the engine keeps its freeze date.
3. Neither: leave shadow evaluation to the host. Consequence: no guide and no plan; the first bank that asks meets the gaps alone.

**Recommendation and decision.** Option 2. Three reasons.
- Safety before action is already covered in 1.0 in two ways: the documented pattern, and offline replay of recorded traces against a changed guardrail or output schema (PD-128). A bank can measure an agent without letting it act.
- The four gaps cost the bank effort, not safety. The agent step still blocks the case, comparison and sampling are done by the host from history, and the reviewer-override flag in replay covers only corrected refusals. None of them lets an agent act without a rule a person can audit.
- A built-in mode adds a new step behaviour and new history fields. Both can be added after the freeze without breaking the contract if designed as optional and off by default, so waiting does not close the door.

**Consequences.**
- 1.0: the guide for issue #214 ships as written and states the four gaps plainly. No engine change.
- 1.1: a built-in shadow mode is planned, with these outcomes: the case does not wait for the agent step; the agent's answer and the person's decision are recorded side by side with an agreement result; a configurable share of cases is sampled; replay reports agreement. Everything is additive and off by default, so existing models and the frozen contract do not change.
- The 1.1 design must be compatible with the guardrail rules, masking and four-eyes approval of guardrail versions already decided (PD-015, PD-128). Shadow output never reaches a case.
- Pull forward to 1.0 if two named pilot banks ask for it before the 23 Apr 2027 checkpoint and the freeze review confirms the change is additive. Otherwise it stays in 1.1.
- Configurable: yes, in 1.1 (per step, off by default).

**Follow-ups.** Documentation: #214 states the gaps and links this decision. Product manager: add shadow mode to the 1.1 roadmap and the feature map, with the reference to PD-015. Architect: confirm at the freeze review that the later additions are additive.
### PD-139 Approvals require the reviewed content hash, for rules and process definitions

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | #275 makes an approval name the exact content the approver reviewed. What is the default of `horus.bpm.rules.approval.require-content-hash`, and does the Process Engine follow-up from the #401 review (approval bound to the diffed hash) ship in 1.0? |
| Raised by | Architect, #275; follow-up from the #401 review |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21; options 1 and 1 |

**Options considered: the default**

1. Required (`true`) by default (chosen). Consequence: an approval without `expectedCanonicalHash` is refused. Host API clients written against 0.x must send the hash before they upgrade. Maker-checker holds from the first release that has the field.
2. Optional by default, required from 1.0. Consequence: 0.x clients keep working, but making the field required after the 1.0 freeze is a breaking change (PD-135), and until then an approval can still bind to content nobody saw.
3. Optional with a warning. Consequence: the same gap as option 2, with no date on which it closes.

**Options considered: the Process Engine follow-up**

1. In 1.0 (chosen). Consequence: a process definition is approved against the hash of the content the approver reviewed, the same control as rules. One more small issue before the freeze.
2. After 1.0. Consequence: the rule side is bound and the process side is not, and the change is breaking once the contract is frozen.

**Recommendation and decision.** Required by default, and the Process Engine follow-up is in 1.0. Maker-checker is a non-negotiable control (PD-126), the cockpit already sends the hash, and 0.x is the last time a required field costs nothing in compatibility. The cost, host clients that must start sending the hash, is stated in the release notes. A diff that is cut off at 1,000 changes is not the content the approver reviewed, so it must never be approvable as if complete.

**Consequences.**
- Setting `horus.bpm.rules.approval.require-content-hash`: `true` by default. `false` is accepted only in the `dev` profile; start-up is refused with it in any other profile, as in PD-126 and PD-131.
- Rules: `:approve` and `:reject` need `expectedCanonicalHash` next to the `If-Match` lock version; a mismatch is refused and nothing is written (#275).
- Process Engine: approving a definition version needs the hash of the content reviewed. A diff cut off at 1,000 changes carries no approvable hash; the complete change set is read, page by page, before Approve is offered, and an approval against a cut-off diff is refused.
- Release notes for 0.2.0 name the new required field and the client change.
- Configurable: only the `dev` relaxation.

**Follow-ups.** Product manager: the issue "Process Engine: Approve Only the Reviewed Definition". Architect: the SPEC and OpenAPI change for both. Cockpit: send the hash on every approval (#246 follow-up). If the process side misses 1.0, definition approval does not ship without the hash.

### PD-140 What the 1.0 API freeze promises: the frozen surface, compatibility and deprecation

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issue #115 cannot close while X-F-18 has no specification statement. What does "frozen" cover, what does each release type promise, and how is an element deprecated? |
| Raised by | Plan to 1.0; issue #115 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21, option 2 |

**Options considered**

1. Freeze the Java `api` and `spi` packages only, as ADR-0016 already describes. Consequence: the smallest promise, but a bank that calls REST, consumes events or sets configuration has no promise at all, and most cockpit and integration users are in that group.
2. Freeze every surface a host builds on: Java, REST, error codes, events, definition formats and hashes, configuration and metrics, with the same patch, minor and major rules and one deprecation policy for all of them (chosen). Consequence: one promise a bank can read on one page; more checks in CI; database tables, texts, screens and preview elements stay outside it.
3. Freeze everything, including database tables and the cockpit screens. Consequence: hosts could read tables directly, so every storage change would need a major release; the cockpit could never improve its screens.

**Recommendation and decision.** Option 2. A bank adopts the engines through REST and events as often as through Java, and a broken event or a changed default stops a payment as surely as a removed method. The deprecation length stays as PD-054 decided.

**Consequences.**
- New cross-cutting specification [`docs/architecture/SPEC.md`](../architecture/SPEC.md), statements `XCS-001` to `XCS-008`: the frozen surface, what is not frozen, the patch, minor and major rules, the tolerant-reader rules for clients, deprecation on every surface, no change between the freeze and 1.0.0, the CI checks, and the security exception.
- A changed default that makes an unchanged deployment behave differently is a breaking change. Defaults that should change must change before the freeze (see PD-145).
- A breaking REST change goes under `/v2` beside `/v1`.
- Preview elements are marked `x-horus-preview: true` in OpenAPI and are outside the promise until a minor release removes the mark.
- The freeze date stays 5 February 2027 (PD-135). This entry does not change it.
- Configurable: no. It is a promise to adopters.

**Follow-ups.** Architect: the OpenAPI, schema and catalogue compatibility checks of `XCS-007`, and the API review report at the freeze. Documentation: the wiki compatibility page with the tolerant-reader rules (#119). Maintainers (engineering): #115 acceptance criteria point to `XCS-001` to `XCS-008`.

### PD-141 Both engines list unsupported standard elements as `unsupportedElements`, with one item shape

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issue #380: the Rule Engine lists refused DMN elements under `elements` (items `element`, `id`, `line`, `stage`); the Process Engine lists refused BPMN elements under `problems` (items `code`, `message`, `element`, `elementId`, `line`, `stage`). Which name and item shape do both use from 1.0? |
| Raised by | Review of the BPMN import; issue #380 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21, option 3 |

**Options considered**

1. `problems` in both engines. Consequence: no change in the Process Engine, but `problems` already means validation problems of a draft in the Rule Engine with another item shape, so one name would carry two shapes there.
2. `elements` in both engines. Consequence: no change in the Rule Engine, but the name says nothing on its own, and the Process Engine would split its `problems` list.
3. A new name in both, `unsupportedElements`, with one item shape (chosen). Consequence: both engines change one field before the freeze; the name says what the list holds and collides with nothing.

**Recommendation and decision.** Option 3. Both engines break once now, while 0.x allows it, instead of carrying two names for ever after the freeze. A client that reads both engines has one parser.

**Consequences.**
- The Problem body of `DMN_UNSUPPORTED_ELEMENT`, `EXPRESSION_LANGUAGE_UNSUPPORTED` and `BPMN_UNSUPPORTED_ELEMENT` carries `unsupportedElements`, in document order, at most 100 entries. `violationsTruncated`, already used by both engines for this list, keeps its name.
- Item shape in both engines: `element` (the element name), `elementId` (string or null, at most 200 characters, control characters removed), `line` (from 1), `stage` (`S0`, `S1`, `S2`, `S3` or `not planned`) and `message` (plain English, which may change; the element and stage are the contract).
- The Process Engine keeps `problems` for `VALIDATION_FAILED` and `GUARDRAIL_CONTRACT_INVALID`, which are not refusals of a standard.
- A successful import that ignored vendor extensions returns them in `warnings`, with the same item fields as a refusal's warnings, so a successful import also says what was kept but not read.
- The stage of an intermediate throw event comes from its event definition.
- This is a breaking change and must merge before the freeze; the 0.x release notes name it. Configurable: no.

**Follow-ups.** Architect: both OpenAPI files and the wiki page `Common-Error-Codes`. Maintainers (engineering): #380, before the freeze.

### PD-142 The spreadsheet round-trip stays a CSV format of the engine for 1.0

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issue #39 is still open. To reach 1.0 sooner, should the cockpit convert the spreadsheet in the browser instead of the engine reading and writing CSV (PD-107)? |
| Raised by | Plan to 1.0; issue #39 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21, option 1 |

**Options considered**

1. Keep PD-107: the engine reads and writes CSV through the shorthand reader the cell editor already uses (chosen). Consequence: one grammar and one message catalogue for the file, the editor and the Java API; a host without the cockpit gets the round-trip; errors name the spreadsheet row and column.
2. Convert in the browser. Consequence: no engine endpoint, but a second shorthand reader that can drift from the engine's, errors that cannot name the Excel row reliably, and a format that only cockpit users get. Moving to the engine later would add a format after the freeze.
3. A new `.xlsx` format. Consequence: a spreadsheet library in the release, which needs a licence check and adds weight, for no gain over CSV that Excel opens and saves.

**Recommendation and decision.** Option 1. It is also the faster path now: the shorthand reader and its messages exist for the cell editor, so the engine work is a file layout around them, while option 2 writes a new reader. Reuse is the reason PD-107 chose it, and that has not changed.

**Consequences.** PD-107 stands unchanged. `.xlsx` stays a later candidate. #39 stays in 1.0. Configurable: no.

**Follow-ups.** Maintainers (engineering): #39 as specified.

### PD-143 Imported DMN tables keep the strict error mode through 1.0

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issue #121 asks which error mode an imported DMN table gets: `spec`, as PD-066 decided, or `strict`, which keeps one hash for the same behaviour (`RLE-045`). |
| Raised by | Plan to 1.0; issue #121 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21, option 1 |

**Options considered**

1. Keep PD-125: `strict` until stage S1 brings a construct whose result depends on the mode, then `spec` for newly imported models (chosen). Consequence: no hash changes for the same behaviour; PD-066 applies when it starts to matter.
2. `spec` now. Consequence: the same table gets one hash from YAML and another from DMN, breaking `RLE-045` for no difference in results.

**Recommendation and decision.** Option 1, which PD-125 already decided; nothing new is needed. With #121 moved to 1.1 (PD-144) and stage S1 arriving in 1.1, every DMN table imported in 1.0 is `strict`. Stored versions keep their recorded mode and hash.

**Consequences.** PD-066 and PD-125 stand. Configurable: no.

**Follow-ups.** None beyond #121 in 1.1.

### PD-144 Seven items move to 1.1; calling a child process stays in 1.0

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | To reach 1.0 sooner, which open lower-priority items can move to 1.1: #45, #91, #92, #121, #123, #124, #125, and does #114 stay in 1.0? |
| Raised by | Plan to 1.0 |
| Decision | Decided by the product manager under delegated authority (PD-073), 2026-11-21 |

**Test applied.** An item stays in 1.0 if a bank pilot needs it on day one, or if a four-eyes, audit or masking control depends on it, or if adding it after the freeze would be a breaking change. Effort alone is not a reason.

**Options considered**

1. Move all eight. Consequence: the shortest path, but a BPMN call activity is in the stage S0 coverage that imports already promise, so 1.0 would refuse a common bank pattern it advertises.
2. Move seven and keep #92 (chosen). Consequence: the release keeps every control and the advertised BPMN coverage; the security audit has less new code to review.
3. Move none. Consequence: about seven more items, two of them large, in the stretch before the audit.

**Decision per item**

| Issue | Decision | Reason |
|---|---|---|
| #45 Asynchronous decision log mode | 1.1 | A tuning option for high volume, off by default; the in-transaction log is the stronger audit record, and adding a write mode later is additive |
| #91 Live counts on the process diagram | 1.1 | A supervisor convenience; incidents and task queues already show the work; no control depends on it |
| #92 Call a child process and wait | 1.0 | Bank processes reuse sub-processes such as KYC; call activity is in the stage S0 import coverage, so dropping it narrows what 1.0 accepts |
| #114 OpenTelemetry traces | 1.1 | Metrics, events and correlation ids already give operations a view; traces are additive behind an optional tracer; `TR-OBS-03` is reported, not a gate, at 1.0; designing spans with masked inputs in mind is safer outside the audit rush |
| #121 Import a DMN table from modelling tools | 1.1 | 0.1.0 already imports a single DMN table; the modeller corpus widens what is accepted, which is additive; `TR-STD-25` is reported at 1.0 |
| #123 Historical heatmap per step | 1.1 | Analysis for process owners, not needed to run a pilot |
| #124 Process modeller canvas (Preview) | 1.1 | Already a preview and the first cut candidate; processes are imported and approved without it |
| #125 Business calendar editor | 1.1 | The calendar and its four-eyes change rule live in the engine (PD-131); hosts set calendars through configuration until the editor ships, so no control is lost |

**Consequences.**
- The seven issues move to `track:1.1`, each with a one-line reason.
- The 1.0 exit criteria report `TR-STD-25` and `TR-OBS-03` instead of gating on them.
- Pull an item back into 1.0 only if a named pilot bank needs it before the freeze review and the change is additive.

**Follow-ups.** Product manager: the roadmap and feature map show these items in 1.1. Maintainers (engineering): #92 stays in the plan before the audit.

### PD-145 Recommendation: strict masking by default outside `dev`, before the freeze

| Field | Value |
|---|---|
| Date | 2026-11-21 |
| Question | Issue #311: should `decision-log.require-explicit-mask` default to `true` outside the `dev` profile? PD-132 kept it `false` until a pilot bank finds unmasked personal data. |
| Raised by | Product manager, on the compatibility rule of PD-140 |
| Decision | Not adopted. The product owner kept PD-132 on 2026-11-22 (PD-146) |

**Options considered**

1. Keep PD-132: off by default; guidance and the publish-time warning as mitigation. Consequence: no change for authors. But under PD-140 a changed default is a breaking change after the freeze, so the kill criterion of PD-099 could only fire in 2.0.
2. On by default outside `dev`; `dev` stays off for quick starts (recommended). Consequence: every input in a production rule set says `mask: true` or `mask: false`, so no personal data reaches the append-only decision log by omission. Authors write `mask: false` on inputs such as amounts and tiers. A draft made before the upgrade cannot be sent for approval until its inputs are declared, and the release notes say so. Published versions keep evaluating.
3. On everywhere. Consequence: the same protection, and every quick start in `dev` must declare masks too.

**Recommendation (product manager).** Option 2, decided before the freeze. Three reasons.
- The decision log is append-only. Personal data logged by mistake can never be erased, which conflicts with erasure duties under GDPR and Vietnam's Decree 13. The security review already said a kill criterion that waits for a pilot acts too late.
- After 5 February 2027 the default can no longer change in 1.x. 0.x is the last time this costs nothing in compatibility, the same reasoning PD-139 applied to approval hashes.
- The cost is one word per input for authors, and the configuration page already tells banks to turn strict mode on for production.

**Consequences if accepted.** The default changes outside `dev`, with `false` still allowed as an explicit setting per host or tenant; the rule engine DESIGN 4.4, the wiki configuration page and the release notes change; PD-132 is superseded. If not accepted, PD-132 stands and the default stays `false` through 1.x.

**Follow-ups.** Product owner: decide before the freeze. Architect: the default change, if accepted.

### PD-146 Masking stays opt-in; the engine warns about unclassified fields

| Field | Value |
|---|---|
| Date | 2026-11-22 |
| Question | Issue #311: should `decision-log.require-explicit-mask` default to `true` outside `dev`, as PD-145 recommended? |
| Raised by | Product manager |
| Decision | Product owner decision (2026-11-22). PD-145's recommendation is not adopted. PD-132 stands. |

**Decision.** Masking stays opt-in. A field is masked only when its author declares it sensitive, and classifying fields stays the developer's job. The engine never guesses: a wrong guess is worse than none, because a field wrongly judged harmless is logged in clear into the append-only decision log, and a field wrongly judged sensitive hides data that operators need. To help developers remember, the engine warns about fields that have no classification. The warnings never change behaviour.

1. **At approval and validation.** When a rule set version or process definition is submitted for approval, and on `:validate`, the response lists the input and output fields that have no classification. This is a warning only and never blocks submission or approval.
2. **In the cockpit.** The review screen shows these fields calmly, for example as "not classified", without alarm colours or blocking dialogs.
3. **At start-up.** Outside `dev`, the engine logs one summary WARN with the count of unclassified fields per approved version. It never logs field values.
4. **Silencing.** A property turns the warnings off per deployment, so a bank that classifies elsewhere is not nagged.
5. **No inference.** The engine never infers sensitivity from field names or values.

**Consequences.**
- Issue #311 is answered; `decision-log.require-explicit-mask` stays `false` outside `dev`. No change to the default, so no compatibility break under PD-140.
- PD-145 is not adopted; PD-132 is confirmed. The reopening condition in PD-132 still applies: a pilot bank finding unmasked personal data in the decision log reopens it.
- New issue "Platform: Warn About Unclassified Fields" delivers the warnings.
- Configurable: yes, the warning property per deployment; the warnings are on by default.

**Follow-ups.** Architect: the warning property name and the response field. Documentation: the configuration page explains classification and the warnings.

### PD-147 The 1.0 API freeze no longer gates the 1.0 release

| Field | Value |
|---|---|
| Date | 2026-11-22 |
| Question | Does the 1.0 API freeze (#115) have to happen before release 1.0 (#117)? |
| Raised by | Product manager |
| Decision | Product owner decision (2026-11-22). Amends PD-135. |

**Decision.** The product is still being developed, so the API freeze is not needed for 1.0. Issue #115 stays open and is closed only when the product owner says so. The date in PD-135 (5 February 2027) no longer gates 1.0; when the freeze happens is left to the product owner.

**Consequences.**
- #115 leaves the 1.0 track and is no longer a prerequisite of #117 (Release 1.0).
- PD-140 still defines what a freeze promises when it happens.
- Nothing is closed by this decision.

### PD-148 Release only after a final demo and acceptance test

| Field | Value |
|---|---|
| Date | 2026-11-22 |
| Question | Should the team prepare the 1.0 release now? |
| Raised by | Product owner |
| Decision | Product owner decision (2026-11-22). |

**Decision.** No 1.0 release work starts yet. When all the work is done, including the security audit, the team runs a final demo and acceptance test with the product owner. The product owner decides how and when to release at least one day after that demo.

**Consequences.**
- #117 (Release 1.0) stays open.
- The final demo and acceptance test come first; release steps follow only after the product owner decides.
- Nothing is closed by this decision.

### PD-149 1.0 is one baseline release with BPMN Common Executable

| Field | Value |
|---|---|
| Date | 2026-11-23 |
| Question | What does 1.0 contain, and do the BPMN stages S1 to S3 still follow it? |
| Raised by | Product owner |
| Decision | Product owner decision (2026-11-23). Supersedes the staged BPMN plan of PD-057 and the stage releases 1.1 to 1.3. |

**Decision.** 1.0 is one baseline release. It has a complete Rule Engine with simple UI rule editing, and a Process Engine that supports the BPMN 2.0 Common Executable conformance level: every executable element, plus pools, lanes and message flows. Choreography and conversation diagrams are out of scope.

**Consequences.**
- Full BPMN no longer waits for 1.1 to 1.3. The BPMN element features move to the 1.0 milestone.
- Scope is every executable BPMN 2.0 element, including complex gateway, ad-hoc sub-process and multiple events (PE-F-66 moves to 1.0).
- Full DMN (RE-F-43 to RE-F-47, X-F-26, X-F-27) stays after 1.0, pending the product owner's confirmation.
- Interim tags such as 0.3.0 are not planned. Only the product owner decides releases (PD-148 still applies).

### PD-150 Process models are imported; a built-in modeller comes after 1.0

| Field | Value |
|---|---|
| Date | 2026-11-23 |
| Question | Does 1.0 include a built-in process modeller? |
| Raised by | Product owner |
| Decision | Product owner decision (2026-11-23). |

**Decision.** Teams import process models from standard BPMN modellers such as Camunda Modeler or bpmn.io. A built-in modeller comes after 1.0.

**Consequences.**
- The cockpit canvas editor (CK-F-32) is not part of 1.0.
- Import and display must handle what those modellers produce.

### PD-151 Lean engineering until the baseline

| Field | Value |
|---|---|
| Date | 2026-11-23 |
| Question | How much process does the work need while nobody runs 0.x in production? |
| Raised by | Product owner |
| Decision | Product owner decision (2026-11-23). Defers #113. |

**Decision.** Nobody runs 0.x in production, so until 1.0 ships:
- Each engine's migrations are squashed into one baseline migration, which may be edited until 1.0. From 1.0 on, migrations are forward-only again.
- Tests are required for the bank-grade controls (four-eyes, idempotency, tenant isolation, masking, audit trail) and for engine semantics (BPMN, DMN and FEEL). Other SPEC statements need no traced test until 1.0.
- The cockpit UI test suite stays in the repository. Its CI job is off until the baseline, when the suite is repaired.
- The full CI matrix, benchmarks and the pooler leg run nightly. Pull requests run one Java leg.
- The security audit (#365) runs once, before the baseline.
- Mixed-version tolerance (#113, X-F-10) is deferred until after 1.0.

**Consequences.**
- Nothing is closed by this decision.

### PD-152 Documentation is developer-focused, and four open issues are settled

| Field | Value |
|---|---|
| Date | 2026-11-24 |
| Question | How do #89, #119, #365 and #117 close out before 1.0? |
| Raised by | Product owner |
| Decision | Product owner decision (2026-11-24). |

**Decision.**
- #89 is closed as obsolete.
- #119 is completed as a developer-focused wiki: written for a developer adopting the Process Engine and the Rule Engine for the first time, with concepts, a first-run path, guides and troubleshooting. Public publishing and versioned docs move to #475, after 1.0.
- #365: the team runs the security audit now, and the product owner reviews the result.
- #117: the product owner accepts it after the audit and the tests pass.

**Consequences.**
- The wiki and the generated site are organised around the developer journey: concepts, getting started, guides, troubleshooting.
- Publishing under `/1.0/` with `latest`, and the version switcher, wait for #475.
- Nothing ships as a release from this decision (PD-148 still applies).

### PD-153 Accept INF-04 (plain JSON process variables) for 1.0

| Field | Value |
|---|---|
| Date | 2026-11-24 |
| Question | Audit finding INF-04: process variables are stored as plain JSON without application-level encryption. Accept or remediate before 1.0? |
| Raised by | Security audit (#365) |
| Decision | Product owner decision (2026-11-24). INF-04 is accepted for 1.0. |

**Decision.** Process variables (`pre_instance.variables_json`) are stored as plain JSON in the database, with no application-level encryption. Protection relies on database and disk encryption at rest, plus operational discipline: guidance to keep secrets out of variables, mark sensitive fields `mask:true`, or store them outside and keep only a reference.

Application-level encryption of variables is a post-1.0 roadmap item (issue #594). Delivered in 1.1 as an opt-in setting (`PRE-525` to `PRE-529`); the default stays plain JSON, so this decision still describes a host that does not turn it on.

**Consequences.**
- The threat model is updated to record acceptance for 1.0.
- Hosts are advised in deployment and configuration documentation to encrypt the database and disks, limit database access to the application role, and keep secrets out of process variables.

**Follow-ups.** Security team: document the control in the deployment guide. Architect: open the post-1.0 issue.

### PD-154 The pilot deploys with Docker Compose on VMs (D1)

| Field | Value |
|---|---|
| Date | 2026-11-30 |
| Question | Which environment runs the 72-hour soak and the pilot? |
| Raised by | Maintainers, from the production-readiness gate |
| Decision | Product owner decision (2026-11-30). |

**Decision.**
The pilot deploys with Docker Compose on virtual machines. Helm comes later, when there is a production customer.

**Consequences.**
- The install steps are in [PILOT-INSTALL-VM.md](../PILOT-INSTALL-VM.md).
- The 72-hour soak (R6) runs on this setup.
- A Compose-to-Helm production guide is opened as an issue.

### PD-155 Pilot SLA figures, retention and recovery targets (D2)

| Field | Value |
|---|---|
| Date | 2026-11-30 |
| Question | Which SLA figures does the pilot promise? |
| Raised by | Maintainers, from the production-readiness gate |
| Decision | Product owner decision (2026-11-30). |

**Decision.**
- Rule evaluation: 2,000 per second at p95 under 20 ms.
- Process start: 100 per second at p95 under 250 ms.
- Recovery point objective 1 minute, recovery time objective 5 minutes.
- Measured basis: rule evaluation about 4,000 per second at p95 8.6 ms; process start 279 per second at p95 113 ms (cold start 89 per second at p95 408 ms); disaster recovery drill RPO 11 s and RTO 15 s. The figures are set at about half of the measurements.
- History retention (`history.retention`) is built in 1.2. The pilot keeps all history.

**Consequences.**
- The figures go into the support policy and [PILOT-INSTALL-VM.md](../PILOT-INSTALL-VM.md).
- R15 passes with this decision; the retention setting is an issue for 1.2.

### PD-156 Extend the Tomcat CVE exception to 2027-01-10 (D3)

| Field | Value |
|---|---|
| Date | 2026-11-30 |
| Question | Extend the exception in `.grype.yaml`, or upgrade now? |
| Raised by | Maintainers, from the production-readiness gate |
| Decision | Product owner decision (2026-11-30). |

**Decision.**
The exception is extended 30 days, to 2027-01-10. The Tomcat and Spring Boot upgrade happens after the pilot starts, before that date.

**Consequences.**
- `.grype.yaml` is updated to expire on 2027-01-10 (R10 passes once it does).
- The upgrade is tracked in #653 with the due date.

### PD-157 The pilot release is tagged v1.1.0 only on the owner's order (D4)

| Field | Value |
|---|---|
| Date | 2026-11-30 |
| Question | When and how is the pilot release tagged? |
| Raised by | Maintainers, from the production-readiness gate |
| Decision | Product owner decision (2026-11-30). |

**Decision.**
The pilot release is tagged v1.1.0, only once the readiness gate reads ready and on the owner's explicit order. Nobody tags before that.

**Consequences.**
- No tag is created by this decision.
- The sign-off row in the readiness page stays empty until the owner orders the tag.

### PD-158 Accept the encryption residual risks for the pilot (D5)

| Field | Value |
|---|---|
| Date | 2026-11-30 |
| Question | Which residual risks of variable encryption does the pilot accept? |
| Raised by | Maintainers, from the production-readiness gate |
| Decision | Product owner decision (2026-11-30). |

**Decision.**
The pilot accepts three residual risks:
- variable encryption is opt-in;
- fields needed for queries stay unsealed: business key, correlation keys, event names, the idempotency request hash and error text;
- published events leave the engine.

Condition: the pilot kickoff includes a review with the bank of which variables to encrypt.

**Consequences.**
- The pilot guide documents the review and the three risks.
- A kickoff checklist for the review is an issue.

### PD-159 Follow-up issues and conditional sign-off (D6, D7)

| Field | Value |
|---|---|
| Date | 2026-11-30 |
| Question | What follows the pilot decisions, and who signs off? |
| Raised by | Maintainers, from the production-readiness gate |
| Decision | Product owner decision (2026-11-30). |

**Decision.**
- D6: six follow-up issues are opened: history retention setting (1.2), Tomcat and Spring Boot upgrade due 2027-01-10, Compose-to-Helm production guide, pilot kickoff variable-encryption review checklist, penetration test (1.2, R9), and the pilot VM install guide with the SLA figures.
- D7: sign-off is conditional. When the gate reports ready, the maintainers report to the product owner, and he orders the tag.

**Consequences.**
- Existing issues are reused where they cover the item: #653 (upgrade) and #660 (penetration test).
- The tag follows PD-157.
