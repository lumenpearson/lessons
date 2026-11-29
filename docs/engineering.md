# Engineering practice

How this project is built, tested and changed, read against the engineering practice Airbnb
has published for its Android app and its services — with one standard: **a practice is
taken only where it beats what is already here, and what is already here is pushed further
where it can be.** Airbnb is not the model. Almost nothing about a company of thousands of
engineers transfers to one owner and a handful of agents, and several of its practices are
weaker than this repository's own. It is the comparison because it has written down, with
numbers, which practices paid for themselves, which makes it possible to say of each one
whether it would pay here.

Each section says **what Airbnb does**, with the source; **what this repository does
today**, checked against the tree; **where this project is already ahead**, when it is; and
**what is left**, as an issue under epic #626. A practice adopted here is a rule in
`CLAUDE.md`, a test, a gate or an agent, not a sentence in this file — this file is where
the reason for it is kept, and the place an agent reads before proposing a new kind of test,
a new check or a new shape of the build.

Two sections at the end are as load-bearing as the rest. «Where this project is already
ahead» names the practices here that no Airbnb post matches, and the issue that takes each
one further. «Dropped from the analysis» names the Airbnb practices judged weaker than what
is here, or bound to Airbnb's size, so that a later reader finds a decision rather than an
oversight.

## Testing

### A local tool gets a small, independent feedback loop

The approved console design (#308) applies the same boundary-first principle as
the testing practice below: a runner is tested with fake commands, and a screen
with controlled state. The project already holds product rules below the UI; a
local maintenance tool does not need another fleet of Android scenarios to prove
queueing, cancellation or secret redaction. Stage 6a therefore has an isolated
Python project and a small behavioral suite, including Textual's headless pilot.
Device and warmup adapters in 6b use injected replies at this same layer, covering
install refusals, selected-owner consistency and volatile logs without a device
or live HTTP request. Actual external execution remains a separate result.

Its path-routed CI job runs on Linux and Windows because process ownership and
cancellation use different OS primitives. Both jobs run only the console's light
tests and Ruff. Tests never start Gradle, Buf, adb, a host or an emulator. The
existing CI aggregate requires these jobs, and the console's task-parity contract
accounts for every current CI job/action/script or a specific reviewed exception.
This adds fast checks for a new shipped tool while retaining the repository's
stronger protections against silently skipped gates and secret-bearing commands.

We do not add a console snapshot catalogue or repeat unchanged product suites
for each helper edit. One focused correction check and the complete affected
candidate precede delivery; exact-head CI and real external/device acceptance
remain separate facts. Source work on independent approved subprojects proceeds
while a device or shared-resource gate waits. A blocked emulator is a bounded
acceptance item, not a lock over all programme development.

### A screen is a function of its state

**Airbnb.** Every screen of Airbnb's Android app exposes one immutable state
object (Mavericks, and on Compose its successor Trio), changed only by reducers, so that the
screen is a pure function of it. The test suite is built on that: each screen declares a
canonical *default* state and named *variants* of it, one changed value per variant, and the
same mocks drive the screenshot tests, the interaction tests and the view-model tests, which
start from a mock state, call one function and assert the exact state that results
([Better Android Testing, parts 1 and 4][bat1]; [Trio, part I][trio1]). Espresso suites and
recorded network «tapes» were dropped as too flaky and too costly to keep current.

**Here.** The domain is tested where it lives — `:core:model` is pure JVM, and
`ScheduleEngine`, `AlertPlanner` and the widget's size ladder are tested without Android at
all — and about two dozen screens, sheets and rows are composed under Robolectric with a
Russian locale and a phone's width (`docs/architecture.md`, «Testing»). Previews exist for
the design system's components and a few sheets, but **no screen has a canonical set of
states**: each Compose test builds the state it needs by hand, a `@Preview` builds another,
and for most of the interface compilation proves the types line up and says nothing about
the screen. There is no screenshot test of any screen or of any of the widget's twelve sizes,
and no test presses every control a state draws.

**The rule this project takes.** Test at the cheapest layer that can hold the question — the
model, then the view model, then the screen at a fixed state, then an interaction — and write
the screen's states once, so that the preview, the screenshot and the interaction test draw
the same thing. The `android-tests` agent carries the layering.

**Where this goes past Airbnb.** Airbnb enforces the mocks with a lint rule on screen naming;
the proposed test in #628 will *discover* every screen, the way `ResourceTranslationTest`
already discovers every module that ships strings instead of listing them. A view-model
test will show that the view model can produce each named state. Neither the discovery test
nor those shared mocks exists yet. Left: the screens' states (#628) and the presses over
them (#629).

### Screenshots are a test, not a picture

**Airbnb.** Every mock of every screen is screenshotted automatically, and the
report of each commit is compared with `master`'s in Happo; a change is *approved* in its
interface and the pull request waits for that approval, which is approval testing rather
than a pixel threshold ([part 2][bat2]). The same run gives every mock leak detection,
accessibility checks and a simulated process death for free, and the accessibility checks —
large font among them — block a merge ([accessibility][a11y]). Showkase generates the
permutations — dark, right-to-left, font scale — from the previews themselves
([Showkase][showkase]).

**Here.** None. The visual decisions are argued in `docs/design.md` and checked by a person on
a device (milestone 9); a regression between two such walks is invisible. The way to get
screenshots without a device is a JVM screenshot library over the Robolectric tests the
project already runs, which is a decision about one dependency and its version — copied from
a project that builds, like every version here. The goldens are committed and reviewed in the
pull request that changes them, which is approval testing without a service to approve in:
the diff is in the review, where every other change of this repository already is. Left: #627.

### A flaky test is a defect

**Airbnb.** Flakiness is fixed once, in the infrastructure, because every feature uses the
same patterns: asynchronous work goes through entry points a test can block, time is read
through a wrapper a test can freeze, storage is cleared after each mock, images load
synchronously, and lint forbids reading state that is not mocked ([part 6][bat6]). Before
that, stability was measured as a *flip rate* from hourly runs of the suite
([integration tests][fastit]).

**Here.** The rule is already the right one — a test that failed once and passed alone is
filed (#355) rather than retried — but finding it depends on somebody reading a red run. No
job reruns the suites to find the tests that disagree with themselves, and no report is kept
from which a rate could be read. Left: #645.

## Contracts

### The phones in the field are the client

**Airbnb.** Services moved off the Rails monolith onto Thrift IDLs because untyped
contracts had caused incidents; CI runs a backward-compatibility check on the schema — a
changed field type or id breaks the build — and a schema linter beside it
([Building services, parts 1 and 4][svc1]). Each endpoint has YAML request and response
fixtures validated against the schema, used as the client's mocks *and*, in the deploy
pipeline, as the producer's own contract test, which locks a deploy on a mismatch
([part 4][svc4]). Ghost Platform, the server-driven UI, exists partly so that a change does
not wait for app-store adoption ([Ghost Platform][gp]) — the problem this project has without
that remedy.

**Here.** v2 is a proto contract checked by `buf lint` and `buf breaking` against the base on
every pull request that touches it, with `test_contract.py` holding what Buf cannot read
(#299). The server checks that `openapi-v1.json` matches FastAPI's v1 phone API and compares it
against the pull request's pinned base (#638). From `server/`, regenerate it with
`python -m scripts.check_openapi_v1 --write`. The check catches removed operations and
response fields, narrower schema constraints, and new required request inputs. Document an
intentional break in the pull request with its required minimum Android version code and
rollout. The current minimum-client gate applies to v2. Explain how the rollout protects
clients that still call v1 before approving an exception. This comparison checks defined
schema properties. Untyped dictionaries such as health and warmup still rely on explicit
behavior tests. The server and Android app need shared response fixtures in place of hand-written JSON
copies (#639).

### One service, two versions, compared on the same data

**Airbnb.** Where Airbnb needed to know that a new system answers as the old one did, it
replayed real traffic against both and compared: production MySQL workloads are captured at
the proxy and replayed against two targets before an upgrade ([replay testing][replay]).
Viaduct's rewrite ran the old and the new API side by side rather than in one cut-over
([Viaduct five years on][viaduct]). Shadow-traffic diffing between services is often
attributed to Airbnb and is not in anything it has published, so it is not cited here.

**Here.** v2 serves the same rules as v1 through the same services, and
`test_contract_mirror.py` holds the messages level with the schemas they mirror — the
shapes, not the answers. No test asks a v1 read and its v2 twin the same question over the
same database and compares what comes back. Left: #640.

### One file both sides read

**Airbnb.** Per-endpoint fixtures are validated against the schema and reused as the client's
mocks and the producer's contract test ([Building services, part 4][svc4]) — two consumers of
one file, kept honest by a deploy that locks on a mismatch.

**Here.** `tests/vectors/diary_protocol.json` already does this for the two diaries' sign-in
protocols: the server's `test_diary_protocol_vectors.py` and the phone's
`DiaryProtocolVectorsTest` read the same bytes, so neither side can drift alone. The app's
other DTO tests decode copies written by hand (`BundleJsonTest`). The vectors are the pattern
that beats Airbnb's — no deploy pipeline needed, a test on each side is the lock — and #639
extends it to every payload the app reads.

### The transport reads the same contract

**Airbnb.** The shared schema and producer/consumer fixtures above prevent two
implementations from agreeing only with their own copies ([Building services, part 4][svc4]).

**Here.** Android transports 5a, approved under #273, extends the existing Buf
freshness job to Java lite messages and Connect Kotlin clients. The generators and
their runtimes are pinned together by the existing server contract test; generated
Android changes select that same Contract job. This reuses one contract and one
gate rather than adding a second Android schema or a separate CI pipeline.
Literal-byte codec tests belong on the JVM, where they are cheap and deterministic.
Their limit is reflection after shrinking: the plan also requires a bounded call
through the signed, minified app to prove that a real error detail still decodes.
Neither a debug codec test nor release assembly alone establishes that result.
The approved design keeps generated types behind domain-valued remotes; migrating
schedule and join does not require migrating the remaining repositories at once.
The deployment canary machinery is still unnecessary for this contract check;
the existing exact-source CI, production and installed-APK checks remain the
delivery boundary. The pinned official plugins reproduce both generated trees
locally; delivery also requires remote CI freshness and the minified 5a call.

The 5a REST DTOs read canonical samples from the server's actual protobuf-py
runtime. The writer compares by default and updates only on an explicit switch;
coverage checks include nested descriptor growth and each oneof alternative.
Android reads those same files strictly, exercises request encoding as well as
response decoding, and keeps unknown enum values without dropping their neighbors.
The existing CI selector runs both consumers when a golden changes. This extends
the shared-fixture pattern above without adding another build system or CI job.

The independent 5a review found that coherent sending alone does not establish
ownership of a delayed answer. Deterministic deferred-response tests use the real
preferences/token cipher, cache orchestration and tag adapter to hold class
switches, token replacement, exit, server changes and partially applied writes.
Actual REST/Connect/HTTP2-gRPC fixtures separately hold the request-local identity
through success/refusal and stale-validator refusal before the wire. A shared
short persistence gate costs less than holding a network request lock and lets
the next membership operate while an old request waits. The official RPC adapter
receives a per-call tagging view that reuses the base pool/dispatcher/timeouts;
an identity assertion holds that resource boundary. These are existing JVM layers,
not a new emulator suite or CI job. The ten original defect regressions failed
before the fix and then passed with the complete Android suite.

The final 5a device check is an opt-in release-target AndroidTest APK, signed with
the tested app's certificate and built from the same reviewed master commit.
The existing APK workflow supplies it as a separate artifact; the ordinary app
artifact never collects the test APK. Build-property reach tests hold those
connections and the source/signing guards. This is the one question a JVM test
cannot hold: whether R8 preserved the lite codec and binary ErrorInfo registry.
One schema-valid code that the alphanumeric issuers cannot produce must become
the public UnknownCode outcome through minified Connect. A server fixture holds
that it creates no phone membership/device and consumes exactly one throttle
attempt. No retry, account setup or family installation belongs to this check.

APK49 exposed a separate boundary before the test could start (#743):
AndroidJUnitRunner called `androidx.tracing.Trace`, but neither signed APK
defined it. The separate test also retained references to four public target
types that app R8 had eliminated. AGP applies the app mapping to the test APK;
that cannot restore an app declaration with no surviving mapping. This is the
[test/app retention problem described by AndroidX Test](https://github.com/android/android-test/issues/2167).
The same actual DEX inspection found settings-copy/getter, Result boxing and
Kotlin facade calls whose target members were removed or optimized. Read the
cached original declarations too: two facade methods are inherited, so class
strings or direct-only member lookup are insufficient. The four actual test
coroutine subclasses also retain invokeSuspend/create overrides whose target
names or argument order had changed. Only these two callback members keep their
ABI; other bridge names may still be obfuscated. The measured bridge is
seventeen types, twenty-five methods and one field; none is a transport
implementation. Class-retention annotations with no callable use are not roots.
Keep Airbnb's cheapest-layer rule: existing build-property tests hold native-only
registration and a narrow allowed declaration surface; actual packaged DEX
linkage checks the optimizer boundary before paying for another device run.
Only the measured external entry points may become native-check target roots,
with obfuscation and internal optimization allowed. No codec, generated message,
remote or repository implementation gets a harness keep. The ordinary release
does not receive these roots. This makes the device artifact a testable minified
target, not byte-for-byte proof of ordinary release entry-point optimization;
the live ErrorInfo/codec question still requires its actual signed device result.
There is no new CI job, dependency or framework, and no runner failure is counted
as a repository call or successful cleanup inside the test.

Build Tools 37 changed apksigner's certificate labels from numbered signers to
signature schemes (#740). The unchanged workflow failed its certificate guard
on the same two APKs, both signed with one private fixture key, with 37 while
passing with 36;
the retained signed APK46 also verified under both tools. Keep this question at
the existing shell-test layer: execute the committed verifier script with
recorded output shapes, hold its success receipt and refusal for differing,
missing or unverified identities, and exclude source stamps. Real retained APKs
and the official tool archives establish the output provenance; shell fixtures
do not claim to perform cryptographic verification. No new CI job, framework or
SDK pin is needed, and signing configuration remains unchanged.

The first signed native build exposed a distinction that ordinary CI could not:
selecting release as AndroidTest's target also makes Robolectric use the release
manifest, without Compose's debug-only host activity (#737). Keep Airbnb's
cheapest-layer rule here: the existing workflow shell tests execute the actual
Build script with a recording Gradle stub, holding the complete ordinary JVM
gate, native-only packaging arguments and failure short-circuit. Native builds
pay for a second Gradle invocation so the release-target property applies only
to packaging. They still run every existing JVM test first, then minify both
APKs; ordinary production gains neither a test activity nor a keep rule. This adds no
CI job, test framework or device check. Real focused Compose tests and the
complete suites separately verify the configurations the shell test records.

## Delivery

### A merge is a deploy, so the deploy is checked

**Airbnb.** Every service deploys through Spinnaker with automated canary analysis on by
default, its delivery configuration in code; the move onto it was driven by per-service
dashboards of what the canary had prevented, automated pull requests, and finally a
deprecation date for the old tool ([continuous delivery][cd]). The test pipeline runs shallow
integration tests in CI and the deep ones in the delivery stage
([test pipeline][pipeline]).

**Here.** A merge to `main` deploys itself to Vercel, and nothing asks the new deployment
anything. `GET /api/v1/warmup` already answers the question that matters most — is the
database at the revision this code expects — and the tick's self-check notices a broken
deployment within the next tick, but only once an external cron has called it and only for
what the self-check covers. A failed deployment is undone by promoting the previous one
by hand. Left: #641.

The migration rule follows the same compatibility principle. Revisions after `0019`
declare `MERGE_SIDE` and document any removal of stored data in `DESTROYS`. The server suite
compares those declarations with the source of the upgrade operations without importing
revisions or connecting to a database (#642).

### Switches, not reverts

**Airbnb.** Flags live in code and are served by ERF, Airbnb's experimentation platform,
which folded feature flags into experiments so that both get *Safe Deploys*: exposure raised
in stages by a ramp controller, and an automatic stop when a core metric drops
([ERF][erf]; [safeguarding changes][safe]). Dynamic configuration (Sitar) is code in Git,
schema-checked in CI, reviewed, rolled out by stages with a fast rollback, and has an audited
emergency path ([dynamic configuration][sitar]).

**Here.** On the server, every optional integration is off until its setting is set, and the
startup log says which are off (`Settings.disabled_features`) — a stronger rule than a flag
service, because a switch here cannot exist without saying what «off» means and announcing
itself. #637 carries that rule to the phone: a switch with a compiled-in default, read from the
bundle, logged by the app like the server logs its own. On the phone, nothing can be
switched off after install: a feature that misbehaves on an installed APK is fixed by a new
APK, and nothing in this project has ever been released, so there is no channel to ship one
through yet (#127). Left: #637.

### `main` stays green

**Airbnb.** Evergreen, Airbnb's merge queue, requires every commit on the main line to
pass every check as if the changes had been merged one at a time, and verifies independent
changes in parallel from the build graph, across thousands of merges a day
([Evergreen talk][evergreen]). Engineers deploy their own changes, in small batches
([engineering culture][culture]).

**Here.** One required check, «CI», which needs every job and passes only when each succeeded
or was skipped (#424). What it cannot see is two pull requests that each pass against the old
`main` and break the new one together — which is what several agents working at once in this
repository can produce, each on a branch of its own. A merge queue runs the check
on the merge result before it lands; GitHub offers one only to repositories an organization
owns, so what is in reach here is the ruleset's «up to date before merging» on «CI» (#646).

## Static analysis

### A lesson becomes a rule, not a paragraph

**Airbnb.** What Airbnb wants everyone to do, it makes a tool do: custom ktlint and Android
Lint rules hold the accessibility rules and the testing patterns ([accessibility][a11y];
[part 6][bat6]), the test generator relies on a lint-enforced naming of screens
([part 7][bat7]), and the services' alerts are generated from annotations in the IDL rather
than written per service ([part 2][svc2]).

**Here.** The strongest instance is on the server: `test_service_layering.py`, `test_watch.py`,
`test_ci_paths.py` and their neighbours walk the tree and fail on the mistake a paragraph of
`CLAUDE.md` used to warn about. The Kotlin side has fewer: detekt's default rules, lightly
tuned, and five baselines (about 490 entries), `StabilityPromiseTest`, `ResourceTranslationTest`,
and a `grep` for Russian in Kotlin that a person has to remember to run (#315). The traps
`CLAUDE.md` lists for Kotlin — `LocalDateTime.now()`, `ZoneId.systemDefault()`, a
`pointerInput(Unit)` that closes over a plain `val` — are caught by reading. Android lint is
not a gate, no Kotlin formatter is checked, and on the server ruff selects five rule families
and mypy asks one question.

The existing pytest gate also treats the two deprecations from #391 as errors:
per-request httpx cookies and Starlette's old HTTP 422 alias. Their existing
behavior tests were seen red with those filters before the calls were replaced.
The filters name only these warnings, so another warning remains visible rather
than being suppressed by a broad compatibility exception.

The primary server/Android gate declarations are held level too: `test_gate_lists.py`
compares `CLAUDE.md` and `AGENTS.md` with CI and checks that the allowed command
prefixes cover them (#659). Mutation cases remove a gate from each source and add
one to CI, including after an install in the same shell line. Development commands
permitted by a broad prefix remain optional; permission alone does not declare a gate.
The settings file is an input to the test, so its changes run the server suite.

Published current suite totals use the same principle (#660). A standard-library
reader compares complete JUnit results with `docs/counts.json` after each existing
test gate; the server suite holds the current declarations in seven documents and
architecture's current per-module breakdown. Included Gradle module names are held
by the server post-check, so raw pytest can produce a successful complete report
before an intentional module-set update is regenerated. A missing report set for
a previously positive module needs explicit acknowledgement of an intentional zero.
This takes Airbnb's tool-enforced consistency
without adding another test framework or a separate CI job. Historical run counts
remain evidence, not current declarations. Regeneration writes only the measured
JSON facts; it does not rewrite prose or treat collection as a completed run.

**Where this goes past Airbnb.** Airbnb's rules encode its standards. The rules here encode
this project's *defects*: each is born from an issue, its message names the issue and the
right call, and it ships with a test that is red on the code that produced the defect — the
suites' own «seen red without the fix» rule, applied to the linter. The one principle worth
keeping from Airbnb's style guides ([Swift guide][swift]) — a rule a tool can fix, the tool
fixes — is a condition on every rule added, not a project of its own. Left: the rules for the
Kotlin traps, with the two Android Lint checks that matter folded in (#632),
the time-zone and async families in ruff (#644) and mypy ratcheted a code
at a time (#643).

## Changing a lot at once

### Large changes are a pipeline

**Airbnb.** Airbnb moved 3.5 thousand test files from Enzyme to React Testing Library in
six weeks against an estimate of a year and a half. Each file went through a fixed chain of
steps — refactor, tests, lint, types — and the model was called only when a step failed, with
that step's errors, up to about ten times; files were stamped with their step, and a *sample,
tune, sweep* loop over five to ten failing files at a time took the success rate from 75 to
97 per cent, the rest done by hand. The deciding factor was which related files went into the
context, not the wording of the prompt ([LLM test migration][llm]). Its TypeScript migration
left every remaining error suppressed with an explaining comment, so that what was left
could be counted ([ts-migrate][tsm]).

**Here.** The decompositions under `docs/specs/*-android-decomposition-*-plan.md` already run
task by task with a gate after each; the `large-refactor` skill writes the method down for
every change of that shape — a baseline burn-down, a rule ratcheted across a package, a rename
— so that the next one starts from it.

## Observability

**Airbnb.** Services emit standard metrics under one naming scheme into templated dashboards,
their alerts are generated from the IDL, and a production-readiness checklist precedes a
launch ([Building services, part 2][svc2]). Alerts are code: a pull request shows the alert
diff and backtests it against history, which cut alert noise by nine tenths
([alert development][alerts]). Incidents get a timeline, a blameless review and follow-ups
with deadlines ([incident management][incidents]).

**Here.** The server reports to Sentry where `SENTRY_DSN` is set, rebuilding every event from a
list of what may leave (152-ФЗ), and the tick's self-check tells the owner when a check changes.
**A crash on a phone reaches nobody unless its owner sends it**: `CrashReporter` keeps a dated
report on the phone, and only while the debug mode is on, and the bug-report sheet is the one
way off it — so nothing counts how often the app dies, on which version, or after which
release. Nothing states an objective — how many
ticks a day should arrive, how many requests may fail — so nothing can say that one is being
missed. Left: a decision on crash reports (#636), and the objectives (#647).

## Documentation and agents

**Airbnb.** Airbnb's Swift guide now ships an AI skill that carries only the rules that
cannot be autocorrected, because the rest are the formatter's ([Swift guide][swift]); the
iOS module types are documented in source control beside the code they govern
([iOS productivity][ios]). Review was never mandated and spread by example, with a member of
the owning team reviewing ([engineering culture][culture]).

**Here.** Designs are agreed before they are built and kept under `docs/specs/`, dated, with a
plan per sub-project; every defect gets an issue before its fix; the agent configuration is
one agent per area that has produced a defect; and the server's tests read the documents —
the migration head in every one of them (`test_schema_version.py`), the CI paths against what
the suite reads (`test_ci_paths.py`). None of that is in anything Airbnb has published. The
cost this repository pays that a company does not is context. Every session reads
`CLAUDE.md`. #648 shortened the active guide and moved its earlier examples and incident
history to the [guidance archive](history.md#agent-guidance-before-the-648-compaction).

**Where this goes past Airbnb.** Airbnb's Swift skill keeps the rules a formatter cannot fix.
The rule here is sharper and checkable: **a trap that a test or a lint rule holds is one line
in `CLAUDE.md`, pointing at what holds it; only a trap nothing holds gets its paragraph.** The
pull request template now asks, for every fix, what holds it — a test, a rule, or «nothing
can, because …» — so the answer exists when the paragraph is cut. And the documents that
agents read get the tests the other documents already have: that every file, test and command
an agent names exists (#661), that the gate commands are one list across `CLAUDE.md`,
`settings.json` and `ci.yml` (#659; bare `pytest` was in two of the three), and that the test
counts are one generated fact rather than seven hand-edited copies (#660).

For #661, `test_instruction_references.py` now holds current inline navigation in
CLAUDE/AGENTS and every Markdown document under .claude against public source names
and real Python/Kotlin test definitions. It follows the same tool-enforced
consistency as the document guards above; it does not execute examples, read private
configuration or establish that a command is semantically correct. Historical test
names are prose, and optional local configuration, routes and placeholders are
explicit categories. No additional dependency or CI job is introduced.

The filename inventory spans the repository, including a future component whose
name no current path filter knows. Therefore Server runs on every changed path;
otherwise deleting a referenced file in that component could merge green. Android
and Contract retain their own filters. This spends a complete server run on changes
previously skipped, in exchange for guarding moves without a manually synchronized
list of folders. Fixtures hold removed paths/definitions, comments and strings,
untracked source, command selectors, Markdown spans and the CI admission rule.

## Where this project is already ahead

Practices here that no Airbnb post matches, each with the issue that takes it further. They
are listed so that nobody proposes replacing one with a weaker import.

| Practice | Where it is | Further |
| --- | --- | --- |
| A test is kept only once it has been seen red on the code without the fix | `server-tests`, `android-tests` agents | the same rule for every lint rule added (#632) |
| A defect gets an issue before a fix, with the failure scenario, and the pull request closes it | `CLAUDE.md`, `github-pr` skill | the fix says what holds it (the template; #648) |
| The documents are read by tests: the migration head, the CI paths, what «CI» needs | `test_schema_version.py`, `test_ci_paths.py`, `test_ci_required.py` | the agents' names (#661), the gate commands (#659), the counts (#660) |
| One file both sides read | `tests/vectors/diary_protocol.json` | every payload the app reads (#639) |
| A switch cannot exist without saying what «off» means and announcing itself | `Settings.disabled_features` | the phone's switches (#637) |
| A migration declares which side of the merge it goes on | the `migration` skill, each revision's docstring | declared in code and checked (#642) |
| Discover, do not list | `ResourceTranslationTest` over every module | the screens' mocks (#628) |
| «Written, never run» is a legitimate status, and a false claim of verification is not | README «Honest status», the template | the counts it quotes held by CI (#660) |
| Versions are copied from a project that builds, never guessed | `libs.versions.toml`'s header | every dependency the issues above add |

## Dropped from the analysis

Airbnb practices read and set aside, with the reason — either weaker than what is here, or
an answer to a size this project does not have. Each was an issue for a day (#630, #631,
#633, #634, #647) and is closed with the same sentence, so that the decision has a number.

- **Two thousand typed modules, affected-module CI, Bazel** ([Trio, part II][trio2];
  [part 7][bat7]; [Bazel][bazel]). Answers to a build that took twenty minutes. Five modules
  build in one; sub-project 4's decompositions are the right scale of split, and a
  feature-module cut before they finish moves the same classes twice. Reopen when `:app`
  still hurts after them (#631).
- **Convention plugins.** Build hygiene Airbnb has published nothing on; the one duplicated
setting that can bite — detekt falling back to its defaults in silence — is to be held by
the test proposed in #632 instead (#630); that test is not implemented by this pull request.
- **Formatting as a gate, Android lint as a gate** ([JavaScript guide][js];
  [Mavericks' detekt setup][mvdetekt]). Neither half has produced a defect from formatting,
  and generic lint is one more baseline to ratchet; the two lint checks that matter here go
  in with the project's own rules (#633, #634).
- **Happo, Showkase, Mavericks, Epoxy, Trio.** Each is a library carrying Airbnb's View-era
  history or its scale. The idea under each — committed goldens, generated permutations, one
  state per screen — is taken without the dependency.
- **ERF, Safe Deploys, Spinnaker canaries.** Experimentation and staged rollout need traffic
  to measure; one deployment with one class has none. A deployment is checked by asking it
  (#641), and a feature is switched off by a setting that announces itself (#637).
- **Objectives and alert backtesting.** A dashboard for one deployment and one owner is a
  dashboard nobody reads; the self-check alerts on a change, and the one promise with a
  number is kept by the external cron (#647, #120).
- **A merge queue.** Right, and unavailable: GitHub offers it to organization-owned
  repositories only. The strict «up to date» policy on «CI» is what is in reach (#646).
- **Server-driven UI, a service per domain, a DI framework.** The reasons are in the next
  section.

## What is deliberately not taken

- **Dependency injection by framework.** `Graph` is hand-written because the widget and the
  worker need repositories from entry points Hilt does not inject cleanly (`CLAUDE.md`,
  «Architecture»). Airbnb's scale is the reason for its DI; this project's scale is the reason
  against one.
- **Server-driven UI.** The bot is already the one screen the server draws, and the app's
  screens are few enough that shipping them is cheaper than a renderer for a server's
  description of them.
- **A service per domain.** The server is one process on purpose — one cold start, one
  database, one set of services both shells call. What Airbnb's move to services teaches that
  does transfer is the comparison of old and new on the same traffic, which is above.

## How Airbnb's automation runs, end to end

The sections above take Airbnb's practices one at a time. This one shows how they join into
three loops, because the joins are where the automation is: a rule that nobody has to
remember, because a machine runs it at a fixed point. Each loop ends with what this project
has in its place, by issue. The diagrams are Mermaid, which GitHub renders.

### The Android loop: a pull request

A developer does not write a UI test. They declare the states a screen can be in, and the
pipeline writes the tests, decides which to run, runs them on real devices in parallel, and
reports back as a diff a person approves.

```mermaid
flowchart TD
    PR[Pull request] --> AM[Affected modules<br/>changed files → modules → dependents]
    AM --> GEN[Generated tests<br/>one JUnit method per screen]
    AM --> MOCK[Mock states<br/>default + named variants]
    AM --> LINT[Custom lint<br/>naming, no unmocked state]
    GEN --> FTL[Firebase Test Lab<br/>Flank shards of ~3 minutes]
    MOCK --> FTL
    FTL --> SS[Screenshots<br/>every mock → Happo]
    FTL --> IT[Interaction records<br/>every press → JSON → Happo]
    FTL --> COV[Coverage<br/>JaCoCo, merged]
    SS --> C[Keyed PR comment<br/>blocked until the diff is approved]
    IT --> C
    COV --> C
```

**How the tests are written without anybody writing them** ([part 7][bat7]). At the start of
the CI job, before the project builds, a Kotlin script walks the source and asks the Kotlin
compiler for the AST of every file, collecting the names of the screen classes — a lint rule
holds them to a naming convention so that a name is enough to find them, and a screen that
turns out not to be a Mavericks one is skipped at run time. KotlinPoet then writes one JUnit
file into the instrumented source set: one test function per screen, named from the screen's
fully qualified name, whose body only hands that name to a base test class; the base class
(one test activity, [part 5][bat5]) loads every mock state of the screen, screenshots it,
walks its presses and records what each did. Parameterised JUnit tests were rejected for one
reason — «parameterized tests do not work with test sharding» — and annotation processing
for another: a test file that cannot be generated statically cannot be chosen before the
build. The script sees each file alone and cannot follow references, so it makes best
guesses, in seconds, and the mock variants are not enumerated — each function runs all of
them, split into script-readable groups when a screen has too many.

**Which tests run.** The pipeline diffs the branch against its base, maps the changed files to
their modules, adds every module that depends on them through the dependency graph, and the
script leaves out every screen in a module not on that list — for speed and «to save money
on Firebase costs». One file holds every dependency version; a change to it runs everything.
Before the APKs build, the pipeline asks the Firebase status API whether Test Lab has an
incident and, if so, says so in a pull request comment rather than failing opaquely. Flank
shards the run across physical devices (emulators were slower; a Pixel 3 ran the suite about
twice as fast as a Pixel), and about two hours of tests finish in a few minutes.

**How the result comes back.** Flank's JUnit report is parsed for failed matrices and a
comment links to them. Each shard uploads a partial Happo report and Happo merges them; since
only affected screens ran, a script copies the unchanged screens' entries from `master`'s
latest report into the new one — as the very last step, so that a `master` job still running
after a rebase cannot be copied half-done — and the developer approves the diff before the
merge. JaCoCo coverage from the unit and the instrumented pipelines is combined. Every
comment goes through an in-house service that stores a GitHub comment id under a string key,
deletes the old comment and posts the new one, and deletes it outright when it no longer
applies — which is what keeps a rerun from leaving three stale verdicts on one pull request.

Flakiness is not fixed per test: asynchronous work goes only through entry points a test can
block, time is read through a wrapper a test can freeze, `postDelayed` is forbidden by lint,
storage is cleared after each mock, and Espresso suites were dropped as too flaky to keep
([part 6][bat6]).

**Here.** None of the loop exists: no mock states (#628), no screenshots (#627), no walk of
the presses (#629), and `./gradlew test` runs every module on every change. What this
project has instead is the layer below it — a domain in pure JVM, Robolectric at a phone's
width in Russian — and the discipline that a test is seen red before it is kept. The loop is
worth building here in its JVM form: Robolectric where Airbnb has devices, committed goldens
where it has Happo, the discovery test of #628 where it has lint-enforced naming.

### The server loop: from the contract to production

The unit of automation is the IDL file. Everything a service needs to be a service — the
server resources, the clients, the compatibility check, the fixtures, the alerts — is derived
from it, so that a standard cannot be skipped by not reading it.

```mermaid
flowchart TD
    IDL[Thrift IDL<br/>one file is the contract] --> CG[Code generation<br/>server resources, Java and Ruby clients]
    IDL --> SC[Schema check in CI<br/>incompatible change = red build]
    IDL --> FX[YAML fixtures<br/>validated against the schema]
    IDL --> AL[Alerts generated<br/>p95, p99, error rate per method]
    CG --> CI[CI: shallow integration tests<br/>one service, dependencies mocked]
    SC --> CI
    FX --> CI
    CI --> EV[Evergreen merge queue<br/>every commit as if merged alone]
    EV --> AIT[AIT in the deploy pipeline<br/>the service against its own fixtures]
    AIT --> CAN[Spinnaker canary<br/>automated analysis, on by default]
    CAN --> PROD[Production<br/>Sitar config staged, alerts as code]
```

**The schema check** ([part 4][svc4]). Two checks share one engine that builds and walks the
AST of every changed IDL file, shipped as a linter binary that plugs into any build: the
backwards-compatibility check — a changed field type or field id is a red build — and a
schema linter, whose stated example is an enum declared with no values, «a ticking time bomb»
for serialisation. Both block before the merge, which is exactly where `buf breaking` and
`buf lint` sit here.

**The fixtures.** The API Data Factory is a set of language-agnostic YAML files, each bound
to one endpoint — the binding is what lets the schema be enforced on them — with shared
data, flexible matching, and *assertion annotations* on fields that carry the check the
field must pass. Validation runs locally or in CI and points at the line and column;
fixtures can be generated from anonymised production traffic. The same fixtures serve the
generated clients' *mock mode*, switched on «with a config flag or request context header»,
which answers a request with the first fixture whose request is a subset of it, can be
stubbed to a chosen response, and can simulate latency — so a client's unit tests and the
shallow integration tests (one service deployed, its dependencies mocked) run against the
same data the producer is held to.

**AIT, the lock.** A service owner writes a few lines of configuration tying validations to
fixtures. The running service exposes an *API Validation Gateway* as a system endpoint,
through which auto-generated requests, one per endpoint, are sent to the live service in the
deploy pipeline, and the fixtures' assertions are run on the live answers: «the same
assertion logic must also pass». A mismatch means «the provider service is locked from
deploying till the issue is resolved». The post names neither the pipeline stage nor the lock's
mechanism; what it does state is the principle — the consumer's mock and the producer's
reality are checked against one artifact, and a drift stops the deploy rather than the
consumer.

Two more layers sit on top. Dynamic configuration (Sitar) is code in Git: schema-checked in
CI, rolled out by zone and percentage, with a fast rollback and an audited emergency path
([Sitar][sitar]). Alerts are code too: a pull request shows the alert diff and backtests it
against historical data with a noisiness score, which cut alert volume by nine tenths
([alert development][alerts]). Incidents open a ticket, a channel and a page from one Slack
command, and their follow-ups carry deadlines ([incident management][incidents]).

**Here.** The loop exists for v2 and not for v1. `buf lint` and `buf breaking` on every pull
request that touches `proto/` are the schema check; `test_contract.py` holds what Buf cannot
read; `tests/vectors/diary_protocol.json`, read by both halves, is the fixture pattern
without the deploy pipeline. v1 — what every installed APK reads — has no schema check
(#638) and its fixtures are copies (#639). There is no AIT because there is no deploy
pipeline: a merge deploys itself, and nothing asks the deployment anything (#641). Alerts
come from the tick's self-check rather than from the contract, which at one deployment is
the right size.

### The migration loop: many files, one rule

The unit is one file, and the loop is a state machine around a model rather than the model
itself. A step that passes stamps the file; a step that fails hands its own errors back, up
to a cap; a file that will not pass is left for a person. The success rate is raised between
sweeps, on a sample, by changing what goes into the context — not the wording.

```mermaid
flowchart LR
    R[Refactor<br/>codemod] --> J[Jest<br/>tests pass]
    J --> L[Lint<br/>ESLint clean]
    L --> T[TypeScript<br/>tsc clean]
    T --> D[Done<br/>file stamped with its step]
    R -. fails .-> M[LLM gets the step's errors<br/>and the related files]
    J -. fails .-> M
    L -. fails .-> M
    T -. fails .-> M
    M -- retry, ≤10 --> R
    M -- still failing --> H[Manual tail<br/>about 3 per cent]
```

**The same loop for data** ([@generateMock][genmock]). A `@generateMock` directive on a GraphQL
operation, fragment or field — with an optional name, free-text hints («include travel
entries for Barcelona, Paris, and Kyoto») and a design URL — makes the code generator ask a
model for mock JSON, giving it the marked definitions, a pruned subset of the schema with its
documentation, a snapshot of the design, the platform, and a list of real image URLs so none
is invented. The output is validated by handing the schema, the document and the JSON to
`graphqlSync`; errors — an invented enum value, a missing required field — are aggregated and
fed back with the data, and only validated JSON is written. Each file embeds a hash of the
query document and a hash of the directive's arguments: on the next run a match is skipped, a
mismatch regenerates with the old mock and a diff of the query in context so unrelated fields
keep their manual edits, and every client codebase has a check that fails a submission whose
hashes are stale. `@respondWithMock` then lets a client answer a field from the mock while
the rest comes from the server, so a screen is built before its backend exists. Over seven
hundred mocks have landed that way across the three clients.

**Here.** The decompositions of sub-project 4 run this loop by hand — a plan with a checklist,
a gate per task, a baseline that may only move — and the `large-refactor` skill writes it
down with the cap, the sample-tune-sweep step and the written-down tail. The `@generateMock`
idea — a generated artifact that carries a hash of what it was generated from, so that CI can
tell when it is stale — could also inform #639's proposed goldens and #660's proposed counts.
Those issues remain open; this pull request implements neither artifact nor a hash check.

### What is deliberately not carried over from the loops

Firebase Test Lab and physical devices (Robolectric on the JVM is enough for five modules
and costs no device farm); Happo as an approval service (committed goldens put the diff where
every other review here already is); Spinnaker and canaries (one deployment has nothing to
compare against — asking it `/warmup` is the check, #641); Evergreen (GitHub's merge queue
is organization-only; the strict «up to date» policy is what is in reach, #646).

### A reviewed detekt budget (#635)

Airbnb's counted suppressions motivate a small ratchet in the existing pure JVM
suite: `DetektBaselineBudgetTest` compares every default `detekt-baseline.xml`
with its sibling `detekt-baseline-budget.xml`. Both manual and current IDs consume
the limit. A removal lowers it; a move refreshes the accepted IDs without raising
it. The snapshot makes diagnostics independent of Git history. This costs five
small XML snapshots rather than a new CI job, plugin, dependency or device test.
The module lazily inventories both default XML filenames as Gradle test inputs so
a rewrite cannot reuse an earlier passing result. A module-local ValueSource
walks without following links, prunes Windows reparse directories before descent,
and exposes only regular file contents to fingerprinting. Relative paths and
rejected record types are separate metadata inputs: replacing a file with an
identical-content link must still rerun the check. The extra build logic costs
more than a file tree, whose default traversal follows directory links. Byte
streams preserve XML encoding declarations/BOMs, and accepted group membership
keeps permanent manual suppression an explicit policy change. Custom baseline
filenames require extending discovery and inputs together.

## Sources

Read on 18 October 2026. Medium refuses direct fetches, so the Medium posts were
read through a mirror of their text (Freedium, cross-checked against the Wayback Machine for
part 7) and are cited at their canonical address; the two gists part 7 embeds are preserved by
neither mirror, so what they showed is described from the surrounding prose only. A practice
attributed to Airbnb that none of these supports is not attributed here.

| Source | What this document takes from it |
| --- | --- |
| Better Android Testing, parts [1][bat1], [2][bat2], [3][bat3], [4][bat4], [5][bat5], [6][bat6], [7][bat7] | mocks per screen, screenshots, interaction tests, view-model tests, flakiness, generation, affected-module CI |
| [Trio, part I][trio1] and [part II][trio2], [iOS productivity][ios], [Showkase][showkase] | one state per screen, module types and their dependency rules, generated permutations |
| [Integration tests][fastit], [accessibility][a11y] | flip rates; lint and accessibility checks as merge gates |
| Building services at Airbnb, parts [1][svc1], [2][svc2] and [4][svc4]; [the test pipeline][pipeline] | the IDL as the contract, standards built into the platform, schema compatibility, shared fixtures |
| [Ghost Platform][gp], [Viaduct][viaduct], [replay testing][replay] | app-store adoption as the problem; old and new side by side; replaying traffic against both |
| [Continuous delivery][cd], [ERF][erf], [safeguarding changes][safe], [Sitar][sitar], [Evergreen][evergreen], [engineering culture][culture] | checked deploys, switches, a main line that stays green, small batches |
| [LLM test migration][llm], [ts-migrate][tsm], [@generateMock][genmock] | the per-file pipeline of the `large-refactor` skill; suppressions that can be counted; a generated artifact that carries the hash of what it was made from |
| [Alert development][alerts], [incident management][incidents] | alerts as code; incidents with follow-ups |
| [Swift guide][swift], [JavaScript guide][js], [Mavericks' detekt setup][mvdetekt] | formatting by tool, autocorrect locally and check in CI, a skill for the rules a tool cannot fix |

[bat1]: https://medium.com/airbnb-engineering/better-android-testing-at-airbnb-3f5b90b9c40a
[bat2]: https://medium.com/airbnb-engineering/better-android-testing-at-airbnb-a77ac9531cab
[bat3]: https://medium.com/airbnb-engineering/better-android-testing-at-airbnb-1d1e91e489b4
[bat4]: https://medium.com/airbnb-engineering/better-android-testing-at-airbnb-part-4-testing-viewmodels-550d929126c8
[bat5]: https://medium.com/airbnb-engineering/better-android-testing-at-airbnb-661a554a8c8b
[bat6]: https://medium.com/airbnb-engineering/better-android-testing-at-airbnb-a11f6832773f
[bat7]: https://medium.com/airbnb-engineering/better-android-testing-at-airbnb-eacec3a8a72f
[fastit]: https://medium.com/airbnb-engineering/writing-fast-deterministic-and-accurate-android-integration-tests-c56811bd14e2
[a11y]: https://medium.com/airbnb-engineering/making-airbnbs-android-app-more-accessible-75618172be6
[trio1]: https://medium.com/airbnb-engineering/introducing-trio-part-i-7f5017a1a903
[trio2]: https://medium.com/airbnb-engineering/introducing-trio-part-ii-fe836013a798
[showkase]: https://github.com/airbnb/Showkase
[gp]: https://medium.com/airbnb-engineering/a-deep-dive-into-airbnbs-server-driven-ui-system-842244c5f5
[ios]: https://medium.com/airbnb-engineering/designing-for-productivity-in-a-large-scale-ios-application-9376a430a0bf
[svc1]: https://medium.com/airbnb-engineering/building-services-at-airbnb-part-1-c4c1d8fa811b
[svc2]: https://medium.com/airbnb-engineering/building-services-at-airbnb-part-2-142be1c5d506
[svc4]: https://medium.com/airbnb-engineering/building-services-at-airbnb-part-4-23c95e428064
[pipeline]: https://medium.com/airbnb-engineering/building-an-effective-test-pipeline-in-a-service-oriented-world-6968c513c6bd
[replay]: https://airbnb.tech/infrastructure/beyond-synthetic-testing-capturing-and-replaying-real-database-workloads-at-airbnb/
[viaduct]: https://airbnb.tech/infrastructure/viaduct-five-years-on-modernizing-the-data-oriented-service-mesh/
[cd]: https://medium.com/airbnb-engineering/continuous-delivery-at-airbnb-6ac042bc7876
[erf]: https://medium.com/airbnb-engineering/https-medium-com-jonathan-parks-scaling-erf-23fd17c91166
[safe]: https://medium.com/airbnb-engineering/how-airbnb-safeguards-changes-in-production-9fc9024f3446
[sitar]: https://airbnb.tech/infrastructure/safeguarding-dynamic-configuration-changes-at-scale/
[evergreen]: https://www.confluent.io/events/kafka-summit-london-2022/evergreen-building-airbnbs-merge-queue-with-kafka-streams/
[culture]: https://medium.com/airbnb-engineering/engineering-culture-at-airbnb-345797c17cbe
[bazel]: https://airbnb.tech/infrastructure/migrating-airbnbs-jvm-monorepo-to-bazel/
[llm]: https://airbnb.tech/infrastructure/accelerating-large-scale-test-migration-with-llms/
[tsm]: https://medium.com/airbnb-engineering/ts-migrate-a-tool-for-migrating-to-typescript-at-scale-cd23bfeb5cc
[genmock]: https://airbnb.tech/infrastructure/graphql-data-mocking-at-scale-with-llms-and-generatemock/
[alerts]: https://airbnb.tech/infrastructure/it-wasnt-a-culture-problem-upleveling-alert-development-at-airbnb/
[incidents]: https://medium.com/airbnb-engineering/incident-management-ae863dc5d47f
[swift]: https://github.com/airbnb/swift
[js]: https://github.com/airbnb/javascript
[mvdetekt]: https://github.com/airbnb/mavericks/blob/main/detekt.gradle
