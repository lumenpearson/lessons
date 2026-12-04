# CLAUDE.md

Read [HANDOVER.md](HANDOVER.md) first and verify its current PR, CI and resource state before acting. Read [architecture](docs/architecture.md) for cross-cutting changes, [engineering](docs/engineering.md) for new tests or build rules, and [the documentation index](docs/README.md) for the area you are changing. The [agent and skill index](.claude/README.md) points to operating procedures. The [historical guidance](docs/history.md#agent-guidance-before-the-648-compaction) preserves the earlier incidents and examples.

## Project overview

«Дневник» is a school diary for Russian schools. The repository has an Android app and Glance widget, a FastAPI and aiogram server, the Vercel entry point in `api/`, a native HTTP/2 host, and a local Textual console in `tools/console/`.

The bot is the admin panel. Bot and linked-phone writes share `server/app/services/`. The server serves v1 beside v2 REST, Connect and native gRPC. The standalone Android flavor owns its class, timetable, homework and tasks in Room. It uses the same calendar resolution rules as the standard app but has its own application identity and authored storage.

The product speaks Russian. Use Russian `values/` as the source and English `values-en/` as its translation. Write documentation, code comments, commits and PR descriptions in English. Quote on-screen Russian text in guillemets.

## Commands

Use Python 3.12 for CI parity, JDK 21 and Android compileSdk 37. Run Gradle through the wrapper. Use offline Gradle where the sandbox requires it. Install dependencies in the worktree's own editable server environment.

Server, from `server/`:

- `python3 -m venv .venv && .venv/bin/pip install -r ../requirements.txt -e ".[dev]"` prepares this checkout.
- **`ruff check app tests scripts migrations`**
- **`python -m mypy`**
- **`python -m scripts.check_openapi_v1 --pull-request`** compares the v1 schema with the pinned base in the GitHub pull request event (#638).
- **`pytest -q -n auto`** — 3933 tests. Six host cases and eleven PostgreSQL lock cases have their own runtime requirements.
- **`python scripts/check_test_counts.py server --junit work/pytest.xml`**
- For a narrow run, use `pytest -q tests/test_schedule.py -k parity`. The bare entry point matches CI.
- `python -m uvicorn app.main:app --reload` runs the local API. `python -m scripts.seed_demo` creates the demo class with code `DEMO24`.
- `python -m app.host` runs the HTTP/2 target after installing `requirements-host.txt`. Pyvoy is the default, and `--server hypercorn` selects the fallback. See [host tests and deployment](docs/deploy.md#option-3-the-host-target).

Android, from `android/`:

- **`./gradlew test`**
- **`./gradlew assembleDebug`** and **`./gradlew assembleRelease`**
- **`./gradlew detekt`**
- **`python ../server/scripts/check_test_counts.py android --root .`**
- `./gradlew :core:model:test --tests '*ScheduleEngineTest*'` selects one class. Keep `lessons.nativeCheck=true` for native packaging only. The instrumented tests require a running device or emulator.
- Gradle lint is available locally. The Android CI gate runs Detekt.

Contract and console:

- Use Buf 1.73.0 as described in [the build guide](docs/build.md#the-v2-contract-and-buf). Run `buf lint`, `buf breaking` against the base, and `buf generate` when the contract changes. Commit both generated trees with their inputs.
- Start the console with `uv run --project tools/console lessons-console`. From its directory use `uv run --locked ruff check lessons_console tests` and `uv run --locked pytest -q`. The [console guide](tools/console/README.md) describes operation ownership and cancellation.
- CI runs Server and both Host variants on every path. Pull requests also check v1 OpenAPI compatibility against their base. Android runs its JVM suite, assemblies, Detekt, and report-count check. Contract and Console are path-filtered. The aggregate CI check accepts success or an actual skip. The APK workflow handles signed artifacts separately.

## Architecture

### Server

- Keep the schedule resolver independent of FastAPI and aiogram. The domain is in `server/app/models.py`, the resolver in `server/app/schedule.py`, and the shared text in `server/app/wording.py`.
- `server/app/api/` supplies v1 routes. The editor's paths are `/api/v1/homework`, `/api/v1/overrides`, `/api/v1/events` and `/api/v1/days`. Class administration lives under `/api/v1/manage`. Read [the v1 and v2 contracts](docs/api.md) before changing either API.
- `server/app/rpc/` serves v2 handlers and gates. `server/app/rest/` maps `google.api.http` onto the same calls. Handlers return domain outcomes and register post-commit effects. Keep authorization, commit and structured refusals at the shared boundary.
- `server/app/bot/` owns routers, role-aware screens and renderers. Bot class settings live under `server/app/bot/handlers/manage/`. Put reusable rules in services and re-use their facts in both shells.
- `server/app/providers/diary/registry.py` owns provider capabilities and route choice. Keep upstream wire shapes within providers. The daemon-style host uses `server/app/host.py`; the serverless entry does not import pyvoy or hypercorn.
- Runtime dependencies are locked in `requirements.txt` for Vercel and `server/requirements-host.txt` for the host. Keep those locks aligned with the project metadata, and regenerate from the matching input. [Build and deployment](docs/deploy.md) describes the owners of environment configuration.

### Android

- `:core:model` holds pure JVM types, schedule resolution and alert planning. `:core:designsystem` owns themes and Compose components. `:core:data` owns transport, Room, repositories and sync. `:core:standalone` owns the local authored store. `:widget` renders with Glance and `:app` owns screens and navigation.
- The standard app reads Room as its source of truth. The dependency from data to the widget is a broadcast of `com.lumenpearson.lessons.action.DATA_SYNCED`. The graph belongs to the application even when a worker enters first.
- Keep wire DTOs and generated messages out of domain remotes and repository consumers. Supply the selected transport and version to the graph and sign with the identity captured at send time.
- The standard schedule keeps per-class school-year windows in Room. A recorded window distinguishes «нет уроков» from a year that has not been fetched. The diary has its own cache and can be the app's home without a class. Standalone authored storage has a separate schema and lifecycle.

## Working rules

- Inspect `git status` before editing and read every caller of a changed function. Keep foreign worktrees, indexes and evidence intact. Run the touched area's documented gates before committing.
- File a defect with its failure scenario, labels and milestone before fixing it. Set a milestone when opening the PR and give each closed issue its own `Closes #NN` line. If no milestone fits, give the owner a proposed title and description. Follow [the PR procedure](.claude/skills/github-pr/SKILL.md) and verify Project 6 separately from labels.
- Use an English sentence that describes the change for each commit. Leave attribution trailers out as directed by [the attribution policy](AI_USAGE_POLICY.md). Comments explain the reason for a decision.
- Send work to `dev` on a temporary branch and promote reviewed `dev` to `master`. Merge your own PR after exact-head CI, local gates, milestone, clean merge state and review all pass. Pin the head SHA. Leave somebody else's PR, unsettled migrations and explicit owner reviews to their owners.
- Update [HANDOVER.md](HANDOVER.md) inside the open batch PR as its last edit. Archive the displaced batch in [history](docs/history.md) using [the handover procedure](.claude/skills/handover/SKILL.md). A close-out does not need its own close-out. Record what ran, what passed, and what still needs evidence.
- Preserve what installed clients receive from v1 and what their requests can omit. Check v2 compatibility with Buf and the contract suite. Build versions come from the repository's verified version catalog.
- Test at the cheapest layer that holds the behavior. Start new test or CI designs in [engineering](docs/engineering.md). State what holds a fix in its PR. Keep one source line per held trap, naming its current holder. Describe any gap in automatic coverage.
- Release notes connect changes to their issues and PRs, using the milestone before tagging. Follow [the release procedure](.claude/skills/release/SKILL.md).

## What will bite you

### Deployment and schema

- Reject hosted configuration that would inherit local defaults. Keep optional features optional and log unusable settings without their values (`test_deployment_config.py`).
- Route diary traffic through the provider registry. An unset proxy means direct traffic, and an unavailable relay currently falls back to direct (`test_diary_egress.py`).
- The external tick claims a digest before sending. Health budgets reserve time for owner alerts (`test_cron_tick_delivers_a_morning_digest_once`, `test_health.py`).
- Head is `0019`. Keep `app/db.py:EXPECTED_REVISION` level with the Alembic chain and its current references. Diagnose drift through `/api/v1/warmup` (`test_schema_version.py`).
- Declare each new revision's merge side and potential data loss. Apply additive changes before merge and incompatible changes afterward (`test_migrations_declare_the_side_their_upgrade_requires`, #642).
- Generate Alembic DDL from the model and store string-enum member names in defaults, as SQLAlchemy does (`test_join_modes.py`, `test_quota.py`).
- Begin the real SQLite transaction before opening a savepoint so rollback can undo its writes (`test_sqlite_transactions.py`).
- Roll back a still-open SQLite transaction before its pooled connection can be reused after a refused commit (`test_sqlite_transactions.py`, #378).
- Keep gate declarations and command permissions level with CI (`test_gate_lists.py`, #659).
- Run the server check whenever anything it reads changes, including agent instructions and paths they refer to (`test_ci_paths.py`).
- Regenerate `docs/counts.json` only from completed successful test reports and keep current declarations in sync (`test_counts.py`, #660).
- Keep instruction file references and test names current (`test_instruction_references.py`, #661). Server runs for every changed path because the guard inventories the whole tree.

### Server composition and access

- Keep shared services clear of `app.bot` and v2 clear of both the bot and v1 routers. Import aiogram lazily on request paths (`test_service_layering.py`, `test_cold_start.py`).
- Keep one request or Telegram-update session per unit of work. Commit v2 writes before effects and skip effects after refusal (`test_di.py`, `test_rpc_call.py`).
- Take locks on parent rows before dependent writes. Schedule deletion locks exclusively, rechecks references and then cascades (`test_stale_writes.py`, #677/#678).
- Return the existing resource-not-found response when a row is deleted during a write (`test_stale_writes.py`, #384).
- Share v2 cache policy between REST and Connect, including `private, no-store` for sensitive answers (`test_v2_no_store.py`).
- Stream `WatchClass` without an open database session between gates. Call `watch.touch(session, class_id)` from bulk writes on window tables (`test_watch.py`).
- The class code admits a read-only phone. A one-use personal invitation links its phone to the issuer. Invite-only mode does not revoke existing phones (`test_join_modes.py`, `test_join_parent_races.py`).
- Keep class/device bearers separate from diary/session bearers and check the current link and role per write (`test_rpc_gate.py`, `test_v2_diary_sessions.py`).
- Make diary access fail closed when `DIARY_SECRET` is unset and keep existing records intact (`test_v2_diary_sessions.py`, `test_diary_session.py`).
- Spend a diary sign-in ticket per attempt, including an unreadable answer. A transport outage gives it back (`test_diary_web.py`).
- Petersburg sessions stay in request-local Cookie headers. Keep the named httpx and HTTP 422 deprecations enforced by pytest (`test_a_call_carries_its_own_session_in_the_request`, #391).
- NetSchool search prefers non-blank `address` and falls back to `addressString` on both runtimes (`diary_protocol.json`, #412).
- Bound decoded third-party responses and their total lifetime in `app.upstream_http` (`test_upstream_http.py`).
- Sentry sends only allowlisted fields from scrubbed events (`test_observability.py`).
- Serve v2 from the generated contract and regenerate both outputs. Keep the REST/auth map, JSON examples and v1 mirror checked (`test_contract.py`, `test_contract_json.py`, `test_contract_mirror.py`).

### Server writes

- Freeze committed v1 replies before optional messages. A failed send or close must leave the saved answer usable (`test_a_saved_event_survives_notice_lifecycle_failures`, `test_committed_edit_reply_survives_notification_session_expiry`, #377).
- Bound post-commit notices and cron delivery. Ticks leave later reminders due while keeping the claim for the row already being processed (`test_a_hung_cron_send_and_close_leave_later_reminders_due`, #371).
- Log only the exception type in v1 notice warnings. Telegram request URLs can contain credentials (`test_a_saved_decision_survives_notice_lifecycle_failures`, `test_a_saved_event_survives_notice_lifecycle_failures`, #723).
- Class administration retains its parent before writes. Diary cleanup, phone-code minting and calendar rotation leave commit to the caller's complete transaction (`test_access_member_parent_races.py`, `test_class_settings_parent_races.py`, #702/#703).
- Device join retains Class before consuming an invite or inserting a token. Losing the class after a valid code does not count as a guess (`test_join_parent_races.py`, #705).
- Timetable writes retain Class before Bell. Bot lesson input rolls back the service write and audit together (`test_editor_parent_races.py`, #707).
- Phone linking retains Class, and both bot callers commit the claim and its audit before sending success (`test_phone_link_parent_races.py`, #708).
- Task writes retain Class before linked Homework. Removing Homework leaves the task with a null link (`test_task_homework_parent_races.py`, #710).
- New tasks retain Class before inserting. Bot task add guards both the service call and the commit (`test_task_parent_races.py`, #699).
- Access requests retain Class before submission or locking the pending row, including bot writes and commits (`test_access_request_parent_races.py`, `test_access_request_submission_parent.py`, #697/#700).
- Device revoke and unlink retain Class before mutation. Already-revoked retries are read-only (`test_device_parent_races.py`, #696).
- Nonempty subject collection and explicit deletion retain Class before DML. An empty collection stays read-only (`test_subject_collection_delete_races.py`, #695).
- Subject creation retains Class after the name check and before staging the subject or audit (`test_subject_create_parent_races.py`, #692).
- Subject renames and audited detail writes retain Class before Subject. A same-value detail update still checks its row count (`test_subject_detail_races.py`, #690).
- Explicit term writes check affected rows and retain Class before Term (`test_term_stale_audits.py`, #688).
- Journalled replays with unchanged values still update to check the row count. Silent v2 no-ops skip this update (`test_unchanged_audit_races.py`, #686).
- Homework creates and upserts retain Class through commit (`test_homework_parent_races.py`, #684).
- Special-day writes retain Class and the selected bell schedule. Only silent v2 no-ops omit the guard (`test_stale_writes.py`, #682).
- A written lesson needs a bell of its number. Use the bell schedule actually effective on the date for substitutions (`test_timetable_edit.py`, `test_api_extended.py`, `test_schedule.py`).
- The weekly template stops outside the class's terms, or the default school year if it has no terms. Keep dated homework, events and day metadata (`test_schedule.py`, `LocalScheduleResolverTest`).
- When a bot diary session disappears during a change of pupil, roll back before replying that it is signed out (`test_the_bots_diary_says_a_session_signed_out_meanwhile_is_signed_out`, #725).

### Android and console

- Keep the widget's twelve size classes. The launcher chooses the nearest breakpoint (`WidgetSizeClassTest`).
- Keep both bundled font families with their intended `wght` axis and script coverage (`FontAxisTest`).
- Use `rememberUpdatedState` for callbacks invoked by a long-lived `pointerInput(Unit)` gesture. Changing the key cancels that gesture (`ToolbarDragTest`).
- Keep `:core:model` immutable when it is declared stable in `compose-stability.conf` (`StabilityPromiseTest`).
- Match late auth refusals to the address and bearer sent before removing persisted membership or diary credentials (`ManageMembershipTest`, `DiaryTokenOwnershipTest`, #747/#753).
- Only `DEVICE_TOKEN_INVALID` revokes v2 membership. A generic 401 or `CLIENT_TOO_OLD` keeps cache and tags (`V2MembershipLifecycleTest`, `V2SyncRepositoryTest`).
- Guard schedule application and revocation under the membership gate with the sent server and token (`V2InFlightMembershipTest`, `ScheduleObservationTest`).
- Capture displayed server, class and bearer before queueing a management or unlink action (`ManagementInitiatingOwnerTest`, `DeviceLinkInitiatingOwnerTest`, #758/#761).
- Scope persisted roles and active Account refresh to server, class and bearer. Legacy ownerless roles are unknown (`CachedRoleOwnerTest`, `SettingsViewModelTest`, #760).
- Guard diary cache writes with sent credentials and generation. Finish owned cleanup after committing logout credentials (`DiaryAccountTransitionTest`, #762/#763).
- Map `DIARY_CREDENTIALS_REJECTED` on an already-open session to server refusal, separately from password rejection (`DiarySignInRemainingFailureTest`, `DiarySignInTest`, #759).
- Keep the opt-in instrumented APK separate from the full JVM gate. Verify real signer identities in apksigner output across number and scheme labels, excluding source stamps (`test_ci_required.py`, #737/#740).
- Keep each changed Detekt baseline within its reviewed sibling budget and update the accepted IDs in the same PR (`DetektBaselineBudgetTest`, #635).
- Keep standalone migration proofs through Room and preserve the ID and revision of authored changes (`LocalHomeworkMigrationTest`, `LocalPersonalTaskStoreTest`).
- Serialize Host startup against preparatory and generation commands, including the queue-to-launch window (`test_console_6c.py`, #784).
- Revalidate the Host session and generation after the asynchronous listener probe before starting its marker check (`test_host_check_race.py`, #787).

### Rendering and input

- Keep every shipping Russian resource paired with English, including format arguments and each locale's plural forms (`ResourceTranslationTest`).
- Budget growing Telegram messages for the 4096-character limit. Cut user data before escaping HTML (`test_bot_message_limits.py`, `test_announcements.py`, `test_a_day_escapes_the_room_the_note_and_the_event_somebody_typed`).
- Build rendered management rows and buttons from the same page cap (`test_no_list_page_draws_a_row_the_keyboard_cannot_reach`).
- Split shared role-picker payloads by field. Keep the tested command routing order when moving routers (`test_the_two_role_pickers_never_match_the_same_press`, `test_bot_commands.py`).
- Run server tests from their own checkout's editable install and share fixtures through `conftest.py` (`test_test_imports.py`, `pytest_configure`).

### Rules without a complete automated holder

**Live migrations.** Apply additive migrations before deployment, new restrictive constraints afterward, and key rewrites afterward where rows need rewriting. Verify existing rows and migration order first. Use the Neon project named `lessons`, apply to preview then production, and stamp `alembic_version` last in the same transaction. State what will be destroyed before running SQL. Read [migration procedure](.claude/skills/migration/SKILL.md) and [deployment checks](docs/deploy.md#a-migration-goes-before-the-deploy-not-after). Programmatic guards cover the schema head, while the order and real database readback require an operator.

**Secrets and privileges.** Keep credentials and signing keys outside the repository. Never read or print the Gradle user properties file. Redact secrets as `<redacted>` in reports. Treat app developer mode as a convenience and enforce privileges on the server. Keep console requests on approved origins and put the app bearer on its own server only. Targeted scrubber and request-console tests cover selected paths; no automated check holds the full operating rule.

**Vercel and bot lifecycle.** Run periodic work from the external cron. A smoke check of the scheduler and failure emails requires a current service receipt. Keep bot FSM state in the database so another process can resume a flow. A bot handler that owns a SQLite savepoint must commit before writing FSM state on its separate connection. Unit tests using fake state do not hold this lock ordering.

**School time and input.** Store naive wall time in the class's own zone, and use it for today's date, terms and alerts. Android's system default zone is rarely the class's zone. Validate callback data at the picker, before carrying it through a form. Selected schedule and handler tests do not guard every call site.

**Compose test clock.** Infinite animations keep automatic idle from settling. With the clock held, send `Snapshot.sendApplyNotifications()` before advancing frames after a test-thread state change. Use a tall layout for below-fold assertions that cannot drive an animation. No lint rule holds how every test sets up the clock.

**Translation literals and Telegram formatting.** The resource parity test does not see Cyrillic literals in Kotlin. Check new UI text manually and use the [strings procedure](.claude/skills/strings/SKILL.md). Render callback alerts as plain text and stay within Telegram's separate 200-character ceiling. Use [the message procedure](.claude/skills/bot-message/SKILL.md) for HTML, plural helpers and bounded output. Coverage is per renderer and cannot guarantee the wording of every future caller.

**Android build and review.** AGP 9 provides Kotlin for Android modules; leave the Kotlin JVM plugin for pure JVM modules. Static build checks cannot prove installed behavior, widget rendering on a launcher, or physical-device timing. Record the exact source and artifact and the acceptance check that actually ran.

**Production and shared resources.** Read before writing. Use current owner authorization for shared test resources, live access and controlled migrations. Record what was verified and preserve the evidence even when a narrow check fails. Repository CI and a local artifact cannot establish that another deployment, device or account was exercised.
