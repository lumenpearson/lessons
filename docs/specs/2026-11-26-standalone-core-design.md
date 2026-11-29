# Standalone core: durable local classes and schedule resolution

Status: design groundwork under the owner's instruction to advance the programme.
Approved scope: [sub-project 7, #409](https://github.com/lumenpearson/lessons/issues/409), called
part 8 when counting the spike first. The choices below elaborate that scope; nothing is
implemented or accepted by this document. The [deployment design](2026-10-10-deployment-scenarios-design.md)
governs scenarios 5–6; the [implementation plan](2026-11-26-standalone-core-plan.md) has four slices.

## Scope and order

The first usable slice lets one phone author its class, weekly template, bells and date
edits, then read through the existing timetable UI/widget without a server. It includes
terms, subject metadata and holidays because they affect resolution. Homework/tasks and
diary integration follow: direct access in scenario 5, the RUVDS proxy in scenario 6.

There is no embedded Python, bot, server-side write dependency or cross-phone sharing.
Export/import, server migration and class reconciliation are deferred; installing another
flavor never transfers data. Sub-project 6 remains the delivery dependency. Design and
isolated groundwork can proceed alongside console/transport work without 5b native
acceptance; release needs real console variant selection and a standalone artifact.

## Existing seams and chosen structure

`server/app/schedule.py` loads authored rows in ScheduleResolver and resolves days, including
53-week parity, term gaps and a 21-day next-day search. Android's
`android/core/model/src/main/kotlin/com/lumenpearson/lessons/core/model/Models.kt` carries
resolved Timetable/SchoolDay values. Reuse them and SchoolYear; ScheduleEngine consumes
resolved days and does not expand weekly templates.

LessonsDatabase/DiaryDatabase use destructive migration for read caches: authored rows
there could lose the user's only copy on upgrade. Extending TimetableRepositoryImpl also
couples local edits to membership rejection, pruning and network refresh.

Choose a pure core:model resolver, a standalone-only authored Room library and an adapter
to the existing TimetableRepository contract. The library uses core:model, Room/coroutines
with existing pins; no server remotes, management-write client, bot or transport DTO imports.
The app adapter uses shared interfaces without constructing server write implementations.
Standard has no authored-library dependency. This follows docs/engineering.md's testing
principle without another rendering model or test framework.

Proposed units and APIs, not existing navigation targets:

```text
android/core/model/.../local/LocalClassSnapshot.kt: typed immutable authored inputs
android/core/model/.../local/LocalScheduleResolver.kt:
  resolve(snapshot: LocalClassSnapshot, start: LocalDate, days: Int): List<SchoolDay>
  nextSchoolDay(snapshot: LocalClassSnapshot, after: LocalDate): SchoolDay?
android/core/standalone/: new :core:standalone library, dependent on :core:model
  LocalClassDatabase, LocalClassDao, LocalClassStore
  observe(): Flow<AuthoredLocalClass?>
  read(): AuthoredLocalClass?
  create(initial: LocalClassDraft): LocalEditResult
  update(expectedRevision: Long, edit: LocalClassDraft): LocalEditResult
  LocalTimetableProjection: year and bounded views of one committed revision
android/app/src/standalone/.../LocalTimetableRepository.kt: existing read contract adapter
shared/fixtures/local-core/schedule.json: one versioned JSON corpus
```

## Durable ownership and writes

Use app-private standalone-class.db, schema version 1, exported Room schemas and explicit
later migrations. No destructive fallback, cache clear or token-rejection cleanup may
touch it. Missing migration fails opening without deleting the file. Uninstall/data-clear
can still erase app-private data; no export or recovery service is claimed.

Store one class with a generated UUID, valid explicit school time zone, revision and
last-committed instant; subjects, ordered terms, bell schedules/periods, weekly entries,
day edits and lesson edits have stable local keys and referential constraints. Enforce
the server's slot/parity overlap rule, positive lesson indices, ordered bell times and
valid term/date ranges at the write boundary. Lesson edits carry cancel/add/replace
semantics rather than overwriting the recurring template. Invalid edits change no rows.

Read snapshots transactionally. A write compares expectedRevision and commits rows,
revision increment and instant together; a stale editor gets a conflict and reloads.
Cancellation before commit preserves the old revision. The local editor needs no remote
role, bearer, Telegram account or invite token. Deletion is an explicit local action,
separate from remote sign-out/cache clear. Empty databases never silently seed a demo.

## Resolution, observation and parity

Resolve weekday/parity, subject metadata, bells, terms and edits in school wall time;
the resolver reads no clock, network or Room. Its adapter injects Clock and validates
stored ZoneId without adopting the phone's zone. Retain events/homework on non-teaching
dates in later slices. Server semantics govern missing bells, cancellation and inheritance.

The adapter emits existing SchoolClassInfo/SchoolDay/Timetable values from one revision.
Presentation class id 1 exists only inside the separate standalone installation; the UUID
owns authored data and neither is a server credential. Resolve whole requested school
years for calendar reads; bounded widget reads retain nextSchoolDay. Empty year differs
from no class. syncedYears reports locally materialized years; refresh/refreshYear resolve
locally and return the existing success result. The committed instant supplies the
snapshot timestamp. Notify app/widget/alerts after commit through existing invalidation;
cache wipes cannot remove authored state.

The corpus has schema version, named cases, authored input, requested range and complete
expected output: ISO dates/times, lowercase server enums, explicit nulls and stable order;
exclude timestamps/database ids. Python seeds its existing resolver through test database
fixtures; Kotlin reads the identical resource. Review expected results, never regenerate
them during assertions, and compare every represented field.
Start with template+bells, parity boundary, shortened day, cancellation/replacement,
missing bell, terms/holidays and lookahead. Reuse existing coverage for duplicate cases.

## App and console contract

Add an app flavor dimension with standard and standalone choices. Standalone uses a
distinct application id ending in .standalone and owns its data independently of any
installed standard APK. App-owned composition supplies the matching container before
the UI, widget or worker can initialize Graph; the current hardcoded server container
must be replaced at this seam. Hide join/link/server-management controls and remote
class polling in standalone. A missing implementation must be explicitly unavailable,
never a fabricated membership, successful network stub or fall-through to the server.

The console selection contract is: standard covers scenarios 1–4 with rest/connect/grpc
and the existing streaming restrictions; standalone covers 5–6 with transport=none,
streaming=false and diary egress direct/proxy respectively. This is a console model,
not a new value for the current lessons.transport Gradle property. The variant catalog
must map it to actual flavor tasks once those exist, reject incompatible combinations,
and mark scenario 6 unavailable until its proxy integration exists. Existing standard
task/signing behavior must stay usable. No production deployment follows selecting a flavor.

## Diary security and deferred details

The diary keeps upstream sessions on the phone, catalog-allowed HTTPS origins/paths,
response limits and redacted logs; credentials never reach our server. A server-issued
diary bearer store is unsuitable. Corrections are durable; downloaded answers may be
cached. Scenario 6 needs an operator-configured HTTPS-capable proxy path, certificate
validation and protected credentials, with no baked-in shared secret. Define the concrete
proxy protocol, sign-in/session lifecycle and correction scope before enabling that slice.
They do not block local resolution. Physical-phone, upgrade and family acceptance need
separate observations; writing these documents satisfies none of them.
