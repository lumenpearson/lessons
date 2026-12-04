# Architecture

Three deliverables, one repository:

```
lessons/
├── server/     FastAPI client API + aiogram admin bot, one process, one database
├── android/    Kotlin / Compose app and standalone storage library
└── docs/
```

`tools/console/` is a separate Python 3.12/Textual development tool, with its own
lock and environment. It coordinates owned build/client processes across
checkouts and retains selected APK snapshots. Its local Host is an explicit
session occupant using a verified checkout-local server installation, disposable
SQLite and an isolated environment; it is not the production deployment. Host
preparation and contract generation are exclusive with Host startup/lifetime.
Device operations retain the installed product's signature/version safeguards.

## Why the bot is the backend

The requirement was "admin panel in Telegram". Rather than build a web panel and
bolt a bot onto it, the bot is the admin panel, and it writes straight to the
database. That collapses a whole tier: no admin auth, no session cookies, no CSRF,
no password reset, no second deployment unit. Telegram already knows who someone
is, and the phone-invite flow uses that identity as proof.

The cost is that anything the bot cannot express does not exist. That is a real
constraint and it is the reason the timetable editor takes a pasted block of text
instead of a grid.

**The HTTP API is not read-only, and has not been for a long time.** It began as
the phone's read side and grew a second way into the same class, so that an admin
can run it from the app as well as from the chat. What writes, and on whose
authority:

| Family | Writes | Authority |
|---|---|---|
| the edit routes (`/api/v1/homework`, `/overrides`, `/events`, `/days`; `api/edit.py`) | homework, substitutions, events, special days | the device token; the linked account's role, editor or above |
| `/api/v1/manage` | subjects, bells, the timetable, devices, access requests, terms, the class itself | the device token; the linked account's role — admin, and owner to delete the class |
| `/api/v1` (`public.py`) | the account's own tasks and ticked-off homework, a phone unlinking itself; `POST /join` mints the token | the device token — linked, any role, for the account's own rows; `/join` takes a code |
| `/api/v1/diary` | a diary session, a family's corrections over the diary | the diary token; `/login` and `/session` take the diary's own credentials |
| `/diary/signin`, `/api/v1/cron/tick`, `/api/v1/telegram/webhook` | a sign-in through the web form; the digests' marks and the sweeps; the bot's updates | a one-time link; `X-Cron-Secret`; the webhook secret |

A phone still has no rights of its own: the two families that change the class take
the role of the Telegram account the device is linked to, looked up per request
(see [the service layer](#the-service-layer-and-why-the-phone-does-not-log-in)).
So the rule that replaced «the bot writes, the API reads» is that **two shells
write, over one set of services**: whatever a class admin can do from a phone, the
bot can do, by the same function.

## The server

```
app/
├── models.py      SQLAlchemy 2.0 ORM — the whole domain in one file
├── schedule.py    template + overrides -> concrete days   (no FastAPI, no aiogram)
├── schemas/       the wire contract, one module per area, all re-exported by the package
├── security.py    tokens, join codes, phone normalisation
├── di.py          the container both shells take a session from
├── wording.py     the words both shells print: dates, plurals, a day's card
├── telegram_send.py  a bot built for one job: the tick's, v1's and v2's notices', the owner's alerts
├── observability.py  Sentry's start and its scrubbing, imported only where SENTRY_DSN is set
├── watch.py       the class-changed bus WatchClass streams from, fed by the session itself
├── host.py        the host target: the whole app over HTTP/2, under pyvoy or hypercorn
├── catalog/       the region catalog — generated data, never edited by hand
├── services/      the rules both shells call — pure async functions over a session
├── providers/     the foreign services: the diaries (petersburg, netschool) and dadata
├── contract/      the v2 contract's Python, generated from proto/ — never edited by hand
├── rpc/           v2: the method table, the gate, invoke, the error table, a module per service
├── rest/          v2 over REST: routes transcoded from the contract's own annotations
├── api/           the client API: reads, and the writes in the table above
├── bot/           aiogram routers, roles, keyboards, renderers
└── main.py        FastAPI app; its lifespan owns the bot's polling task
```

### One container, two shells

A session used to be made in three places: a FastAPI dependency for an
endpoint, `SessionLocal()` inside the bot's middleware, and `session_scope()`
in `scripts/seed_demo` (#325) — three answers to one question, each with its own
view of whether the caller or the maker commits. The script keeps
`session_scope()`, because a script is not a request and has no scope to take a
session from; the other two are `app/di.py` now, a
[dishka](https://github.com/reagento/dishka) container holding what has a
lifetime: the settings and the session factory for as long as the process runs,
and one `AsyncSession` for as long as one HTTP request or one Telegram update.

Dishka rather than FastAPI's own `Depends` for one reason: `Depends` cannot
serve a bot handler, and this project is deliberately two thin shells over one
implementation. An endpoint writes `session: FromDishka[AsyncSession]`; the
bot's `ContextMiddleware` opens the update's scope and takes the session from
the same provider. Same provider, one definition.

It opens that scope itself rather than calling `setup_dishka`, and the reason
is written where the decision is: that helper registers a single middleware on
*every* observer, so a message opened two scopes that were siblings on the root
container rather than parent and child — one session per update only while
nothing asked at update level. It also reads the process container per update
instead of capturing one, because `api/telegram.py` caches the dispatcher for
the life of the process and a container closed at shutdown would otherwise go
on serving every webhook.

What it deliberately does *not* hold is written out at the top of the module:
the engine, which is built at import so that an unusable `DATABASE_URL` fails
at the door rather than on the first query, and the provider HTTP clients,
which are already process-wide singletons closed in the lifespan.

Two things to know before adding to it. The container is built with
`STRICT_VALIDATION`, so declaring a second provider for a type that already has
one is an error rather than a silent shadowing — a test that rigs a session
writes `override=True` and says why. And `app/api/routing.py` exists because
every module here uses postponed annotations: dishka's wrapper is compiled and
carries its own globals, so FastAPI could not resolve an endpoint's `->
Response` and took the name for a response model. The route class resolves the
annotation before the wrapping.

`schedule.py` is deliberately free of framework imports. It takes ORM rows and
returns plain dataclasses, which is why its twenty-four tests (#325) run in two seconds
with no HTTP client involved.

### v2: one invoke behind two transports

v2 is served by `app/rpc/` and `app/rest/` beside v1, over the same `services/`
(`docs/specs/2026-10-05-server-v2-design.md`). Every method's credential, least role and
REST route are read from the generated descriptors once (`rpc/methods.py`); Connect's
adapters and the REST transcoder both call one `invoke` (`rpc/call.py`), which runs the
gate, opens the call's dishka scope the way the bot's middleware does, runs the handler,
commits, and only then runs the call's effects. A handler never checks a credential and
never commits, and every refusal is worded by one table (`rpc/errors.py`), so the two
transports cannot disagree about a rule. Which answers no cache may keep is one table too
(`rpc/caching.py`), read by REST's writer and Connect's adapters alike, since while it was
REST's alone a Connect `GET` of the class card carried no `Cache-Control` (#357). The rules
v1's routers held and v2 needs moved into `services/` first — the join flow, the window's tag, the clock and the bounds, then the
member names, the class's wall clock, the dictionary read, the subject patch and the
journal's page keyed on its last line, then the bells' patch, the timetable's import and
the class card's patch, then the answer to an access request and the anonymous directory's
order of checks, then a phone's own: its link code and the code's deep link, unlinking
itself, the feed's address, a task's checks and its patch, and a tick set rather than
toggled, then the homework's and the events' writes, each with its line in the journal and
its notice, and the window a list of the class's days covers, then a day's mark and a
substitution's three questions, each one write the bot makes through too, then the
diary's: a phone's session registered and counted, the days a diary read covers and the reads
of one pupil, and the corrections a family lays over it, which v1 writes one at a time and
v2 a batch at a time through one `correct` — and the
limiters into `security.py`, one instance each, so a caller cannot double its attempts by
alternating versions. `main.mount_v2` catches a v2 that will not import and answers `503`
under its two prefixes, so v1 and the webhook never go down with it.
Every `Update…` reads its mask through `rpc/masks.py` (AIP-134), and the gate records the app
version a phone sends beside its `last_seen_at`, which v2's `ClassDevice` and the bot's
«📱 Устройства» show. The first effects are 3b-3's: the Telegram notice to whoever asked for
a role, sent through `app/telegram_send.py` once the answer is committed, and never when it
is refused. 3b-5's and 3b-6's tell the class: a homework, an event, a day's mark or a
substitution written over v2 is announced to the class's subscribers through
`telegram_send.notify_class`, in v1's words and never to its
author, and `tests/test_announcements.py` finds those call sites as it finds v1's. Apart from
the few writes `rpc/call.py` names, which commit inside themselves on
purpose, a service a v2 handler calls leaves the commit to its caller: 3b-4 stopped the
tasks', the ticks', the link code's and the feed secret's services committing, and 3b-8 the
diary's corrections', so v1's routers commit after the call and the bot's handlers before
they tell Telegram, and the retries that leaned on a failing commit — a link code drawn
twice, a racing tick, and two parents correcting one field of a diary's lesson at once —
concede inside a savepoint, each only its own write, so a correction's race never undoes the
batch's earlier ones.

### The host target, and a stream that hears every shell

`python -m app.host` serves the same app as Vercel, under pyvoy — Envoy with the app
inside it — or hypercorn, and adds what HTTP/2 and a long-running process allow: native
gRPC, also at the root where a gRPC client calls, and `WatchClass`, a stream of «this class
changed» (`docs/specs/2026-10-05-server-v2-design.md`, decision 13). It is a complete
deployment chosen instead of Vercel, because of how the stream hears a change.

`app/watch.py` listens to the session itself, so it hears the bot, v1 and v2 alike: before
each flush it collects the class of every row written to a table a schedule window is read
from — a bell period through its schedule, the class through its own id — and it publishes
them once the transaction's outermost commit is done, never at a savepoint's release, whose
write nobody else can read yet. A bulk `update` or `delete` never passes through the unit of
work, so every one on such a table calls `watch.touch` with the class it has at hand, and
`tests/test_watch.py` walks all of `app/` and fails on one that does not. A process hears
only its own writes: a host beside Vercel would never hear an edit the webhook made there,
which is why the host replaces Vercel, and why it runs as one instance.

The stream holds no database session between messages (`rpc/call.py`, `stream`): the gate
runs in a scope of its own before the first message and again before each one after it, so
a revoked phone or a deleted class ends its stream, and a hundred open phones hold no pooled
connection. A phone holds one stream (`rpc/watch.py`): a newer one from the same phone ends
the older at once, so a phone that lost its connection without closing it, and came back,
leaves no orphan running the gate beside its new stream. The registry also caps a linked
account at three streams per class, a class at 300 and the process at 1,000, refusing before
the heartbeat loop begins. The host never sets its own
deployment marker, `LESSONS_TARGET`; the root `Dockerfile` does, and with it the host
refuses to start without what a deployment needs, as Vercel does.

### The tick checks the deployment, and tells its owner

Every cron tick runs a self-check (`services/health.py`; the design is
`docs/specs/2026-10-05-monitoring-design.md`) after the digests and the sweeps and before the
diary keep-alive: whether the database is at the code's revision, whether v2 loaded, whether
the diary's proxy answers, and whether production runs `main`'s head — four fixed checks — and
then, for each «Сетевой город» region in use (bound to a class, or under a live session),
whether its server answers a probe sent by the route its calls take, directly or through the
proxy (#406). A region's row comes and goes with its use, a proxied region whose probe fails
reads `unknown` rather than `failing` while the proxy itself is down, and its «down» alert
says what to do by the route the probe took. Each says `ok`, `failing` or `unknown`, and a
row of `health_checks` keeps what it said last, so the owner is written to on a change — when
a check starts failing, when it comes back, and every six hours between — and never once per
tick. Unknown is a check that could not run, and it never alerts. The rule is one function,
`health.decide`, over what was stored and what was seen, and the claim on an alert is a
compare-and-set on `last_alert_at`, so two ticks running together tell the owner once. The
self-check runs before the keep-alive because the keep-alive calls the regional «Сетевой
город» servers, each by its route, and when one hangs it holds the request until its own hard
stop; the checks stop five seconds before the self-check's own hard stop, so an alert always
has time to go out, and a check the tick left less than its full five seconds that times out
reads `unknown` rather than `failing`. Each — the self-check and the keep-alive — runs inside
its own guard and time budget, so nothing either meets can fail the tick, and a self-check
that fails to commit rolls the session back, so the keep-alive that runs next on it is
unaffected.

The messages go through `app/telegram_send.py`, a bot built for one job and closed after it,
which imports aiogram inside its functions: `services/` may not import the bot, and the API's
cold start must not load aiogram. The owner reads the same rows in the bot's «📊 Проект»
(`/project`, `/health`), which also counts the deployment's classes, accounts, phones by app
build and diary sessions, and reads only (`services/project_stats.py`). Requests are not
counted in the database, which would be a write on every request. Their graphs are Vercel's
Observability and Sentry's; Sentry (`app/observability.py`) is started only where
`SENTRY_DSN` is set, and every event it sends is rebuilt from a list of what may leave.

### The resolution model

The weekly timetable is a **template**. Nothing that happens on one date ever
mutates it:

| Concept | Table | Scope |
| --- | --- | --- |
| Weekly template | `timetable_entries` | weekday + lesson number + week parity |
| Bell times | `bell_schedules` / `bell_periods` | named sets, e.g. "Обычное", "Сокращённое" |
| Substitution or cancellation («замена») | `lesson_overrides` | one date, one lesson number |
| Holiday, shortened day | `day_overrides` | one date |
| Event | `day_events` | one date, a time range |
| Homework | `homework` | the date it is **due** |

`ScheduleResolver` loads a whole date range in a fixed number of queries and then
resolves each day in memory, so asking for two weeks is not fourteen round trips.

### Time

Every time is stored as **naive local wall time** for the school. A bell rings at
08:30 whether or not the clocks changed last night. Storing UTC would make that
statement false twice a year for no benefit.

Which wall clock, though, is a property of the **class**, not of the server.
The project targets schools across Russia, which is eleven zones wide, so one
deployment routinely holds a Kaliningrad class and a Kamchatka class ten hours
apart. `SchoolClass.timezone` carries it, `app/timezones.py` is the list the bot
offers, and every "what is today" decision on both sides goes through it —
`school_class.tz` on the server, `Timetable.nowAtSchool()` on the client.

## The Android app

The app's five Gradle modules and the standalone storage library:

```
:core:model          pure JVM Kotlin — domain types + the state engine
:core:designsystem   theme + Compose components
:core:data           Room (two databases), Retrofit, repositories, sync,
                     and the one client that talks to a diary directly
:core:standalone     authored local classes in Room and timetable projections
:widget              Glance home-screen widget
:app                 screens, navigation, ViewModels, the first run
```

`:core:model` being a plain JVM library is the load-bearing decision: the state
engine is the most logic-dense part of the product, and this makes its test suite
run in milliseconds with no emulator and no Android SDK. Its 151 tests cover a full school day minute by minute
and source/build invariants.

The widget module reaches the timetable without loading the app's UI graph.
The standard app supplies cached server data. The standalone app supplies its
authored class.

### Authored local class

The standalone library stores a class under a stable UUID in its own
`standalone-class.db`. A local edit checks the expected revision in the same Room
transaction that writes the class and its child rows. Readers project one committed
revision with the pure Kotlin resolver and the authored school time zone. Python and
Kotlin use the same schedule fixtures.

The standalone flavor links this library for local onboarding, calendar editing,
assignments, dated substitutions, personal tasks and widget updates. The standard
flavor uses its server-backed repositories. Room schema 3 added a task table
while retaining the version 2 class and assignments. Schema 4 gives each task
an optional homework reference and preserves the task ID sequence. Removing
homework clears this reference and keeps the task. Task edits use the row's
own revision. A task's deadline is in the class's wall time and its completion
is an instant. The diary and proxy for scenario 6 still need their own acceptance.

### Data flow

```
Telegram bot ──writes──▶ Postgres/SQLite ──ScheduleRemote──▶ Room ──▶ UI
linked phone ──writes──▶ (the edit routes, /api/v1/manage)
                                                              │
                                                              └──▶ Glance widget
```

Room is the single source of truth. The network only fills it. Every screen and
the widget read from Room, so the app is fully usable offline and the widget
keeps counting down in a dead zone. There are two databases, not one: `lessons.db`,
the class timetable this section is about, and `diary.db`, the family's own diary,
which is filled by a different rule and is described under
[the phone's half](#the-phones-half) of the diary.

**The transport boundary.** Schedule, joining, Me/link codes, management,
directory and diary use domain-valued remotes. A build selects REST, Connect
(the default) or unary gRPC; one factory shares the server OkHttp pool,
dispatcher and timeout budgets. RPC adds only a per-call tagging view for the official adapter. Generated Java lite messages and the canonical REST DTOs stay
behind the remotes. Both bindings apply the same domain normalization; the
repositories retain year bounds, single-flight, cache transactions and callback
order. V2 tags have a separate namespace and every existing cache wipe clears
both generations. The remaining server metadata read has a small plain-HTTP
`ServerStatusRemote`; GitHub and upstream school traffic keep their own clients.
The retained v1 interfaces serve compatibility fixtures rather than a runtime
fallback. The server continues answering v1 for APKs already installed.

The optional gRPC WatchClass stream belongs to the started class home. One
preferences emission supplies its initiating server, class and bearer; owner
replacement cancels the old subscription. Its derived OkHttp client retains
the shared pool, dispatcher and policy/signing interceptors but removes the
unary read/call deadlines. New opaque revisions ask the owned timetable refresh
to apply data; a failed refresh retries before acknowledging that revision.
Equal heartbeats do nothing. Clean completion never reconnects; transient IO
uses cancellable backoff, while terminal refusals stop that subscription without
deleting data. Cleanup cancels both the SDK response channel and HTTP receive
side, including when refresh has stopped consuming revisions. No Application,
worker or widget starts a watch. Native/live-host acceptance remains separate.

The standalone flavor projects its authored Room data into the same
`SchoolDay` model through the pure Kotlin resolver. Its timetable, editing
and alerts use that projection from the local class's time zone.

Management audit pagination carries the server's opaque next token; the screen
keeps successful page history and row positions without inventing a total or
offset. Each management or linking action captures the displayed server, class
and bearer before launching a coroutine. The repository checks that initiating
owner before work and pins the actual send; a generation check alone would leave
an IO-dispatch gap in which an old confirmation could write to a successor class.
Late answers also remain bound to that generation. Persisted roles retain the
server and existing sealed membership token; an unowned legacy role is unknown.
An open Account page refreshes token or address replacements automatically.

Diary authentication refusals compare the sent address and diary bearer inside
one conditional DataStore write. Successful cache writes check those same actual
sent credentials and the cache generation under a local identity gate. Account
replacement holds that gate through cache clear, pupil reset and token storage;
network IO stays outside it. Registration pupil seeding checks the still-current
session too. Logout propagates remote cancellation before local changes, then
finishes an owned credential commit and cache cleanup without cancellation in
between. A failed first disk write retains the account and its offline rows;
a delayed logout cannot erase a successor account.

The app supplies required build constants even when a background caller touches
the graph first. One send-time snapshot supplies address and bearers; anonymous
v2 methods remove stale authorization and every server request carries the APK
version. An answered refusal is `RemoteError`, distinct from original no-answer
exceptions and cancellation. Only `DEVICE_TOKEN_INVALID` removes a membership
during sync. `CLIENT_TOO_OLD` preserves memberships/cache, permanently fails the
worker run and latches one process-wide update prompt, including before an
Activity starts. Host/streaming acceptance remains a separate5c boundary.

Schedule's validator belongs to the captured server/token owner. The actual
send refuses a changed owner before transmitting an obsolete conditional request.
Success and rejection retain the actual sent snapshot. A short gate shared by
facades of the same DataStore orders result validation/persistence with membership
replacement, exit and server-settings writes; it never spans network I/O. A late
answer cannot recreate an exited class, revoke a replacement token or put another
class's tag under the earlier selection. An inactive but retained membership may
still fill its own cache. Missing rows allow one unconditional recovery request;
a second NotModified without the window fails without freshness or callbacks.

**One device, several classes.** A join code buys one read-only token for one
class, so a pupil in two classes is a phone holding two tokens — that was always
the server's model, and the app used to throw the previous token away. It now
keeps a list of memberships and shows one at a time; `SessionRepository` owns
the list and which one is current.

The cache follows: `school_day` carries a `class_id` and every read is filtered
by the class on screen, so two windows sit side by side and switching is instant
and works with no network. That filter is the load-bearing part. Two classes'
weeks are both plausible school weeks, so a read that lost it would draw a
timetable that looks entirely correct and belongs to somebody else — which is
why the DAO takes the class id as a required parameter on every query rather
than defaulting it, and why a sync writes under the class the **server**
resolved the token to rather than the one the device believes is current.

**One class, several school years.** A window is a school year — 1 September, or
the Monday after, to 31 May — and `synced_window` holds one row per year the
phone has actually fetched, for each class. A sync replaces the rows of *that*
year and leaves the others standing, which is what lets the calendar be
scrolled into next September at all: while the cache held exactly one window
and a sync wiped the class, arriving in another year would have destroyed the
one being left.

The class row is the one thing every year shares, and it carries the terms. A
bundle brings the terms of the year it was asked for, so `replaceWindow` keeps
every stored term outside the window and takes the window's own from the bundle,
inside the transaction that writes the row. Written as they came, a look at last
year replaced this year's quarters, the next refresh of this year answered `304`
and wrote nothing, and the calendar's header lost «1 четверть» until the year's
data changed on the server (#169, found on an emulator).

`synced_window` is a table rather than something counted off the days present,
because **a year fetched and genuinely empty has to be tellable from one never
fetched**. A class made in March has no rows before it either way; counting
would report its first autumn as «ещё не загружено» for ever, and the calendar
would sit on a spinner that never stops. The screens read `syncedYears` to
choose between «нет уроков», «загружаю год» and «год не загружен».

Three years are kept per class. What goes is the year *furthest* from the one
holding today, never that year itself, and the `ETag` of a dropped year goes
with its rows — a tag kept for data the phone no longer holds is a `304` over
nothing. Fetch time was the first rule tried and it was wrong twice: a year
revisited and unchanged answers `304`, which touches the class row rather than
the window's, so it was never «least recently used»; and it ties, so years
fetched inside one millisecond left the order to the query.

Two rules are easy to break. Only the sync of the year holding today writes the
lookahead row — it answers «what is the next school day» from *now*, and a
fetch of 2029 rewriting it points the widget at a Monday three years out. And
the ranged deletes exclude that row, because its date falls inside some other
window by construction and replacing that year would sweep it up.

**Nothing writes that row today, and the year-wide window is why.** The server
resolves `next_school_day` at most `MAX_LOOKAHEAD_DAYS = 21` days past the last
lesson *inside the window it was asked for*; the phone asks for 1 September to
31 May, and a term cannot be typed past the year's end, so those three weeks
are all out of season and the field comes back `null` on every bundle this app
receives. What answers «what is next» across a gap instead is
`TimetableDao.firstTeachingDayAfter`, searching the cached year, which a
fortnight-long holiday sits comfortably inside. The residue is the last days of
May: there the cache runs out, and «дальше» has no answer until something has
fetched the next year — the calendar scrolled into it, or 1 June rolling the
current year over. The search is by class rather than by year, so once that
year is in the cache September answers from it like any other date. The write path and the
delete exclusion are kept because `next_school_day` is in every bundle and any
window narrower than the year fills it — making the row *arrive* again would be
a server change (resolve past the window's end rather than past its last
lesson, and look far enough to cross the summer), not a client one.

The server needed nothing for any of this. `/api/v1/bundle` has always taken an
arbitrary `start` and up to `MAX_BUNDLE_DAYS = 280`, and a school year is 274.

After a successful sync, the background one or a refresh from inside the app, the
timetable repository's `onDataChanged` (`DataSyncBroadcast.send`, wired in
`LessonsContainer`) sends a package-internal broadcast
(`com.lumenpearson.lessons.action.DATA_SYNCED`) that the widget receiver listens
for; `SyncWorker` no longer sends it itself (#331). That is why `:core:data` does not depend on `:widget` — the dependency would
otherwise be circular.

### Notifications

Split the same way the widget's state is: `AlertPlanner` in `:core:model` turns a
cached timetable plus the user's preferences plus a clock into "what is due in
this window" and "when is the next thing", with no Android on the classpath and
a test suite that walks a school week in a loop. `:core:data` owns the Android
half — the channels, the sentences, and one self-propelling alarm.

```
alarm fires ──▶ SchoolAlerts.fire
                  ├─ AlertPlanner.due(now ± 90 s)  ──▶ AlertNotifier.post
                  └─ AlertPlanner.next(now + 90 s) ──▶ arm one alarm
```

One alarm at a time, not a repeating one: a school day has half a dozen moments
worth interrupting for and a minute-by-minute alarm is four hundred wake-ups to
find them. It is the same shape as the widget's tick chain, and a separate
receiver from it, because a `BroadcastReceiver` may hand out its `PendingResult`
only once.

Nothing remembers what it has already posted. It does not need to: the planner is
asked for a window around now and then for the next moment strictly after that
window, so posting twice needs the clock to go backwards — and a clock change
re-arms the chain from scratch anyway. The chain is re-armed on boot, on
`MY_PACKAGE_REPLACED`, on a clock or timezone change, after every sync, whenever
the alert preferences change, and once per cold start, because a missed broadcast
should cost one launch rather than a reinstall.

The one alert with no clock behind it is «расписание изменилось» — the timetable has
changed. Each sync fingerprints the next seven days — index, subject, start, room,
cancelled, replaced — and compares that against the previous one. The first sync sets the
baseline and says nothing.

### Three homes: a class, a diary, or the way in

A phone is in a class, reads its own diary without one, or has come in neither way yet,
and `ShellMode` (`NONE`, `CLASS`, `DIARY`) is that answer, decided by one rule in
`shellModeOf`: a class outranks a diary, so a phone with both lives in the class's app and
keeps the diary in settings. What makes `DIARY` is a stored diary **target** — which diary,
region, school and login — rather than a live session, because a bare `401` drops the bearer
and keeps the target, and a family whose session lapsed belongs on its own diary's sign-in
form rather than back at the start. The same rule is what sends a phone that leaves its last
class while signed in to a diary to the diary home, where the diary and its sign-out are,
instead of to a join screen that could reach neither (#151).

`ShellModeSource` computes the mode, the first run's hold and the sync arming from **one**
read of the preferences file each time, never by combining a class flow with a diary flow:
two flows can disagree for an emission in between, and a gate that flickered to the wrong
home for a frame would reset the state of the one it left. The gate itself is a pure
function, `rootScreen` in `navigation/RootGate.kt`: nothing read yet is the splash, a hold or
`NONE` is the first run, anything else is a home, and `LessonsApp` keys the home on which one
it is, so moving between the class's home and the diary's resets the shell rather than
landing in a section of the old one. `AppShellViewModel` settles a cold start once per
process before the gate first reads: a hold left over in `NONE` means the credential it was
waiting for never landed, and it is dropped.

What each home offers is one rule too, `SettingsSection.listedOn(mode, manager)`: the diary
home drops the sections that are about a class — content, alerts and the class account,
whose requests need a class token this phone does not have — and keeps the rest.

**The periodic class sync is armed in a class and nowhere else** (#152). The application
used to schedule `SyncWorker` on every emission of the settings, whatever was stored, so a
phone that had just left its last class — whose sign-out had cancelled the worker — was woken
every fifteen minutes again from its next launch, for a run that found no class and returned;
a diary-only phone would have been woken that way for ever. `LessonsApplication` now collects
`shellMode.syncArming`, which is `syncArmingFor(mode, interval)`: armed at the interval in
`CLASS`, cancelled in `NONE` and `DIARY`. `SessionEffects` still arms on a join and cancels
on the last sign-out, and agrees with the rule. `SyncArmingTest` holds it, including a source
check that the application collects the arming and not the interval alone.

The widget reads the mode as well — it has a sentence for each
([widget.md](widget.md#when-there-is-nothing-to-draw)) — and never the diary: the reason is
the diary's, under [the phone's half](#the-phones-half).

### The first run holds the screen

The first run is `ui/onboarding/`, and its rules are pure: `OnboardingFlow` turns a state —
the steps walked as a **path**, a floor below which back cannot go, and the answers
collected — into the next state, the dots and the step to draw, with no Compose and no
Android, so every route through it is a JVM test. Why a path and what the dots count is a
design decision and is written down in [design.md](design.md#first-run-is-a-path-not-one-field).

`OnboardingViewModel` is activity-scoped and owns a handful of plain holders, each tested on
its own: `SignInStep`, `ImportRunner`, `RegionFinder` and `SchoolFinder`. What lives where is
the security of the flow, and it is deliberate:

| What | Where it lives | Where it never is |
| --- | --- | --- |
| the path and the answers (region, school, system) | the view model's `SavedStateHandle`, so a recreate and a process death bring the step back | — |
| the login | the sign-in step's memory | the saved state |
| the password | the form's text field, and then one argument to `submit` | any field of any holder, the saved state, the disk |
| the diary's own session, between the diary's answer and ours | a private field of `SignInStep`, behind an opaque `HeldUpstream` | the saved state, the disk, anything the screen can read a token out of |
| our diary bearer, once registered | the preferences store, like the class bearer | — |

The held session exists for one case: our server could not be reached after the diary let the
phone in. Then «Повторить без пароля» registers the same session again, and nobody types the
password twice; any other failure has already discarded it, and leaving the step discards it
upstream. `OnboardingViewModelTest` checks every value in the saved state for the login and
the password, and `OnboardingStepsTest` checks by reflection that the password is never a
field of the sign-in step.

**The hold.** A join and a registration both write their credential before the flow is over —
an import or a summary is still to come — and either write turns the phone from `NONE` into a
class phone or a diary phone at once. So the flow calls `shellMode.hold()` on entering the
class-code or the sign-in step and `release()` in `finish()`, the gate keeps the first run on
screen while the hold is set, and the hold is persisted: after a process death,
`OnboardingFlow.resume` picks up at the import for a registered diary, at the class's diary
sign-in for a joined class whose diary this build can sign in to, and otherwise finishes. The
introduction counts as seen when the flow **reaches the chooser**, and `LessonsApp` latches
that flag on its first composition, so writing it cannot restart the flow under the finger.

Nothing composes `LessonsApp` in a test: the gate, the hold through a real join, the swap to
the right home and the resume after a process death are held by the pure rules and the view
models only.

### The guide is data, not code

The documentation inside the app used to be 103 string resources and a Kotlin file naming
which of them made which page. It is now two markdown files in [`docs/app/`](app/) — the
Russian source and its English translation — and a manifest saying which version they are and
which version of the app they describe.

```
docs/app/*.md ──▶ raw.githubusercontent.com ──▶ files/docs/guide.<lang>.md
       │                                                    │
       └────────▶ assets/ (built into the APK) ─────────────┴──▶ DocsMarkdown.parse ──▶ pages
```

Three sources, tried in that order: what was fetched, what is stored, what shipped. What the
phone remembers about a fetched copy is keyed by **language**, because the manifest names one
version for two files while a refresh brings back one of them: under language-less keys,
reading the English guide after a new release recorded that version against a Russian copy
still on the old one, and every later refresh then answered "unchanged" about a file that
never arrived. The bundled copy is why the other two are optional — an install on a train has
a guide, and a fetch that fails changes nothing but the line at the top of every page, which
states the version, the date and the app version it was written for. `docs/app/` is the
module's asset folder rather than a copy of it, so the bytes in the APK are the bytes in the
repository.

Why fetching at all, for a document that ships with the app: a guide is wrong the moment a
screen moves, and the app it describes updates through an APK somebody has to install by
hand. The parser understands a deliberately small subset of Markdown and never throws —
anything that is not a guide parses to no pages, and the repository keeps what it already
had rather than replacing a working guide with an empty screen.

What this gave up is the correction mode: the guide's text is no longer a resource, so it
cannot be long-pressed and corrected like every other string in the app. A correction to the
documentation is a pull request against `docs/app/`, which is the same place the app reads
it from.

### The developer mode, and why its gate is not a lock

A hidden section of the settings, «Для разработчиков» (#237), lets a developer holding the
phone ask the phone what a cable and a laptop used to be needed for. It is found the way
Android's own developer options are: seven quick taps on the version in «О приложении», a
pause of more than three seconds starting the count again (`RevealTaps`). Finding it grants
nothing. Its tools open only for a GitHub account, signed in through the device flow the
translation mode already uses, that has `admin`, `maintain` or `push` on the repository the
build names (`LESSONS_BUILD_REPOSITORY`, `lumenpearson/lessons` when it names none; #469) —
the people who can deploy, since a merge to `main` deploys the server and `apk.yml` needs
write access to run. The app asks with one `GET /repos/{owner}/{name}` of that repository,
whose `permissions` object describes the caller, so no collaborator list is ever fetched
(`GithubRepository.repositoryPermissions`). On a fork's APK, then, the fork's pushers open
«Для разработчиков» and the upstream's do not; that is safe, because the gate is not a lock
(below, and #237). The verdict is kept in its own preferences file,
stands for a day and for that login only, and is asked again at most once a day, at launch or
when the page opens. A failure to ask leaves a standing yes standing. GitHub being down for an
hour must not switch the tools off in the middle of the investigation they were switched on
for (`DeveloperModeImpl`).

**The gate is not a security boundary, and nothing behind it may need one.** An APK can be
patched past any check made on the phone. So the mode unlocks nothing the server would
refuse, holds no secret, and shows the phone only what it already knows about itself. The
gate keeps the tools out of everybody else's way, which is all a client-side gate can do. A
tool that would need more than that does not belong here.

What it switches on, all of it off until chosen, and all of it off whenever the access does
not stand:

- **The network record** (`NetworkLog`): one interceptor on each of the four clients — our
  server's, the diaries', GitHub's and the request console's own, below (#325). On our
  server's client it sits after `BaseUrlInterceptor`, so it records where a request really
  went. It keeps the method, the
  host, the path with any token-like or long numeric segment masked, the *names* of the query
  parameters, the status, the duration and the failure's class. Of the response headers it
  keeps only a short list that explains an answer: `Retry-After`, `X-Diary-*`, `X-Vercel-Id`.
  It never keeps a body, a request header or a query value. The rule is a list of what is
  kept rather than of what is dropped (`NetworkRedaction`), so a new header that carries a
  credential stays out without anybody having to remember it. A request still in flight is on
  the record with a running clock, which is what tells a sign-in that shows nothing apart from
  one that is waiting on a leg (#233, #236).
- **The activity record** (`ActivityLog`): the activities starting and stopping, every page
  and tab of the shell, each step of a diary sign-in with how it ended and how long it took,
  background sync runs and widget redraw requests.
- **Visual tools**, process-wide snapshot state in `:app` (`VisualTools`), written from the
  application's scope:
  - an 8 dp grid over the whole window;
  - text at twice the designed scale;
  - stretched strings. Every string comes out of `AppCorrections.correctionOf`, the one
    place every string of the app already passes through, two fifths longer and between ⟦
    and ⟧. A missing bracket is clipped text, and a pattern is stretched before it is
    formatted, so every placeholder still works.

The page also runs a battery of checks from the phone's own network: our server's
`/warmup`, Petersburg's host and the signed-in region's, GitHub, a seal-and-open round trip
through the real Keystore key (#201), the network's transports (a VPN is a warning), the
notifications, exact alarms, the periodic sync, the widgets placed, and the build. Every
check has its own 20-second deadline (`checked`), so the battery answers whatever hangs. The
diaries' hosts are asked for their front page with no session, so a developer looking keeps
nobody's session alive. All of it can be copied or shared as one plain-text report.

And it has a **request console** (`RequestConsole`): any method, path, headers and body, to
our server or to a diary the catalog allow-lists — and to nothing else. The rule is one pure
function (`planConsole`) that judges the URL as OkHttp resolves it rather than the text
typed, so `//elsewhere.example/` or a path of `..` is refused or stays put by comparison of
the origin it would really reach. The console sends through a client of its own: the
server's rewrites every host and signs by path, so it could not send an unsigned request or
reach a diary, and the diaries' sends a browser's headers and keeps nothing past 2 MiB. This
one keeps no cookie, follows no redirect — a 302 is an answer to look at, and following it
is how a request ends up where the planner never approved — and refuses every other origin a
second time through the same `OriginGuard` the diaries' client has. A bearer goes only to our
server, only when «Устройство» or «Дневник» is chosen, and it is read when the request
leaves: no plan, state or log holds it, and the network record shows a console request like
any other, without its headers. That stays inside the rule above. The console sends what the
phone could already send with the bearers it already holds, and the server judges the role
on every request as it always does. The answer — status, every header, the body cut at
64 KiB and indented when it is JSON — is drawn on the page only. The report leaves it out,
because an answer signed with this phone's bearer is the class's data.

## What we took from Essentials, and what we changed

The design language is modelled on
[sameerasw/essentials](https://github.com/sameerasw/essentials): large rounded
cards, grouped sections, dynamic colour, an OLED "pitch black" option. Four
things are done differently:

| Essentials | Here | Why |
| --- | --- | --- |
| One module, 456 Kotlin files | Five modules | Build times, and the widget needs the data layer without the UI |
| `MaterialTheme` | `MaterialExpressiveTheme` + `MotionScheme.expressive()` | The brief asked for M3 Expressive; the reference app does not actually use it |
| DataStore only | Room as the source of truth | A widget that shows a countdown cannot depend on a network call |
| Widget fetches data inside the composable | Data resolved before `provideContent` | The composable stays a pure function of its state, and can be previewed and tested |

Neither project uses Hilt. That is a deliberate choice here rather than an
inherited one: the Glance widget and the WorkManager worker both need
repositories from entry points Hilt does not inject cleanly, and Room already
costs one KSP processor. `Graph` is a small hand-written container that a test
can swap wholesale.

## The service layer, and why the phone does not log in

`server/app/services/` is thirty-four modules (#325), ten of them under `manage/`, of pure
async functions over a session, and they exist for exactly one reason: every feature of the
product now has two entrances, the bot and the API. Homework is added by a command in a chat
and by a call to the API's edit routes; so are a substitution, an event and a special day.
The app does not make those calls yet — it runs «Управление» through `/manage`, and the rest
stays in the bot (#324) — but the rule is written once for whichever client does. Two
implementations of one rule would have drifted apart inside a month, so there is one rule
and the handlers and endpoints are two thin shells over it — the change log, device linking,
personal tasks, ticking homework off, reminders and their idempotence, the broadcast to
subscribers, the calendar feed, the statistics, the timetable export and import, and
granting the role somebody asked for, which was forty lines of permission rules carried in
both shells until it was not.

**Running a class has one module per screen, three times over.** «⚙️ Класс» in the bot is
`bot/handlers/manage/`, `/api/v1/manage` is `api/manage/`, and what both of them do is
`services/manage/` — `subjects`, `bells`, `devices`, `classes`, `requests`, `journal`,
`terms`, `timetable`, `special_days`, `search` — so the twin of `bot/handlers/manage/bells.py`
and of `api/manage/bells.py` is `services/manage/bells.py`. Each service function does the
check, the write and the audit line with its Russian wording; the two shells only translate
— a callback or a paste in, a message or an alert out; a payload in, JSON out. A refusal
is an exception carrying facts (how many lessons, which days), never a sentence, so each
shell keeps its own words for it: «Предмет … уже есть» in a chat, a `409` with an English
`detail` on the wire. Before the split the shells had each kept a copy of every one of
these operations, and several copies had drifted — the bot never logged a change of time
zone, a colour taken off a subject was «убран» in one log and «убрано» in the other, the
bot logged a second line for a phone that was already switched off, and a bot import never
said which stored lessons stopped ringing.

**Nothing under `services/` may import `app.bot`**, directly or through another `app/`
module. A service that needed the bot would be one the API could not call without dragging
aiogram onto its cold start, and a rule that lives in `bot/` is a rule the phone does not
get. So the role ladder — who may grant what, a member's role in a class — lives in
`services/roles.py`, with `bot/roles.py` a shim that re-exports it, and the wording both
shells print (month and weekday names, `plural`, the message budget, a day rendered as
text) in `app/wording.py`. `tests/test_service_layering.py` holds the rule by walking the
imports.

**The bot checks roles with one decorator.** Every handler of «⚙️ Класс» says what it needs
where it is registered — `@needs(Role.ADMIN)` under `@router.callback_query(...)`, from
`bot/handlers/manage/_common.py` — instead of opening with its own copy of the check and
the refusal after it, as seventy-two of them used to. The refusal has three shapes,
decided in one place: a press is answered with an alert (an unanswered one keeps spinning),
a command with a sentence, and a step of a form drops the form and says nothing. It is a
decorator rather than an aiogram filter or a middleware flag because the check has to
travel with the function: a filter that fails hands the update to the next handler instead
of refusing it, and a flag is read only on the way in through the dispatcher — while the
tests that press every step as a наблюдатель call the handlers directly, and are the only
proof the check exists. The API answers the same question with one dependency per role
(`api/manage/_common.py`), which is the same rule on the other side of the wire.

**A phone has no rights of its own**, and that is the central decision of this layer. The
device gets a six-character code from the server, the person sends it to the bot, and from
that moment the device token is bound to a Telegram account. A class that lets phones in
only by personal invitation (`join_mode`) does not have that step at all: the bot hands the
join code to somebody it already recognises, so the phone is bound at the very moment it
connects. Every write from a phone is checked like this: find the account by the token, ask
for its role **in this class at the moment of the request** (`linking.effective_role`),
compare it against EDITOR. Neither a role nor an expiry is stored on the device, because
there is nothing to store: revoke somebody in the bot and the next press in the app gets a
403. Unlinking a device does not touch the token itself — the app goes on reading the
timetable exactly as it did before it was linked.

The server has no clock of its own: on serverless, nothing runs between requests. So the
digests are sent by an external tick (`/api/v1/cron/tick` every five minutes from a
third-party scheduler), which asks the database "what is due by its own class's clock and
has not been sent yet today". The sent mark is written **before** the send: a tick that
dies halfway does not send a digest twice, and one that is ten minutes late still sends it.
A GitHub Actions schedule is not good enough for this role, and that has been measured:
instead of 288 ticks a day it delivered 6.7. The workflow stayed as a fallback; the details
are in `deploy.md`.

That same tick is the only place where anything is deleted on a timer. Abandoned bot
dialogues, failed-login counters, diary sessions, one-time codes — both for signing into
the diary and for connecting a phone — and silent device tokens all grow between calls, and
there is nowhere else to sweep them: no background task survives a response here. The
lifetimes and the reasoning behind them are in `api.md`, in the section about
`/api/v1/cron/tick`.

## Somebody else's service behind one door

An electronic diary is a family's account in a service this project does not run, does not
document and cannot change. There are two of them now, and the shape they meet is the point
of the whole integration. `server/app/providers/diary/` holds what every provider shares:
the models the rest of the application reads, the error family a route turns into a status
code, the `DiaryProvider` / `DiaryConnection` contract a provider implements, an HTTP client
whose cookie jar keeps nothing (so two families' sessions can never meet), and a `registry`.
`services/diary.py` opens whichever provider a session row names and calls it through that
contract; it never learns which upstream is behind it.

- **`app/providers/petersburg/`** — «Петербургское образование» (`dnevnik2.petersburgedu.ru`),
  the first provider and still the only one that signs in with an email and a password alone.
- **`app/providers/netschool/`** — «Сетевой город. Образование», the diary of about twenty
  regions on one route set (`/webapi`) served from a different regional host in each. Its
  reads are the server's alone — the phone speaks only its sign-in and its school search
  ([the phone's half](#the-phones-half)) — and **it has never met a live server**: every
  upstream shape is read from open-source clients and hand-written payloads, exactly as
  Petersburg's was (#121, #135).

What every region of the country runs, and the routes of each platform as its open clients
call them, is surveyed in [diaries.md](diaries.md); [diaries/netschool.md](diaries/netschool.md)
is the reference page «Сетевой город» was written from.

Petersburg pre-dates the seam and went behind it **byte-for-byte**. Every public name it had
— `PetersburgError`, the mapper functions, `today` — is now a re-export of the object defined
in `diary/`, so `PetersburgError` *is* `DiaryError` and nothing that imported the old names
broke; a thin `petersburg/provider.py` wraps the existing client and mapper behind the
contract. Rewriting the one provider a real account has been promised against, for behaviour
no reader would see, was the change deliberately not made.

`registry.py` is the diary as data: one row per provider in `TABLE` — its key, its
implementation, what a class's binding to it needs (nothing, or a region and a school), the
ways in a phone may draw a form for, the features it has, how a child's corrections are
scoped, whether the tick keeps its sessions open, how what a phone hands over is sealed,
and whether its calls go through the deployment's proxy. Every question asked of a key reads
its row, so a third diary is a row and its module rather than an `if` in five places.
`registry.route(key, region)` is the one answer to how this deployment reaches a diary's
server (#406): `PROXY` where `DIARY_EGRESS` takes effect as `proxy` and the row says the
proxy carries that server — the row's own flag for Petersburg, which is one server, and the
region's `via_proxy` for «Сетевой город», never for a region the allow-list does not hold —
and `DIRECT` everywhere else, never `RELAY`, which is not built (#408). `proxy_for` turns the
answer into the URL a client is built with. Petersburg's one pool is built with it;
«Сетевой город» has two pools side by side, one direct and one through the proxy, and
`client_for(region)` picks one on every call, so two regions' calls in one tick each take
their own way. v2's `GetDiaryCapabilities` and the self-check's probe of a region ask the same
function, so what the phone is told, what the owner is warned about and what a call does
cannot disagree. A row names its implementation, and a regional
provider its allow-list, as a module imported lazily, so neither upstream's HTTP client
lands on the cold-start path of a request that does not use it. A feature is declared only
when the provider's connection reads it from the diary: «Сетевой город» has no subjects,
teachers or turnstile, so v2 refuses those with `FEATURE_UNSUPPORTED` rather than an empty
list. A session row whose key no row answers — a provider a later release added, read
after a rollback — is refused by `services/diary.find_session` and left alone, never read
through another provider (#389). `binding(school_class)` resolves
what a class is bound to; the bot menu, the class card, the web form and `POST /join`'s
`diary` field all call it, so "is this class bound, and to what" has a single answer, and a
class bound to a «Сетевой город» region since dropped from the allow-list reads as unbound
rather than as a dead name. Its mirror is `services/diary.reads_binding`, the one clause for
"which sessions does this binding read": the bot's lookup filters by it, and binding a class
to another diary or another region expires, in the same commit, the members' sessions it no
longer reads — a session is an account on one regional server, and one left live on the
server the class moved away from would go on being pinged by the keep-alive for nobody
(#145). Another school in the same region keeps them; unbinding expires nothing, because it
takes the door away and the sessions stay their owners' until they sign out.

The boundary each provider draws is three files, and it holds them:

| File | Knows |
| --- | --- |
| `client.py` | the addresses, the parameters, the session token, the date formats |
| `mapper.py` | what the fields in the answers are called, and what code 30000 means |
| the shared `diary/models.py` | none of the above — these are our own application's models |

Above the models, nobody knows the words `p_educations[]`, `X-JWT-Token`, `weekDays` or the
`at` bearer. When a field is renamed upstream, that provider's `mapper.py` is what gets
fixed; when an endpoint moves, its `client.py` is. The public API and the Android app do not
change, and that is what the whole arrangement was for.

**Nothing turns free text into a host.** «Сетевой город» is one route set proxied to a server
chosen by region, so its `regions.py` is an allow-list first and a directory second: a region
key that reaches sign-in — from a client body, a class row or a sealed credential — is looked
up there, and one not in the table is refused before any network call. That is the whole SSRF
guard. The shared client follows no redirect and never turns TLS verification off, so the
session bearer cannot ride a cross-origin 30x to another host.

The mapper is deliberately lenient: a field is looked for under every name it has ever
appeared under, and a row that could not be read is dropped rather than failing the
request. A week of marks with one unreadable entry is more useful than a page with an
error. The strictness is on the way out: a lesson with no date is not a lesson, and it does
not exist.

The leniency extends to shape as well: if `"subject": "Физика"` upstream becomes
`"subject": {"id": 7, "name": "Физика"}`, the scalar is taken out of the object
(`mapper.unwrap`, one level deep and scalars only — going deeper means guessing which of
the nested strings was meant). But when the **whole** batch turns out to be unreadable,
that is not a bad row any more, it is a changed response shape, and a `WARNING` is logged
with the list of keys that arrived: an empty week caused by a renamed field and an empty
week caused by the holidays look identical from above otherwise.

The password is not stored, for either diary. What lives on is the upstream's own session.
Petersburg refreshes it from its own answers and we simply keep the newest; «Сетевой город»
idles a session out in 15–60 minutes, so the cron tick keeps each live one alive with
`GET /webapi/context` (the mechanism is in
[deploy.md](deploy.md#the-clock-the-server-has-none-and-githubs-will-not-do), the counters in
[api.md](api.md)). When a session dies either way, the request answers `401` with
`X-Diary-Reauth: required` and the person signs in again. The price is that nothing reads
the diary once its session is gone — and the phone never reads it in the background at all;
the price of the alternative is every family's password in the database.

### Two ways a session arrives, and only one of them sees the password

A session of ours used to be opened one way: the password came to this server — from the
app's `POST /api/v1/diary/login`, or from the bot's `/diary/signin` page — and the server
signed in. "Not stored" was true; "never seen" was not. So there is now a second door,
`POST /api/v1/diary/session`: a client signs in with the diary itself, straight at the
allow-listed origin, and hands over **the session** the diary gave it, never the password.
The server does not take that session on trust. It reads with it once, from its own address
— Petersburg's pupils, or «Сетевой город»'s four bootstrap calls, which also fill the year
and the type map a sealed session cannot read without — and only then seals it, through the
same `_open_row` a password sign-in goes through, so "what a session holds" has one answer
whichever door it came in by. The read is the whole check: a session the upstream will not
take from this address is worth nothing to keep, and a registration it refuses is a `409`
rather than a request for the password, because the password was never the problem and
asking for it again would loop. Whether either diary does take a session opened in Russia
and replayed from Frankfurt is exactly what has never been seen; the contract, the statuses
and the shared limiter are in [api.md](api.md#the-electronic-diary).

The cost is that the sign-in protocol now lives on both sides — this app speaks it to the
diary, and the server still speaks it for the bot and for older apps — and
two implementations of «Сетевой город»'s salted hash over a windows-1251 password agree
exactly until they do not. The known-answer
vectors in `server/tests/vectors/diary_protocol.json` are the one set of bytes both are
tested against; the Python half is driven over `httpx.MockTransport`, the Kotlin half over
MockWebServer, and #147 and #148 —
a sign-in that sent the word `None` upstream, and malformed answers that escaped as `500` —
were fixed in the same change.

The other doors stay. `/diary/login` is unchanged for the APKs built before registration;
this app stopped calling it in the same batch that made the phone sign in itself. The bot's
page still relays the password — it posts to this server, which passes it to the diary once
and writes it nowhere — and since #150 **it says so**: the page and the two cards before it
used to promise the password went «прямо в дневник», which it never did. A registered
session carries no Telegram account and no class, so the bot does not see it and a family
signed in on the phone signs in again in the bot. Linking the two is deliberately deferred
(#143). It would need the class device token on a `/diary` request — the one place the two
bearer families would meet — and a linked session would inherit the bot's rules: the bot's
«Выйти» would sign the phone out too, deleting the class would take the phone's session with
it, and rebinding the class would expire it. Those are the owner's to weigh first.

### The phone's half

The app signs in to a diary itself and hands our server only the session. That puts part of
the diary on the phone, and it is fenced exactly as the server's is: everything that knows a
diary's routes lives in `core/data/.../upstream/`, and what comes out of it is an opaque
`UpstreamSession` or a failure with a name.

**One client, and it talks to diaries only.** `UpstreamHttp.client` shares nothing with the
client that talks to our server, which rewrites every host to the configured server and signs
requests with our bearers by path; a diary request through that one would go to our server,
or carry our bearer to somebody else's. This one has no cookie jar (the session travels per
request, so two sign-ins cannot meet), follows no redirect (a `302` to another host is the
one way around an allow-list), does not retry a failed connection (`getdata`'s salt is
one-shot, and a silent re-POST reads as a wrong password), and carries exactly three
interceptors (#325): the developer mode's network record, first, so that a refused request is
on the record too; `OriginGuard`, which refuses any origin not on the allow-list before a
byte is sent; and `BrowserHeaders`, which sets a browser's `User-Agent` and refuses an
`Authorization` header outright. The failures are classified once: only a failure that
examined the certificate is "untrusted" — a handshake the network broke is "unavailable",
with a retry.

**The bundled catalog is the only source of a diary host.** The app bundles
`server/app/catalog/data/regions.json` in place as an asset, never a copy, and
`CatalogUpstreamDirectory` builds the allow-list from it, dropping any origin that is not
`https` or carries a path, a query, a fragment or credentials. Nothing typed and nothing
received ever becomes a host: a region is picked by its key and the key finds an origin; the
one piece of user input that reaches a diary, a school search, travels as a query parameter.
The same file is the phone's region search — names in both languages, aliases, cities, codes,
the wrong keyboard layout and transliteration, all read from the catalog's `search` block
([diaries.md](diaries.md#the-region-catalog)) so that no Russian word has to be written in
Kotlin. The ports are Kotlin twins of the server's: Petersburg's sign-in, «Сетевой город»'s
salted hash with its own windows-1251 table (carried in the code rather than trusted to the
device's ICU), the server's login cleaning (`DiaryLogin.clean`, character for character, so a
login pasted with an invisible character is not a wrong password on one side only), and a
JSON reader that refuses what Python's `json.loads` refuses. `DiaryProtocolVectorsTest` runs
every case of `server/tests/vectors/diary_protocol.json` through them, read in place from
the test classpath and over real sockets where the case is a request, so the two
implementations cannot drift apart silently. `upstream/UpstreamMarkers.kt` is the one Kotlin
file allowed Cyrillic: the diaries' own words, matched in their answers.

**Registration.** `DiarySignIn` is four steps, and the first run's sign-in step drives them
one at a time. *Preflight* checks the catalog row — region known, password sign-in, school
present — and then asks `GET /api/v1/diary/capabilities`, before the password field means
anything. *Open* cleans the login, refuses one too short and an empty password without a
request, and signs in at the diary. *Register* refuses a session too old to hand over and one
the server's schema would refuse, posts it as `credential` to `POST /api/v1/diary/session`,
and keeps our bearer and a `DiaryTarget` — provider, region, school, login and the diary's
zone, one JSON key in the preferences. A different account than the stored one empties the
phone's copy of the diary and the chosen pupil **before** the new session is written.
*Discard* signs a «Сетевой город» session that will not be registered out upstream
(Petersburg has no logout outside a browser); a session is spent once, by a registration or
a discard. A bare `401` later clears our bearer only and keeps the
target, which is what keeps the phone on its diary's sign-in form; signing out forgets both.
Every failure on the way is a `DiarySignInProblem`, and every diary screen turns one into
words through one mapping, `ui/diary/DiaryProblemText.kt` — too many attempts, a switched-off
diary, a diary that refuses our server's address and a timeout each have their own, naming
the host where there is one, and «Повторить» is offered only where a retry can help (#153).
Our diary bearer is kept off `/diary/login`, `/diary/session` and `/diary/capabilities`, and
the class bearer off `/api/v1/directory/` and `/api/v1/diary/`, each held by a test.

**`diary.db` keeps what was read, and has one writer.** It is a second Room database with an
exported schema: pupils, the terms, lessons, homework and marks, and a row per pupil per week
whose stamps tell "fetched and empty" from "never fetched" — the same distinction
`synced_window` draws for the class. Nothing writes it but `DiaryRepositoryImpl`'s own
successful reads (`remembered`): the pupils, the terms, any window of marks, and a timetable
or homework range of whole Monday-to-Sunday weeks, each written through as it arrives; a
write that fails costs the copy, never the answer. **A generation guards it:** a sign-out's
`clear()` bumps the generation under the same lock every write takes, a read takes the
generation before its request, and a read that was in flight across a sign-out or another
account's sign-in is dropped rather than written back after the clear. The registration's
own list of pupils is written by `SeedingDiarySignIn`, so the import need not ask again. The
database sits under the backup rules' existing exclusion of every database. Its readers are
the diary's screens and, since #219, «Сегодня», which draws today's marks at the trailing end
of the class's lesson rows (`gradesByLesson`, matched by date and the folded subject name) —
from this cache only, never by asking the diary, which the import refreshes when the app
opens.

**The import** fills it once, after the first registration: the pupils, the choice of pupil
(asked only when the account has several and none was chosen before), the terms, this week's
and next week's timetable, the homework and the marks of the current term — sequential, with
a weight per phase for the progress bar (rough costs, not measured ones). The pupils and the
timetable stop it; the terms, the homework and the marks are skipped and named, and a session
the diary ended stops it with a way back through the sign-in. It resumes from the phase that
failed, reading the earlier ones from the cache, and "today" is taken in the diary's zone,
not the phone's.

**The only diary read nobody pressed for is `refreshIfStale`**, and it runs in one place: the
diary home's `LifecycleStartEffect`, each time the app comes to the foreground. When the
current week's copy is older than thirty minutes it re-reads this week's and next week's
timetable and homework; while an import holds the lock it does nothing. It goes through
`DiaryViewModel.refreshOnStart`, so the screen's own load waits for it rather than reading
the same week a second time. **There is no background diary read at all** — not in the
worker, not in the widget, not in the alerts, not in any application class, receiver or
service a manifest declares — and `SyncWorkerSourceTest` scans all of those and fails on a
reference to the diary's repository, cache or import. The reason is the keep-alive: a
«Сетевой город» session is kept open for up to thirty days after the family last used it, and
a read from the background would count as use with nobody there. The screens read the saved
copy first, skip the network while it is fresh, and keep it on the screen, saying when it was
saved, when the diary or the network cannot be reached.

**The school search is two lookups.** «Which region is this school in» asks our server's
anonymous directory, `GET /api/v1/directory/school-regions`, and only for a query that looks
like a school's name and is not too common to place, so the day's allowance is spent on
questions it can answer. «Which school in this region» asks the region's own diary server
from the phone, like the sign-in.

**Not verified.** None of this has met a live diary or run on a device. Whether a diary
accepts a session opened on a phone when our server in Frankfurt replays it is open — the
`409` is the designed failure. TLS against the regional servers (the tests run plain HTTP,
and the certificate failures are the shapes Conscrypt and the JVM are known to throw), Room's
invalidation of `diary.db` on a device, and a `Retry-After` given as a date (read as no wait)
are unverified too; the device's own windows-1251 is never asked, on purpose.

### The region catalog is generated, not written

«Which region is this family in, and what can it do there» has one answer, and it is the
survey's. `server/app/catalog/data/regions.json` is generated from
[diaries/regions.md](diaries/regions.md), a hand-written overlay and the server's own
allow-list by `python -m scripts.region_catalog`, and committed; a test fails when the
committed file and its inputs disagree. Generated, because the alternative was prose parsed
at run time, or a second hand-kept list of eighty-nine regions that would disagree with the
survey within a month; committed, because the server reads it at run time and the app
bundles the same file, and neither should run a generator to start. The decisions it carries — which systems are a sign-in,
which a hand-off to the browser, why there is no Госуслуги sign-in anywhere — are written
down beside the survey, in [diaries.md](diaries.md#the-region-catalog). The server reads four
things from it: a region's key, its subject code, its names and DaData's spellings of it,
which is what placing a school from the company register needs; `app/catalog/` loads it on
first use rather than at import, so no other cold start pays for parsing it.

### A daily allowance, counted in the database

The school directory has two doors onto one DaData key and its ten thousand requests a day:
the bot and `/manage/schools`, behind a class admin, and
`GET /api/v1/directory/school-regions`, which a phone asks **anonymously** before it belongs
to anything. Without a cap on the second, anybody with a loop could spend the day and leave an
admin creating a class with «Лимит запросов исчерпан». So the anonymous door gets a fixed
share, 4,000, and stops there; the admins' side is not metered at all.

The count is `usage_counters` (revision `0016`), one row per allowance per day, and not the
obvious alternatives. Not memory, for the reason every limiter here gives: on Vercel each
concurrent invocation is its own process. Not `join_attempts`, although the per-caller
throttle lives there: that table is pruned to fifteen minutes on every recorded attempt, and a
day's count kept in it would silently become a quarter of an hour's. The spend is a single
`INSERT … ON CONFLICT … DO UPDATE … WHERE used + n <= cap RETURNING`, so two invocations
reaching for the last unit cannot both have it — there is no read-then-write to race through
(checked on SQLite by the suite, and on PostgreSQL 18 by hand on 10 October 2026, #411: 25
concurrent sessions for a cap of 10 took exactly 10). A unit is spent **before** the
request it pays for, and the empty-answer retry asks for its own unit first, because DaData
counts a request whatever comes of it.

The per-caller throttle had a read-then-write of its own, and so did every door on it — `/join`,
the diary's `/login` and `/session`, and the directory: two SELECTs to check, an INSERT to
record, later, with nothing between. A burst of concurrent requests from one address all read
the count from before any of them was written; forty wrong diary passwords sent at once put
two dozen through a limit of ten. `JoinThrottle.admit` now writes the attempt first and counts
after the commit, so the n-th attempt to commit sees at least n rows and no more than the limit
are let through however they overlap; a door that counts only failures hands the row back
(`forgive`) once it knows it was not one. On SQLite that is a test with a burst in it; on
Postgres it rests on READ COMMITTED showing each statement every commit before it.

The day is Moscow's (`services/quota.py:QUOTA_ZONE`), not UTC and not the server's. DaData is a
Moscow company and its allowance is assumed to turn at Moscow midnight — assumed, because
nothing in its documentation says which clock it counts by. If the assumption is wrong and it
counts in UTC, the worst case is two anonymous days inside one of DaData's, 8,000, which still
leaves the admins two thousand. The server's zone was never a candidate, because it moves
with the host.

## Testing

3926 tests on the server, 2246 on Android; `pytest -q -n auto` and `./gradlew test`, both
offline, both in CI. Android covers `:core:model` 151, `:core:data` 1010,
`:core:designsystem` 205, `:core:standalone` 11,
`:widget` 130 and `:app` 739 (#325, #777).

The table below is the load-bearing part of that rather than the whole of it:

| Suite | What it covers | Runs where |
| --- | --- | --- |
| `server/tests/test_schedule.py` | template expansion, substitutions, cancellations, holidays, shortened bells, week parity, next-school-day lookahead | pytest |
| `server/tests/test_api.py` | join, bundle, auth failures, revoked tokens, parameter validation | pytest + httpx ASGI |
| `server/tests/test_roles.py` | the permission ladder, phone normalisation, invite claiming | pytest |
| `server/tests/test_bot_handlers.py` | timetable and bell parsing, homework upsert, substitution parsing, role-grant guards | pytest |
| `server/tests/test_services.py` | task grammar, reminder idempotence across zones, ICS folding and escaping, timetable import/export, stats | pytest |
| `server/tests/test_api_extended.py` | ETag and 304, device linking, write endpoints under every role, tasks scoped to their owner, the calendar feed, the cron tick | pytest + httpx ASGI |
| `server/tests/test_bot_views.py` | week and "what next" rendering at fixed times, task grouping, reminder settings | pytest |
| `server/tests/test_diary_mapper.py` | upstream shapes → domain models, the absence code, tolerant field names, unreadable rows dropped | pytest |
| `server/tests/test_diary_api.py` | login, the password never stored, session refresh and expiry, another family's id refused, date formats | pytest + a fake upstream |
| `server/tests/test_timezones.py` | all eleven Russian zones, ordering, bad-input fallback | pytest |
| `server/tests/test_bot_message_limits.py` | that no renderer builds a message Telegram refuses at 4096 characters | pytest |
| `server/tests/test_schema_version.py` | `EXPECTED_REVISION` equals the real Alembic head, and there is exactly one head | pytest |
| `server/tests/test_sqlite_transactions.py` | the two things SQLite's transactions must do as Postgres's do: a rollback takes back a savepoint that opened the transaction (#373), and a read outside a savepoint holds no lock that a commit on a second connection — the bot's FSM storage, the tick's sweep — would wait on | pytest + httpx ASGI |
| `server/tests/test_diary_session.py` | registering a session a client opened: both body shapes, a `password` key refused, no refused value echoed, every status and which of them the shared limiter counts | pytest + a fake upstream |
| `server/tests/test_diary_protocol_vectors.py` | both diaries' sign-in protocols against the known-answer vectors in `tests/vectors/diary_protocol.json`, the bytes the phone's port is tested against too | pytest + `httpx.MockTransport` |
| `server/tests/test_region_catalog.py` | that the committed catalog is what the generator writes, and that only Петербург and the sixteen password «Сетевой город» regions are a sign-in | pytest |
| `server/tests/test_directory.py`, `test_quota.py` | the anonymous school directory's order of refusals, the per-caller throttle, the daily share and its atomic spend, and `0016`'s DDL against the model | pytest |
| `server/tests/test_diary_corrections_per_child.py` | the corrections are the child's (#165): every account whose own diary lists the child shares them, a login copied from another family reaches nothing, one pupil number on two servers is two children, a child listed by a plain id gets no corrections at all, no scope equals a casefolded login | pytest + a fake upstream per account |
| `server/tests/test_corrections_per_child_revision.py` | `0017` is data only and locks PostgreSQL's table first, its PostgreSQL text runs on SQLite, a real upgrade leaves exactly the rows it should — collisions, legacy «Сетевой город» keys, per-child rows — twice over and after a downgrade, the counts its docstring gives the owner are what each step deletes, a reset in the after-the-merge window comes back, and a downgrade and upgrade re-file what reverted code wrote | pytest + alembic |
| `android/core/model/.../ScheduleEngineTest.kt` | every `DayState`, boundary conditions, event precedence, next-transition scheduling | JVM JUnit |
| `android/widget/.../WidgetSizeClassTest.kt` | the launcher's nearest-breakpoint rule over real sizes, and that the ladder is monotonic | JVM JUnit |
| `android/app/.../ResourceTranslationTest.kt` | every Russian string has an English twin, in every module that ships strings | JVM JUnit |
| `server/tests/test_vercel_entry.py` | that `api/index.py` re-exports the very app the server runs, and can find it from where Vercel starts it | pytest + a subprocess |
| `server/tests/test_scripts.py` | that both one-shot scripts refuse a database that is not a local file, and say truthfully where they are about to write | pytest |
| `server/tests/test_announcements.py` | that every place pushing to the class is bounded, measured at the call site rather than on the helper | pytest |
| `server/tests/test_health.py`, `test_health_tick.py` | the four fixed checks with the proxy, GitHub and Vercel faked, and a row per «Сетевой город» region in use — probed by its own route, failing on a refusal, `unknown` behind a dead proxy, a hint by route on «down» and none on «up», its row deleted when the region leaves use and left alone when the regions cannot be read, and every probe at once inside the budget; the alert rule — one message on a change, none per tick, a reminder after six hours, nothing for `unknown`, a refused send tried again; the time budget, its send reserve, and a clamped timeout read as `unknown` rather than `failing`; `GITHUB_READ_TOKEN` sent and never logged; the self-check running before the keep-alive, with the session rolled back after a failed check; and a tick that answers as before when every check raises | pytest + `httpx.MockTransport` |
| `server/tests/test_diary_egress.py` | `DIARY_EGRESS` as it takes effect beside `DIARY_PROXY_URL`, and what the startup log says of it without repeating a value; a proxy written in `server/.env` reaching no test (#419); the route table as the owner's probe of 11 October 2026 found it; and every «Сетевой город» call — the first of a sign-in, a period read, the bot's school search, the keep-alive — leaving through its region's pool, for each of the nineteen regions, with `direct` and `relay` sending nothing through the proxy and `close_client` closing both pools (#406) | pytest + `httpx.MockTransport` |
| `server/tests/test_observability.py` | that no body, header, query, message or local leaves for Sentry, on an event built from a real request in a fresh interpreter | pytest + a subprocess |
| `server/tests/test_project_screen.py` | «📊 Проект»'s numbers read without a write, the page within budget, everything from outside escaped | pytest |
| `android/core/model/.../StabilityPromiseTest.kt` | that nothing in the domain module is a `var`, which is what `compose-stability.conf` promises the Compose compiler | JVM JUnit |
| `android/core/data/.../upstream/DiaryProtocolVectorsTest.kt` | the phone's sign-in ports against the same known-answer vectors as the server's, over MockWebServer | JVM JUnit |
| `android/core/data/.../diary/DiaryCacheTest.kt`, `DiaryImportTest.kt` | `diary.db`'s write-through, the generation guard across a sign-out, the import's phases, resume and zone, and `refreshIfStale` | JVM JUnit |
| `android/core/data/.../sync/SyncWorkerSourceTest.kt` | that the worker, the widget, the alerts and every declared application, receiver and service never name the diary | JVM JUnit, reading the sources |
| `android/core/data/.../datastore/SettingsRoundTripTest.kt`, `BundleTagsAndRolesTest.kt` | an empty file reading as the defaults; every setting written coming back; a value that differs from the defaults in every field (held by reflection, so a field added without a key fails); the key names pinned against a rename, which round-trips fine on its own; and every boolean kept off the key of any other holding the same value, which a crossing also round-trips on its own — a bundle tag read under its own signature only, class 1's sweep sparing classes 12 and 100, a sweep outside a set sparing the set, the fingerprint and the roles, the fingerprint forgotten on a switch of class, and a role kept per class and gone at a sign-out | JVM JUnit |
| `android/app/.../RootGateTest.kt`, `SyncArmingTest.kt` | which home each mode opens on, and that the class sync is armed in a class only | JVM JUnit |
| `android/app/.../ui/onboarding/OnboardingFlowTest.kt`, `OnboardingViewModelTest.kt` | the first run's routes, dots and resume, and that the saved state never carries a credential | JVM JUnit |
| `android/app/.../ui/admin/ManagementAcrossSheetsTest.kt`, `ui/settings/SettingsViewModelTest.kt` | the management page's one write at a time across sheets, the devices' switch read at the call, and a search still out when the view model is cleared not landing; the settings view model's whole published state and nothing before it is watched, the message a failed sync and a refused bug report both write, the update check's switch read at the tap and the launch check's switch and its put-off tag, GitHub's account, sign-in and pull request, and the Telegram link's reset when the class changes, with an answer about the old class dropped | JVM JUnit |

A device is covered by one source set, on demand: `ToolbarOnDeviceTest`, the project's
only `androidTest` (#110), drags the tab bar's arranging gesture by fractions of a slot at
the device's own density with `connectedDebugAndroidTest`, on an emulator or a phone. CI has
no device and does not run it. About two dozen of the app's screens, sheets and rows are
composed under Robolectric with a Russian locale and a phone's width — among them the class
list, the join mode, the connection errors, the first-run reveal and its legal line, the
diary home, the crash-report sheet, the two sheets the calendar reopens after a rotation, its
header and its day list — and the design
system's components are exercised the same way; for the rest of the interface, compilation
proves the types line up and says nothing about the screen. The "Honest status" section of the README keeps the full
list — that is the honest status, not an oversight.
