# Standalone core implementation plan

The checkboxes track implementation by slice. The validation record states what ran.

**Goal:** one durable local class resolves into the current timetable UI without a server,
then gains homework/tasks and direct/proxy diary support in bounded follow-up slices.
**Architecture:** pure Kotlin resolution over immutable inputs; standalone-only Room
storage; app-owned flavor composition and a TimetableRepository adapter.
**Stack:** existing Kotlin, Room/KSP, coroutines, JUnit/Robolectric and Python pytest pins.
**Spec:** [standalone core design](2026-11-26-standalone-core-design.md).
**Tracking:** [#409](https://github.com/lumenpearson/lessons/issues/409), parent
[#273](https://github.com/lumenpearson/lessons/issues/273), existing milestone 11.

## Constraints and review focus

Preserve installed standard/v1 behavior. No Python, bot, server-write client in standalone
composition, implicit transfer or sharing. Authored data never enters destructive caches.
Use class-zone dates/existing pins; future paths stay fenced. Follow docs/engineering.md
for flavor/module boundaries with existing test kinds/gates. Sub-project 6 remains the
delivery dependency; independent resolver/store groundwork can precede it.

Review especially lost authored data, mixed-revision snapshots, 53-week parity, widget
startup before an Activity, and accidental construction of the server graph. The checks
belong to their slices below; test counts alone do not prove these behaviors.

## Slice 1: shared schedule behavior and pure resolver

- [x] Define the schema-versioned shared corpus and immutable snapshot/edit input types.
  Inputs include subjects, class zone/terms, template/parity, bells and date/lesson edits;
  the initial corpus has no credentials, network replies or real family data.
- [x] Add a Python loader that seeds existing test database rows and calls ScheduleResolver
  resolve_range/next_school_day. Review complete expected days against the existing
  `server/tests/test_schedule.py`; cover 2026/2027 parity, term gaps and holiday precedence.
- [x] Implement the pure resolver and Kotlin loader of the identical corpus. Check exact
  fields, order and nulls. Exclude provenance timestamps and database ids.

```text
Create: shared/fixtures/local-core/schedule.json
Create: server/tests/test_local_core_parity.py
Create: android/core/model/src/main/kotlin/com/lumenpearson/lessons/core/model/local/
        LocalClassSnapshot.kt, LocalScheduleResolver.kt
Create matching LocalScheduleResolverTest.kt in core:model's test source set.
Modify: android/core/model/build.gradle.kts for the shared test resource and existing JSON library.
```

Deliverable: Python/Kotlin agree on one corpus, without app/flavor availability claims.

## Slice 2: authored Room store and revision-safe projection

- [x] Add the standalone library and durable schema described in the design. Copy existing
  build/plugin/version conventions; depend on core:model, not the server-backed data graph.
  Store create/update/read/observe implements the exact design APIs and typed conflict,
  invalid-edit and success outcomes. A create refuses an already existing local class.
- [x] Hold validation, revision comparison and all authored changes in one Room transaction.
  Test reopening the same file preserves edits, invalid/stale writes preserve old content,
  and a snapshot never combines class metadata and edits from different revisions.
- [x] Export the initial schema and exercise the configured missing-migration failure
  without destructive fallback. Existing cache deletion cannot touch the authored file.
  Use existing Room/Robolectric facilities; no device is needed to hold these questions.
- [x] Implement year and bounded projections from stored snapshots, with an injected clock
  and explicit school zone. Check an empty requested year and the next school day outside
  the bounded window. The app's notification wiring belongs to slice 3.

```text
Create: android/core/standalone/ (build file, src/main storage and projection,
        src/test Room/revision tests, exported schemas)
Modify: android/settings.gradle.kts to register :core:standalone
```

Deliverable: durable state survives recreation; later schemas need migration tests.

### Focused validation

The corrected Room run passed four cases covering reopen, failed-write rollback,
coherent observation and missing-migration refusal, plus three projection cases.
KSP exported the v1 schema and Detekt passed. Gradle reused the same five model
cases and model Detekt result from the first attempt. Shorter Robolectric test
names resolved the Windows SQLite journal-open failures without changing the
test scenarios or database mode.

The Python consumer passed all five cases in this checkout's Python 3.12
environment, using SQLite and the production ScheduleResolver. The full
combined suite, flavor wiring, signed APK and device acceptance are pending.
No pre-implementation semantic failure was observed for the new corpus.

## Slice 3: usable standalone class, flavor and console integration

- [ ] Add standard/standalone app flavors and the standalone-only dependency. Supply
  app-owned graph composition for both foreground and background entry points. Implement
  LocalTimetableRepository against the existing contract; preserve the standard adapter.
- [ ] Add explicit local-class onboarding and editors for template, bells, terms and date
  edits. Reuse current timetable views, widget and alert planning. Local editing neither
  asks for Telegram nor creates fake server memberships; remote-only controls are absent.
- [ ] Check local edit -> commit -> timetable/widget invalidation, a cold widget/worker
  initialization, invalid-zone refusal and zero server-client construction. Retain standard
  graph tests. Do not arm remote polling or WatchClass for the local class.
- [ ] Coordinate the actual flavor tasks/artifact identity with the console owner. Standard
  scenarios 1–4 retain transport choices; standalone 5 selects none/false/direct. Reject
  scenario 6 until slice 4 supports it. Verify distinct application ids and the standard
  artifact's exclusion of the standalone library; preserve current signing/native guards.

```text
Modify: android/app/build.gradle.kts, app composition/onboarding/edit entry points,
        android/core/data/src/main/kotlin/com/lumenpearson/lessons/core/data/di/Graph.kt
Create: android/app/src/standalone/.../LocalTimetableRepository.kt and local composition
Coordinate: tools/console variant catalog (owned by sub-project 6)
```

Deliverable: scenario 5 local-class candidate; homework/tasks and diary remain unfinished.

## Slice 4: complete local records and diary scenarios

- [ ] Add durable homework/tasks and their existing rule semantics, extending shared
  fixtures and local editors. Preserve events/homework on non-teaching dates. Reconcile
  authored schema migrations with slice 2 rather than resetting the database.
- [ ] Write the bounded diary extension design: session storage/sign-in, provider mapper
  parity, stable pupil/correction ownership and cache versus authored-data separation.
  Implement direct HTTPS reads first, then an operator-configured protected proxy path.
  Reuse catalog restrictions and response limits; no server bearer or write endpoint.
- [ ] Enable console scenario 6 only when its proxy contract and dependency availability
  are real. Use synthetic provider responses for parser/refusal checks; keep real diary,
  proxy and family observations distinct from those unit checks.

Deliverable: #409 scope, subject to delivery/acceptance; sharing/export/migration excluded.

### First local records increment: authored homework

This increment uses the [standalone core design](2026-11-26-standalone-core-design.md).
Keep the authored class and its schedule when opening a version 1 database.
Homework uses a stable row ID. Its unique key is the class, due date and
canonical subject. Use the same spelling for the class's known subject and
retain the user's text across schedule or bell edits.

1. In `core:standalone`, add a Robolectric case in `LocalHomeworkMigrationTest`.
   Install the schema from the exported `1.json`, seed an authored class and
   day change, then open with the current Room builder. Expect that both rows
   survive and `authored_homework` is present. The version 1 build should fail
   because the table is absent.
2. Change `LocalClassDatabase.kt` to version 2 and register a 1→2 migration
   for `authored_homework`. Store a stable ID, class slot, due date, canonical
   subject key, display subject and text. The sole foreign key points at the
   class because schedule edits replace the subject rows. Export `2.json`
   and keep `1.json`.
   Move the existing missing-migration fixture to version 3 so it still
   tests refusal and preservation.
3. Add homework reads and writes to `LocalClassStore.kt`. Use the stored
   class revision to reject stale edits in the existing Room transaction.
   Require nonempty subject and text within the server's 120 and 4,000
   character bounds. Reports must show that duplicate assignments are
   refused and that a recurring schedule edit leaves homework intact.
4. In `LocalTimetableProjection.kt`, attach stored homework to every
   requested date, including a holiday or day off. Read it from the same
   committed revision as the schedule. The standalone app reuses
   `HomeworkItem` for calendar and alert presentation and supplies a local
   assignment list and editor without calling the server graph.
5. Check a non-teaching due date, reopen, stale writes and revision
   invalidation in the focused tests. Run a complete Android candidate
   check before review. Personal tasks and diary remain the next
   increments after homework.

## Gates and handover

Run focused pytest/JVM/Room checks, then required full lint/tests/assemblies and measured
report checks before commit/delivery. Touching both halves requires both gates. Preserve
standard coverage and add standalone compilation/assembly within existing jobs with the
CI owner. Heavy/native work needs current admission; this plan grants no resource lease.

Each delivery updates its own open PR's HANDOVER and the current reference documents.
Record exact source, reports and artifacts; declare unrun device/upgrade/diary checks.
Keep #409 open until all its declared criteria pass, with no close-out-only PR and no
claim that 5b native acceptance, family rollout or v1 retirement follows from this work.
