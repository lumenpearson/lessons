# Building the APK

This page is about the APK, and one section before it is about everything else: how to get
from a clone to a server answering, a bot replying and that APK talking to both. If you
only want the file, skip to "Through GitHub Actions".

For the local developer console, run `uv run --project tools/console lessons-console`
from the repository root with Python 3.12 and uv available. Its six tabs offer
Build, Contract, Device, Deploy, Environment and Docs. Prepare creates this checkout's server environment;
it does not borrow another worktree's editable installation. The console does not install
the Android SDK or JDK. See [the console README](../tools/console/README.md) for the task
list, sanitized logs, cancellation and device safeguards.

### Device and production diagnostics in the console

Device uses an already running local adb server. Start Android Studio or run
`adb start-server` before refreshing; the console never starts or resets a shared
bridge. Select an online serial and an APK from its AGP output metadata. Install
checks the candidate's signature and version against the installed package before
updating, and refuses a different key or a lower version. It does not uninstall,
clear data or work around Android's own refusal. SDK/JDK discovery explains a
missing prerequisite instead of installing tools.

Logcat is limited to the selected app's PID, redacted in memory and never saved
to run history. Stop ends only the owned client. The reverse controls manage
`tcp:8000` to `tcp:8000` for a local server and leave other mappings alone.

Deploy reads the HTTPS origin in `LESSONS_PRODUCTION_ORIGIN` on explicit refresh.
It shows production's reported condition separately from whether its schema
matches this checkout's expected revision. An unavailable database, a missing
schema or a refused request remains visible as such. This tab does not deploy,
migrate, sign in to Vercel or follow redirects.

Build can produce a standard REST or Connect APK or a standalone APK with
a local class. Each selection targets a single debug or release task, disables
streaming and retains the APK, AGP metadata and hashes before releasing the
queue. Device can select the retained result. The console does not offer native
gRPC or streaming. The manual transport options below apply to the standard
flavor.

Prepare Host installs CI's current host locks and extras in this checkout's
verified server environment. Start launches one chosen backend from a private
session directory against disposable SQLite on loopback port 8000, with no
production environment inherited. A visible Host occupant persists until Stop or
quit. Starting while Prepare or Generate is queued/running is refused; those
mutations likewise cannot overlap a starting/running Host. Other heavy work needs
an explicit Stop / Run alongside / Cancel choice. The backend marker row checks
the selected owned listener; one backend result is not the two-backend CI matrix.

The explicit signing-status action runs `:app:releaseSigningStatus` and caches
its safe answer for the console session: configured, partly configured or not
configured, plus missing setting names. It neither prints values/paths nor proves
that an APK carries a valid production signature.

## From a clone to a working pair

The project is three things — a Python server that is also the Telegram bot, an Android app,
and a widget inside it — and the only one of them that needs configuring is the server.
Everything it reads is one file, `server/.env`, and `server/.env.example` is that file with
every variable in it, each one commented with what it does and what leaving it empty means.
Copy it; how much of it you then fill in is the next section, and for the first step the
answer is one line.

```bash
git clone https://github.com/lumenpearson/lessons && cd lessons/server
python3 -m venv .venv && .venv/bin/pip install -e ".[dev]"
cp .env.example .env
```

That installs the newest release of everything `pyproject.toml` allows. CI and the
deployment do not: both install the root `requirements.txt`, a lock of the versions
production runs (#192), and CI adds the package on top —
`pip install -r ../requirements.txt -e ".[dev]"`. Do the same when a test passes here and
fails there, or the other way round; `test_requirements_mirror.py` skips one check, and says
so, in an environment that is not the lock's.

A second working tree of the same repository (a `git worktree`, which is how agents work here)
needs a venv of its own in its own `server/`. The install is editable, so a venv's `app` is
the tree it was made in, and the bare `pytest` CI runs takes `app` from the venv rather than
from the current directory. Borrowing another tree's venv would test that tree's code under
this tree's tests; `server/tests/conftest.py` refuses to start when it would, and names both
trees (#312).

### Four steps, and you can stop after any of them

Each is worth doing before the next: everything in a later one depends on the earlier ones
working.

**1. The API alone, with no bot and no Telegram account.** Set `RUN_BOT=false` and change
nothing else. SQLite is the default and is a real database here: `python -m scripts.seed_demo`
makes a class with the join code `DEMO24`, and `uvicorn app.main:app --reload` serves it.
This is what the tests run against, and it is enough to develop every screen in the app.

**2. The bot, which is the admin panel.** `BOT_TOKEN` from
[@BotFather](https://t.me/BotFather), and `OWNER_IDS` — your own numeric id, from
[@userinfobot](https://t.me/userinfobot). Leave `RUN_BOT=true`: locally the bot **polls**,
so there is no webhook, no public address and no `WEBHOOK_SECRET` to think about. `/start`
then offers to create the first class. Two things go wrong here and both are quiet:
`OWNER_IDS` separates on a comma and on nothing else — a newline between two ids reads as
one unparsable value and leaves you with no rights at all — and a second copy of the server
running against the same token takes the updates away from the first, because Telegram
gives its updates to one consumer.

**3. The electronic diary, if you want that half.** `DIARY_SECRET`, any long random string —
`python -c "import secrets; print(secrets.token_urlsafe(48))"`. Empty is not a degraded
diary, it is no diary: the feature refuses at the door rather than storing the upstream's
session token in plaintext. With it set you also want `PUBLIC_BASE_URL`, because the
sign-in page is a link the bot has to be able to build, and from inside a Telegram update
there is no request to read a host from.

**4. The school search.** `DADATA_TOKEN`, the API key from
[dadata.ru](https://dadata.ru/profile/#info) — the API one, not the secret one. Empty
leaves typing the school's name by hand, which works. There is no bundled list to fall back
to on purpose: a snapshot would answer confidently with last year's schools and nothing on
the screen would say which of the two you were looking at.

The three that are **not** on this list — `WEBHOOK_SECRET`, `CRON_SECRET` and
`BOT_USERNAME` — are the ones a hosted deployment needs and a local run does not: the
webhook replaces polling, the tick replaces a scheduler nothing serverless has, and the
deep link needs to know the bot's @name. They are in the example file with the rest, and
what a deployment does about them is [deploy.md](deploy.md), "Secrets".

### Then check it, before the phone is anywhere near it

```bash
.venv/bin/python -m uvicorn app.main:app --reload
curl -s localhost:8000/api/v1/health     # {"status":"ok","api_version":1}
curl -s localhost:8000/api/v1/warmup     # the same, plus the schema revision
```

`health` opens no database connection, which is exactly why it is not the interesting one:
`warmup` does, and it is what tells you the schema and the code agree. A `degraded` answer
naming two revisions means the migrations have not been run — `alembic upgrade head`, from
a working copy and never from inside a request.

### And the app

```bash
cd ../android
./gradlew test               # every JVM test across the five modules
./gradlew assembleDebug
```

The Android SDK has to be real — its path in `android/local.properties` or in
`ANDROID_HOME` — and Gradle does not, because the wrapper is in the repository. Nothing
about the app has to be configured in a file: the address of the server is typed into the
app itself, and how to make it reachable from a phone is "Pointing the app at a server" at
the end of this page. The class code is the one the bot hands out with `/code`, or `DEMO24`
from the seeding script. A **fork** has two build settings to think about, and its own
`apk.yml` fills both with nothing configured. One is where the first screen's terms and
privacy policy link to — "The terms and the privacy policy the app links", below. The other
is which repository the app talks to: `LESSONS_BUILD_REPOSITORY`, `owner/name`, which the
update check, the bug report, the guide, a translation's pull request, the developer mode's
question and «Исходный код» are all built from — "What the build is told about itself",
below. A build that is not told one, such as a clone built by hand, talks to
`lumenpearson/lessons`: it offers that repository's releases, which the installer refuses
over an APK signed with another key, and files its bug reports in that tracker (#469).

### The other place variables live, and it is not `.env`

**GitHub Actions holds eight repository secrets and one repository variable of its own**
(Settings → Secrets and variables → Actions), and they overlap with `server/.env` by
exactly one name. They are nothing to do with running the project — none of them is read by
the server, and a fresh clone needs none of them to develop against. They exist because two
workflows do things a local build does not: sign an APK and say whose terms it links, and
call a deployed server.

| Name | Read by | Without it |
| --- | --- | --- |
| `KEYSTORE_BASE64` | `apk.yml` | the release APK is signed with the **debug** key; the workflow says so as a warning and carries on. It installs and must not be published — see "Signing" below |
| `KEYSTORE_PASSWORD` | `apk.yml` | as above: all four are needed together, and Gradle treats three of four as no key at all |
| `KEY_ALIAS` | `apk.yml` | as above |
| `KEY_PASSWORD` | `apk.yml` | as above |
| `LESSONS_GITHUB_CLIENT_ID` | `apk.yml` | «Войти через GitHub» is hidden, and with it sending a bug report from inside the app and sending translation corrections as a pull request — and the developer mode, whose gate is that sign-in, cannot be opened. «Открыть issue на GitHub» on the bug-report sheet stays: it needs no account |
| `LESSONS_CONTACT_EMAIL` | `apk.yml` | «Отправить письмом» is hidden |
| `SERVER_URL` | `reminders.yml` | the fallback tick skips with a notice rather than failing — see [deploy.md](deploy.md), "The clock" |
| `CRON_SECRET` | `reminders.yml` | the same skip |
| `LESSONS_LEGAL_BASE_URL` — a **variable**, not a secret | `apk.yml` | the APK links `docs/legal/` of the repository the workflow runs in — see "The terms and the privacy policy the app links" |

Four things about that table are worth more than the table.

**`ci.yml` reads no secret and no variable at all.** The gate — ruff, mypy, pytest, `./gradlew
test`, both assembles, detekt and, when the contract changed, the «Contract» job — needs nothing configured, which is why a pull request
from a fork runs the whole of it. The one consequence worth knowing: its APKs are built with the legal
link's default, so they link *this* repository's terms, whoever's CI built them.

**`CRON_SECRET` is one value living in two places, and nothing checks that they match.**
The server takes it from its own environment and compares it with the `X-Cron-Secret`
header; Actions sends it. Set them separately, mistype one, and the tick returns `403` on
a schedule while both halves look perfectly configured. The same is true of any external
cron service, which is what actually keeps the promise the bot makes — the workflow is
only a fallback.

**`SERVER_URL` is `PUBLIC_BASE_URL` under a different name**, or rather the address of the
same deployment: one is what the server tells the world about itself, the other is where
Actions goes looking. They can differ legitimately — a custom domain, say — so they are
two variables rather than one.

**`DIARY_SECRET` is deliberately not in that list**, though it looks like it belongs.
Nothing in Actions imports the server's code: the tests set their own key in
`tests/conftest.py`, and `reminders.yml` only calls an already-deployed endpoint over
HTTP. It belongs to whatever *runs* the app, which is Vercel's environment variables.

The signing four are set up in "Configuring your own key" further down, the two build
properties in "What the build is told about itself", and the variable in "The terms and the
privacy policy the app links".

### Choosing the app's transport

`-Plessons.transport=rest|connect|grpc`, or `LESSONS_TRANSPORT`, selects the
server-v2 unary binding when the APK is built. The default is `connect`; there
is no runtime switch. The APK workflow passes the repository variable of the
same name, with that default. All three bindings are tested by the ordinary
unit-test job; CI assembles the default rather than adding a transport matrix.
Stage 5a moved joining and the schedule window. Stage 5b also moves Me/linking,
management, directory and diary operations to domain-valued v2 remotes; retained
v1 adapters serve compatibility fixtures. Health and warmup keep plain HTTP.
This source capability does not by itself prove signed-device or family acceptance.

`-Plessons.streaming=true`, or `LESSONS_APP_STREAMING=true`, is accepted only
with `grpc`; an invalid transport, boolean or combination fails configuration.
The host's `LESSONS_STREAMING` never selects app streaming. With this flag,
stage 5c collects WatchClass only while the class home is started. A changed
revision refreshes the existing schedule cache; equal heartbeats do not.
Stopping the home or changing its server/class/token cancels the subscription.
A clean server end stays ended until another foreground/owner lifetime; a
transient connection or refresh failure uses bounded cancellable backoff.
Neither the widget nor a background worker starts a watch. Local cleartext
HTTP/2 uses prior knowledge; release cleartext policy still applies. A production
TLS gRPC host, signed-device stream and family rollout need separate evidence.

The Application passes those constants and `BuildConfig.VERSION_CODE` to the
process graph, including when a worker initializes it first. The shared server
client sends that version as `X-Lessons-Client`. A hand-built APK defaults to
version code 1: after an operator raises the server minimum above 1, that APK
will be refused too. `CLIENT_TOO_OLD` asks for an update once per process and
permanently fails that worker run while preserving memberships and cached data.
The about card's server API badge and the warmup check report the server's
`api_version`; a value of 1 does not say which binding the APK selected or that
the server lacks v2.

## Through GitHub Actions

### Build one right now

**Actions → APK → Run workflow.** Nothing has to be pushed.

| Field | What it does |
| --- | --- |
| `build_type` | `release` (the default), `debug` or `both` |
| `version_name` | what to write as the versionName; empty means the value from `build.gradle.kts` |
| `version_code` | what to write as the versionCode; empty means this run's number |
| `expected_commit` | refuse before signing when the selected ref no longer names this full SHA |
| `native_check` | also build the release-target test APK; only master/release with an expected SHA and real signing |

The APK lands in the **lessons-apk** artifact on the run's page. **How long it stays is a
repository setting, not a workflow one** — Settings → Actions → General → "Artifact and log
retention". No workflow here asks for a number any more, because a number larger than that
setting is not honoured: it is silently reduced, and the only trace is a warning in the log
that reads like a build problem. This page promised ninety days for months while every run
was reducing it, which is the kind of claim a document is worst at catching.
`versionCode` defaults to the run number, which advances on its own, so two builds cannot be
confused with each other. Give `version_code` when the number has to be chosen rather than
inherited — it is the only version Android compares, and what is set in `build.gradle.kts`
never reaches a CI build, because the workflow passes its own.

The opt-in **lessons-native-check** artifact contains only the test APK and a
receipt binding its hash, the main APK's hash, version code, source commit and
common signing certificate. The main APK remains in **lessons-apk**. The native
path selects `:app:assembleStandardRelease` and
`:app:assembleStandardReleaseAndroidTest`. It forces Connect with streaming
disabled and uses `-Plessons.nativeCheck=true` to process the test APK with the
tested app's R8 mapping. It adds no production test entry point or codec keep rule.
Its complete JVM `test` gate runs first without that property; a second Gradle
invocation applies it only to APK packaging. Otherwise release-target manifest
selection hides Compose's debug host activity from Robolectric (#737). A failed
JVM gate stops the native path before either APK is packaged or uploaded.
The certificate check accepts the scheme-labelled output of Build Tools 37 as
well as older numbered signers (#740). It requires one unique APK-signing
certificate common to both verified APKs; source-stamp certificates are excluded.
Multiple schemes using that same certificate are allowed, distinct identities
are refused. A parse failure still stops collection and upload.
The two narrow test-only missing-annotation rules cover AndroidX Test's
compile-time Error Prone metadata; production shrinking remains strict.
The native-check variant also retains the exact external JVM bridge used by its
separate test DEX, including the measured Kotlin Result success accessor (#756).
The strict build-property test inventories those owners and members, including
nested JVM class names (#755). Ordinary release builds do not load these bridge
rules. Inspect a candidate's actual main/test DEX and direct parent constructors;
the inventory and a successful package build alone cannot prove runtime linkage.

After verifying the signed pair and obtaining the computer-use slot, install
the main APK as an update without uninstalling and the test APK with `adb install
-r -t`. Run `com.lumenpearson.lessons.TransportReleaseTest` through
`com.lumenpearson.lessons.test/androidx.test.runner.AndroidJUnitRunner`, passing
`expectedCommit` and `serverUrl` for the source-matched HTTPS production alias.
The harness refuses debug, another transport, missing source identity or a
fixture with memberships, a diary bearer or a diary target before making a request.
It runs Petersburg sign-in preflight without a password, exercising the new
capabilities binding, then reads students without credentials and requires public
`SignInRequired`. It invokes join once with the schema-valid, unissued `!5A!` code
and requires public `UnknownCode`. These three calls share a 150-second budget,
with at most 75 seconds per call and a separate five-second URL restoration budget.
The harness checks that no membership or diary identity appeared and restores the
previous server address. An unexpected answer or throttle ends the check without
a retry. The join request still records one unknown attempt and consumes one
throttle slot; the other two probes are read-only. Successful Me, management and
directory bindings and authenticated diary reads remain held by JVM fixtures;
this empty-account native probe does not exercise them. A successful build,
signature or structural linkage check alone is not an executed minified-code proof.

Ordinary CI (`Actions → CI`) builds both debug and release on every push and pull request —
the artifacts `app-debug` and `app-release-unsigned-key`. Release is built always, not only
for a release: R8 and resource shrinking are the classic source of "it worked in debug and
not in the installed APK", and catching that on a pull request is cheaper than catching it
on users.

These used to ask for a week where `lessons-apk` asked for ninety days — short on purpose
for the CI ones, for the reason in "Actions minutes" below. Neither number survived the
repository's own retention setting, so both now leave it out and all of them live exactly
as long as that setting says. If the APK has to outlive its run, that setting is the thing
to raise, and raising it lengthens the CI artifacts too — which is the storage problem
"Actions minutes" describes, so raise it deliberately rather than by default.

### Branches and promotion

The owner chose `master` for production, `dev` for integration, and one temporary working branch (#724). Open working PRs against dev; after dev CI passes, promote dev to master through a separately checked PR. Both persistent branches retain the aggregate CI gate. A dev/working APK uses the debug key; only master and version tags admit production signing. Preserve worktree files when deleting merged working refs. The initial branch-work reconciliation is recorded in [branch-work-inventory.md](branch-work-inventory.md).

### The check `master` requires

**One job, «CI», is what `master` requires**, through the repository ruleset that requires it,
which the repository admin role can bypass (#424). It is the last job in `ci.yml`: it needs
every other one — «What changed», «Contract (Buf)», «Server (API + bot)», «Host» and
«Android» — runs whatever they ended as (`if: always()`), and passes only when each one
succeeded or was skipped. A gate that failed or was cancelled holds the pull request back; a
gate its path filter skipped does not, and a matrix whose one leg failed counts as failed.

**It exists because of the matrix.** «Host» is `Host (${{ matrix.server }})`, and GitHub does
not expand the matrix of a job its `if:` skips: it reports one check, under the unexpanded
name. Required by name, a skipped matrix leg would leave a pull request waiting on
«Expected — Waiting for status to be reported» for ever. Server and Host currently run for
every changed path (#661); the aggregate also covers conditional Contract and Android jobs
and future matrix filters. Requiring «CI» requires every gate
without naming a leg. `server/tests/test_ci_required.py` holds its `needs` to every other job
in the file, so a gate added later is required too, and runs its one step's script to check
the verdict.

### Cut a release

```bash
git tag v0.2.0
git push origin v0.2.0
```

A `v*` tag builds release, creates a GitHub Release with automatic release notes and
attaches the APK. The `versionName` is taken from the tag without the `v`.

### Actions minutes

**This repository is public, so the standard runners are not billed at all** — neither
minutes nor artifact storage. The section is kept not for accounting but because it holds
the measurements that made CI the shape it is — and because all of it comes back the day
the repository becomes private again.

On a private repository on the free plan there are 2000 minutes a month, and **each job is
billed separately, rounded up to a whole minute** (Linux, multiplier 1): a twenty-second
step costs a minute. Measured here:

| Job | Was | Billed | Became |
| --- | --- | --- | --- |
| What changed | 8 s | 1 | 7 s |
| Android (`test` + both assembles) | 6 min 47 s | 7 | — |
| Server (`ruff` + `pytest`) | 12 min 43 s | 13 | 3 min 56 s |
| **A full CI run** | | **21** | |

The «Contract (Buf)» job is not in the table: it runs only when the contract, the workflow or
an unknown commit range says so (see «Path filters», below), and it had not been timed when it was added (`docs/specs/2026-10-04-contract-v2-plan.md`, Task 8).

2000 minutes was about 95 full runs, and nearly two thirds of each went into one `pytest`
step. What stayed in CI for good:

- **`pytest -n auto`.** The suite spread across the runner's cores: 289 s → 101 s on four
  cores locally, 12:18 → 3:23 on the runner, the same 1340 green — 1340 was the count when
  this was measured, and the README's "Honest status" has today's. That is safe by
  construction rather than by luck: `tests/conftest.py` takes the SQLite path from an
  `mkdtemp` computed at import time, and every xdist worker is a separate process with its
  own import, so they never share a database. It started as a saving and stayed for the
  speed of the answer.
- **A short artifact life — but asked for in the repository's settings, not in a
  workflow.** Storage on the free plan is 500 MB, and one run put a 27 MB debug APK and a
  5 MB release APK there for ninety days (the default). After about fifteen runs, any
  upload fails with `Artifact storage quota has been hit` — a red job on a build that
  passed. That is exactly what happened, and it could not be cured from inside the
  workflow: only by deleting old artifacts or waiting for them to expire. Going public
  removed the problem — a public repository's storage is not billed — but the short life
  stayed, because privacy can come back and nobody needs the APK from a two-month-old pull
  request. What did **not** stay is the `retention-days:` that used to ask for it: this
  repository's own retention is lower than the week those lines requested, so every upload
  was silently reduced under a warning and the seven was a wish rather than a setting.
  `grep -rn retention .github/workflows/` now finds only the comments explaining that.
  Raising the setting is the only thing that lengthens an artifact, and it lengthens all of
  them at once — which is the storage problem this section is about. For the same reason as
  the short life, uploading the test reports is marked `continue-on-error`: the gate is
  `./gradlew test`, not where the report landed.
- **Path filters.** The "What changed" job decides in a few seconds which halves could
  possibly have broken, and a half runs when a file **its tests read** changed, not only a
  file in its own folder. The server's tests read every Markdown document a reader learns
  the migration head from — `README.md`, `CLAUDE.md`, `AGENTS.md`,
  `.github/copilot-instructions.md` and every `.md` under `docs/` and `.claude/` — because
  `test_schema_version` fails on one that names an old head, so a change to any of them
  runs the server, a change confined to `docs/` included; so does a change to `proto/`,
  `buf.yaml`, `buf.gen.yaml`, `buf.lock`, `vercel.json`, `.vercelignore`, `.python-version`,
  the two requirements files, `docker-compose.yml` or the host's `Dockerfile` and
  `.dockerignore`, each read by a server test; the «Host» job runs whenever the server job
  does. `docs/app/` and
  `docs/legal/` are packaged into the APK and run Android as well; a change to `proto/`,
  `buf.yaml`, `buf.gen.yaml`, `buf.lock` or `server/app/contract/` runs the «Contract» job,
  which only those files, a workflow edit or an unknown range run; and the region catalog
  and the protocol vectors, which live under `server/` and are the phone's inputs too, run
  both. Server now runs on every changed path (#661): the agent reference guard
  inventories public source names across the repository, including newly introduced
  components. No manually listed folder filter can safely admit all future moves.
  Android and Contract remain filtered. Console runs for its own files, workflows,
  dependency automation and the environment/build inputs its tests consume; its small
  Linux/Windows suite never starts an actual build or device.
  `server/tests/test_ci_paths.py` holds that
  admission rule as well as each reader's declared inputs. If the range cannot be
  worked out, all four run; no check infers safety from an unknown range.

And one thing that did **not** stay: for a while, release was not built on a pull request.
That saved about two minutes per push at the cost of finding a broken R8 at the merge
rather than before it. The minutes stopped costing anything, and the check came back.

Separate from money are the clocks. `reminders.yml` asked for a tick every five minutes —
288 a day — and got 6.7: GitHub's schedules run on a best-effort basis. That is not about
the plan, it is about not being able to rely on an Actions schedule as a clock; the time is
kept by an external cron, see [deploy.md](deploy.md), "The clock". The workflow has not
stopped asking for five minutes: on a public repository that costs nothing, and how the
schedules behave here has yet to be measured again.

### If the repository becomes private again

Then the 2000 minutes come back, and the 500 MB, and the rule that once they run out no
workflow runs until the next billing period (the default spending limit is zero). The ways
out, besides everything above: do not build release on a pull request (≈2 minutes per
push); **your own runner** — `runs-on: self-hosted` and a machine switched on, with no
minutes billed at all; or pay, on the order of $0.008 per Linux minute.

**Your own runner and a public repository are incompatible.** A pull request from a fork
will run somebody else's code on your machine, and that is not a theoretical danger — it is
what GitHub writes a separate warning about. Either a public repository with GitHub's
runners, or a private one with your own.

### What else being public changes

- **Workflows run on pull requests from forks.** `ci.yml` is ready for that: it is
  `pull_request`, not `pull_request_target`, its permissions are `contents: read`, and it
  uses no secret. But `./gradlew` executes code from the pull request at build
  configuration time, so under **Settings → Actions → General → Fork pull request workflows
  from outside collaborators** it is worth choosing *Require approval for all outside
  collaborators*.
- **Anybody can download a run's artifacts** — for `ci.yml` that is the debug APK, the
  release APK signed with the debug key, and the test reports. `apk.yml` signs with the real
  key only on `master` or a `v*` tag (#330, the owner's decision of 5 October 2026). Until then,
  once the four signing secrets were set, every run of it signed with the real key (#320):
  **Actions → APK → Run workflow** pointed at any branch put a real-key-signed APK of that
  branch into the `lessons-apk` artifact, where anybody can download it, and a family's
  phone would have taken it as an update. «Decode keystore» now hands the build no keystore,
  and the build no passwords, for any other ref, and says so in a notice. A manual run of
  `master` still signs with the real key, and its APK is still downloadable by anybody,
  because that is what `master` holds; only the GitHub Release waits for a tag.

  **The guard stops an accident, not a person with push access.** «Run workflow» runs the
  `apk.yml` committed on the ref it is pointed at, and the four secrets are repository
  secrets that every branch's workflow can read, so a branch that deletes the guard and is
  then run still signs with the real key. Making it a rule would mean moving the four
  secrets into a GitHub Environment that only `master` and `v*` tags may use, with a ruleset
  on `v*` tags; that is the owner's to set up, and it is in `HANDOVER.md`'s section 7.
- **The whole history is visible, including what was removed from the working tree.** There
  are no credentials in it: `BOT_TOKEN`, `OWNER_IDS`, `WEBHOOK_SECRET` and `CRON_SECRET`
  always lived in the environment, the signing key in `LESSONS_KEYSTORE_*` and `LESSONS_KEY_*`, `.gitignore`
  covers `.env`, `*.keystore`, `*.jks`, `*.p12` and `keystore.properties`, and
  `server/.env.example` contains nothing but placeholders. But the production Neon
  endpoint's host and the project id did spend time in the tests and the documentation, and
  they cannot be taken out of the history. That is not a password — nobody connects without
  a role and a password — but the address is known, and the only thing now standing between
  the database and a stranger is that role's password. Changing it in the Neon console and
  updating `DATABASE_URL` in Vercel's environment variables is cheap and closes the
  question.

## Signing

With nothing configured, the release APK is signed with the **debug key**. It installs on a
phone and it survives R8 — so it is fine for testing — but it must not be published, and it
cannot be updated. The run summary states plainly which key was used.

An unsigned APK does not install at all, which is why the fallback is the debug key rather
than no key.

### A debug-signed build is never an update of another one

**Every build mints its own debug key.** `~/.android/debug.keystore` is generated by the
tooling on the machine that builds, the first time it is needed. The alias and both
passwords are the same everywhere — `androiddebugkey`, `android` — but the key pair behind
them is not: it is created locally and never shared. A GitHub runner is a fresh machine on
every run, and the Gradle cache covers `~/.gradle` rather than `~/.android`, so **each APK
run signs with a certificate that has never existed before**. Measured rather than assumed:
the APK from run 15 carries `CN=Android Debug` with `validFrom` two minutes into that run's
own build step.

Android compares the signing certificate before it looks at any version number. So
installing one debug-signed build over another is refused — «Приложение не установлено», with
no reason given, after offering to update, because the package name matches and only the
certificate does not. The version numbers have nothing to do with it: `versionName` is never
compared at all, and a higher `versionCode` does not help.

There are exactly two ways out, and the first is not a fix:

* **uninstall the old app and install the new one.** This erases everything the app keeps on
  the phone — the classes it is connected to, its device token, the diary session and any
  translation corrections — and the class has to be joined again with a class code or a
  personal code;
* **configure the four secrets below.** Then every build of `master` and of a `v*` tag is
  signed with one key that is yours, updates install over each other for ever, and none of
  this arises again. A build of any other branch is signed with the debug key by design
  (#330): a phone that holds the real app refuses it as an update, and that is not the
  secrets failing. To try a branch on such a phone, build it with `build_type: debug` — its
  application id carries `.debug`, so it installs beside the real app instead of over it.

**The switch to your own key costs one uninstall, once.** Your key is not the debug key
either, so the first build signed with it cannot install over a debug-signed one any more
than two debug builds can, and it takes the same things with it — the classes, the device
token, the diary session, the corrections. It is the last time: every build of `master` or of
a `v*` tag after that updates the one before it.

What publishing a debug-signed APK actually costs is worth being precise about, because it
is not what it looks like. Nobody can push a fake update over it: the private key it was
signed with was thrown away with the runner, so no one holds it — **including you**, which
is the first problem. The second is that a debug certificate carries no authorship: the
distinguished name is `CN=Android Debug, O=Android, C=US` on every machine on Earth, so
there is nothing in it that says the build is yours rather than somebody else's.

### Configuring your own key

> **A key is created on your own machine only.** No website that generates a keystore
> "online" will do: it would end up with your private key, and that key signs **every**
> update of the app — for ever. Android refuses to install an update signed with a different
> key, so a lost or leaked key can be neither replaced nor revoked. You would have to
> publish a new app under a different `applicationId`, and everybody who installed the old
> one would stay on it. There is no place for an online generator here, not even "just to
> try".
>
> Passwords are a different matter: those can come from a password manager. A leaked
> password means changing a password; a leaked key means changing the app.

1. Create the keystore. Once, outside the repository, and make a copy straight away.

   ```bash
   keytool -genkeypair -v -keystore release.jks \
     -alias lessons -keyalg RSA -keysize 4096 -validity 10000
   ```

   **On a phone, through Termux** — the same keytool, from any JDK:

   ```bash
   pkg update && pkg install -y openjdk-17
   keytool -genkeypair -v -keystore release.jks \
     -alias lessons -keyalg RSA -keysize 4096 -validity 10000
   ```

   A password can be generated there too, with nothing extra installed:

   ```bash
   head -c 24 /dev/urandom | base64
   ```

   `-validity 10000` is 27 years. There is no point in less: once the certificate expires
   there is nothing left to update the app with.

2. **The store password and the key password have to be the same.** A modern `keytool`
   creates the keystore in PKCS12 format, which does not support different passwords:
   keytool quietly keeps one and prints a warning that is easy to scroll past. If they
   diverge, the build fails at signing and the reason will not be obvious. Set one password
   and put it in both secrets.

3. Encode the keystore as base64 **on a single line**, and check it before pasting:

   ```bash
   base64 release.jks | tr -d '\n\r' > keystore.b64

   base64 -d keystore.b64 > check.jks
   cmp release.jks check.jks && echo "OK"      # must say OK
   wc -c keystore.b64                          # remember this number
   ```

   `tr` rather than `-w0`, because `-w0` is a GNU flag and Termux's `base64` is often
   toybox, which does not have it — and a flag that is not understood puts an error message
   where the key should be. What actually matters is that neither a carriage return nor a
   line break survives.

   **The check is not ceremony.** The commonest failure is a value truncated while copying
   several thousand characters out of a terminal, and it is silent: what you paste looks
   like base64, and the build stops at «Decode keystore» with no keystore. Compare `wc -c`
   with the length of what ended up in the field. Delete `check.jks` and `keystore.b64`
   afterwards - both are copies of your key.

   **On a phone, do not copy it at all.** Selecting several thousand characters in a
   terminal by hand is the thing that goes wrong; `termux-clipboard-set` is not the way
   round it either, because the `termux-api` package is only the command and it blocks for
   ever waiting on the Termux:API app, which is a separate install. Write the secret
   straight from the shell instead:

   ```bash
   pkg install gh && gh auth login      # «Login with a web browser» — the same device flow
   gh secret set KEYSTORE_BASE64 --repo <owner>/<repo> \
     --body "$(base64 release.jks | tr -d '\n\r')"
   gh secret list --repo <owner>/<repo>   # names and dates; GitHub returns no values
   ```

   Nothing is selected, so nothing can be truncated, and no copy of the key is left in a
   file. If `gh` is not wanted, copy from a text editor rather than from the terminal —
   `termux-setup-storage` then `cp keystore.b64 ~/storage/downloads/`, open it, select all —
   and delete that copy afterwards: shared storage is readable by anything on the phone.

4. Add four secrets under **Settings → Secrets and variables → Actions** (on the
   repository, not the organisation, if you are unsure):

   | Secret | Value |
   | --- | --- |
   | `KEYSTORE_BASE64` | the output of the previous command, whole, with no line breaks |
   | `KEYSTORE_PASSWORD` | the keystore's password |
   | `KEY_ALIAS` | `lessons` — whatever came after `-alias` |
   | `KEY_PASSWORD` | the same password as `KEYSTORE_PASSWORD` (see point 2) |

5. Save `release.jks` somewhere it will not disappear along with the phone. A GitHub secret
   is not a backup: its value cannot be read back, only overwritten.

**If «Decode keystore» fails**, the step says which of three things went wrong instead of
leaving you with `base64: invalid input` — which is what it said before, and which names
neither the secret nor this project.

| What it says | What it means |
| --- | --- |
| `KEYSTORE_BASE64 is set but … KEY_ALIAS is empty` | One of the other three secrets is missing. All four or none: Gradle falls back to the debug key with only a warning when any one of them is absent, which is how a public release once went out debug-signed under a summary calling it signed. |
| `… is not valid base64 … which is N more than a multiple of four` | Characters are missing from the end — two is the `=` padding, which is what a selection stopping one gesture early loses. This is the one that happens. |
| `… is not valid base64 … a multiple of four, so something inside it is not a base64 character` | The length is right and the content is not: a stray space, a shell prompt, an error message from a `base64` that did not understand a flag. |
| `… keytool cannot open it` | It decoded, and what came out is either not a keystore or does not open with `KEYSTORE_PASSWORD`. |

The last one is `keytool` opening the rebuilt file before the build starts, so a wrong
password or a base64 of the wrong file is caught in seconds rather than eight minutes later
inside Gradle, where the message blames the password whatever the cause.

You can check the result without cutting a release: **Actions → APK → Run workflow**, on
`master` — any other branch is signed with the debug key whatever the secrets say, and its
notice says so (#330). If `KEYSTORE_BASE64` is not set, the run does not fail — it prints
`::warning::` and signs with the debug key. Pushing a tag with the secrets unconfigured
fails deliberately, before the build, so that a debug-signed APK cannot go out in a public
release.

After that it is automatic. The workflow decodes the keystore into a temporary directory on
the runner rather than into the working copy, and deletes it before anything is uploaded —
so the key cannot leak through an artifact.

## Two buttons that are not in the build unless you say so

### What the build is told about itself

Five more optional properties, all of them facts about the build rather than secrets:
`LESSONS_BUILD_REPOSITORY`, `LESSONS_BUILD_REF`, `LESSONS_BUILD_COMMIT`,
`LESSONS_BUILD_NUMBER` and `LESSONS_BUILD_TIME`. They become the badges on «О
приложении», and they exist because **a build keeps no memory of the checkout that
produced it** — an APK on a phone cannot work out which repository, branch or commit it
came from, so the only thing that can say is whatever ran it.

`apk.yml` fills them from the runner's own `github.repository`, `github.ref_name`,
`github.sha` and `github.run_number`, plus a UTC timestamp it generates in the build step.
From the runner rather than from repository settings on purpose: a build of a fork or of a
branch then describes itself honestly instead of repeating this repository's name. A local
build sets them in `~/.gradle/gradle.properties` (which no agent reads — "Locally", below)
as `lessons.build.repository` and so on, or sets none of them — every badge hides itself
when its value is empty, and the card says «Собрано вручную» instead of drawing a row of
blanks.

**The repository is more than a badge** (#469). Every GitHub address the app calls is built
from it, by `GithubProject` in `:core:data`: the releases the update check lists, the
tracker a bug report is filed in (through the API and through the browser alike), the
`docs/app/` the guide is refreshed from, the repository a translation's pull request is
offered to, the one the developer mode asks about, and «Исходный код» on «О приложении».
Empty means `lumenpearson/lessons` for all of those, while the badge still hides itself. So
a fork's APK built by the fork's workflow follows the fork, and a fork building by hand
sets `lessons.build.repository` to its own `owner/name` — or its readers are offered this
repository's releases, which the installer refuses over the fork's signature, and file their
reports here. A value that is not `owner/name` stops the build with a sentence saying so,
because it becomes the path of every one of those addresses. `UpstreamNameTest` fails on
any Kotlin that spells this repository's name outside that one fallback.

What following the fork does **not** change, and a fork should know before it ships:

- **The legal links are a second setting.** `lessons.build.repository` moves the GitHub
  addresses and nothing else; the first screen's terms and privacy policy still come from
  `lessons.legal.baseUrl`. A fork's `apk.yml` derives both from the repository it runs in,
  but a fork building by hand that sets only the repository still links this repository's
  legal texts — set both ("The terms and the privacy policy the app links", below).
- **The fork's tracker inherits `.github/ISSUE_TEMPLATE/config.yml`**, whose contact links —
  the security advisory, Discussions, this page — all point here. A fork that files its
  readers' reports in its own tracker edits those links too.
- **The guide follows the repository's default branch.** It is refreshed from
  `raw.githubusercontent.com/{owner}/{name}/HEAD/docs/app/`. A translation's pull
  request is cut from and aimed at this project's persistent integration branch
  `dev`. Another configured repository uses its own `dev` when present; only a
  missing-ref 404 permits reading that repository's default branch instead.
  Authentication, rate-limit and upstream failures never select another branch.
  The selected name and SHA are reused for the source and the PR base. Existing
  APKs still name `main`: their guide
  falls back to its bundled/last fetched copy after the rename, and sending a
  correction requires an updated APK. GitHub cannot redirect an old raw-file URL
  or a Git ref through an HTTP API branch rename.
- **A translation's pull request from a build of somebody's fork can end in
  «fork_unavailable».** The reader's own fork has to be a fork of the repository the build
  names, and GitHub gives an account one fork per network: a reader who already forked
  `lumenpearson/lessons` is handed that fork back when the app asks to fork the fork, it
  never qualifies, and the app gives up after about half a minute. Nothing is written
  anywhere in that case — no branch, no file, no pull request — so the failure is the whole
  of the cost.

None of them is secret. On a public repository the name, the ref and the commit are public
by definition, and they are exactly the three facts somebody holding a phone needs in order
to match it against a pull request.

`LESSONS_GITHUB_CLIENT_ID` and `LESSONS_CONTACT_EMAIL` are optional, and each one is a
button. Without the first, «Войти через GitHub» is not on «О приложении» at all, and with
it go the three things the account is for: the bug-report sheet's «Отправить», which files
the issue as the signed-in user; the translation corrections sent as a pull request; and the
developer mode, whose gate is that sign-in. The bug report itself stays — «Сообщить об
ошибке» is drawn in every build, and its «Открыть issue на GitHub» opens GitHub's new-issue
page in the browser with the title and the body already filled in, no account in the app
needed (`BugReportSheet.kt`). Without the second, «Отправить письмом» is not on the
bug-report sheet.
A report filed from the app carries no label — GitHub drops one asked for by anybody without
push access, and the browser path has none to send — so it ends with the line
«_Отправлено из приложения «Дневник» <version>_» instead, and whoever triages the tracker
finds those with `"Отправлено из приложения «Дневник»" in:body is:issue` and labels them by
hand (#458).
Nothing in the app explains either absence: the row about a build the reader did not make
would be a row about the wrong subject, which is a deliberate decision and is written down
in `docs/design.md`.

**The workflow did not pass either of them for its whole life**, so every APK it has built
has had both switched off, and the first anybody knew of it was looking for a button that
was never there. It passes them now, from repository secrets of the same names, and the run
summary says «on» or «off» for each — which is where to look next time a button is missing.

### Registering the OAuth App

**Settings → Developer settings → OAuth Apps → New OAuth App**, on your own account. The
form asks for more than the device flow uses:

| Field | What to put |
| --- | --- |
| Application name | What the reader sees on GitHub's confirmation page. A parent is going to read it, so «Дневник» tells them more than «Lessons API» does. |
| Homepage URL | Required by the form, unused by the device flow. The repository's own address will do. |
| Authorization callback URL | Also required, also unused: the device flow never redirects. The same address again. |
| **Enable Device Flow** | **Tick it.** Without it `POST /login/device/code` refuses, and nothing else on the page shows that anything is wrong. |
| **Expire user access tokens** | **Leave it unticked.** See below — this one costs a day. |
| Client secret | **Do not generate one.** |

Then copy the **Client ID** from the top of the app's page — `Ov23li…`, twenty characters —
into the repository secret `LESSONS_GITHUB_CLIENT_ID`.

**«Expire user access tokens» must be off, and the reason is in this codebase rather than in
GitHub's.** Ticking it makes GitHub hand out an access token that dies after eight hours,
together with a `refresh_token` to replace it. `AccessTokenDto` in
`core/data/.../github/GithubDtos.kt` reads `access_token`, `token_type`, `scope` and
`error`; there is no `refresh_token` field anywhere in `:core:data`, and the only
`expires_in` in the project is the *device code's* fifteen minutes. So the refresh token is
parsed into nothing and dropped. Eight hours later `/user` answers 401, the repository does
what it is written to do with a revoked token — forgets it — and the reader is back at
«Войти через GitHub». Every day. Nothing logs why, and the symptom looks like a bug in
sign-in rather than a checkbox on a web page.

**There is no client secret, on purpose.** The device flow is the only OAuth grant that
works without one, and it was chosen for exactly that: the app is handed out as an APK, and
anything inside an APK can be read by unzipping it. A leaked client secret would let
somebody act as this OAuth App, including revoking other people's tokens. The price of
having none is written down in `docs/design.md` — the token cannot be revoked from inside
the app; «Выйти» only forgets it, and the real revocation is on
https://github.com/settings/applications.

The client id is *not* a secret by the same argument — it ships in every APK. It is in the
repository's secrets because it is the builder's to give, not because it has to be hidden.
`public_repo` is the whole scope the app asks for: enough to open an issue or a pull request
on a public repository, and nothing else.

### Putting the client id into a build

The id is read when Gradle configures `:app` — from the environment variable
`LESSONS_GITHUB_CLIENT_ID` first, then from the Gradle property `lessons.github.clientId` —
and written into `BuildConfig.GITHUB_CLIENT_ID`, for the debug and the release build alike.
An APK that was built without it cannot be given one afterwards; it has to be built again.

- **An APK from Actions.** Put the id into the repository secret `LESSONS_GITHUB_CLIENT_ID`
  (**Settings → Secrets and variables → Actions → New repository secret**), then run
  **Actions → APK → Run workflow**, or push a `v*` tag. The run's summary says «on» or
  «off» for the sign-in; «off» means the secret was empty or named differently.
- **A build on your own machine.** One line in `~/.gradle/gradle.properties` — the file in
  your home directory, not the one in `android/`, which is in the repository and is the
  same for every fork, and the one an agent must never read ("Locally", below):

  ```properties
  lessons.github.clientId=Ov23li…
  ```

  or, for one build only, `LESSONS_GITHUB_CLIENT_ID=Ov23li… ./gradlew assembleDebug`.
  Android Studio reads the same file, so a build from its Run button carries it too.

To see whether a build carries it, open «Настройки → О приложении»: the row «Войти через
GitHub» is there or it is not. Nothing else on the phone says so, by the decision above.

**The developer mode needs the same sign-in, and one thing more.** Seven quick taps on the
version in «О приложении» list «Для разработчиков» in the settings; its tools open only for
an account that GitHub says has `admin`, `maintain` or `push` on this repository, which the
app asks with one `GET /repos/{owner}/{name}` of the build's repository (this one:
`lumenpearson/lessons`) under the token the device flow gave it
(`docs/architecture.md`, "The developer mode, and why its gate is not a lock"). So a
developer of this project signs in from that page, and anybody else who signs in is told no.
`public_repo` is enough for that question: GitHub answers the `permissions` of the caller to
any authenticated request. On a repository owned by an organisation that restricts OAuth
Apps, the organisation would first have to approve this one; this repository belongs to a
user, so there is nothing to approve. The repository asked about is the one the build names
(`LESSONS_BUILD_REPOSITORY`, above), so a fork's APK opens the developer mode for the
fork's own developers with nothing changed in the code (#469).

### The address for «Отправить письмом»

`LESSONS_CONTACT_EMAIL` is an address you are willing to receive bug reports at. Nothing
derives it; you choose it. It is not in the source because an address in a public repository
is an address on every spam list — so if you would rather not publish your own, a separate
mailbox is the answer, not leaving it empty.

### Setting them for a local build

Both are ordinary build properties: `lessons.github.clientId` and `lessons.contactEmail` in
`~/.gradle/gradle.properties` (not for an agent to read — "Locally", below), or the
environment variables above.

## The terms and the privacy policy the app links

The first screen of the first run says «Продолжая, вы принимаете Условия использования и
Политику конфиденциальности» under its «Продолжить» button, always, and «О приложении» has a
row for each document. Both names are links, and where they lead is a build setting:
`LESSONS_LEGAL_BASE_URL` in the environment or `lessons.legal.baseUrl` in
`~/.gradle/gradle.properties` (not for an agent to read — "Locally", below), compiled into
`BuildConfig.LEGAL_BASE_URL`.

**What it is.** The `https://` address of a folder holding `terms.ru.md`, `terms.en.md`,
`privacy.ru.md` and `privacy.en.md` — the four files of [docs/legal/](legal/). The app
appends `/terms.ru.md` and the like, Russian for a Russian reader and English for everybody
else, and opens the result in the browser when the phone has a validated network and a
browser starts. Otherwise — offline, behind a captive portal, no browser — it shows the copy
the APK carries: `docs/legal/` is an asset folder of `:app`, so the bundled text is the
repository's own bytes at build time, in a sheet that names its edition and date from
`docs/legal/legal.json`.

**What the build refuses.** A value that is not `https://`, has no host, or carries a query
or a fragment fails the build with a message pointing here, and so does a quote, a backslash
or a space, which would break the generated Java string. It is refused rather than kept
because it is the first link of every install, and a policy fetched over plain HTTP is one
anybody on the café's network can rewrite before it is read. A trailing slash is trimmed; a
blank value counts as unset.

**The default is not empty:** `https://github.com/lumenpearson/lessons/blob/HEAD/docs/legal`,
this repository's folder on its default branch (GitHub resolves `blob/HEAD` to it). That is
so a build from a fresh clone links a real, current document rather than nothing — and it
means **a build that sets nothing links this repository's operator's texts.** A local
`./gradlew`, and every APK `ci.yml` builds, is such a build.

**`apk.yml` works it out per repository.** Its «Resolve legal documents» step derives
`https://github.com/<owner>/<repo>/blob/<default branch>/docs/legal` for whichever repository
the workflow runs in (`HEAD` when the event carries no default branch), so a public fork's
APK links the fork's own folder with nothing configured. The repository **variable**
`LESSONS_LEGAL_BASE_URL` (Settings → Secrets and variables → Actions → **Variables**)
overrides the derivation — a variable rather than a secret because the value is public and
the run summary prints it, which a masked secret would not allow. The step checks the value
in seconds, before the compile: whitespace, a quote, a backslash or anything that is not
`https://` fails it. On a **private** repository it warns, because the derived address opens
for nobody outside the repository; set the variable to somewhere that does. The summary's
«Terms and privacy policy» row says which address was used and where it came from. The
default branch rather than the branch or tag being built, because an installed APK keeps its
link for life: a feature branch is deleted within a week, and a tag would freeze the policy
at the day it was cut.

**What every fork has to do.** Set the address to its **own** `docs/legal/` — nothing for a
public fork's `apk.yml`, the variable for a private one, the property for any build made by
hand. Then rewrite the texts themselves: the address changes where the link goes and not a
word of what it says, and until the passages marked `FORK` are rewritten the fork's copy still
names this repository's maintainer as the operator, and this deployment's hosting, database
and country. The fields each passage needs are listed at the top of
`docs/legal/privacy.ru.md` and `docs/legal/terms.ru.md`. The Russian file is the source and the
English one its translation, held level section for section by `LegalDocumentsTest`; a change
to what the code stores, sends or keeps changes the texts and raises the `edition` in
`legal.json`.

**Not verified.** That the default address answers was checked on 25 September 2026 by
fetching it, not by a tap on a phone; that `github.event.repository.default_branch` is filled
on a manual run rests on GitHub's documentation; no run of `apk.yml` with this step has been
seen; neither the browser hand-off nor the bundled sheet has been opened on a device. The texts
describe what this code does and were never reviewed by a lawyer.

## Locally

```bash
cd android
./gradlew :app:assembleStandardDebug      # app/build/outputs/apk/standard/debug/
./gradlew :app:assembleStandardRelease    # app/build/outputs/apk/standard/release/
./gradlew :app:assembleStandaloneDebug    # app/build/outputs/apk/standalone/debug/
./gradlew :app:assembleStandaloneRelease  # app/build/outputs/apk/standalone/release/
```

The aggregate `assembleDebug` and `assembleRelease` tasks build both flavors.
The APK workflow publishes the standard app under the existing names
`app-debug.apk` and `app-release.apk`, and publishes the release-target test
under `app-release-androidTest.apk` in its separate native-check artifact.

To sign locally with your own key, put this in `~/.gradle/gradle.properties` (a file
outside the repository, where secrets usually go). **Once it holds these, it holds the
signing passwords, and an agent must never read or print it** — not even for an unrelated
Gradle setting. On 5 October 2026 an agent looking in it for one put a signing password into
its transcript (#318). Ask whoever owns the machine what the file says instead.

```properties
lessons.keystore.file=/absolute/path/release.jks
lessons.keystore.password=...
lessons.key.alias=lessons
lessons.key.password=...
```

The same four values are read from the environment variables `LESSONS_KEYSTORE_FILE`,
`LESSONS_KEYSTORE_PASSWORD`, `LESSONS_KEY_ALIAS` and `LESSONS_KEY_PASSWORD` — which is what
CI uses.

### Two workers, on the maintainer's machine

The maintainer's Windows machine has faulty memory and has blue-screened under builds and
test runs since 26 September 2026 — not because memory runs out, but because more pages in
use meet the bad bit sooner. So there every Gradle run carries one flag, and runs alone:

```bash
cd android
./gradlew --max-workers=2 test
./gradlew --max-workers=2 assembleRelease
```

- **What it does:** at most two tasks run at once, which is fewer simultaneous peaks.
- **What it does not do:** cap any memory. The Gradle daemon's 4 GB, the Kotlin daemon,
  Robolectric's test JVMs and R8 take what they take with it or without it, which is why a
  Gradle run there is also the only heavy job on the machine — never beside a second Gradle
  or the full server suite.
- **Why on the command line.** `android/gradle.properties` is CI's too, and its four-core
  runners are healthy: one machine's fault would slow every run. `~/.gradle/gradle.properties`
  holds the signing passwords (above), so no agent opens it, not even to add this line. And
  the build console ([its design](specs/2026-10-05-build-console-design.md), decision 2) is
  to pass this one spelling to every Gradle run it starts: its check that its gates are CI's
  strips this exact spelling off an allow-list that also strips `--console=plain`, and another
  spelling, such as `-Dorg.gradle.workers.max=2`, would read as a difference from CI.

### What the JVM tests read, Gradle watches

Many of the JVM tests read files straight from the tree rather than from their classpath:
the legal texts, the guide, the region catalog, and the modules' own Kotlin and resources
as text. Gradle hashes only what a task declares, and the build cache is on
(`org.gradle.caching=true`), so until #427 a run after editing only such a file came back
`UP-TO-DATE` or `FROM-CACHE` having read nothing. That is how a Russian point of the privacy
policy could pass locally without its English twin: `:core:data:testDebugUnitTest` reported
success on edition 4 from what it had read of edition 3. CI starts from a fresh checkout
and never had the gap.

Each module's `build.gradle.kts` now declares those files as inputs of its `Test` tasks,
beside the name of the test that reads them:

| Module | Declared inputs |
| --- | --- |
| `:core:model` | its `src/main/kotlin` |
| `:core:data` | `docs/legal/`, `docs/app/`, every module's `src/main` and `build.gradle.kts`, `.github/workflows/ci.yml` |
| `:core:designsystem` | every module's `src/main` |
| `:widget` | its `src/main` |
| `:app` | every module's `src` (every source set), `settings.gradle.kts`, `docs/legal/`, `server/app/catalog/data/`, its own `build.gradle.kts` and `.github/workflows/apk.yml` |

The region catalog, protocol vectors and `server/tests/golden/` are `:core:data`'s test resources, so they
were inputs there already. So a plain run after an edit runs what reads it, and `--rerun`
is no longer needed for that. A new test that opens a file by path declares the file in its
module's build script, or brings the gap back for itself.

`--rerun` still has a use, to run a test whose inputs have not changed, and one limit: it
reaches only the task it follows on the command line. In `:core:model` that is the test
task itself; in the four Android modules `test` is an aggregate over `testDebugUnitTest`,
so `./gradlew test --rerun` reruns the aggregate and leaves the real tasks to come
`UP-TO-DATE` or `FROM-CACHE` — on an unchanged tree it executes `:core:model:test` and
nothing else, which is how `:core:designsystem` was once found coming from the cache under
it. Name the task to force it: `./gradlew :core:designsystem:testDebugUnitTest --rerun`.

### The suite on PostgreSQL

`pytest` runs on SQLite, and production runs on PostgreSQL. So everything the two databases
disagree about was tested on the one nobody deploys:
- a row lock: SQLite ignores `FOR UPDATE`;
- a savepoint;
- a cascade: SQLite has one only because `app/db.py` switches `PRAGMA foreign_keys` on;
- how a timestamp compares;
- how wide a `VARCHAR` really is.

`LESSONS_TEST_DATABASE_URL` points the whole suite at a PostgreSQL server instead (#411):

```bash
docker run -d --name lessons-pg -e POSTGRES_USER=gate -e POSTGRES_PASSWORD=gate \
  -e POSTGRES_DB=gate -p 127.0.0.1:55432:5432 postgres:18-alpine \
  -c max_connections=300 -c fsync=off
cd server
LESSONS_TEST_DATABASE_URL=postgresql://gate:gate@127.0.0.1:55432/gate pytest -q -n 4
```

- **One database per xdist worker.** Each worker makes its own (`gate_gw0`, `gate_gw1`, … and
  `gate_main` without xdist), so two workers never empty each other's tables mid-test.
- **The schema is built once per worker.** Between tests every table is emptied with
  `TRUNCATE … RESTART IDENTITY CASCADE`, which is much faster than building twenty-odd tables
  again over a socket.
- **The URL must name this machine:** `localhost`, `127.0.0.1` or `::1`. Anything else is
  refused before a single import, because every test empties every table. A production DSN
  pasted here by mistake would be wiped three thousand times.
- **`fsync=off` belongs only on a throwaway server,** and that is the only kind this is for.
- **CI does not run it.** It is a check to run before a change that touches how the database is
  used, and before sub-project 4, not a gate.

## The v2 contract and Buf

`proto/lessons/v2/` is the v2 contract ([api.md](api.md), «v2: the contract»). Buf checks it
and generates Python under `server/app/contract/` and Android wire types under
`android/core/data/src/main/contract/java` from it. Buf is not in the repository
and nothing installs it. CI's «Contract» job fetches **Buf 1.73.0** through
`bufbuild/buf-action` v1.6.0, pinned in `ci.yml` by version and by checksum. A local copy
is fetched by hand at the same version and kept outside the repository:

| Platform | Download | SHA-256 |
| --- | --- | --- |
| Windows x86-64 | `https://github.com/bufbuild/buf/releases/download/v1.73.0/buf-Windows-x86_64.exe` | `13542f2892c4f774150ddb525266d6421d457b3e741297056b64427853526e36` |
| Linux x86-64 | `https://github.com/bufbuild/buf/releases/download/v1.73.0/buf-Linux-x86_64` | `8f2986298ad08f0cc1bf999b9797b7c383adf32d7edf0f73d6f1e1a701baeac1` |

From the repository root:

- `buf lint`: the STANDARD rules, with the one exception `buf.yaml` names and why.
- `buf generate`: rewrites both generated trees whole (`clean: true`). Commit them in the
  same change as the proto, because CI regenerates and fails on any difference.
- `git fetch origin master`, then `buf breaking --against '.git#ref=origin/master'`: the
  breaking rules against `origin/master` rather than a local `master` that may be stale. `master`
  has had a contract since #297, and the pull request that added it was the one CI skipped
  the check on, saying so.

**What the gate catches, and what catches the rest.** `buf.yaml` runs the `FILE` category
with one rule swapped: `FIELD_NO_DELETE` refuses a removed field even when its number and
name are reserved, the one way «Evolving the contract» lets a field go, so its two
reserved-aware variants stand in for it (#298). Buf reads no options. A method's binding,
credential and role are held only by the resource map in `server/tests/test_contract.py`, so
**an edit to that map is a breaking change** and is reviewed as one (#299). Every row below
was tried against `master` on 5 October 2026, in a scratch copy:

| A change to the contract | Caught by |
| --- | --- |
| renumber, rename or retype a field; move it into a oneof | Buf: `FIELD_NO_DELETE_UNLESS_*`, `FIELD_SAME_NAME`, `FIELD_SAME_TYPE`, `FIELD_SAME_ONEOF` |
| remove a field without reserving its number and name | Buf: `FIELD_NO_DELETE_UNLESS_NUMBER_RESERVED`, `…_NAME_RESERVED` |
| remove a field, number and name reserved | nothing — the documented way, and it passes |
| re-use a reserved number or name | Buf: `RESERVED_MESSAGE_NO_DELETE` |
| renumber or rename an enum value | Buf: `ENUM_VALUE_NO_DELETE`, `ENUM_VALUE_SAME_NAME` |
| rename or delete a message; delete an rpc; change its request type | Buf: `MESSAGE_NO_DELETE`, `RPC_NO_DELETE`, `RPC_SAME_REQUEST_TYPE` |
| change a file's `java_package` | Buf: `FILE_SAME_JAVA_PACKAGE` |
| take `NO_SIDE_EFFECTS` off an rpc | Buf: `RPC_SAME_IDEMPOTENCY_LEVEL`; for a Get or List, `test_contract.py` too |
| change an rpc's verb, path or body, its `auth` or its `min_role` | `test_contract.py` only, through the resource map |
| leave a new rpc out of the resource map | `test_contract.py` (`test_the_methods_are_the_resource_map`) |
| edit the proto and not regenerate | the «Contract» job's regenerate-and-diff step |
| add a field, an enum value, an rpc, a message or a service | nothing, by design |
| add a case to `CreateDiarySessionRequest.credential` (a new diary platform) | nothing, by design: the only contract change a platform makes |
| change what a field means under the same name | review and, from sub-project 5, the golden files |

**The plugins are remote and pinned.** `buf.gen.yaml` names `buf.build/bufbuild/py:v0.6.0`,
`buf.build/connectrpc/py:v0.12.1`, `buf.build/protocolbuffers/java:v36.2` with `lite`, and
`buf.build/connectrpc/kotlin:v0.9.0`. An unpinned plugin takes Buf's latest release, so
CI would regenerate something else one morning with nothing changed here.
`server/tests/test_contract.py` holds each pin level with its runtime's floor in
`requirements.in` (`protobuf-py>=0.6.0`, `connectrpc>=0.12.1`) and with the header of every
generated module. Moving one is three edits and a regeneration, in one commit.
`buf.gen.yaml` also names googleapis' `google/rpc` as a second input, by the commit
`buf.lock` pins, because a module under `inputs:` is not resolved through the lock. `buf dep
update` moves the lock alone, and `test_contract.py` fails until the input follows it.
The Android pins are held level with `protobuf-javalite` 4.36.2 and connect-kotlin
0.9.0 in `libs.versions.toml`. Generated code is outside detekt's hand-written sources.

**When a local network cannot reach the BSR.** A generic HTML HTTP 403 from
`buf.build`, including `CodeGenerationService/GenerateCode`, is different from
Buf's documented 429 rate limit. Repeated retries or a version change do not
establish a working generator. Buf also supports
[local plugins](https://buf.build/docs/bsr/remote-plugins/). Keep the published
remote template for CI, and use a private template with the same inputs/options:
Java uses `protoc_builtin: java` with the official `protoc` 36.2 executable;
Connect Kotlin uses `local: [java, -jar, <protoc-gen-connect-kotlin-0.9.0.jar>]`;
Python uses the isolated `protoc-gen-py==0.6.0` and
`protoc-gen-connectrpc==0.12.1` entry points with `protobuf-py==0.6.0`.
Use `strategy: all`, matching remote invocation. The binaries come from the
[protobuf release](https://github.com/protocolbuffers/protobuf/releases/tag/v36.2)
and [Connect Kotlin release](https://github.com/connectrpc/connect-kotlin/releases/tag/v0.9.0);
verify their release digests before running them. An already cached Google APIs
module must be the exact `buf.lock` commit, in a separate `BUF_CACHE_DIR`.
Generate into two separate private output directories and compare the results;
Python unchanged by this stage must match the committed Git blobs (Windows
checkout line endings can differ). This fallback removes the local execution
dependency on the BSR; successful remote CI freshness remains a delivery gate.

**Unauthenticated, for now.** Generation, and the `googleapis` dependency pinned in
`buf.lock`, come from the Buf Schema Registry without a login, as the spike did it. Buf
rate-limits anonymous use, and CI has not met the limit. If it does, either step can be the
one that fails (the buf-action step fetches `googleapis` from the Schema Registry before
generate runs, and a throttle there fails with Buf's own message and no hint), and the
remedy is the same, and the owner's:
- a `BUF_TOKEN` repository secret holding a Buf token;
- `token: ${{ secrets.BUF_TOKEN }}` on the `buf-action` step.

That is also the day `ci.yml` stops reading no secret, and the table in «The other place
variables live» gains a row.

## detekt

The Kotlin is read by [detekt](https://detekt.dev) (#210), and CI fails on anything new it
finds:

```bash
cd android
./gradlew detekt           # every module; fails on a finding its baseline does not hold
./gradlew detektBaseline   # rewrites all five baselines from the code as it stands
```

**What it reads.** Each module's `src/main` and `src/test`, and `:core:designsystem`'s
`src/androidTest` as well — the plain task reads the first two and nothing else. Every rule
is detekt's default except for the handful in `android/config/detekt/detekt.yml`, which
argue with how Compose is written rather than with how this code is: `FunctionNaming` and
`LongMethod` do not apply to a `@Composable`, `TooManyFunctions` does not count one,
`TopLevelPropertyNaming` lets a constant be `ModeFadeMillis` as well as `MODE_FADE_MILLIS`,
and `MagicNumber` does not look inside a `@Preview`. The file gives the reason for each.

**What it forgives.** Each module has a `detekt-baseline.xml` holding the findings the code
already had when detekt was switched on — 491 entries as the five files stand (#325, and pull
requests A and B of the Android decomposition, B dropping two entries no code matched any more,
#624), most of them `MagicNumber` (218), `ReturnCount` (80) and `MaxLineLength` (64). An entry
names a rule,
a file and a declaration, so one entry can forgive several findings: when the baselines were
first written, 576 findings sat under 488 entries, and the findings have not been recounted
since — that takes a detekt run, and these numbers are a count of the files. They pass; a
new one does not. The baseline is a record of the past rather than a place to put the next
finding: fix that one, or, if it is right as written, suppress it where it stands —
`@Suppress("MagicNumber")` on the declaration, with the comment saying why.

**When to regenerate, and how.** `./gradlew detektBaseline` is the whole of it: one command,
all five files, rewritten from what the code finds now, which also drops the entries for
findings since fixed. A baseline entry names the rule, the **file** and the declaration, not
the line, so code that moves within a file stays forgiven and code that moves to *another*
file comes back as new findings. That is what a branch that splits a file does, and it is
the time to run it — while preparing the move for review, with no unrelated changes in
the diff, so that the review of the baseline shows only moved or removed entries. Refresh its sibling
`detekt-baseline-budget.xml` in that same reviewed pull request: keep `maxEntries`
unchanged for a move, lower it when entries disappear, and copy the accepted IDs
into the corresponding groups. Never raise the limit to forgive a new finding.
Both `CurrentIssues` and `ManuallySuppressedIssues` consume the limit; it must
equal the snapshot's unique ID count. An empty baseline uses zero.
Group membership is part of the accepted snapshot: moving an ID into permanent
manual suppression requires an explicit corresponding budget refresh too.

`DetektBaselineBudgetTest` in the existing `core:model` JVM suite discovers default
baseline/budget pairs recursively, including future nested modules. It rejects a
missing counterpart, malformed XML, duplicate IDs, external entities and file
links, and prunes directory symlinks and Windows junctions before descent. XML is
parsed from bytes so BOMs and encoding declarations retain detekt's identities;
non-whitespace text outside ID leaves is rejected. Failure messages print
added/removed IDs in the normal Gradle console output. A new finding must be fixed or
locally suppressed with a reason; regenerating a baseline alone cannot accept it.
An inventory supplies only eligible regular XML files as Gradle content inputs.
Relative paths and rejected file types are metadata inputs, so replacing a record
with an identical-content link also reruns the check. The configuration cache
rechecks the inventory's ValueSource; ordinary content edits retain configuration
reuse while invalidating Test. Generated `build`/`.gradle` trees are excluded. Custom baseline
filenames require extending discovery and inputs together. The accepted snapshot
is deliberately explicit; there is no command that automatically raises budgets.

**Without type resolution, and what that costs.** The build runs the plain `detekt` task,
which parses each file on its own. The plugin also registers type-resolved tasks
(`detektMain` and `detektTest`, and on Android one per variant beneath those) that give
the analysis the compiler's view of the types, but each takes its classpath from its
variant's compilation, so asking for one compiles every module it depends on, debug and
release both: the half-minute check becomes a build. The price of not paying it is real and is written down
rather than hidden — detekt skips every rule that needs types, 93 of its 213, among them
`LongParameterList`, `UnusedImport`, `UnusedPrivateFunction`, `UnusedPrivateProperty`,
`UnusedVariable`, `IgnoredReturnValue` and `UnsafeCast`. Switching them on is a change to
the tasks CI calls and a baseline of its own for what they find, and nobody has measured
what it would cost on the runner.

**Where it runs.** Not in `test`, `assembleDebug` or `assembleRelease`: the plugin hangs
`detekt` on `check` and on nothing else, so `./gradlew check` and `./gradlew build` run it
too. In CI it is a step of its own after the build, not a fourth task in the one invocation
— that invocation has no `--continue`, detekt's tasks depend on nothing and would run
first, and a single finding would stop Gradle from scheduling the tests. Measured through
Gradle on a laptop, with no daemon and three workers: `detektBaseline`, the same analysis
of all five modules, took 15 seconds with the configuration computed from scratch, and the
first `detekt`, which also downloaded the plugin and detekt's own jars, took 47.

## The bundled typeface is two files

The app is set in **Google Sans Flex for Latin and digits and Onest for Cyrillic**, chained
by coverage. Both are committed under `android/core/designsystem/src/main/res/font/`, both
are SIL Open Font License 1.1, and both carry one variable axis, `wght`, which is the one
the app varies.

| | bytes | code points | what it draws |
| --- | --- | --- | --- |
| `google_sans_flex.ttf` | 268 000 | 516 | Latin, digits, punctuation |
| `onest.ttf` | 193 056 | 780 | Cyrillic, and Latin behind it |

**Why two.** Google Sans Flex declares no Cyrillic at all — not a dropped subset; its
coverage on Google Fonts is latin, latin-ext, vietnamese, math, symbols and five scripts
nobody here writes. This app's product language is Russian. So while it was the only
bundled file, every Russian word was drawn by whatever face the device fell back to, beside
digits drawn from the bundle: two typefaces in one row, at different x-heights, and nothing
failed or was logged. It had been that way since the design system was taken from
Essentials, which is an English app.

**How the chain is built.** `FallbackTypeface.kt` puts the two files in one
`Typeface.CustomFallbackBuilder` — Latin first, Cyrillic behind it, the system behind both —
and hands it to Compose through `AndroidFont`, one per weight. Nothing else can express
this: a Compose `FontFamily` of several fonts picks between them by weight and style, and a
font-family XML does the same; only the platform's fallback chain chooses by which file can
draw the character in hand. `CustomFallbackBuilder` is API 29 and this app's floor is 26, so
**Android 8.0 and 9.0 are set in Onest alone** — correct, and merely less like itself. That
is the right way round: the older phone loses the Latin face, not its own alphabet.

**Google Sans Flex is frozen before it is committed.** Upstream it carries six axes and
3.81 MB, of which 3.41 MB is `gvar` — one set of outline deltas per axis per glyph. The app
moves `wght` and nothing else, so the other five are frozen at their defaults and the file
is 0.26 MB. That is a one-off done by hand, not a build step: a Gradle task did it for one
batch, and with both files now down to a single axis there is nothing left for it to do.
`./gradlew` on a fresh clone needs nothing but the JDK and the SDK.

```bash
# What produced the committed file, if the typeface is ever updated:
fonttools varLib.instancer GoogleSansFlex.ttf \
  opsz=18 wdth=100 GRAD=0 ROND=0 slnt=0 -o google_sans_flex.ttf
```

**What holds it.** `FontAxisTest` fails if the bundled files between them cannot draw the
Russian alphabet, if either carries an axis `Type.kt` never varies, or if a file is bundled
that nothing names — each proved red by breaking it. `FontLicenceTest` reads each file's own
`name` table and requires a notice under `assets/licenses/` carrying that copyright and that
licence, so a typeface cannot be swapped without its licence following it.

## What the environment needs

| | |
| --- | --- |
| JDK | 21 |
| Android SDK | compileSdk 37, minSdk 26 |
| Gradle | through the wrapper, 9.8.0 |

The wrapper and its jar are in the repository, so `./gradlew` works on a fresh clone with
no Gradle installed, and nothing else has to be on the machine.

## Android Studio

**Open the repository root, and link `android/` as the Gradle project** (the Gradle tool
window's «+», or the prompt Studio shows for a folder with a build in it). The root is what
shows `server/`, `docs/` and the rest beside the app, and it is the only place Studio reads
`.run/` from: the shared run configurations there are written against the root, with the
Gradle project at `$PROJECT_DIR$/android`. Opening `android/` on its own builds the app just
as well and shows none of them.

The configurations in `.run/` are Gradle ones only, because they are the only kind that
assume nothing about the machine: two of the CI gates (`test`; `assembleDebug assembleRelease`),
`:core:model:test`, `:app:installDebug`, and `lint`, which is not a gate. Studio makes its own
«app» configuration on the first sync. The server's commands stay in the terminal, as the
README gives them: a Python configuration needs a Python plugin and an interpreter somebody
else's Studio may not have.

**Gradle JDK: 21**, which is what CI runs. In Studio that is Settings → Build, Execution,
Deployment → Build Tools → Gradle → Gradle JDK; `#GRADLE_LOCAL_JAVA_HOME` reads
`android/.gradle/config.properties`, which is not committed:

```properties
java.home=C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot
```

The JetBrains Runtime Studio ships with (25 at the time of writing) builds this project too;
21 is recommended because it is what CI gates on.

**On Windows**, Git checks text out with CRLF unless told otherwise (`core.autocrlf`), and
three tests used to fail on such a checkout while passing on CI — two read paths with `/` and
one looked for a blank line without `\r` (#178). They pass now. The server suite under
`-n auto` can hit `database is locked` from SQLite on a loaded Windows machine; the same
tests pass on their own.

**Logs.** Logcat's filter `package:com.lumenpearson.lessons` catches both the release build
and the debug one, whose package ends in `.debug`; `package:com.lumenpearson.lessons.debug`
is the debug build alone. The widget draws in the launcher's process and wakes in ours, so
its story is `tag:WidgetTick | tag:GlanceSessionManager | tag:WM-WorkerWrapper` under the
package filter, and a layout the launcher refuses is `tag:AppWidgetHostView` in the
launcher's own log — which is how #167 was found.

## Pointing the app at a server

The app needs an address the **phone** can reach, not the computer. `localhost` and
`127.0.0.1` do not work in the app: to a phone, those are the phone.

**This is the debug build's route.** A release build speaks `https://` to its server and
nothing else, except to the phone itself (#202, and
[below](#why-a-debug-build-speaks-http-and-a-release-build-does-not)): it refuses the
`http://<address>:8000/` of step 4 where it is typed, with a sentence about https. With a
release build, go through the `adb` tunnel described [on the emulator](#on-the-emulator) —
it works for a phone on a cable too — or put the server behind TLS.

1. Start the server so that it listens on more than the loopback:

   ```bash
   cd server
   .venv/bin/python -m uvicorn app.main:app --host 0.0.0.0 --port 8000
   ```

   `--host 0.0.0.0` is mandatory. By default uvicorn listens on `127.0.0.1` and is visible
   only to the computer itself.

2. Find the computer's address on the local network:

   ```bash
   ip -4 addr | grep -oP '(?<=inet )192\.168\.[0-9.]+'   # Linux
   ipconfig getifaddr en0                                 # macOS
   ipconfig                                               # Windows, the IPv4 line
   ```

3. Check from the phone: open `http://<address>:8000/api/v1/health` in a browser. It should
   answer `{"status":"ok","api_version":1}`. If it does not open, the problem is the
   network rather than the app: the phone and the computer have to be on the same Wi-Fi,
   and the firewall has to let port 8000 through.

4. In the app, press «Адрес сервера» under «Сервер» — on the first run's «Как
   подключиться?» screen, at the bottom of the class-code screen, or later in «Настройки →
   Синхронизация» — and enter `http://<address>:8000/`. Then enter the class code. The app
   has no server of its own to fall back to: until an address is typed, there is none.

The bot hands out a class code with `/code`, and `python -m scripts.seed_demo` creates a
demo class with the code `DEMO24`.

### On the emulator

An emulator reaches the computer at `10.0.2.2`, in principle. On the Windows machine this
was first tried on it did not: «failed to connect to /10.0.2.2 (port 8000)» with uvicorn
listening on `0.0.0.0`. What works everywhere is a tunnel through `adb`, after which the
emulator's own loopback *is* the computer's:

```bash
adb reverse tcp:8000 tcp:8000     # again after every emulator restart
```

and `http://127.0.0.1:8000` as the address in the app. The tunnel survives airplane mode,
so switching the network off does not cut the app from this server; to see how the app
behaves with the server gone, remove the tunnel instead (`adb reverse --remove tcp:8000`).

On Windows the server needs one package Linux does not: the time-zone database. It is
declared in `pyproject.toml` for Windows only (#170), so `pip install -e ".[dev]"` brings it.

### Instrumented tests

One source set runs on a device rather than the JVM: `:core:designsystem`'s `androidTest`
(#110). With an emulator running or a phone connected:

```bash
./gradlew :core:designsystem:connectedDebugAndroidTest
```

It installs a test APK of its own and does not touch the installed app. It is not in CI and
must not be: CI has no device. Its two test libraries are pinned in the catalog above what
the Compose BOM brings, because the BOM's Espresso 3.5.0 reaches for
`InputManager.getInstance` by reflection, which API 34 removed, and every test failed at its
first `onIdle` on the API 37 emulator.

### Why a debug build speaks HTTP and a release build does not

Since Android 9 the system blocks `http://` by default. The app used to allow it to every
host through `network_security_config.xml`, on the premise that the real scenario was a
server in the same school, reachable at a local address, for which public CAs issue no
certificate. The owner decided on 27 September 2026 that what crosses such a wire (the list
below) is not worth that case (#202), so there are now two files:

- `app/src/main/res/xml/network_security_config.xml` — the release build's: cleartext is
  refused except to `localhost` and `127.0.0.1`, whose requests never leave the phone. A
  school server on a LAN over plain `http://` does not work in the release APK, and that is
  accepted.
- `app/src/debug/res/xml/network_security_config.xml` — the debug build's, which overrides
  it by name: cleartext to every host, for development against a server on the same desk.
  Nothing in Gradle chooses between them; a build type's resources win over `master`'s.

The app asks that configuration before it sends anything (`CleartextPolicy` in
`:core:data`, through `NetworkSecurityPolicy` — the question OkHttp asks too). The address
sheet refuses such an address where it is typed and holds «Сохранить»; one kept from an
older version is refused by the base-URL interceptor before the request leaves, and a sync,
the server badge, a join and the diary sign-in each say it needs `https://` rather than
showing a network error. `NetworkSecurityConfigTest` holds both files to the rule.

What travels over a plain `http://` wire is **not** harmless, and this page used to say it
was — «only a class code and a timetable: no passwords, no personal data». The diary
**password** is not on it, from this app: the app signs in to the diary itself, straight at
the diary's own origin, which comes from the region catalog bundled in the APK and is
`https://` or dropped; the client that makes that request refuses any other host
(`OriginGuard`) and follows no redirect, so nothing typed into the server field can send the
password anywhere near it. What does cross an `http://` server, readable by anybody on the
same Wi-Fi, is:

- the diary **session** the diary handed back, sent once at registration
  (`POST /api/v1/diary/session`) — a working key to the child's diary until it expires;
- the **diary bearer** on every diary read, and the marks, homework and timetable in the
  answers;
- the **class bearer**, which is a write token on a phone connected with a personal code or
  linked to Telegram, along with the phone's name and the class's timetable.

Two routes still carry a **password** through the server, and over `http://` they carry it
in the clear: the older `POST /api/v1/diary/login`, kept for the APKs built before
registration, and the bot's sign-in page, which posts the password to the server at
`PUBLIC_BASE_URL` — in the clear if that address is `http://`. Neither is on this app's path.
In a debug build, before anything is typed, the app's diary sign-in warns when the server
address is `http://` («⚠️ Адрес сервера начинается с http://…»), and the warning is about the
session, not the password; a release build says there that the server needs `https://`
instead. The configuration file's own comment carries the same list.
