# History

What each batch of work on this project added, as its close-out in `HANDOVER.md` described
it, newest first. [`HANDOVER.md`](../HANDOVER.md) at the root says where the work stands — the
opening, the two most recent batches, the milestones, what nobody has verified, what not to
break, what is left to the owner — and links here. When a close-out puts a new batch on top
of it, the batch that falls off the last two moves to the top of this file, under this
introduction.

**This is a record, not a reference.** Nothing here is checked against today's code or
brought up to date: a section is true of the commit and the date it names, and a number in
it is a record of that commit rather than a claim about this one. Where a later batch
overtook a sentence, the later batch says so, and it is higher up. That is also why this
file is left out of the test that every document naming the schema head names the current
one: it holds every head there has been.

The text was moved verbatim out of `HANDOVER.md` on 27 September 2026 (#211), so it keeps
the conventions of the file it was written in:

- «this file» and «this document» mean `HANDOVER.md` as it was when the sentence was
  written; a reference that would now lead into the wrong one of the two files names
  the file;
- sections 5 to 8 are `HANDOVER.md`'s, which kept their numbers; sections 1 to 4 are here,
  after the oldest batch;
- the sections at the end hold what was taken out of `HANDOVER.md`'s sections 5, 6 and 7,
  each under the date it left: on 27 September because it narrated work that is done or
  retold a rule `CLAUDE.md` carries, and since then because it stopped being true.

---

<!-- Moved verbatim from HANDOVER.md on 14 November 2026; relative prose paths retain their historical repository-root meaning. -->

## What the session before it added: preserve branch work and test integration on dev

- #724, milestone13: owner requests master/dev/one temporary working branch on
  GitHub and locally; Claude Code work is owned work to reconcile. Task1 delivered
  the workflow/feature transition; Task2 is the separate dependency/ref batch above. #724 is not closed by Task1 alone.
- Read-only inventory found65 contained refs, eight dependency heads, three absent
  pending designs and four unique historical bot commits. A complete verified
  Git bundle and exact local-WIP copy precede ref cleanup. No worktree files are
  deleted. docs/branch-work-inventory.md maps each retained feature and its tests.
- The three pending design documents return with original content/commit ancestry;
  this preserves them without approving their proposals. Old bot handlers are
  reconciled against newer retained-parent/shared-service behavior, not restored
  over it. Existing stale/editor-parent regressions:133passed/4skipped73.03s.
- #725 is a confirmed recovered gap: a diary pupil switch met a concurrently
  signed-out session, left the ORM failed and misreported an upstream error.
  RED1failed4.96s; GREEN1passed5.08s. gone.committed rolls back before the existing
  signed-out answer. Five recovered controls then passed6.04s, including class
  scheme, picked-subject entry and split/merge service-refusal paths.
- CI admits dev/master pushes and PRs with its existing complete gates and path
  filters. Production signing admits master/v-tags only. Monitoring reads GitHub
  commits/HEAD, retaining repository-scoped ETag behavior across default-branch
  rename. FlowRED4failed/3controls3.91s; GREEN7passed3.66s; final focused82passed46.38s.
- Android's guide reads HEAD after two existing URL assertions failed against
  main (9 cases, 2 failed, 37s). New translation PRs start from and target the
  persistent dev branch. Five Android source/test inputs match the native run.
  Old APKs keep their embedded main refs: the bundled guide still works, but
  submitting corrections requires an update after rename. No live PR was sent.
- Before review, complete SQLite: 3839 passed, 17 skipped, 15 warnings in 2279.94 seconds; 3856 unique JUnit cases, zero failures/errors. Bare pytest -q -n8 with actual
  Git Bash and owned editable Python3.12; eight production/test/workflow hashes
  match. Ruffclean/mypy242clean. Native test/both assembles/detekt:
  BUILD SUCCESSFUL in 2m 51s;1817logicalcases/fivemodules, zero failures/errors/skips.
- Corrected review pass: one fresh review on 3db8d837 found one Critical,
  seven Important and two Minor items. The single fix pass gates signing inputs
  before the decode step, gives each diary press one answer, preserves real
  rollback witnesses and resolves configured-fork bases without auth/error fallback.
  Callback/signing RED7 -> GREEN73; real witnesses125passed/2skipped84.04s;
  fork behavior RED3/3controls -> GREEN6. One-off fake-GitHub safety controls
  RED10 -> GREEN10 hold PR enforcement, exact dev CI and resumable rename readback.
  Current instructions preserve dev and carry issue closing lines to promotion.
- Corrected complete SQLite: 3840 passed, 17 skipped,
  15 warnings in 1985.24 seconds; 3857 unique cases,
  zero failures/errors. Corrected native four gates: BUILD SUCCESSFUL in 2m 53s;
  1823 logical cases. Eighteen source/test/workflow hashes
  match. These are the completed Task1 reports; current Task2 facts are above.
  No second independent review or fresh PostgreSQL/live-provider claim is made.
- Deferred review minors: source-set/dated branch prose, and the cross-repository
  304 regression/stale config comment. Repository signing keys remain untouched;
  the ordinary committed workflow's input guard is not absolute protection from
  a collaborator rewriting a workflow. Secure environment provisioning and removal
  of unrestricted stored copies require a separate safe credential operation.
- Task1 measured declarations3857/1823 and both report comparisons passed;
  corrected final documentation checks197passed163.70s and current2passed11.91s.
- Delivered11November: working PR726 pinned27cca6e9 passed CI42967237838 and
  merged to dev5d55a542; dev-push CI42968049528 passed. GitHub renamed the default
  branch to master and Vercel Production tracking persisted master. Promotion727
  passed CI42969998768 and merged to master4dbfe33f; masterCI42970855052 passed.
  Both persistent branches remain protected, working cleanup is enabled and
  issue725 read back closed/completed. Task1 alone leaves724 open for Task2.
- Production4dbfe33f was READY; all four retained/new aliases matched and warmups
  returned200/ok/API1/schema0019/v2true. Deployment-scoped error/fatal groups were
  empty after CI and native checks, a point-in-time observation rather than soak.
- Signed APK workflow42972263205 passed on that exact master. The retained
  production package0.1.0/code44 has a verified non-debug signature and embedded
  source match. On the Studio-launched API37 AVD, install/Welcome/Home/reopen
  completed with the release process identified and an empty crash buffer.
  That release run pressed no Continue/Terms control; onboarding/provider/guide
  coverage remains bounded. The own Emulator stopped normally, its data remained
  and the shared UI lease was released. Final external proof is on PR726/727.

SDK tools/emulator are prepared in a separate F-drive SDK because the legacy
executables fail to launch and C has limited space. Existing SDKs, AVDs and
worktrees remain. UI use requires an explicit coordinated lease; no time expiry
grants access. The debug APK pinned to source7a049119, SHA256
09E62E55BCB447AE246F9FEF23C9AB80449E8E32A3926A5D176981638889464C,
was installed into the owned x86_64/API37 AVD launched from Studio Device Manager.
The launcher opened Welcome to Lessons, then the local Confirmation screen;
the app process's crash buffer had no entries. The original AVD configuration
was retained before enabling software graphics and cold boot without wiping data.
An explicit foreground raise also preceded the successful screen observation;
the display result is not attributed to one change alone. The emulator was
closed normally, its processes were absent, and the UI lease was released.
Completed onboarding, guide navigation and provider/account flows were not verified.
No model/schema/dependency change is included in Task1. No new full PostgreSQL,
real diary/Telegram or installed physical-device proof is claimed. The original
backlog bugs remain queued after the owner's explicit branch-flow work.

---

## What the batch before added: optional notices preserve committed v1 replies

- #377 and its review-discovered #723, existing milestone13; #377 promoted to status:now under delegated priority:
  reproducible saved-write500 without real credentials, while next-labelled bugs
  require external OTP, cron changes or the approved Android transport migration.
- Existing edit and decision notification seams contain ordinary bot-construction,
  delivery and close failures after commit. Close is attempted once when a bot
  exists; cancellation still propagates. No new factory or domain-rule copy.
- Homework, substitution, event, day and decision DTOs are prepared before notice
  I/O. A failed subscriber lookup can expire ORM state without breaking the reply;
  the logged class identifier is captured before optional work.
- Focused RED:10failed/16controls/26cases24.73s; GREEN26passed21.52s.
  Real ASGI controls hold one saved row/audit, recipients, delivery and close counts,
  four expired-session edit replies, six cancellation cases and an uncommitted
  failing write that still propagates and rolls back before any bot is constructed.
- Initially reviewed snapshot c720fa2e, complete SQLite: 3828 passed, 17 skipped, 15 warnings in 2243.43 seconds; 3845 unique JUnit cases, zero failures/errors. Local bare pytest -q -n8,
  owned JUnit report and verified Git Bash; Ruffclean/mypy242clean. Four frozen
  production/test hashes match the tested snapshot.
- Native test/assembleDebug/assembleRelease/detekt: BUILD SUCCESSFUL in 37s.
  Complete Android reports1817logicalcases/fivemodules, no failures/errors/skips.
  JDK21/isolatedSDK/offline/twoworkers/2GiBheap; APKs built, not installed.
- Facts/current declarations 3845/1817 follow those complete reports. Final
  document/schema/count/reference/path/gate checks:215passed/twowarnings127.79s;
  both completed-report comparisons pass. Independent review follows before
  publication; exact-head CI, pinned merge, main CI and production proof
  are delivery gates, recorded in this PR description after completion.

### Independent review and logging correction

Fresh independent Astra review of c720fa2e found no Critical, one Important and
two Minor findings. The installed HTTP/Telegram exception chain can contain a
credential-bearing URL. Issue #723/M13 was filed before the production correction;
PR#722 carries closure for both #377 and #723. No actual production leak is asserted.

- One TDD pass extends the existing lifecycle/expiry cases with synthetic-marker
  assertions over formatted warnings, including exception chains. RED7failed/
  19controls17.68s; GREEN26passed17.33s. No new logical cases were added.
- Three v1-executed warning paths now log exception types and existing context,
  without exception values, traceback or stack data. The shared subscriber logger
  also improves its other callers; direct unrelated v2/cron logging is not audited.
- Corrected full SQLite: 3828 passed, 17 skipped, 15 warnings in 2259.20 seconds; 3845 unique JUnit cases, zero failures/errors. All five frozen
  production/test hashes match; local bare pytest -q -n8/Git Bash/own environment.
- Corrected serial native all four gates: BUILD SUCCESSFUL in 9s;1817logicalcases/
  fivemodules/268XMLreports, zero failures/errors/skips. Both APKs built, not installed.
- Current facts3845/1817 follow these corrected reports; both comparisons pass.
  Ruff/mypy242 are clean. Final corrected document/schema/count/reference/path/
  gate checks:215passed/twowarnings139.92s.

No second independent review is claimed. Two Minor findings are deferred: the
decision lifecycle matrix omits the who assertion (the implementation returns the
correct value), and the UI-pause sentence below is broader than the actual pause.
The opening/ledger and continued work refer to UI access only. Bounded waits,
delivery guarantees and independent database-read/commit-acknowledgement failures
retain their separate semantics. Exact-head CI/review, pinned merge, main CI and
production proof remain delivery gates, recorded in PR#722 after completion.

No schema, model, dependency, protobuf or Android production changes. V1 response
fields/statuses remain compatible with installed APKs. #371's Telegram network
deadline is separate: no bounded-wait claim. No new full PostgreSQL run, real
Telegram send, real-diary or installed-device flow is claimed. Both owned PG
clusters remain stopped with data retained; foreign work and local evidence stay.
No UI APIs were used; the queue's version26 grants another session exclusive UI,
and this session remains paused until a coordinated grant. Project6Done board
visibility and the earlier generated-report ignore Minor remain outside this batch.

Released as PR#722, pinned to checked head7cf8fc31, merge55b4c799.
PR CI42863457188 and main CI42864594364 passed: Server3828passed/17skipped,
Android1817 and both Host jobs; Contract path-filtered skipped. Automatic Codex
review on the exact head completed without findings; formal reviews/threads were
empty. Production was READY on that merge; all three aliases independently
resolved to it and returned warmup200/status ok/API1/schema0019/v2 true. A
deployment-scoped error/fatal30m query after warmups/mainCI had no matching groups.
#377 and #723 read back closed/completed; four owned checkouts and main/dev refs
fast-forwarded. No second review or new full PostgreSQL run was claimed.


## What the batch before added: detekt baseline rewrites stay within reviewed budgets

- #635, existing milestone13: the existing pure JVM core:model suite checks every
  default detekt-baseline.xml against a sibling detekt-baseline-budget.xml.
  Accepted IDs make added/removed entries visible without Git history. Both manual
  and current suppressions consume maxEntries, which equals the snapshot size.
  Removals lower the limit; moves refresh IDs without raising it. No automatic
  rewrite can raise the budget. The five original baselines remain byte-identical:
  app182/data202/designsystem73/model13/widget21, total491.
- Initial reviewed snapshotc7f10c35: thirteen reader cases hold growth, removal, moves, manual suppressions, zero,
  malformed/duplicate records, XML escaping, nested discovery, missing pairs,
  links and external entities. Assertion RED:9failed/13cases12s against stubs;
  focused GREEN13s. A real baseline-only mutation and a budget-only mutation each
  reran Test and failed; originals were restored with exact-byte ownership checks.
- Both XML patterns and the module build script are Test inputs. Discovery has no
  fixed module list; generated trees and links are excluded. The default filename
  convention is explicit: custom bindings require extending discovery and inputs.
  Engineering/build/large-refactor documents explain the review workflow; no new
  plugin, dependency, CI job or application behavior was added.
- Full server:3802passed/17skipped/15warnings2237.47s;3819unique JUnitcases,
  zero failures/errors. Git Bash verified before bare pytest -q -n8; Ruffclean and
  mypy242clean. No new PostgreSQL or installed-device run is claimed.
- Initial reviewed snapshot: serial native test/assembleDebug/assembleRelease/detekt:BUILD SUCCESSFUL in
  52s;340 actionable tasks: 3 executed, 337 up-to-date. Complete JVM reports:1810unique cases,
  five modules, zero failures/errors/skips. The new module total is138. Both APKs
  built, not installed; JDK21/isolatedSDK/offline/twoworkers/2GiBheap.
- Initial native diagnostics caught one new MaxLineLength, fixed in source. The
  executor started a repeat before the first process exited, causing shared test
  result-file EOF/NoSuchFile errors. Those reports are not release evidence. The
  successful serial native run above followed verified server exit0.
### Independent review and correction

Fresh independent Astra review ofc7f10c35 found no Critical and five Important
issues: JVM junction traversal, linked Gradle inputs, missing console diagnostics,
XML byte-decoding differences and discarded group membership. One fix pass holds
all five. Non-whitespace container text was promoted to a fail-closed correction;
the nested-pair control now first grows and must name its module/ID. The newly
written unheld class total was omitted while updating measured case totals.

- Formal reader RED:20cases/7failed/13controls13s; focused GREEN20cases23s.
  Windows junctions are pruned before descent, containment uses real paths, XML
  stays bytes through the secure parser, and Entry(group,id) retains policy.
  A current-to-manual move requires an explicit matching snapshot refresh.
- Actual configured Gradle inputs selected four external synthetic records before
  the fix; the same audit selects none after it. A regular-to-identical-file-link
  replacement previously reused Test UP-TO-DATE and passed5s. With path/type
  metadata it executes and refuses the nonregular record11s. Exact original files
  were restored by verified real target identity and frozen hashes; links/probes
  are retained outside Android, with no deletion or private target read.
- A module-local ValueSource walks without FOLLOW_LINKS and prunes reparse
  directories before descent. Its metadata is rechecked by configuration cache;
  only regular record bytes enter content fingerprinting. Each baseline-only and
  budget-only mutation followed its own warm success, reran Test and failed.
  The normal console now prints app and the exact added BudgetProbe:NewVisible635.
- Corrected full native test/assembleDebug/assembleRelease/detekt:SUCCESS52s,
  340tasks/6executed/334up-to-date, configuration cache reused. Complete reports:
  1817unique cases/268reports/fivemodules, model145, zero failures/errors/skips.
  All twenty budget cases passed. A new long line was formatted after waiting
  for the preceding failed detekt process to exit; baselines were never widened.
- The complete3819 raw SQLite proof above remains intact; no Python implementation
  or tests changed in the correction. Ruff/mypy and all affected document suites
  are rechecked, and fresh full ServerCI on the corrected head is a delivery gate.
  Current canonical declarations3819/1817 are regenerated from successful reports.
  Final corrected document checks:215passed/twowarnings120.54s; Ruffclean and
  mypy242clean. All five Important findings and the malformed-container
  regression are held by RED/GREEN tests or actual build probes.

No second independent review is claimed for the one fix pass. Released as PR#721,
pinned to checked head e36ebb8a, merge92d84023. PR CI42806015203 and main
CI42807115723 passed, including Server3802passed/17skipped and Android1817.
Automatic Codex review on that head completed with no findings; formal reviews
and threads were empty. All three production aliases resolved to the exact READY
merge and returned warmup200/status ok/API1/schema0019/v2 true. The post-warmup
error/fatal30m query had no matching groups. #635 is closed; all four owned
checkouts and main/dev refs fast-forwarded with unrelated work preserved.

The GUI queue was refreshed at version9: released/no owner; future UI use requires
a coordinated grant. No UI APIs or UAC input were used. Foreign work, stopped
PostgreSQL data and local evidence are retained. Project6Done visibility, live
Telegram/real-diary/installed-APK flows and arbitrary Gradle DSL evaluation remain
outside this batch. The earlier #660 generated-report ignore Minor remains deferred.

---

## What the batch before added: agent navigation resolves to current source

- #661, existing milestone13: existing pytest checks CLAUDE/AGENTS and public
  Markdown under .claude against regular public source names and actual test
  definitions. Errors name document, line and token. Untracked source is included
  before commit; generated/ignored files and symlinks are excluded before reads.
  Private SDK/signing/configuration names stay optional and are never opened.
- Python test nodes retain source-file/class ownership; nested helpers do not
  count. Simple keyword selectors are scoped to their file. Local Python module
  and Ruff directory operands are held; qualified module symbols use a lazy public
  Python AST read. No documented command or source module is executed.
- Kotlin strings/templates/nested comments are masked before test classes are
  recognized. File/directory kinds stay distinct, ordinary globs stay within a
  component, .../** are recursive. Known extensions stay literal. Markdown fence
  closing length/form cannot hide the next current reference. Historical replaced
  tests and an external marketplace identifier are prose.
- Server admits every changed filename because future referenced components cannot
  safely use a fixed folder list. Android/Contract retain their filters. This costs
  full Server and both Host runs on previously skipped changes; engineering/build
  documents explain that choice. No dependency or application code was added.
- The initial reviewed snapshot67181e1b passed3774/skipped17/warnings15 in2147.05s,
  3791JUnitcases/zero failures/errors, plus192document checks/twowarnings105.46s.
  Task completion passed73 in30.24s. Those remain reviewed-snapshot evidence.
- Fresh independent Astra review found1Critical/6Important/2Minor. All seven major
  findings were accepted; the short-fence finding was promoted to Important because
  it hides a current missing reference. Formal RED22failed/46controls28.66s held
  clean-checkout independence, symlink reads, filenames/commands, owned selectors,
  Kotlin templates and path kinds. Private/GHA category RED5/12controls6.14s and
  component-glob RED2/1.08s hold the expanded forms. One fix pass passed108 in49.19s,
  including all seven actual Git Bash CI-summary cases; Ruff/mypy242 are clean.
- **Corrected full SQLite:3802passed/17skipped/15warnings2294.54s;3819uniqueJUnit
  cases, zero failures/errors.** Four implementation hashes match. Current facts
  regenerated from that report and native Android XML: **3819/1797**; both report
  comparisons pass. Final corrected document/schema/count/path/gate/CI-summary
  checks: **220 passed, two warnings in124.44 seconds**. No second reviewer is claimed for this fix pass.
- Native Android test/assembleDebug/assembleRelease/detekt passed8s:340tasks,
  2executed/338up-to-date/configuration cache reused;1797cases/fivemodules. Android
  inputs and APK hashes are unchanged through the Python-only review fixes. JDK21,
  isolated SDK, offline/twoworkers/2GiBheap; APKs built, not installed.

### Diagnostic evidence and boundaries

The first raw run was intentionally stopped34% after a synthetic ignored-Markdown
probe; it is not full proof. The next complete diagnostic run had3failed/3771passed/
17skipped/15warnings2264.35s: three CI-summary positive cases selected the Windows
WSL shim with no /bin/bash. Git/bin first in process PATH made all seven cases pass
5.21s, followed by the initial successful full run. The corrected full above then
covers every review regression. Failed/partial/collection-only reports stay separate.

The Minor present-tense Android-only Host-skip examples and the old milestone-row
current label are deferred prose from review; the opening, actual routing and facts
are current. All declined-to-judge items have explicit executor rulings in the ledger.

No app/API/model/migration/protobuf/Android production code changed. No new full
PostgreSQL run is claimed; #718's complete PG18 ICU proof is archived as dated
application evidence. Both owned clusters are stopped with data retained. Live
Telegram, installed APK/real-diary flows, native-gRPC concurrency, independent member
zero-row DELETE behavior and Project6Done visibility remain outside this batch.
Standalone basename existence is checked, not uniqueness; arbitrary shell/plugin/
Gradle runtime semantics, complex keyword expressions and historical examples are
not asserted by this static guard.

Released as PR#720, pinned to f62699e0, merge6c92e226. PR CI42791328869 and
main CI42792272338 passed, including Linux Server3802passed/17skipped and3819
report comparisons. Automatic Codex review on the exact head completed with no
findings; formal reviews/threads were empty. Production reached READY on6c92e226;
all three aliases resolved to that merge and returned warmup200/status ok/API1/
schema0019/v2 true. The post-warmup error/fatal30m query had no matching groups.
#661 is closed; four owned checkouts and main/dev refs fast-forwarded without
touching unrelated work. Its deferred Host-skip/milestone-row prose is updated by
the current build-policy batch. Other stated boundaries remain unchanged.

---

## What the batch before added: published test totals are measured and checked

- #660, existing milestone 13: one `docs/counts.json` carries the measured
  server total and Android total/module map. A standard-library CLI reads
  successful complete JUnit reports. Server cases include skips; Android
  logical cases count once per module across variant copies. Malformed,
  failed or duplicate reports refuse regeneration. Both sides are gathered
  before one atomic JSON replacement; documents are never generated.
- The existing server suite holds seven current server declarations, four
  current Android totals and architecture's current module breakdown. Missing,
  duplicate, wrong or unlisted current module entries fail, including a new
  zero-case module. Actual included Gradle names must match JSON in the server
  post-check, allowing raw pytest to produce the report needed by a module update.
  Dated earlier totals remain historical rather than being rewritten.
- Each existing CI job gains one completed-report count comparison. The
  unchanged bare pytest gate writes `work/pytest.xml` by default; an explicit
  XML path preserves separate focused evidence. JSON changes run both jobs;
  collector changes also run Android. HANDOVER and Gradle settings run Server
  because the suite now reads them. Both primary command lists and allowed
  prefixes were updated together under #659; no new CI job or dependency.
- Report/CLI RED was 28 failed/one positive control passed in 10.97 seconds,
  followed by 29 passed in 10.61 seconds. Two include-like Kotlin string
  cases went RED before tokenizer correction; combined 31 passed in 11.43
  seconds. Current-document mutations went RED23/2 controls in 10.06 seconds,
  then 56 passed in 21.18 seconds. Input-only paths went RED5/3 controls in
  4.41 seconds; wiring plus facts/gate checks passed 80 in 31.49 seconds.
- Self-review found architecture's module breakdown was not yet held to JSON.
  Seven wrong/missing/duplicate/unlisted/zero-case regressions went RED in
  34.94 seconds, then the expanded focused set passed **87 in 463.38 seconds**.
  That serial run overlapped the interim full suite and inherited the global
  autouse SQLite schema fixture; its duration is not an isolated benchmark.
  Ruff passed; mypy checked 242 modules. The later independent review and fix pass
  are recorded below.
- Pre-review parser probes found that a flat block-comment regex treated a
  nested commented include as real and refused comments between include
  arguments. Four regressions failed with two string controls passing in
  29.13 seconds. Lexical stripping now balances nested comments, treats
  comments as whitespace, preserves quoted/raw strings and refuses an
  unterminated comment. Eight parser/string cases passed in 39.11 seconds;
  the complete combined check then passed **93 in 39.76 seconds** without
  another suite running.
- The interim full SQLite report has **3705 cases**, zero failures/errors:
  **3688 passed, 17 skipped, 15 warnings in 2224.79 seconds**. It started
  before those seven regressions and is not the final release report. The next
  pre-comment full report has **3712 cases**, zero failures/errors: **3695
  passed, 17 skipped, 15 warnings in 2142.77 seconds**. It also predates six
  comment regressions. Neither earlier report is used for final regeneration.
- The initially checked `bce1f85c` SQLite run passed **3701, skipped 17, with 15 warnings
  in 2212.61 seconds**. JUnit has **3718 unique cases, zero failures/errors**;
  all five implementation hashes match the renewed freeze. Local execution
  used eight workers and an owned explicit XML path; the identical completed
  report was also saved as `work/pytest.xml` to exercise the exact CI post-check.
  JSON was regenerated from this report and the actual Android reports.
  Both report comparisons passed; that snapshot's declarations were 3718/1797.
- Native Android `test assembleDebug assembleRelease detekt` passed in
  **2 minutes 17 seconds**, 340 tasks (190 executed/150 from cache). Its
  267 reports have **1797 unique cases**, zero failures/errors/skips, in five
  modules. After the independent review fixes, the same full command passed in **9
  seconds**, 340 tasks (2 executed/338 up-to-date); the current CLI comparison
  also passed. JDK 21, the isolated SDK, offline mode, two workers and a 2 GiB
  Gradle heap were used. Both APKs were built, not installed.

### Release verification and boundaries

The first checked snapshot's complete report and facts are recorded above.
The independent Astra review at `bce1f85c` reproduced four Important findings:
missing reports becoming zero, conditional includes becoming phantom projects,
the raw-suite/module-update bootstrap cycle and malformed JUnit/skip summaries.
New regressions gave **21 failed, two controls passed in 11.04 seconds**.
All four are addressed in one fix pass: known positive modules require explicit
zero evidence or a named intentional-zero acknowledgement; unsupported include
contexts refuse; module equality moved to the post-check; JUnit hierarchy and
supplied skip counts are validated. The counts module passed **93 in 36.94
seconds**, then the combined set passed **134, two warnings in 83.16 seconds**.
The corrected complete run passed **3723, skipped 17, with 15 warnings in
1983.38 seconds**. Its **3740 unique JUnit cases** have zero failures/errors;
all five frozen implementation hashes match. JSON was regenerated from this
report and actual Android reports; both post-checks pass, including actual module
names. Current declarations are 3740/1797. Final declaration/schema/count/gate
checks passed **134, two warnings in 80.46 seconds**.
No second review is requested under the one-fix-pass workflow. The Minor
suggestion to ignore generated `server/work/pytest.xml` is deferred from this pass.
#719 merged checked head `03e36409` as `1d332804`. PR CI 42768003702 and
main CI 42769138620 passed every job, including Server, Android, both Host
runtimes, Buf and the aggregate gate. Main's server run passed 3723/skipped17
in250.97s and its 3740-case comparison passed. Exact-head automatic review had
no findings; review submissions/threads were empty, mergeability clean and
milestone13 assigned. #660 is closed, confirmed by live read-back.
Production reached READY on the exact merge; all three aliases resolved there
and warmups answered HTTP200/status ok/API1/schema `0019`/v2 true. The
post-warmup deployment-scoped error/fatal30m query had no matching groups.
Four owned checkouts and local main/dev plus remote dev were fast-forwarded;
unrelated worktrees/untracked files were preserved. Actual release proof is
also recorded in PR719's description, without a deployment identifier.

No app, API, model, migration, protobuf or Android production code changed.
No new full PostgreSQL run is claimed for this file/CI-only batch: #718's
complete native PostgreSQL 18 ICU result below remains dated application
evidence. The two owned native clusters are stopped, data retained; their
immediate shutdown means WAL recovery is needed if reused. Existing user
PostgreSQL/Docker data and SDK paths were untouched. Live Telegram, installed
APK/real-diary flows, native-gRPC concurrency, independent member zero-row
DELETE behavior and Project 6 Done visibility remain outside this verification.

All desktop APIs remain paused under the other session's exclusive lease.
The lessons GUI request is withdrawn; native work uses CLI and no UI/UAC input.
#661 follows in the current batch above; #635 remains next after its release.

---

## What the batch before added: personal tasks retain their optional Homework link

- #710: the common task helper retains Class after existing absent/foreign
  Homework validation, then rechecks the scalar Homework id and class with
  PostgreSQL FOR KEY SHARE under no_autoflush. The reference remains present
  through the caller's write and commit. SQLite's checked Class write retains
  its file write lock before that recheck. No Homework UPDATE is introduced.
  A lost link gives the existing HomeworkNotInClass validation: v1 422 and
  REST v2/Connect INVALID_ARGUMENT/VALIDATION_FAILED on task.homework_id.
- Original independent Homework deletion reproduced **two PostgreSQL foreign-
  key failures in 2.59 seconds** while Class stayed present. Formal create/
  update services and v1/REST-v2/Connect added **eight failures in 5.63
  seconds**. After correction, eight PostgreSQL cases passed in **3.38
  seconds**, and eight SQLite cases passed in **37.83 seconds**.
- Two real PostgreSQL delete-wait cases use pg_blocking_pids and bounded
  task cleanup; Homework deletion still leaves existing tasks with a NULL
  link. Ten PostgreSQL cases passed in **3.70 seconds**; expanded PostgreSQL
  passed **121, five warnings in 27.48 seconds**. Fresh independent review
  found no actionable defect and passed **eight SQLite cases in 45.12
  seconds**, with two PostgreSQL-only cases deselected.
- Fresh final static review against the integrated base found no actionable
  correctness findings and confirmed both frozen source hashes. This reviewer
  ran no tests and published no GitHub feedback.
- Full collected suite after integrating #717: **3643 cases**.
  Full PostgreSQL: 3636 passed, 7 skipped, 15 warnings in 611.36 seconds; JUnit 3643 cases, zero failures/errors. Full SQLite: 3626 passed, 17 skipped, 15 warnings in 2933.14 seconds; JUnit 3643 cases, zero failures/errors.
  Final Ruff/mypy: Ruff passed; mypy checked 242 modules. Documentation/schema: 17 passed, three warnings in 39.76 seconds.
  Two source/test hashes remain
  frozen across the full runs. No model, schema, migration, public v1
  field/input/enum or protobuf changes; no broad IntegrityError interception.
- The first full PostgreSQL attempt exited **4 before tests**: Docker's Linux
  daemon and named pipe were absent, so the owned local port refused the
  connection. That log is retained; it is not a test result. SQLite continued
  independently. An already installed native PostgreSQL 18.0 allowed a
  separate owned test cluster without any desktop handoff. Its full retry
  has its own log and report. The complete retry used the already installed native PostgreSQL 18.0 in a new owned loopback-only cluster; existing databases and the stopped Docker container were retained untouched. Earlier focused PostgreSQL 16 evidence remains separate; no new full PostgreSQL 16 run is claimed..
  The first native cluster used C locale and its full diagnostic run had 31 failures. SQL lower did not lowercase Cyrillic; the existing Homework case-fold regression reproduced that failure. A separate ICU en-US / UTC cluster made that unchanged case pass in 5.71 seconds, followed by the complete successful retry above. Both owned clusters were stopped and their data/reports retained. The diagnostic cluster required immediate mode after fast shutdown stalled with I/O workers/checkpointer. The valid cluster also stopped using immediate mode after smart/fast timeouts. Both retained clusters need WAL recovery if reused; no existing user database or Docker data was changed..

### Parent issue closure and remaining boundaries

#718 merged checked head `8d66c4d4` as `5da5a1eb`. PR CI 42728943857 and
main CI 42730003181 passed, including both native Host runtimes; Android and
Buf were correctly skipped for its unchanged inputs. Automatic review on the
exact head had no findings, review submissions/threads were empty, mergeability
was clean and milestone 11 assigned. Production reached READY at the exact merge;
all three aliases resolved there and each warmup answered HTTP 200/status ok/
API 1/schema `0019`/v2 true. The post-warmup error/fatal 30-minute query found
no matching groups. All four checkouts and main/dev refs were fast-forwarded
across the source-identical merge, preserving unrelated files.

Both full reports executed and passed all 25 original scenario names / 65
parametrized cases. After live child read-back, #662's six children were closed;
#662 was closed, then #654's thirteen children were reread closed and #654
was closed. A later live read confirms #710, #662 and #654 closed in milestone 11.
The closure matrix covers the named original write races, not every future
parent reference. The historical bot diary-correction bullet has no current
bot writer; the phone correction races are exercised separately.

Independently deleted member zero-row DELETE behavior, live Telegram,
installed APKs, native-gRPC concurrency and Project 6 Done visibility remain
unverified. Existing native Host checks are checked on the PR/main exact
heads through both runtimes, not represented as local race tests. All data
used by local suites stays in owned test databases.

The prior full SQLite result (3611 passed, seventeen skipped, 2347.29 seconds)
preceded #659's fifteen new checks. The two complete runs above verify the combined tree; that earlier result
is retained as dated evidence rather than substituted for either current run.

## What the batch before added: primary gate declarations cannot drift from CI

- #659, existing milestone 13: the server's normal suite reads the bold primary
  commands in CLAUDE.md, the real-check blocks in AGENTS.md, Server/Android CI
  run commands and allowed Bash prefixes. Both instruction sets and CI must
  declare the same gates; every gate must have a covering allowed prefix.
  Combined Gradle tasks are compared as individual gates. Broad permissions
  for narrower development commands remain optional, not extra mandatory gates.
- Mutation tests remove a command from each source, add one to CI or the
  instructions, empty a declaration section and exercise combined Gradle tasks.
  The initial empty checker gave **eight failed, three passed in 35.72
  seconds**. Install-newline and workflow-job/path regressions each failed
  before correction (**2.85** and **2.48 seconds**). The existing path guard
  now distinguishes a workflow job key from an actual directory reference.
- Because the rule reads settings.json, a settings-only change now runs Server;
  its path is also in READ_BY_THE_SUITE. The first combined run held this
  missing filter and a job-name false positive (**two failed, nineteen passed
  in 67.76 seconds**). A later self-literal false positive was corrected
  without dropping the real-directory assertion. Focused passed **23 in
  85.01 seconds**.
- Fresh review reproduced a same-line setup gap: a new gate after `pip install`
  and `&&` was ignored. Spaced and adjacent forms gave **two failed, twelve
  deselected in 6.79 seconds**. Shell separators are now tokenized before
  installation is excluded. Follow-up independent review detected the gate
  with `&&`, `;` and `|`, and found no remaining defect. Final focused passed
  **25 in 87.69 seconds**; Ruff passed and mypy checked **242 modules**.
- Full SQLite: 3618 passed, fifteen skipped, 15 warnings in 2666.87 seconds; JUnit 3633 cases, zero failures/errors. Collected suite: **3633 cases**.
  Documentation/schema: 17 passed, three warnings in 103.52 seconds. No full PostgreSQL rerun is claimed
  for this file/CI-only rule; the previous complete application suite on
  PostgreSQL remains the #716 result below. No app, API, model or proto changes.
- The unchanged Android tree `b192a3ab` passed all four local gates with JDK 21:
  **1797 unique JVM cases, zero failures/errors/skips**, both APK assembles and
  detekt, **4 minutes 12 seconds**, 340 actionable tasks. Gradle used two workers
  and a 2 GiB heap. The initial attempt found an unusable SDK mount; an isolated
  SDK from Google's checksum-verified tools, API 37 and the build's required
  Build Tools 36.0.0 made the complete offline rerun pass. Existing SDK paths
  were retained. APKs were built locally, not installed on a real phone.

### What remains open

#710 remains separate in the original checkout. Its Class-before-Homework
retention, validation and delete-wait/SET-NULL cases are unchanged. Its earlier
full SQLite passed **3611, seventeen skipped, 15 warnings in 2347.29 seconds**
on 3628 collected cases; all 25 original parent scenario names / 65
parametrized cases executed and passed. Ruff/mypy and seventeen docs checks
also passed. The full PostgreSQL attempt stopped before tests because Docker
was off; restoring it awaits exclusive desktop ownership. Its code and its
own draft documentation are preserved. This independent rule is released
first rather than waiting for that external service; #710 will be integrated
and fully checked again against this batch's published head before release.
#654/#662 stay open until that final child completes CI, merge and production.

The shared desktop queue remains authoritative for all GUI APIs, including
reads and screenshots. CLI/source/build checks can continue while another
session owns it. Live Telegram, installed APKs, native-gRPC concurrency,
independent member zero-row DELETE behavior and Project 6 Done visibility
remain unverified. Local tests use only owned test data.

---


## What the batch before added: phone linking commits its claim and audit together

- #708: linking retains Class before changing DeviceToken and leaves commit
  to its caller. Both `/link` and `/start link_…` guard the complete claim,
  dependent reads and commit; `/link` includes its audit in that transaction.
  Response strings are captured before rollback can expire ORM objects.
  Existing invalid/used/revoked-code indistinguishability, role decisions and
  escaped names remain. Success follows durable commit in both callers.
- Initial probes reproduced three PostgreSQL failures in **15.08 seconds**;
  the deep-link baseline added **one failed, one healthy passed in 14.30
  seconds**. The formal original baseline had **four failed, one passed in
  35.43 seconds**. Five initial regressions passed in **20.34 seconds**.
  All six SQLite cases passed in **33.55 seconds**, including separate-session
  witnesses of claims (and the command audit) committed before Telegram output.
- Six existing test setup callers now explicitly commit before a separate API
  session reads their claim; all assertions stay unchanged. Stable IPv4 focused
  PostgreSQL passed **672, five warnings in 81.95 seconds**. An older command
  spanning a base refresh is diagnostic only; another hostname command stopped
  after measured connection latency. Independent static review found no
  actionable defect and ran no tests.
- Full PostgreSQL on the checked Editor tree: **3611 passed, seven skipped,
  15 warnings in 281.91 seconds**. JUnit has **3618 cases, zero failures/errors**;
  all six new cases executed. Full SQLite: 3603 passed, 15 skipped, 15 warnings in 2597.36 seconds.
  SQLite JUnit also contains 3618 cases with zero failures/errors; all six
  new cases executed and passed. Eight code/test hashes stayed unchanged.
  Final Ruff/mypy: Ruff passed; mypy checked 242 modules. Documentation/schema: 17 passed, three warnings in 107.64 seconds.
  No v1 public field/input/enum, protobuf, model, migration or schema changed.

### What remains open

#654 and #662 remain open while this batch and #710 finish their gates.
The separate #710 WIP retains a task's optional Homework reference after
Class, rechecking it with a scalar PostgreSQL FOR KEY SHARE query or the
existing SQLite Class write lock. Its formal baseline reproduced eight
failures in **5.63 seconds**. Ten PostgreSQL cases passed in **3.70 seconds**,
including real delete-wait/ON DELETE SET NULL checks; eight SQLite cases
passed in **37.83 seconds**. Expanded PostgreSQL passed **121 in 27.48
seconds**. Fresh review found no actionable defect and independently passed
eight SQLite cases in **45.12 seconds**. Its full gates await this batch's
checked head; no #710 code is included here.

Independently deleted member zero-row DELETE behavior, live Telegram,
installed APKs, native-gRPC concurrency and Project 6 Done visibility remain
unverified. The syntactic parent-write inventory is not exhaustive safety
proof. Tests use only owned local databases and per-checkout environments.



## What the batch before added: timetable controls retain their Class and Bell parents

- #707: add/edit services retain Class before canonicalizing or changing
  template rows. Split/merge and override clear guard service execution,
  dependent reads, audit and commit together. Canteen writes retain Class
  exclusively before Bell, refresh the default schedule reference and periods
  after waiting, and repeat break validation against that refreshed schedule.
  Stale refusals skip redraw, clear the relevant FSM and never dereference
  rollback-expired ORM objects. Override notifications use a captured boolean.
- Corrected canteen/parity/override probes gave **seven PostgreSQL failures,
  one warning in 12.31 seconds**. Earlier insufficient-role/occupied-slot
  probes are invalid evidence. Add/edit service parent loss added **two
  failures in 1.85 seconds**. Two real remove/move lock-order compatibility
  cases passed unchanged in **1.23 seconds**; those implementations were not
  changed. The first fixed eleven passed in **7.25 seconds**; expanded
  PostgreSQL passed **208 in 20.91 seconds**.
- Fresh review caught early service exceptions outside the shared bot caller's
  boundary: **four RED cases in 14.47 seconds**; the expanded RED command had
  **four failed, 208 passed in 141 seconds**. `_write_lesson` now wraps the
  service, extra reads, audit and commit together, with scalar refusals before
  any redraw. All add/edit × typed/picked cases are covered. Follow-up review
  found no remaining defect and independently passed **four SQLite cases in
  22.83 seconds**. A healthy override subscriber notice independently passed
  **one in 9.80 seconds**. Expanded PostgreSQL passed **212 in 137.62 seconds**.
  Two broader reviewer SQLite attempts were cancelled without results and
  were never counted green.
- Final full gates on the checked join tree: **3605 PostgreSQL passed, seven skipped, 15
  warnings in 314.39 seconds**. JUnit records **3612 cases, zero failures and
  errors**; all fifteen new cases executed and passed. Final SQLite: 3597 passed, 15 skipped, 15 warnings (2642.30s).
  Ruff passed; mypy checked **242 modules**. Documentation/schema checks
  passed **17, three warnings in 121.52 seconds**. No public
  field/input/enum, contract, model, migration or schema changed. Role guards,
  established slot/break refusals and healthy UI paths remain.

- The first full SQLite run had **one failed, 3596 passed, fifteen skipped,
  15 warnings in 1907.72 seconds**: an old lesson test tried its second-session
  delete after SQLite's parent guard had locked the file. Its existing staging
  helper now also moves TimetableEntry deletion before that SQLite guard;
  PostgreSQL keeps the original audit-boundary staging. Production code and
  all assertions are unchanged. The affected case passed in **7.60 seconds**;
  independent review found no defect and passed it in **5.16 seconds**. Both
  full runs were restarted on that final test helper. Final PostgreSQL passed
  **3605, seven skipped, 15 warnings in 314.39 seconds**; its JUnit records
  **3612 cases, zero failures/errors**, all fifteen new cases executed. Final
  SQLite: **3597 passed, 15 skipped, 15 warnings (2642.30s)**; its JUnit records 3612 cases with zero failures/errors, thirteen new SQLite cases executed and two PostgreSQL-only cases skipped. The first PostgreSQL run also passed in **357.66 seconds**.
  An intervening SQLite attempt stopped at 89% without JUnit during a local
  memory-pressure incident and is not counted green. The complete four-worker
  retry above supersedes it; source hashes stayed unchanged.

### What remains open

#654 and #662 remain open. Child #708 under #654, milestone 11, separately
covers phone linking in its own checkout: **four PostgreSQL failures, one
healthy pass in 35.43 seconds** before the change. Its three production files
retain Class, leave commit to both bot callers and guard claim/reads/audit/
commit. Plain strings are captured before rollback can expire ORM objects.
Six existing test callers now commit setup before a separate API session
uses the claim. Five initial cases passed in **20.34 seconds**; all six
SQLite cases passed in **33.55 seconds**, including both commit-before-
Telegram witnesses, and the final stable-base IPv4 PostgreSQL compatibility
set passed **672, five warnings in 81.95 seconds**. Independent static review
found no actionable defect and ran no tests. The older focused command
spanned a base refresh and is diagnostic only; another hostname command was
stopped after measured local connection latency. Full combined gates await
this editor batch's checked head; no phone-link fix is included here.

Child #710 under #662, milestone 11, separately retains a task's optional
Homework reference. The Class remains present in its reproduction: **two
PostgreSQL FK failures in 2.59 seconds**, then **eight formal service and
v1/REST-v2/Connect failures in 5.63 seconds**. The original-checkout WIP
rechecks and retains Homework after Class retention, preserving the existing
HomeworkNotInClass refusal. Eight SQLite cases passed in **37.83 seconds**;
ten PostgreSQL cases passed in **3.70 seconds**, including real delete-wait
checks and ON DELETE SET NULL preserving the task. Expanded PostgreSQL
passed **121, five warnings in 27.48 seconds**. Independent review found no
actionable defect and passed **eight SQLite cases in 45.12 seconds**. Full
gates await the intervening checked phone-link batch; no #710 fix is included
here.

The 61-site syntactic audit is not exhaustive safety proof. Independently
deleted member zero-row DELETE behavior, live Telegram, an installed APK and
native-gRPC concurrency remain outside this batch. Board Done state is
unverified. Tests touch only owned local databases; each checkout keeps its
own environment and test namespace.



## What the batch before added: device joins retain Class before burning a code

- #705: join retains Class after the existing mode/cap validation and before
  consuming an invitation or adding a device token. A parent removed after
  lookup raises the established JoinCodeUnknown domain refusal on v1, REST v2
  and Connect. A known live code whose Class disappears is forgiven rather
  than recorded as an incorrect guess. Ordinary invalid-code accounting and
  successful-join commit ownership are unchanged.
- Six PostgreSQL regressions failed in **5.67 seconds** before the change and
  passed in **3.24 seconds** afterwards. The expanded PostgreSQL set passed
  **95 tests, one warning in 21.43 seconds**. Fresh independent review found
  no actionable defect; its completed SQLite log records **94 passed, one
  PostgreSQL-only skip, one warning in 473.48 seconds**. Its initial pending
  handback was followed by the completed log, not treated as success itself.
- The PostgreSQL lock-order case uses real Class/DeviceInvite transactions,
  pg_blocking_pids and bounded task cleanup. The other five cover service and
  transport Class loss plus known-live-code limiter accounting. No model,
  migration, public v1 field/input/enum or protobuf changed.
- Final full gates on the checked administration tree: **3590 PostgreSQL passed, seven skipped, 15 warnings in
  335.59 seconds**. JUnit has **3597 cases, zero failures/errors**, including
  all six new cases executed. Full SQLite passed **3584, thirteen skipped, 15 warnings in
  1987.83 seconds**; JUnit has **3597 cases, zero failures/errors**. Five
  new SQLite cases executed; the real PostgreSQL lock case skipped there.
  Ruff passed and mypy checked **242 modules**. Documentation/schema checks
  passed **17, three warnings in 135.76 seconds**.
  The first PostgreSQL run was stopped to remove local hostname latency:
  five connections took 10.707 seconds through localhost versus 0.077 through
  explicit IPv4. Only its verified owned Python tree was stopped; logs were
  retained. The final PostgreSQL run uses IPv4; SQLite was left running.

### What remains open

#654 and #662 remain open. The separate #707 editor/override WIP now holds
Class/Bell parents, refreshes canteen references after waiting, and guards
whole bot writes. Its corrected initial parent-loss baseline had seven
PostgreSQL failures; add/edit service loss added two. Two remove/move lock-
order compatibility cases passed unchanged. Review caught an add/edit bot
caller boundary; four RED tests reproduced it, the whole write was guarded,
and follow-up independent SQLite passed four in **22.83 seconds**, with no
remaining finding. Expanded PostgreSQL passed **212 in 137.62 seconds**.
Full combined gates await this join batch's checked head; no editor fix is
included here.

Child #708 under #654, milestone 11, separately covers phone linking: the
formal baseline had **four PostgreSQL failures, one healthy pass in 35.43
seconds**. Its own isolated checkout now retains Class and leaves commit to
both bot callers, guarding claim/reads/audit/commit and capturing response
strings before rollback can expire ORM objects. Five initial cases passed
in **20.34 seconds**; a sixth healthy witness checks the command's claim and
audit through a fresh session before Telegram output. Six existing test
callers now commit setup explicitly before a separate API session uses it.
Independent static review found no actionable defect and ran no tests. A
672-case focused PostgreSQL command passed while its base was refreshed;
it is retained as diagnostic evidence, not the final stable-base gate. The
hostname rerun was stopped for that same measured latency. The final IPv4
rerun passed **672 PostgreSQL checks, five warnings in 81.95 seconds**; all
six SQLite regressions passed in **33.55 seconds**. No phone-link fix is
included here.

The syntactic 61-site audit is not exhaustive safety proof. Child #710 under
#662 now reproduces independent Homework deletion between task link lookup
and create/update: **two PostgreSQL FK failures in 2.59 seconds** on main
82f3e5b9. The Class remains present; the existing HomeworkNotInClass refusal
is bypassed. Formal create/update service and v1/REST-v2/Connect cases gave **eight
failures in 5.63 seconds**. Its original-checkout WIP rechecks and retains
Homework after Class retention, keeping the existing validation refusal.
Eight SQLite cases passed in **37.83 seconds**; ten PostgreSQL cases passed
in **3.70 seconds**, including two real delete-wait/SET-NULL checks. Fresh
review found no actionable defect and independently passed eight SQLite
cases in **45.12 seconds**; expanded PostgreSQL passed **121, five warnings
in 27.48 seconds**. No #710 fix or full gates are included here. Independently deleted member zero-row DELETE
behavior, live Telegram, an installed APK and native-gRPC concurrency remain
outside this batch. Board Done state is unverified. No production database
was changed by these tests; each owned checkout has its own environment and
local test database namespace.




## What the batch before added: Class administration keeps its complete transaction

- #702 and #703: bot invitations, role changes, revocation, codes, calendar
  links and diary binding retain Class before dependent writes. Direct Class
  changes take its exclusive lock; child mutations keep its key. Every action
  encloses its complete local write, audit and commit in the stale boundary.
  Refusals skip success cards and rollback-expired ORM reads; affected forms
  are cleared. Existing roles, provider validation and revocation cleanup stay.
- Review found internal commits in class-scoped diary sign-out, personal-code
  minting and calendar rotation. They now leave commit to their caller, so a
  late refusal cannot leave the audit or changed secret durable on its own.
  All standalone callers still commit before Telegram. Upstream logout is an
  existing external effect; local rollback does not undo that remote effect.
- First calendar-token creation retains Class before the conditional NULL
  UPDATE and refresh; an existing-token read remains read-only. v1 and v2
  calendar creation map stale Class to their existing Class-not-found answer.
  No public field, required input, enum, contract or schema changed.
- Baseline groups: **three PostgreSQL failures in 8.53 seconds**, **two nested-
  commit failures in 6.10 seconds**, **eleven settings failures in 8.75
  seconds**, **two lazy calendar failures in 5.84 seconds**, and **six shared/
  transport/rotation failures in 6.79 seconds**. The nineteen settings cases
  passed after fixing them in **8.87 seconds**; expanded PostgreSQL passed
  **494 checks in 38.49 seconds**.
- Fresh review of the original fourteen files found no actionable defect and
  passed **97 SQLite checks in 48.44 seconds**. Two further full-suite test
  setups expected an internal commit: their callers now commit explicitly,
  with every API/persistence assertion unchanged. Focused PostgreSQL passed
  **two in 5.28 seconds**; follow-up independent SQLite passed **two in 12.52
  seconds**, with no remaining finding in the final sixteen-file delta.
- The first full PostgreSQL run had **two failed, 3582 passed, seven skipped
  in 312.50 seconds** on those old setup assumptions; its logs are retained.
  The old SQLite run was stopped because the setup correction invalidated it.
  The final full PostgreSQL run passed **3584 tests, seven skipped, 15 warnings
  in 292.85 seconds**; JUnit: **3591 tests, zero failures and errors**. All
  twenty-four new cases executed and passed. Final full SQLite:
  **3579 passed, twelve skipped, 15 warnings in 1979.85 seconds**; JUnit
  contains **3591 tests, zero failures and errors**, including all twenty-four
  new cases executed and passed. Ruff is clean; mypy passed **242 modules**. The checked
  task head and merge have identical trees; both full runs include that code.
  Documentation/schema checks passed **17 tests, three warnings in 41.45 seconds**.

### What remains open

#654 and #662 remain open. Child #705's managed parent-races follow-up retains
Class before a device join burns an invite or inserts a token. Its baseline
had **six PostgreSQL failures in 5.67 seconds** including an actual Class/
DeviceInvite lock cycle and false incorrect-guess accounting. All six passed
in **3.24 seconds**, and the affected PostgreSQL set passed **95 in 21.43
seconds**. Fresh review found no actionable defect; its SQLite command
finished **94 passed, one PostgreSQL-only skip, one warning in 473.48
seconds**, verified from the completed log after an initially pending handback.
Final combined gates await this administration batch's checked head; no join
fix is included here.
Child #707 separately covers remaining editor/override writes. Corrected
probes use the required administrator role, isolate the occupied slot and
assert the read/delete staging: **seven PostgreSQL failures, one warning in
12.31 seconds** cover canteen Class/Bell loss, split/merge Class loss and
override clearing. Earlier insufficient-role/occupied-slot probes are invalid
baseline evidence. Two real PostgreSQL remove/move lock-order compatibility
checks passed unchanged in **1.23 seconds**; no defect is claimed there.
Its task-parent worktree has a separate production/test WIP. Eleven PostgreSQL
cases passed in **7.25 seconds**, and its expanded compatibility set passed
**208 in 20.91 seconds**. Fresh review found an additional add/edit bot caller
boundary: four regressions reproduced the escaping stale-parent exception
in **14.47 seconds**. The whole service/audit/commit boundary is now guarded; follow-up review
found no remaining defect and independently passed the four caller cases
on SQLite in **22.83 seconds**. Expanded PostgreSQL rerun passed **212 checks in 137.62 seconds**;
no #707 fix or full gates are included in this batch.
Phone linking is now reproduced as child #708 under #654, on milestone 11:
**three PostgreSQL failures in 15.08 seconds** cover Class loss after code
lookup, an escaping late-audit refusal, and the service commit surviving a
caller rollback. The other production caller, `/start link_…`, adds one
failing real Class-loss case and one healthy commit-before-Telegram witness
(**one failed, one passed in 14.30 seconds**). A fourth isolated checkout
`lessons-phone-link` now owns that follow-up; its formal baseline on the
same checked merge is **four failed, one passed in 35.43 seconds**. The probe/log are preserved outside collection; no #708 fix
is included here. The 61-site audit inventory is syntactic evidence, not an
exhaustive safety claim. Task Homework-reference concurrency remains unverified.
The independently deleted member zero-row DELETE remains outside this Class-
loss scope. No real Telegram conversation, installed APK or native-gRPC
concurrency run was performed. No migration, Android, protobuf or production
setting changed. Project 6 Done state is unverified because the browser shows
a logged-out header without board content and the CLI token lacks project
scope. No branch or stash was deleted.

## 9 November 2026: new personal tasks retain their Class

- #699, a child of #654: both task-creation entry points retain Class before
  staging a PersonalTask. A Class lost after authentication takes the existing
  Task-not-found path on v1, REST v2 and Connect instead of a foreign-key error.
- The bot's shared text-saving path encloses add and commit in
  `gone.committed`. Both the FSM form and `/task` clear their state and answer
  the existing no-access message on Class loss, without a saved confirmation
  or a read through rollback-expired ORM attributes.
- Title normalization and empty-title refusal precede parent retention.
  Homework validation, ownership, grammar, class timezone and reminders are
  unchanged. Healthy creation still commits before Telegram confirmation.
- Healthy service baseline: **nine SQLite checks passed in 40.77 seconds**.
  The complete new-worktree regression baseline had **seven PostgreSQL
  failures in 53.19 seconds**; all seven passed after the fix in **7.94
  seconds**. The affected PostgreSQL compatibility set passed **200 in
  35.65 seconds**.
- Fresh independent review found no actionable defect and passed **307
  SQLite checks in 452.50 seconds**, **20 task checks in 40.88 seconds**, and
  **four commit-before-Telegram checks in 27.83 seconds**. It did not execute
  PostgreSQL, Docker or live deployment checks.
- Full combined PostgreSQL: **3560 passed, seven skipped, 15 warnings in
  426.37 seconds**; JUnit: **3567 tests, zero failures and errors**. All seven
  new cases executed and passed. Full combined SQLite: **3555 passed, twelve skipped, 15 warnings in
  1818.85 seconds**; JUnit: **3567 tests, zero failures and errors**.
  Documentation/schema checks: **17 passed, three warnings in 46.38 seconds**.
  Ruff is clean; mypy passed **242 modules**. The checked request head and
  its merge have identical trees, and both full runs include that source.

### What remains open

#654 and #662 remain open. The original checkout's
`server/access-member-parent-702` follow-up combines #702 and #703:
invitation/role/revocation writes, codes, calendar links and diary binding
retain Class and keep their complete local database action in one transaction.
Review exposed internal commits in class-scoped diary sign-out, personal-code
minting and calendar rotation; each now leaves commit to its caller, and
standalone bot callers still commit before Telegram. The existing-token
calendar read stays read-only; first-token creation retains Class before its
conditional UPDATE/refresh, and all API transports use Class-not-found.
Its baseline groups were **three failed in 8.53 seconds**, **two nested-commit
failures in 6.10 seconds**, **eleven failed in 8.75 seconds**, **two lazy
calendar failures in 5.84 seconds** and **six shared/transport/rotation
failures in 6.79 seconds**. All nineteen class-settings cases passed in
8.87 seconds; the final expanded PostgreSQL set passed **494 in 38.49
seconds**. Fresh review of all fourteen files found no actionable defect
and passed **97 SQLite checks in 48.44 seconds**. Full combined gates still
await this task batch's checked head. No #702/#703 fix is in this task PR.
Child #705 of #662 now reproduces device creation after Class loss through
the service and all three API transports, a real DeviceInvite-burn/Class-
delete lock cycle, and a real code incorrectly counted as a guess. Complete
baseline: **six PostgreSQL failures in 5.67 seconds**. The managed parent-
races checkout's `server/join-parent-705` fix retains Class before burn or
token insertion and rolls back before forgiving a lost-parent admission.
All **six PostgreSQL cases passed in 3.24 seconds**; the affected set passed
**95 in 21.43 seconds**. Ruff and mypy are clean. Fresh independent review
found no actionable defect; its SQLite command finished with **94 passed,
one PostgreSQL-only skip, one warning in 473.48 seconds**, verified from the
completed log after the reviewer initially handed it back pending. Final
combined gates await the Class-administration batch.
No join fix is included in this task PR. Broader audited writes still need
coverage before either parent issue can be called complete.
Concurrent deletion of a task's referenced Homework is also unverified and
outside #699. Phone linking/self-unlink, legacy Subject adoption, real
Telegram, an installed APK and native-gRPC concurrency remain outside this
batch. No schema, migration, Android, protobuf or production setting changed.
Project 6 Done state is unverified: the in-app browser shows a logged-out
GitHub header without project content and the CLI credential has no project
scope. No branch or stash was deleted.

## What the batch before added: access requests retain Class before their own row

- #697 and #700, children of #654: request submission retains Class before
  looking up or inserting a request; approval and decline retain Class before
  the pending AccessRequest FOR UPDATE. The Class-before-child order matches
  cascading class deletion and prevents both reproduced PostgreSQL deadlocks.
- Bot submission encloses service, audit and commit in `gone.committed`; both
  decision callbacks enclose lookup, decision and commit there. A missing Class
  clears the submission FSM and answers the established refusal without an
  admin notice or saved confirmation. Decisions use their existing closed-
  request refusal. No failure path reads rollback-expired ORM attributes.
- Role ceilings, peer/senior protection, pending-status recheck, note handling,
  repeat submission and commit-before-Telegram remain intact. GrantRefused
  still rolls back before callback IO. The compile-only child-lock unit stubs
  parent retention only, preserving its FOR UPDATE assertion.
- Baseline #697: **two PostgreSQL failures, eight compatibility passes in
  16.09 seconds**. Baseline #700: **three PostgreSQL failures in 13.72 seconds**.
  Combined fixed affected PostgreSQL: **21 passed in 11.11 seconds**.
- Fresh combined independent review found no actionable defect and passed
  **33 SQLite checks, two PostgreSQL-only skips, in 179.61 seconds**. The
  earlier decision-only review passed 108 checks with two skips; its compile
  unit also passed independently. Neither reviewer executed PostgreSQL.
- Full combined PostgreSQL: **3553 passed, seven skipped, 15 warnings in
  389.35 seconds**; JUnit: **3560 tests, zero failures and errors**. All thirteen
  new cases executed and passed, including both actual lock-cycle cases.
  Full combined SQLite: **3548 passed, twelve skipped, 15 warnings in
  1934.71 seconds**; JUnit: **3560 tests, zero failures and errors**.
  Documentation/schema checks: **17 passed, three warnings in 47.04 seconds**.
  Ruff is clean; mypy passed **242 modules**. The checked device head and its
  merge have identical trees; both full runs include the combined source.

### What remains open

#654 and #662 remain open. The isolated #699 task-creation fix has seven
PostgreSQL regressions green in 7.94 seconds and 200 affected PostgreSQL
checks green in 35.65 seconds. Fresh review found no actionable defect and
passed 307 SQLite checks in 452.50 seconds, 20 task checks in 40.88 seconds
and four commit-before-Telegram checks in 27.83 seconds. Its final combined
full gates remain pending; no task fix is included in this request batch.
Child #702 separately reproduces invitation, role-change and revocation
Class loss: **three PostgreSQL failures in 8.53 seconds**. Its original-
checkout fix passed the initial three cases in 5.56 seconds. Independent
review found a nested commit in diary cleanup that released the Class lock
and persisted a revoke audit before later cleanup could refuse. Two extra
regressions failed in 6.10 seconds. The helper now leaves commit to its
caller, and standalone diary sign-out commits before Telegram; five new
cases and three sign-out checks passed on PostgreSQL in 6.16 seconds. The
expanded PostgreSQL set passed **171 in 20.79 seconds**. Fixed-snapshot
independent review passed **eight SQLite checks in 39.81 seconds**; its
initial shared-tree 29-pass run is not claimed as a fixed snapshot. The final invitation refusal wording check passed independently on SQLite
in **6.77 seconds**. No access-page fix is included
in this request batch, and its final combined full gates remain pending.
Child #703 adds codes, calendar links and diary binding to that original-
checkout Class-administration follow-up. Its first complete baseline had
**eleven PostgreSQL failures in 8.75 seconds**. Two additional lazy calendar
bot cases failed in 5.84 seconds, and six shared/transport/rotation-atomicity
cases failed in 6.79 seconds. All nineteen new cases passed in **8.87
seconds**. Phone-code minting and calendar rotation leave commit to their
caller; first calendar-token creation retains Class before its conditional
UPDATE and refresh. v1 and v2 use the existing class-not-found response.
The old join-test setup now commits minting explicitly, with API assertions
unchanged. The expanded PostgreSQL set passed **494 checks in 38.49
seconds**; Ruff and mypy are clean. Fresh combined review is running, and
its final full gates remain pending. No #702/#703 fix is in this request PR.
Broader audited writes still need their own coverage before either parent
issue can be called complete.
Phone creation/linking/self-unlink, legacy Subject adoption and Homework-
parent concurrency remain outside this batch. No real Telegram conversation,
installed APK or native-gRPC concurrency run was performed. No schema,
migration, Android, protobuf or production setting changed. Board Done state
is unverified: the in-app browser shows a logged-out GitHub header without
project content and the CLI credential has no project scope.

## What the batch before added: audited device management retains its Class

- #696, a child of #654: admin revoke and unlink retain Class after existing
  no-op/refusal checks and before DeviceToken mutation or audit staging. A
  Class removed after lookup gets the existing device-not-found refusal and
  leaves no successful audit. The already-revoked path still writes nothing.
- Both bot actions execute service and commit inside `gone.committed`. A
  removed Class or DeviceToken is answered without list redraw or reading
  rollback-expired attributes. These callbacks have no pending FSM form.
  Existing DeviceNotLinked refusal and normal success responses are retained.
- Baseline: **12 failed, one healthy no-op passed in 29.56 seconds** against
  main `0dfe89d2`. Fixed focused PostgreSQL: **13 passed in 9.59 seconds**.
  Cases cover services, v1/REST v2/Connect and bot Class/device loss, absence
  of audit, usable post-rollback sessions and strict read-only repeat revoke.
- Independent fresh-context review found no actionable defect and passed
  **67 SQLite checks in 326.12 seconds**, plus **three explicit healthy,
  already-unlinked and failed-audit atomicity cases in 21.84 seconds**.
  It did not execute PostgreSQL. Ruff is clean; mypy passed **242 modules**.
- Full combined PostgreSQL: **3540 passed, seven skipped, 15 warnings in
  369.51 seconds**; JUnit: **3547 tests, zero failures and errors**.
  Full combined SQLite: **3537 passed, ten skipped, 15 warnings in
  2085.23 seconds**; JUnit: **3547 tests, zero failures and errors**.
  The checked Subject parent head and merge have identical trees; both full
  runs include the combined source.

### What remains open

#654 and #662 remain open. #697 reproduces actual Class/AccessRequest lock
cycles for both approval and decline: the complete baseline had **two failed,
eight compatibility cases passed in 16.09 seconds**. The managed-worktree fix
retains Class before the pending-request row lock and encloses bot lookup,
decision and commit in the stale boundary. All **ten new PostgreSQL cases
passed in 12.04 seconds**; the affected service set passed **18 in 11.06 seconds**.
Independent review found no actionable defect and passed **108 SQLite checks,
two PostgreSQL-only skips, in 158.71 seconds**. Its existing compile-only FOR
UPDATE unit stubs parent retention while preserving the child query assertion;
that exact unit passed independently in **3.87 seconds**. The follow-up now
also covers #700 submission in the same two files; its combined focused
PostgreSQL set passed **21 in 11.11 seconds**, with Ruff and mypy clean. Fresh
combined review found no actionable defect and passed **33 SQLite checks,
two PostgreSQL-only skips, in 179.61 seconds**. Final combined full gates
remain pending; no request fix is in this device batch.
Child #699 separately reproduces personal-task creation after Class loss: both
service entry points, three API transports and two bot entry forms fail with
a foreign-key error (**seven failed in 10.67 seconds**). The probe is preserved
outside this batch; the isolated task fix passed **seven PostgreSQL cases in
7.94 seconds** and **200 affected PostgreSQL checks in 35.65 seconds**. Fresh
review found no actionable defect and passed **307 SQLite checks in 452.50
seconds**, plus **20 task checks in 40.88 seconds** and **four commit-before-
Telegram checks in 27.83 seconds**. Its final combined gates remain pending;
no personal-task production change is in this device batch.
Child #700 separately reproduces new access-request submission after Class
loss: the complete baseline had **three PostgreSQL failures in 13.72 seconds**
(service and both bot entry forms). The managed follow-up combines its fix
with #697 before full gates; this device batch contains neither request fix.
Self-unlink, device creation/linking, access-request submission and legacy
subject listing/lazy adoption remain outside this batch. No real Telegram
conversation, installed APK or native-gRPC concurrency run was performed.
No schema, migration, Android, protobuf or production setting changed.
Board Done status remains unverified: the in-app browser shows a logged-out
GitHub shell without project content. No security review is claimed.

## What the batch before added: subject collection and deletion retain their Class

- #695, a child of #654: explicit nonempty subject collection and deletion
  retain Class after their dictionary/usage validation and before Subject or
  audit DML. A Class deleted after the read gets the existing stale refusal,
  with no orphan or successful audit left behind.
- Both bot handlers execute service, audit and commit inside `gone.committed`.
  An early stale failure rolls back, clears state and answers the callback
  before success rendering or an expired-attribute read. SubjectInUse and
  duplicate Subject deletion behavior remain unchanged.
- The seven new Class-loss service/v1/REST v2/Connect/bot cases failed against
  main `0dfe89d2`; the healthy empty-collection case passed: **seven failed,
  one passed in 10.95 seconds**. The fixed affected PostgreSQL run passed
  **149 checks in 38.39 seconds**. The empty dictionary retry is held by an
  SQL observer: no INSERT, UPDATE, DELETE or additional audit is allowed.
- Independent review found no actionable defect and passed **51 focused
  SQLite checks in 29.18 seconds**, including healthy collection/deletion and
  existing SubjectInUse refusals. It did not execute PostgreSQL or the RED
  baseline. Ruff is clean; mypy passed **242 modules**.
- Full PostgreSQL: **3527 passed, seven skipped, 15 warnings in 369.15 seconds**;
  JUnit: **3534 tests, zero failures and errors**.
  Full SQLite: **3524 passed, ten skipped, 15 warnings in 1928.37 seconds**;
  JUnit: **3534 tests, zero failures and errors**, no diagnostic timeout.

### What remains open

#654 and #662 remain open. Child #696 stages audited admin device revoke and
unlink after Class loss, plus both bot presses after Class or DeviceToken
loss. Against the earlier main, **12 cases failed and one healthy already-off
case passed in 29.56 seconds**. The original-checkout fix passed all **13
PostgreSQL cases in 9.59 seconds**. Independent review found no actionable
defect and passed **67 SQLite checks in 326.12 seconds**, plus **three explicit
healthy/refusal/failed-audit cases in 21.84 seconds**. Final combined checks
remain pending. No #696 fix is included in this Subject batch.
Child #697 reproduces a real Class/AccessRequest lock cycle while approving
or declining an already locked request: **two PostgreSQL cases failed in
3.86 seconds**, after an observed blocking relationship. The initial decline
case failed in 2.91 seconds. Its future regressions are preserved locally;
no fix is included in either current write batch. Submit and transport/bot
variants have not yet been reproduced.
Legacy listing and lazy dictionary adoption remain outside both Subject
write batches. Their savepoint/concession behavior differs from these explicit
writes; no error there was reproduced, so no defect or fix is claimed.
No real Telegram conversation, installed APK or native-gRPC concurrency run
was performed. No schema, migration, Android, protobuf or production setting
changed. Board Done status remains unverified: the in-app browser now opens
a logged-out GitHub shell but exposes no project content. No security review
is claimed.

## What the batch before added: new subjects retain the Class whose dictionary was read

- #692, a child of #654: explicit subject creation retains Class after the
  duplicate-name check and before staging Subject or its audit. A Class
  deleted after that read is refused through the existing stale-write API
  response, with neither an orphan nor a successful audit left behind.
- The bot creation service, audit and commit run inside `gone.committed`.
  An early stale refusal rolls back, clears the form and returns before
  success rendering or expired-attribute reads. The existing duplicate branch
  still opens the existing card, and healthy creation keeps its saved card.
- All five new service/v1/REST v2/Connect/bot regressions failed against the
  earlier source in **10.32 seconds**. Fixed affected PostgreSQL checks passed
  **25 in 12.05 seconds**. Independent review found no actionable defect and
  passed **25 SQLite checks in 131.69 seconds**, plus **four existing API/bot
  healthy and duplicate cases in 24.39 seconds**.
- A second static review inspected the final combination with the metadata
  batch and found no overwritten guard or bot boundary. The creation delta
  alone was reapplied after fast-forwarding onto checked head `02125954`;
  the metadata and rename fixes remain intact. No extra review test ran for
  that static follow-up. Ruff is clean; mypy passed **242 modules**.
- Full combined PostgreSQL: **3519 passed, seven skipped, 15 warnings in
  281.36 seconds**; JUnit: **3526 tests, zero failures and errors**.
  Full combined SQLite: **3516 passed, ten skipped, 15 warnings in
  1705.76 seconds**; JUnit: **3526 tests, zero failures and errors**.
  No diagnostic timeout occurred.
  The checked metadata parent head and its merge have identical trees; both
  full runs include their combined source.

### What remains open

#654 and #662 remain open for other write paths. Subject deletion, explicit
collection and legacy lazy adoption remain outside these two Subject batches.
Code reading identified possible missing Class retention there, but no race
was staged, so no defect or fix is claimed. Keep empty collection's no-audit
path and read compatibility in mind before taking a further batch.
No real Telegram conversation, installed APK or native-gRPC concurrency run
was performed. No schema, migration, Android, protobuf, production setting or
wire field changed. Board Done status remains unverified because the embedded
browser failed to attach. No security review is claimed. The owner requested
autonomous work only until **14:00 Moscow on 9 November**; do not interpret
this close-out as permission to continue after that deadline.

## What the batch before added: subject detail retries retain their row and Class

- #690, a child of #654: audited short-name, teacher and colour retries force
  the requested scalar UPDATE, including same-value saves. Subject or Class
  loss after lookup gets the existing stale refusal and cannot leave an audit.
- Details and actual renames retain Class before Subject DML. Mixed rename
  and detail patches follow that same order, matching a Class cascade. Text
  and colour bot services now execute inside `gone.committed`, so an early
  stale failure rolls back and clears the form before any success rendering.
- All 17 initial service/v1/REST v2/Connect/bot cases failed on main in
  **11.25 seconds**. A real PostgreSQL rename/Class-delete deadlock reproduced
  alone in **2.45 seconds**. Fixed affected checks passed **139 on PostgreSQL
  in 35.93 seconds** and **136 on SQLite, three skipped, in 275.48 seconds**.
- Independent review found no actionable defect and passed **42 focused
  SQLite checks, one PostgreSQL-only skip, in 195.07 seconds**. Empty patches
  and same-name-only renames remain quiet. Each supplied detail was already
  audited in v2; its new physical UPDATE can conservatively wake Watch, as
  with the existing class-card guard. No wire field or enum changes.
- Full combined PostgreSQL: **3514 passed, seven skipped, 15 warnings in
  272.32 seconds**; JUnit: **3521 tests, zero failures and errors**.
  Full combined SQLite: **3511 passed, ten skipped, 15 warnings in
  1921.32 seconds**; JUnit: **3521 tests, zero failures and errors**.
  Ruff is clean; mypy passed **242 modules**. The parent checked head and its
  merge have identical trees. Diagnostic timeout was not observed.
- The existing SQLite Subject-deletion stager loses the already-read child
  before the Class guard's file-wide lock; original refusal/audit/state
  assertions remain in place. PostgreSQL keeps the original race timing.

### What remains open

#654 and #662 remain open. #692 stages Class deletion after the real subject
name check: all five service/v1/REST v2/Connect/bot cases failed on the prior
source in 10.32 seconds. Its separate managed-worktree fix passed **25
PostgreSQL checks in 12.05 seconds**. Independent review found no actionable
defect and passed **25 SQLite checks in 131.69 seconds**, plus **four existing
API/bot healthy and duplicate cases in 24.39 seconds**. Its final combined-base
gates remain pending. No #692 fix is included in this metadata batch.
Subject deletion, collection and lazy adoption remain outside both batches.
No real Telegram conversation, installed APK or native-gRPC concurrency race
ran. No schema, migration, Android, protobuf or production setting changed.
Board Done status remains unverified because the embedded browser failed to
attach. No security review is claimed.

## What the batch before added: term writes retain their Class and check unchanged rows

- #688, a child of #654: explicit term scheme writes force a Class UPDATE and
  flush it before seeding. Audited same-value bounds force a Term UPDATE, so
  a row deleted after lookup cannot leave a successful audit behind.
- Bounds retain Class before writing Term. This follows a cascading Class
  delete's lock order and prevents its child-lock/audit-foreign-key deadlock.
  The bot scheme service and its audit run inside `gone.committed`, which
  rolls back, clears the form and returns before reading expired attributes.
- All 12 new service/API/bot/lock-order cases failed against the prior main
  source in **12.82 seconds**. The actual PostgreSQL Class/Term deadlock also
  reproduced alone in **2.65 seconds**. Fixed focused checks passed **12 on
  PostgreSQL in 8.10 seconds**; affected checks passed **65 on PostgreSQL in
  15.52 seconds** and **64 on SQLite, one skipped, in 144.37 seconds**.
- Independent review found no actionable defect, passed **77 focused SQLite
  checks in 401.65 seconds**, and inspected the subsequent Class guard,
  PostgreSQL concurrency case and old stager adaptation without finding a
  weakened assertion. The SQLite stager deletes the already-read Term before
  the file-wide parent lock; PostgreSQL retains the original flush timing.
- Full combined PostgreSQL: **3496 passed, seven skipped, 15 warnings in
  302.29 seconds**; JUnit: **3503 tests, zero failures and errors**.
  Full combined SQLite: **3494 passed, nine skipped, 15 warnings in
  1828.99 seconds**; JUnit: **3503 tests, zero failures and errors**.
  Ruff is clean; mypy passed **242 modules**. The checked parent head and its
  merge have identical trees. Diagnostic timeout was not observed.

### What remains open

#654 and #662 remain open. #690 in the original checkout stages audited subject
metadata retries after deletion and a real Class/Subject rename deadlock:
17 initial cases failed in 11.25 seconds, and the lock cycle failed in 2.45
seconds. Its fix passed 139 affected PostgreSQL checks in 35.93 seconds;
independent review and final combined gates remain pending. No #690 fix is
included in this term batch. Subject creation, deletion, collection and lazy
adoption are outside that follow-up's scope.
Term reads and v1 lazy seeding are unchanged. Physical audited updates may
wake Watch subscribers even when values do not change; existing quiet read
paths remain quiet. No real Telegram conversation, installed APK or native
gRPC concurrency run was performed. No schema, migration, Android, protobuf
or production setting changed. Board Done status remains unverified because
the embedded browser failed to attach.

## What the batch before added: audited retries still find their homework or day mark

- #686, a child of #654: same-value Homework upserts and audited DayOverride
  retries force a scalar UPDATE. A row removed after lookup must now meet the
  stale-row check before its audit can persist; the existing API refusal and
  bot rollback/state-clearing boundaries answer it. Nothing is resurrected.
- Healthy unchanged v1/bot saves keep their audit and notice behavior. V2's
  Homework update stays separate, and the Day guard's read-only unchanged
  return still skips the forced UPDATE. No response field or enum changed.
- All six new service/v1/bot cases failed on the earlier main (**six failed in
  10.92 seconds**). Strengthened service cases first hold healthy unchanged
  audits and notices; all six still failed on the combined parent source
  (**six failed in 7.80 seconds**). The fixed affected runs passed **58 checks
  in 18.38 seconds on PostgreSQL** and **58 in 24.93 seconds on SQLite**.
- Independent review found no actionable defect and passed **72 focused SQLite
  checks in 41.86 seconds**, including Watch, duplicates and v2 no-ops. The
  physical audited UPDATE may wake Watch subscribers; an unchanged window can
  resync without changed content. This is the existing class-card guard pattern,
  and v2's silent updates remain silent. Ruff is clean; mypy passed **242 modules**.
- Full PostgreSQL: **3484 passed, seven skipped, 15 warnings in 294.48 seconds**;
  JUnit: **3491 tests, zero failures and errors**. The checked parent head and
  its merge have identical trees.
  Full SQLite: **3483 passed, eight skipped, 15 warnings in 1994.43 seconds**;
  JUnit: **3491 tests, zero failures and errors**, no diagnostic timeout.

### What remains open

#654 and #662 remain open for other stale-row and parent-reference paths.
Child #688 of #654 stages unchanged term edges, unchanged Class term schemes,
and the bot scheme handler's missing stale boundary. A further PostgreSQL case
reproduced a Class/Term deadlock in 2.65 seconds. All **12 cases failed against
main in 12.82 seconds**, then passed on PostgreSQL after Class retention. The
managed-worktree branch `server/term-stale-audits-654` passed **65 affected
PostgreSQL checks** and **64 SQLite checks, one PostgreSQL-only skip**; its final
combined-base gates remain pending. No #688 fix is included here. Term reads and v1's lazy seeding are left unchanged by this batch.
No real Telegram conversation, installed APK or native-gRPC concurrency race
ran. No schema, migration, Android, protobuf or production setting changed.
The project board's Done state remains unverified: the embedded browser again
failed to attach during the follow-up attempt.

## What the batch before added: homework writes retain the class they were read from

- #684, a child of #662: homework creation and v1/bot upserts retain their Class
  after lookup until the caller commits. A removed parent is refused before
  child DML, rather than escaping as a foreign-key error or being mistaken for
  HomeworkExists. Actual duplicate detection and savepoint recovery stay intact.
- The bot's homework service execution and audit staging run inside the same
  `gone.committed` boundary. An early stale failure rolls back, clears state,
  and returns before a success message, notification or expired-attribute read.
- Nine service/API/bot regressions were all seen red on the prior main source:
  **nine failed in 10.19 seconds**. Fixed focused runs passed all nine on
  PostgreSQL in **7.75 seconds** and SQLite in **58.19 seconds**. The affected
  PostgreSQL checks passed **47 in 15.64 seconds**.
- The existing SQLite Homework-deletion stager initially attempted its second
  writer after the Class identity UPDATE held the whole file: **one failed,
  46 passed in 175.57 seconds**. It now deletes the already-read child before
  that lock, keeping every refusal/audit/state assertion. The exact old test
  passed in **8.48 seconds**; all **47 affected checks passed in 157.09 seconds**.
- Independent review found no actionable production defect and passed **40
  focused SQLite checks in 225.06 seconds**. It separately inspected the stager
  adaptation and found no weakened assertion; no additional test ran for that
  follow-up. Ruff is clean; mypy passed **242 modules**.
- Full PostgreSQL on the combined parent-batch source: **3478 passed, seven
  skipped, 15 warnings in 293.38 seconds**; JUnit: **3485 tests, zero failures
  and errors**. The checked parent head and its merge have identical trees.
  Full SQLite: **3477 passed, eight skipped, 15 warnings in 1792.50 seconds**;
  JUnit: **3485 tests, zero failures and errors**, no diagnostic timeout.
  An earlier full PostgreSQL run on the pre-combination base passed 3462 cases,
  seven skipped, in 305.64 seconds; it is not the combined-base result.

### What remains open

#662 and #654 retain other parent-reference and unchanged-audit paths. Child
#686 of #654 now stages unchanged audited Homework and DayOverride retries whose
row was deleted after lookup: all six service/v1/bot cases failed on main in
10.92 seconds. Its original-checkout branch `server/unchanged-audit-races-654`
contains only regressions so far; the fix will build on this batch. No #686
fix is included here. V2's silent read-only updates remain unchanged.
No live Telegram conversation, installed APK or native-gRPC concurrency run
was performed. No schema, migration, Android, protobuf or production setting
changed. The public board's latest Done state remains unverified because the
embedded browser could not attach.

## What the batch before added: special-day writes retain their class and selected bells

- #682, a child of #662: the shared `put_day` keeps its Class and explicitly
  requested BellSchedule through commit. A class deleted after validation has
  the existing stale-write refusal; a deleted schedule has ScheduleNotInClass.
  No orphan mark or audit line is persisted and no foreign-key failure escapes.
- Bot kind, bell, note, deletion and period writes include service execution and
  audit in the existing `gone.committed` boundary. Stale refusals roll back and
  clear state before replying; a lost schedule keeps the existing Russian refusal.
- V2's unchanged update remains read-only and silent. The lower-level write only
  skips retention on an unchanged result when its caller promises not to stage
  an unchanged audit. V1 and bot callers retain the guard for their audit writes.
  The existing two SQLite no-op checks caught the first guard's extra UPDATEs;
  both passed after the adjustment (**two passed in 2.12 seconds**).
- Sixteen staged parent-loss cases cover the service, v1, REST, Connect and bot.
  The initial two service cases failed on the unguarded source (**two failed in
  10.68 seconds**). Affected PostgreSQL checks passed **329 in 37.24 seconds**
  before the no-op adjustment. Independent review found no actionable defect;
  its 16 SQLite race cases passed in **67.93 seconds**. It separately inspected
  the no-op adjustment without another test run.
- Full PostgreSQL: **3469 passed, seven skipped, 15 warnings in 264.11 seconds**.
  Full SQLite: **3468 passed, eight skipped, 15 warnings in 2049.36 seconds**.
  Both JUnit reports: **3476 tests, zero failures and errors**. Windows used four
  PostgreSQL workers and eight SQLite workers; no diagnostic timeout occurred.
  Ruff is clean; mypy passed **242 modules**.
- Post-merge follow-up ran all 16 parent regressions against the pre-fix
  `46f40dee` service and bot source: **16 failed in 14.33 seconds**. Both files
  were restored byte for byte, then **all 16 passed in 9.66 seconds**. The
  deployment and Git history were unchanged during that local reproduction.
- An earlier full PostgreSQL attempt passed 3466 cases and failed three CI-shell
  checks because PATH chose Windows' WSL launcher without /bin/bash. Its log is
  retained. Repeats use the installed Git Bash first and the prescribed bare
  pytest entry point. Interrupted preparatory runs are not counted as green.

### What remains open

#662 and #654 retain other parent-reference and unchanged-audit paths; neither
umbrella is closed by this bounded fix. Child issue #684 stages homework creation
losing its Class. Its nine service/API/bot cases all failed on main in 10.19
seconds, then passed on both databases. The separate managed-worktree branch
`server/homework-parent-races-662` passed 47 affected PostgreSQL checks and,
after adapting the old SQLite stager, 47 affected SQLite checks. Independent
review found no actionable defect. Its early full PostgreSQL run on the prior
base passed 3462 cases, seven skipped, in 305.64 seconds; the final combined-base
gates still remain. No #684 fix is included here. No live Telegram conversation, installed
APK or native-gRPC concurrency run was performed. No schema, migration, Android,
protobuf or production configuration changed. The public board's latest Done
state remains unverified because the embedded browser could not attach.

## What the batch before added: diary sessions avoid deprecated cookies and HTTP 422 aliases

- #391: Petersburg sends its validated session in a request-local Cookie header,
  without httpx's deprecated per-request cookies argument. The shared client
  keeps its empty jar; response-cookie rotation updates only the calling client.
  The existing request test now holds two families, a rotated follow-up request,
  a fresh login with no cookie, and an empty shared jar after all four calls.
- Nine API modules use HTTP_422_UNPROCESSABLE_CONTENT instead of Starlette's
  deprecated alias. The integer status, response details and API fields are unchanged.
- The existing pytest gate makes precisely these two warning families errors.
  Both behavior tests were seen red before the fix (**two failed in 7.65 seconds**).
  No warning is ignored and no dependency version or bound was changed. The
  dependency comments and bound test now describe the tested range, not a
  deprecated call the client no longer uses. docs/engineering.md records why.
- Affected diary, protocol-vector, requirements-mirror and v2 homework checks:
  **210 passed in 28.90 seconds** after local resource recovery. Earlier attempts
  failed inside pytest under the same memory pressure recorded by the prior batch;
  those attempts are not green results. Independent review found no actionable
  introduced defects and passed nine focused client checks in **3.29 seconds**.
  Ruff is clean; mypy passed **242 modules**.
- Full PostgreSQL: **3453 passed, seven skipped, 15 warnings in 275.49 seconds**;
  JUnit: **3460 tests, zero failures and errors**. The warnings fell from 551
  to 15 without changing the number of cases or suppressing warnings.
  3452 passed, eight skipped, 15 warnings in 1920.80 seconds; JUnit: 3460 tests, zero failures and errors
- Documentation/reference checks: **35 passed, two warnings in 111.51 seconds**.

### What remains open

#662 and #654 retain other parent-reference/no-op paths. Issue #682 tracks
special-day writes losing their class or selected bell schedule after validation.
Its separate `server/special-day-parent-races-662` branch in the original checkout
has staged the defect and passed 329 affected PostgreSQL checks; SQLite and
independent review are in progress. No #682 fix is included in this batch. Other deprecations remain
visible in the 15 warnings; this batch holds only the two families #391 names.
No live diary sign-in, real Telegram conversation, installed APK or native-gRPC
concurrency race ran. No schema, migration, contract, Android or production
configuration change is included. All diary requests used fake upstreams.

## What the batch before added: bell deletion rechecks protected references before cascading

- #678: deletion refreshes the class default and repeats the special-day usage
  count after acquiring the exclusive schedule lock. A reference committed
  after the early checks or while the lock waited now gets the existing refusal;
  neither the schedule nor its default/day reference is removed by SET NULL.
  The early checks remain for quick refusals; both passes call one helper.
- The bot rolls back both domain refusals before answering Telegram, releasing
  locks without reading expired ORM objects. Existing bot tests now capture IDs
  before the call and inspect persisted class/day references through a fresh session.
- Ten new regressions were red against the checked parent-lock base on PostgreSQL
  (**ten failed in 9.54 seconds**) and green after the fix (**ten passed in 9.62
  seconds**). They cover stale default ownership, a day added after the first
  count, bot transaction release before I/O, and unchanged v1, REST and Connect
  refusal shapes. The focused SQLite checks passed **19 tests in 12.00 seconds**.
- Independent read-only review found no actionable introduced defects and passed
  all ten new cases against its separate PostgreSQL database in **7.23 seconds**.
  Ruff is clean and mypy passed **242 modules**.
- Full PostgreSQL: **3453 passed, seven skipped, 551 warnings in 338.02 seconds**;
  JUnit: **3460 tests, zero failures and errors**. Earlier SQLite attempts hit
  internal pytest MemoryError/stack failures under local resource pressure;
  they are not green gates. A separate local smoke process was later observed
  consuming about 18 GB with a stack-page allocation error; dismissing its
  crash dialog released the memory before clean repeats.
  Final SQLite (Windows, four workers): **3452 passed, eight skipped, 551
  warnings in 2679.76 seconds (44 minutes, 39 seconds)**, exit code 0; JUnit:
  **3460 tests, zero failures and errors**, no diagnostic timeout.
  Updated-document checks passed **35 tests, two warnings in 114.32 seconds**.

### What remains open

#662 and #654 retain their other unproved parent-reference/no-op scope. The next
batch is #391, the deprecated per-request diary cookie and HTTP 422 constant.
Its separate managed-worktree branch `server/diary-deprecations-391` has an
uncommitted, independently reviewed fix and 210 affected checks passed; its
full gates and close-out remain pending. No #391 fix is included here.
No real Telegram conversation, installed APK or native-gRPC concurrent race ran.
No schema, migration, dependency, contract, Android or production configuration
change is included. PostgreSQL is an owned local throwaway test instance.

## What the batch before added: parent references survive their writes, and bell deletion locks before its children

- #657: timetable imports keep the class and expected default schedule until
  commit. A lost parent is refused through the v1/v2 stale-write boundary as
  `Unknown bell schedule`; no weekday or replacement schedule is persisted.
  Imports starting without a default protect the class before creating one.
- More of #662: bell-row replacement, default changes and creation, event
  creation, weekday paste/clear, the legacy bells form and the bot import
  confirmation guard their parents before child writes. Bot refusals cover the
  whole service call and commit, clear an open form and avoid expired ORM reads.
- PostgreSQL uses KEY SHARE for referenced identities, allowing unrelated
  metadata edits; SQLite's checked no-op UPDATE supplies its database write lock.
  Neither path catches unrelated IntegrityError failures.
- Independent review reproduced #677 in the unmerged first implementation:
  the editor held the parent while ORM deletion held children. Deletion now
  takes the exclusive schedule lock before ORM children, then refreshes the
  periods an editor may have replaced while the lock waited. An already-deleted
  target remains idempotent success without a duplicate audit row.
- The added cases were seen red before their corresponding fixes. Removing the
  PostgreSQL lock makes the two retained-parent tests red; removing the early
  class check makes four no-default imports red. The actual ORM overlap test
  also refuses SQLAlchemy warnings, holding the post-wait collection refresh.
  Targeted SQLite module: **93 passed, two PostgreSQL-only skips, two warnings
  in 24.38 seconds**. Targeted PostgreSQL module before the final collection
  refresh: **95 passed**, exposing the stale-child warning; the final affected
  PostgreSQL run passed **481 tests, 12 warnings in 33.39 seconds**.
- Re-review found no remaining actionable introduced defects and independently
  passed ten PostgreSQL lock/deletion checks in 7.44 seconds on its own database.
- The first full PostgreSQL run exposed #679: the WatchClass bulk-write AST
  guard demanded a notification for SQLite's locking-only identity UPDATE
  (**one failed, 3439 passed, seven skipped in 334.93 seconds**). The guard now
  exempts only directly executed, visible same-column assignments on known
  mapped models without automatic update columns. Unknown targets, additional
  changed values, deferred statements and execution parameters still require a
  touch. Independent review reproduced the execution-parameter bypass before
  it was closed and held by the same AST regression. Committed parent-lock
  tests also prove neither class nor schedule locks wake a watcher.
  Focused Watch module: **33 PostgreSQL tests passed in 15.78 seconds**;
  final SQLite AST/quiet-lock selection: **five passed in 24.30 seconds**.
  The first SQLite full run had the same single guard failure (**3438 passed,
  eight skipped, 551 warnings in 1426.91 seconds**). A final-source PostgreSQL
  attempt was interrupted when the owned local container exited with code 255:
  **3383 passed, seven skipped and 60 setup connection errors in 379.43 seconds**.
  Neither is a green gate. The container was restarted; the PostgreSQL repeat
  uses four workers to reduce the concurrent full runs' memory pressure.
  Final full runs:
  SQLite: **3442 passed, eight skipped, 551 warnings in 1521.58 seconds**
  (25 minutes, 21 seconds), exit code 0. JUnit: **3450 tests, zero failures
  and zero errors**; no diagnostic timeout.
  PostgreSQL: **3443 passed, seven skipped, 551 warnings in 317.79 seconds**
  (five minutes, 17 seconds), exit code 0. JUnit: **3450 tests, zero failures
  and zero errors**. The exact `pytest -q -n auto` command ran with
  `PYTEST_XDIST_AUTO_NUM_WORKERS=4`; no diagnostic timeout in this repeat.
  After the count and scope documentation updates, the CI-path, required-summary,
  schema-version, test-import and service-layer checks passed **35 tests, two
  warnings in 128.03 seconds**. Ruff is clean and mypy passed all **242 modules**.

### What remains open

#662 remains open for other class/bell parent references outside these named
paths; #654 still needs its remaining no-op and scope reconciliation. The existing
bell-deletion default/special-day prechecks retain their older concurrency limits,
now reproduced on `main` and tracked as #678 for the next batch.
No real Telegram conversation, installed APK or native-gRPC concurrency race was
exercised. No migration, schema, contract, dependency, Android or production
configuration change is included; the local throwaway PostgreSQL has fsync off,
which is only a test setting from docs/build.md.

## What the batch before added: class updates meet a deleted parent before their audit row

- The class-card part of #662 is fixed in shared `classes.set_field`,
  `set_timezone` and `set_join_mode`: the class UPDATE is flushed before the
  audit entry is staged. A deleted class raises the existing stale-row refusal
  rather than failing on the audit entry's foreign key. Plain fields and zones
  still check an unchanged value, because those operations still journal it.
- v1 and v2 keep their existing class-not-found answers. The bot's typed field,
  timezone picker and join switch guard the service and commit together through
  `gone.committed`; the typed form clears, callbacks answer, and no expired ORM
  instance is rendered after rollback. An unchanged join mode remains a no-op.
- Fifteen staged-deletion regressions extend `test_stale_writes.py`. The first
  nine failed on the original audit foreign key/INTERNAL answer. Six more,
  preserving an unchanged field or zone, failed on the initial flush-only fix.
  Affected PostgreSQL checks: **71 passed, four warnings in 44.87 seconds**.
  The expanded SQLite affected-module run passed **453 tests, 12 warnings in
  229.86 seconds**. Ruff and mypy (242 modules) passed. The full server gate
  completed: **3395 passed, six skipped, 551 warnings in 1505.61 seconds
  (25m05s)**, exit code 0; **3401 tests** collected, no diagnostic timeout.
- Independent read-only review found no actionable introduced defects.

### What remains open

#662 stays open for the bell-row/default and event-creation races. #657 is the
analogous timetable-import race, not fixed by reordering the class audit.
No broad IntegrityError mapping, schema, contract, Android, dependency or
production configuration change is included. No real Telegram interaction ran.

## What the batch before added: the bot answers stale writes, and renames and moves roll back as a whole

- Homework, subject details and colours, personal-task completion and reminders,
  term bounds and lesson edits now use `services/gone.committed`. If another
  writer deleted the row, the bot answers in the screen's existing missing-row
  terms, drops an open form, writes no audit or success notice and leaves the
  session usable by middleware. The staged races extend `test_stale_writes.py`.
- #673: a subject rename flushes the parent change before its timetable cascade.
  Otherwise the cascade writes a deleted subject id and raises on the foreign
  key before the stale update can be refused. The bot guards the service call
  as well as the commit. Runtime integrity errors are not caught wholesale.
- #674: moving a slot checks that both bulk-update halves matched rows. A
  disappearing moving slot or neighbour raises the existing stale-write shape;
  the caller rolls the movement back, leaves the survivor at its old number,
  adds no audit line and answers the press. Both cases were seen red first.
- Twelve new staged-deletion cases were seen red before their corresponding
  fixes. The first affected-module run passed 299 tests; ruff and mypy (242
  modules) passed. The completed full gate returned **3380 passed, six skipped,
  551 warnings in 1368.06 seconds (22m48s)**, exit code 0: **3386 tests**
  collected. The six skips require a running host; no timeout fired.

### What was deliberately left alone

No schema, contract, Android source, dependency or deployment configuration
changed. Existing API stale-row mappings from #654 were already present. The
bot's event creation and bell-row/default edits meet foreign keys instead, as
#662 describes; timetable import's analogous race is #657. The current bot has
no diary-correction form. These gaps do not become fixed by adding a broad
IntegrityError handler. The complete stale-write module also passed on a local
PostgreSQL 16 instance: **34 passed, two warnings in 12.33 seconds**. A real
Telegram conversation was not exercised.

### Previous batch: #649, its review correction and the main deployment

**PR #649 review preparation, 8 November 2026.** The dated state below is preserved as
the preceding batch's record; it is not a fresh reading of production or `main`. PR #649
was reviewed from head `abdda437`, on `agents/airbnb-practices`. It adds
`docs/engineering.md` and its three automation loops, the `android-tests` agent, the
`large-refactor` skill, compatibility and regression-holder sections in the PR template,
and the corresponding agent instructions and command permissions. Epic #626 and its
follow-ups are planning work, not implementations shipped by this PR.

The local review restores both APK assemblies to the new agent's completion gates and
marks #628, #632, #639 and #660's proposed checks as proposals in the engineering document.
The linked issues were read on 8 November: #630, #631, #633, #634 and #647 are closed;
#627–#629, #632, #635–#646, #648 and #659–#661 remain open. No follow-up is closed by
these documentation changes.

At the reviewed head, ruff passed and mypy checked 242 source files successfully. The
24 tests in `test_ci_paths.py`, `test_schema_version.py` and `test_ci_required.py` passed
with Git Bash first in the process PATH. The initial run had three failures because
Windows resolved `bash` to the WSL launcher and `/bin/bash` was absent. This is evidence
for those three failures only, not an explanation of the full-suite hang mentioned in
the PR description. The GitHub diagnostics returned no check runs or statuses for this
head; an empty result is not a green CI verdict. Android builds and external article claims are not certified by this review. No migration or
production operation was performed.

Full server verification on 8 November completed with Python 3.12.13 and Git Bash first
in PATH: `pytest -q -n auto -o faulthandler_timeout=60` returned 3368 passed, 6 skipped,
551 warnings in 1394.77 seconds (23m14s), exit code 0. The skipped tests require a running
host. No diagnostic timeout fired and the previous hang was not reproduced. Ruff passed;
mypy passed on 242 source files. The warnings were not treated as failures. Android and
Buf were not run because their inputs did not change. The complete server suite is now
verified locally; Linux CI and live-host verification remain separate checks.

The missing assemblies are tracked by #671, in milestone 13. These corrections are
included in PR #649 for review; this preparation does not certify
production. The previous 403 issue-creation limitation was resolved by selecting the
LumenPearson connection explicitly.

CI at `5b176bee` exposed #672: pytest's attribute-patch teardown deletes Starlette
State's dynamically stored flags. A sequential local run of health-tick, RPC and schema
tests reproduced all three failures (41 passed, three failed). The correction patches
the backing mapping for `v2_mounted` and `v2_services` in the health-tick and host tests,
so teardown restores their original values. Runtime code and the mounted-v2/warmup
assertions are unchanged. After correction, all 62 tests in the health-tick, host, RPC
and schema modules passed sequentially in 69.29 seconds; ruff and mypy also passed.
Both host jobs and Vercel passed at that head; Server and the
summary failed. This close-out is carried inside #649; its final CI and merge identity
are checked through GitHub, and the next batch records the merge SHA.

## What the batch before added: four bug fixes merged overnight (#650, #651, #653, #655), the host's keepalive (#400), and #625's merge

Written on 18 October 2026 and carried by this file's own pull request, from
`server/host-keepalive-400` to `main`, `Refs #273`, which holds #400's fix (`c5b989e`), the
merge of `main` at `ee1dce0` (`afe058d`) and this close-out. The batch began after #625's merge,
on the owner's word of 18 October, «Баги status:next», and ran through the night on their order,
«продолжай до утра, по крайней мере, пока машина не упадёт» («keep going till morning, at least
until the machine goes down»); the owner also allowed an automatic fix round on pull requests
(«можно»). Every fix is on the server; nothing under `android/`, `proto/` or
`server/migrations/` changed, so the schema stays at `0019`, `EXPECTED_REVISION` with it, and the
Android count stays at 1797.

- **Sub-project 4's pull request B is in `main`** (#625): merged at 22:41:34 UTC on 17 October as
  `81a6201`, pinned to head `2ba842e`, on milestone 11, closing #623 and #624. Its close-out rode
  in it and is «What the session before it added» below; `81a6201` is the SHA it left for this
  one to write.
- **An approval says the role the member holds after it, not the role asked for** (#650, `94d95f8`,
  from `server/approve-held-role-368`, closing #368): the bot's card and toast — «Роль не
  изменилась» when the approval changes nothing — v1's `role`, and the Telegram notice that the
  bot, v1 and v2 all send through `wording.approval_notice`; the journal line names the role asked
  for and the role granted apart. The bot's «✅ Одобрить» now goes through
  `services/manage/requests.approve`, as v1 and v2 already did.
- **«📱 Устройства» draws a button for every phone it lists** (#651, `472ae6d`, from
  `server/device-page-names-352`, closing #352): the owner's and the device's names are cut by
  their escaped length (`manage_render/_common.cut_escaped`, with `OWNER_NAME_MAX` and
  `DEVICE_NAME_MAX` both 50), so fifteen rows always fit; the worst case is 2742 characters of
  the page's 3900.
- **No cache may keep a secret or personal v2 answer, on any transport** (#653, `112982e`, from
  `server/connect-no-store-357`, closing #357 and #652): one table, `rpc/caching.py`'s
  `NEVER_STORED`, read by the REST transcoder and the Connect adapters alike, so a Connect answer,
  POST or GET, carries `Cache-Control: private, no-store` as its REST twin does, and gRPC-Web and
  native gRPC carry it as a header. The table holds every `DiaryService` answer and the three
  lists that name members, `ListClassDevices`, `ListAccessRequests` and `ListAuditEntries`, beside
  the class card, the calendar feed and the writes whose answer is a credential. #652 is what
  #653's security review found, and #653 fixed it before its merge.
- **A write whose row another writer deleted mid-write answers «not found», not a server error**
  (#655, `ee1dce0`, from `server/stale-write-not-found-384`, closing #384): v2 in `rpc/call.py`'s
  `invoke`, by its table `GONE`, as `RESOURCE_NOT_FOUND`; v1 in `api/routing.py`'s route class,
  which rolls back and answers `404` on the paths its own `GONE` names; and the bot through
  `services/gone.committed`, for substitutions, special days and «📆 Период», with two new
  sentences, `SUBSTITUTION_GONE` and `PERIOD_GONE`. Nothing is written in that case, and an upsert
  does not re-create the row: whoever deleted it meant it to be gone.
- **#654 is filed for the writes #655 did not reach** (opening above has the list): open, on
  milestone 11, `status:next`, on the board as Ready, P2, M, 5.
- **The host finds a vanished phone's `WatchClass` stream in tens of seconds** (#400, `c5b989e`,
  this file's pull request): `app.host.envoy_config` sets `connection_keepalive` on every HTTP
  connection manager it corrects, an interval of 30 s, the stream's own heartbeat, and a timeout
  of 10 s, so pyvoy's Envoy pings a quiet HTTP/2 connection instead of waiting about fifteen
  minutes for the kernel to give up on it. #395's guard, and the correction with it, now walk
  `default_filter_chain` as well as `filter_chains`. hypercorn, the fallback, has no such setting
  and keeps the gap; `docs/deploy.md` says so. Four new tests in `tests/test_host.py`.
- **This close-out**: 3366 server tests and 242 mypy modules in every place that carries them;
  `CLAUDE.md`'s `rpc/`, `services/` and `api/` bullets brought level with `rpc/caching.py`,
  `call.py`'s `GONE`, `services/gone.py` and the route class's `404`; and this file — this section
  on top, #625's batch second, the batch of 17 October moved to the top of `docs/history.md`, and
  the opening, the milestone table and sections 5 and 7 brought up to date.

### Gates

- **#650, #651, #653 and #655**: CI green on the exact head each was merged at, pinned with
  `--match-head-commit`. On #655's head the server job ran **3356 passed, 6 skipped**, which is
  **3362**.
- **This file's branch**, at `afe058d` with the documents edited: **3366** tests collected
  (`pytest --collect-only`), 3362 and #400's four, six of them skipped unless a host runs; the
  suite itself was not run for this close-out. **mypy**, no issues in **242** source files, two
  more than the 240 every document said, for `rpc/caching.py` and `services/gone.py`. **ruff**
  clean. From `server/`, `test_env_example.py`, `test_ci_paths.py` and `test_schema_version.py`,
  which read the documents, with `-p no:xdist`: **22 passed**, after this close-out was written.
  CI on this pull request's head is read before the merge.
- **Android**: nothing changed under `android/`, and nothing was run; the count stays **1797**.

### What was deliberately left alone

- **#654's writes.** #655 answers «not found» on the writes it names above; the rest are #654,
  open and `status:next`, so it is among the next bugs.
- **#270, the app matching English error text**: it belongs to sub-project 5, when the app moves
  to v2's `ErrorInfo.reason`.
- **#401, `watch.proto`'s comment on a newer stream ending the older one**: the fix needs
  `buf generate`, Buf 1.73.0 is not installed where this batch ran, and the generated code is never
  edited by hand. Fetching the binary waits on the owner (section 7).
- **#268 and #269 were not looked at**: whether either was left deliberately is to be read first.
- **hypercorn's gap** (#400): it has no keepalive setting, so `--server hypercorn` keeps finding a
  vanished stream only when the kernel does.
- **Pull request #649 and issues #626–#648**, another session's, not read.

### What nobody has verified in this batch

- **Nothing ran in Telegram or on a device**: the approval card and its toast, «📱 Устройства» at
  fifteen long names, and the «not found» answers of substitutions, special days and «📆 Период»
  have been seen by their tests only.
- **#655 ran on SQLite only**: the race against PostgreSQL's own `UPDATE` was not run.
- **#400 was measured on no live host**: the interval and timeout come from the heartbeat's
  cadence, not from a running deployment, because the host is deployed nowhere yet.
- **No test exercises gRPC-Web or native gRPC for #653's header**: Connect over HTTP is what the
  tests ask.
- **Nothing was deployed by hand**: Vercel deploys `main` itself, and neither the deployment's
  warmup nor which commit it serves was read for this batch.
- **CI on this pull request's head** had not been read when this was written.

### Left to the owner from this batch

**Let a session fetch Buf 1.73.0 for #401**, or run `buf generate` yourself (section 7). Optionally,
look at the approval card and «📱 Устройства» in a real chat, since nothing here has.

## What the batch before added: sub-project 4's second pull request, `ManagementViewModel` and `SettingsViewModel` split into collaborators

Merged as #625 (`81a6201`, at 22:41:34 UTC on 17 October 2026, already 18 October in Moscow),
pinned to head `2ba842e`, from
`android/decomposition-b`, on milestone 11, closing #623 and #624, with CI green on that head.
Written on 18 October 2026 and carried by #625 itself, `Refs #273`: the second of sub-project 4's
three pull requests, per `docs/specs/2026-10-05-android-decomposition-design.md`, with its plan
at `docs/specs/2026-10-18-android-decomposition-b-plan.md`. The branch was cut from `main` at
`1cc30fe`, #622's merge. It was built on the owner's word of 17 October 2026, «продолжай с PR B
подпроекта 4» («continue with sub-project 4's PR B»), which put it ahead of epic #438 (section
7). No revision goes with it: the schema stays at `0019`, `EXPECTED_REVISION` with it, and
nothing under `server/` changes. Every public name the screens call stays, so no screen changes.

- **The plan** (`5cab74d`): the second Android split, `ManagementViewModel` and
  `SettingsViewModel` into collaborators, written read-only against `1cc30fe`.
- **The plan, corrected after its independent review** (`65a1976`): nothing blocking, five
  things that would have misled whoever ran it, and nine of eleven smaller corrections; it
  records the owner's word on the order. The same review found what #623 says.
- **What the management sheets share is held before their work moves out of the view model**
  (`a2ba880`): `ManagementAcrossSheetsTest`, three tests — the page's one write at a time
  across sheets, the devices' switch read at the call, and a search still out when the view
  model is cleared not landing. Each was seen failing under a mutation of its own.
- **The management page's state types have a file of their own** (`3c3a0de`):
  `ManagementState.kt`, and `ManagementViewModel.kt` goes from 821 lines to 665.
- **The management page's sheets are seven classes over one plumbing, behind one-line
  delegates** (`3a8792c`): `ManagementPlumbing` holds the page's state and the four ways every
  sheet touches it, `read`, `write`, `finish` and `note`; `ClassCardActions`, `SubjectsActions`,
  `BellsActions`, `TimetableActions`, `DevicesActions`, `LogActions` and `RequestsActions` hold
  each sheet's work verbatim, over the view model's `viewModelScope`. The view model keeps its
  constructor, `init`, `recheckRole`, `consumeNotice`, `dismissWriteFailure` and the factory,
  and every other public method as a one-line delegate where it stood. The only widening is
  `state` and the plumbing's four functions, from private to members of an internal class.
- **Two of `:app`'s detekt baseline entries that no code matched any more are gone** (`eb005c3`,
  #624): `RegionStep`'s `MaxLineLength` and `AppCorrections.correctionOf`'s `ReturnCount`, both
  from the first baseline, `9181796`. The second mattered, because an entry is matched by its
  signature and would have forgiven a new `ReturnCount` in that function. `:app`'s baseline
  goes from 184 entries to 182, and the split's own entry did not move. The commit says
  «Closes #624», so #624 closes at this pull request's merge.
- **What the settings view model publishes and writes is held before it is split** (`2ab80b5`):
  `SettingsViewModelTest`, thirteen tests, where nothing had tested `SettingsViewModel` — the
  whole state it publishes while watched and nothing before, the message a failed sync and a
  refused bug report both write, the update check's switch read at the tap, the launch check's
  switch and its put-off tag, GitHub's account, sign-in and pull request, and the Telegram
  link's reset when the class changes, with an answer about the old class dropped. Four
  mutations each failed exactly the test named for it.
- **The settings page's state types have a file of their own** (`15edc9a`):
  `SettingsState.kt`, and `SettingsViewModel.kt` goes from 716 lines to 603.
- **The settings page's update check, GitHub work and Telegram link are classes of their own**
  (`4df9759`): `SettingsUpdates`, `SettingsGithub` and `SettingsDeviceLink`, over the view
  model's `viewModelScope`. The view model keeps both combines and both `stateIn`s, both `init`
  launches in their order, `message`, the sync, the setters and the calls that only forward to
  a repository; `SettingsGithub` is handed `message`, because the sync writes it too. The only
  widening is `releaseSheet`, `filingIssue` and `deviceLink`, from private to members of
  internal classes.
- **Why the settings collaborators are built where they are is said in words a reader can
  follow** (`8415fca`): comments only, from the whole-branch review — Kotlin initializes in
  textual order, so the three classes stand after `message` and before the combines that read
  them; `ManagementViewModel`'s header KDoc is rewrapped.
- **This close-out**: 1797 Android tests in the four places that carry the Android count, a
  row in `docs/architecture.md`'s test table for the two new test classes, `docs/build.md`'s
  baseline count at 491 after #624, and this file — this section on top, #622's batch second,
  the batch of 16 October moved to the top of `docs/history.md`, and the opening, the
  milestone table and sections 5 and 7 brought up to date.

### Gates

- **On `4df9759`, 18 October 2026**, every Gradle command with `--max-workers=2` and alone:
  - **`./gradlew test`**, `BUILD SUCCESSFUL` in 10s;
  - **each module's real test task forced** — `:core:model:test --rerun`, and
    `testDebugUnitTest --rerun` in `:core:data`, `:core:designsystem`, `:widget` and `:app` —
    `BUILD SUCCESSFUL` in 49s, all five executed. Counted from the JUnit XML: `:core:model` 125,
    `:core:data` 638, `:core:designsystem` 205, `:widget` 126, `:app` 703, **1797**, with no
    failure, error or skip: sixteen more than `main`'s 1781, three in
    `ManagementAcrossSheetsTest` and thirteen in `SettingsViewModelTest`;
  - **`assembleDebug`**, `BUILD SUCCESSFUL` in 14s, and **`assembleRelease`**, in 1m 48s;
  - **`detektBaseline`** for all five modules, no diff, so no other module holds a stale entry
    and #624 is whole with `:app`'s two; then **`detekt`**, `BUILD SUCCESSFUL`.
- **The two baseline readings in `:app`**: after `ManagementViewModel`'s split, two stale
  entries dropped (`eb005c3`) and the split's own entry unchanged; after `SettingsViewModel`'s
  split, no diff, so the plan's Task 8 committed nothing. The five baselines hold **491**
  entries, 493 less #624's two: `MagicNumber` 218, `ReturnCount` 80, `MaxLineLength` 64.
- **On `8415fca`**, comments only: `:app`'s tests and `:app:detekt` ran again, green, 703.
- **Server**: no code changed. From `server/`, `test_env_example.py`, `test_ci_paths.py` and
  `test_schema_version.py`, which read the documents, with `-p no:xdist`: **22 passed** before
  the documents were edited and again after this close-out was written, in a venv made with
  `uv`. CI on this pull request's head is read before the merge.

### What was deliberately left alone

- **Pull request C**: `OnboardingScreen`, with `OnboardingPromisesTest`'s path and anchor;
  `FloatingToolbar`'s split by concern; and `HomeShell`'s pure rules, with its body left
  inline. Section 7 has where it stands in the order.
- **What the classes do.** No class gets an interface, an injected dispatcher or a test seam of
  its own; each is reached through its view model, as the screens reach it.
- **`signInWithGithub`, `cancelGithubSignIn`, `signOutOfGithub`, `installedVersion` and
  `refreshNow` stay in `SettingsViewModel`.** The first four only forward to a repository, so
  moving them would add a second one-liner each and split nothing; `refreshNow` writes
  `refreshing`, which the view model's own combine reads, and `message`.
- **The view models' `TooManyFunctions` entries stay.** The public surface is the screens'
  contract, and a move keeps it.
- **What sub-project 5 rewrites**: the audit log's paging, the school search's transport and
  the failure classifiers, which `LogActions` and `ClassCardActions` carry verbatim.
- **A screen test over the real `SettingsViewModel`.** It would test the rows, not the split.

### Where it departs from its design and its plan

- **`message` is handed to one collaborator, `SettingsGithub`**, where the design said «both»:
  the sync writes it too, and the sync is not a collaborator.
- **`ManagementViewModel` got a test before its split too**, though the design asked for one
  only before `SettingsViewModel`'s.
- **The plan's Task 4 committed a baseline**, `eb005c3`, but for #624's two stale entries, not
  for the split; Task 8 committed nothing.
- **`loadDevices`' delegate is one statement over two lines**, wrapped where its signature was.
- **`3a8792c`'s body says 9 `plumbing.` references in the view model where there are 10**, 73
  in all; the commit is pushed and stays as written.
- **The settings test's commit was amended before it was pushed**, for a sentence about the
  fakes that was not accurate.

### What nobody has verified in this batch

- **No APK from `android/decomposition-b` was installed** on a device or an emulator.
- **No screen test composes a settings row over a real `SettingsViewModel`**: the rows' wiring
  to the delegates is held by the compile.
- **The scripts that moved the code in `3a8792c` and `4df9759`** were checked by the move
  checker and the counts; the plan's dry run of them was condensed.
- **Branches that moved verbatim with no test reaching them**: the launch check's once-a-day
  interval and its notification switch, the Telegram link's in-flight guard and its failure
  paths, and work still out in the update check or the Telegram link when the view model is
  cleared (`2ab80b5`'s «Not covered»).
- **CI on this pull request's head** had not been read when this was written.
- **The warmup was not read for this batch**: the last reading is 18:37 UTC on 17 October.

### Left to the owner from this batch

Nothing new. The merge of a session's own pull request now has an `autoMode.allow` rule in the
user settings (section 7).

## What the batch before added: thirteen documents corrected (#539), heavy effects off under battery saver (#609), the JVM tests' inputs declared (#610), the build's own repository and a line on the app's reports (#622), and 135 answers in Discussions

Merged as #622 (`1cc30fe`, 17 October 2026), from `android/report-target-469`, on milestone 12.
Written on 17 October 2026; #622 held #469's and #458's fixes and this close-out. No revision
goes with the batch: the schema stays at `0019`, and `EXPECTED_REVISION` with it.

- **The close-out of 16 October is in `main`** (#473): merged at 10:33:03 UTC as `a5fb054`,
  pinned to head `25adabf`, on milestone 11. It carried that batch's close-out and the refresh of
  the rest of this file — 75 audit changes, and a review's fix round. It named itself as the only
  thing open, and `a5fb054` is the SHA it left for this one to write.
- **Thirteen documents say what the code does** (#539): merged at 12:05:22 UTC as `79af3d0`,
  pinned to head `bd43d7c`, on milestone 11. It closed #459–#468, #470, #474 and #475, in a commit
  per issue but for #461 and #467, which share one:
  - `docs/deploy.md` tells a self-hoster that the release APK needs an `https://` address in
    front of compose, rather than the server's plain local one (#459);
  - the README sends a reader to the «APK» workflow on `main` rather than to CI artifacts (#460);
  - the documents say what the GitHub client id really switches off, and that both secrets
    `apk.yml` reads are set (#461, #467);
  - the issue forms and SECURITY.md name every provider the app ships (#462);
  - `CONTRIBUTING.md` and `CODEOWNERS` say production is at `0019`, `test_schema_version` now
    reads both, and `ci.yml`'s path filter gained them (#463);
  - `docs/deploy.md` names `SENTRY_DSN` and `GITHUB_READ_TOKEN` among the settings compose
    hands the server, and a new `test_compose` test holds the list (#464);
  - SECURITY.md describes the app's two network configurations and the debug key as they are
    (#465);
  - the README says that linking gives the app the account's role, not «makes it an editor»
    (#466);
  - `docs/deploy.md` says which unreadable `OWNER_IDS` stops a deployment and which passes in
    silence (#468);
  - Vercel is no longer called the free way to serve a class, and Hobby is described as
    non-commercial, with an allowance (#470);
  - the timetable cache's comments name `replaceWindow` where they named `replaceAll` (#474);
  - the `github-pr` skill's milestone table sends its reader to this file's for what each
    milestone holds (#475).

  The server's tests went from 3332 to 3333, the one new test being `test_compose`'s.
- **Every heavy effect is off under battery saver, and each settings row says what is drawn**
  (#609): merged at 12:15:53 UTC as `8abf45f`, pinned to head `6d69fc6`, on milestone 12, closing
  #476. `LocalPowerSaveMode` and `ProvidePowerSaveMode`, in `:core:designsystem`, are the one
  source, provided at the top of `MainActivity.setContent`. Under battery saver the ripple, all
  four motion-blur modifiers, the progressive blur and the theme reveal are off, a theme change
  is instant, and no stored setting is written. «Размытие при прокрутке», «Волна» and «Круговая
  смена темы» read off, cannot be pressed, and say «Выключено, пока включён режим
  энергосбережения». «Размытие под шторкой» is the deliberate deviation («What was deliberately
  left alone»). `:core:designsystem` gained `androidx.core.ktx` 1.19.1, the version the other
  modules already use. An independent review said «with fixes», and the fix round showed the
  edge lines only while the fade is on, tested every motion-blur overload, and made the receiver
  unexported and keyed on its context. Android's tests went from 1740 to 1762.
- **A JVM test runs again when a file it reads from the tree changes** (#610): merged at
  12:16:03 UTC as `b167b73`, pinned to head `0c62923`, on milestone 11, closing #427. Each
  module's `Test` tasks declare the files their tests read: `docs/legal`, `docs/app`, every
  module's `src`, `settings.gradle.kts` and the region catalog. The defect was reproduced first —
  on `a5fb054`, `:core:data:testDebugUnitTest` stayed UP-TO-DATE after a one-character edit of
  `privacy.en.md` — and after the fix the same edit re-runs the task, and Gradle names the
  changed input. `docs/build.md` gained «What the JVM tests read, Gradle watches». The count
  stayed 1740.
- **An APK talks to the GitHub repository its build names** (#622, #469). The repository comes
  from `LESSONS_BUILD_REPOSITORY`, checked as `owner/name` when the app is built and
  `lumenpearson/lessons` when it is empty, and every GitHub address is built from it: the issues,
  the releases the update check lists, the translation pull request, the raw docs and the
  developer mode's permission question. So a fork's APK updates from the fork and files its
  users' reports there. `docs/build.md` says what following a fork still leaves pointing
  upstream: the legal links, which are a setting of their own, the issue templates' links, and
  what a default branch other than `main` does to the guide and to a translation pull request.
- **The app's bug reports are marked by a line of their body, not a label** (#622, #458). The
  `from-app` label is gone: GitHub drops it for anybody without push access, and the browser
  path never sent one. Both paths end the body with «_Отправлено из приложения «Дневник»
  <version>_», and the reports are found with `"Отправлено из приложения «Дневник»" in:body`.
- **#622's branch** holds six commits: `9c09b0e` (#469), `00bda50` (#458), `13db276` (a test's
  line length, kept as a commit of its own because auto mode refused the force-push that would
  have folded it), `412bac3` (the security review's fixes), `b96cd08`, the merge of `main`, and
  `512d98c`, the counts. The first three added 17 Android tests to a base of 1740 — `:core:data`
  625 → 637, `:app` 668 → 673. An independent security review found nothing critical; it
  flagged a paragraph of `docs/architecture.md` that still had the developer mode asking about
  `lumenpearson/lessons` rather than the build's repository, tests to tighten, and the documents
  on what a fork still points upstream, and `412bac3` applies all of it.
- **135 questions are answered in Discussions, in fourteen topics** (between #477 and #620, in
  «❓ Q&A»). Each answer is marked as the answer and opens with a state line: «Applies to: any
  version», or «State: main at `a1135d5`, 16 October 2026 …» with what would change it. The
  index, #621, «FAQ: every answered question, by topic», is in «📣 Announcements». #456, #455,
  #453 and #621 are pinned, and there are 140 discussions in all. A workflow of 63 agents made
  them: six audience planners, a curator, a writer per topic, a fact-check against the code and a
  review of safety and padding per topic, and a finalizer. GitHub's secondary content limit
  («was submitted too quickly») stopped the publishing part-way, and it resumed without a
  duplicate.
- **Private vulnerability reporting is on** (#457), switched on by the owner's word on 17
  October and read back as `{"enabled":true}`; #457 is closed, and its paragraph of `HANDOVER.md`'s section 7
  went to `docs/history.md`, «Moved out of section 7 on 17 October 2026, after #457 closed».
- **#476 was filed, and #445 rewritten over it.** When the owner questioned #445's premise on 17
  October, the defect underneath was filed as #476, which #609 then closed, and #445 became «A
  feature, not a fix», built on #476 and naming the app's own rows — «Размытие под шторкой»,
  «Волна», «Размытие при прокрутке» and «Круговая смена темы», in «Настройки → Взаимодействие →
  Эффекты».
- **This file**: this section on top; the batch of 16 October second; sub-project 4's first pull
  request, #451, moved to the top of `docs/history.md`; the opening, the milestone table and
  sections 5, 6 and 7 brought up to date; and #445's old paragraph of section 7 moved to
  `docs/history.md`, «Moved out of section 7 on 17 October 2026, after #539, #609, #610 and
  #622».

### Gates

- **#539, at `bd43d7c`**: **ruff** clean, **mypy** clean, **`pytest -n 4`** 3327 passed and 6
  skipped, which is **3333**; **detekt** green; CI green, «Contract (Buf)» included.
- **#609, at `6d69fc6`**: **`./gradlew test --rerun`**, **`assembleDebug`**,
  **`assembleRelease`** and **`detekt`** green, with **1762** Android tests; CI green, with
  «Contract (Buf)» skipped by its path filter.
- **#610, at `0c62923`**: the before and after of the edit above, and **1740** tests, unchanged;
  CI green, with «Contract (Buf)» skipped.
- **#473, at `25adabf`**: CI green, with «Android» and «Contract (Buf)» skipped.
- **#622**: **1781** Android tests — `:core:model` 125, `:core:data` 638, `:core:designsystem`
  205, `:widget` 126, `:app` 687 — recounted from the JUnit XML on the branch merged with `main`,
  19 more than `main`'s 1762. The counts read **3333** and **1781** in all seven places the
  `handover` skill names. From `server/`, `test_ci_paths.py`, `test_env_example.py` and
  `test_schema_version.py`, which read the documents, with `-p no:xdist`: **22 passed**, after
  #622's close-out was written. GitHub's checks on #622's merge, `1cc30fe`, read success, with
  «Contract (Buf)» skipped by its path filter, and its commit status «Vercel: success».

### What was deliberately left alone

- **«Размытие под шторкой» stays pressable under battery saver** (#609). Its switch also draws
  the edge wash (`showGradientOverlay = edgeBlur`), which goes on drawing, so it keeps its stored
  value; while it is on it explains the missing blur, under battery saver and on Samsung's
  Android 15 and earlier, and while it is off it promises nothing. The reasoning is in a comment
  on #476, and confirming it is the owner's (`HANDOVER.md`'s section 7).
- **#445 is not built.** Its category, «Энергосбережение», waits for the owner's wording.
- **#471 is open.** The deployment guide and the README still describe one deployment as the
  project's own; #539 took the thirteen defects and not this chore.
- **The FAQ's state lines were not rewritten** after #539, #609, #610 and #622 made some of the
  answers out of date; the index says what a state line means (`HANDOVER.md`'s section 5).
- **What a fork's build still points upstream** after #622 — the legal links, the issue
  templates' links, and the guide's branch, which is still `main` — is documented in
  `docs/build.md`, not changed.
- **`pending/recovered-designs`**, still neither merged nor deleted, for the reasons the batch
  of 16 October gives, in `docs/history.md` now.

### What nobody has verified in this batch

- **Nothing in #609, #610 or #622 ran on a device or an emulator.** `HANDOVER.md`'s section 5 lists what each
  leaves unseen.
- **#610 was seen re-running a task locally**, not in a CI log.
- **The FAQ answers describe `main` at `a1135d5`**, and some are already out of date: the
  battery-saver behaviour and the Hobby wording in the hosting answers, for two.
- **Which commit is served by the deployment this repository's maintainer runs for testing** was
  not read: its warmup answered `ok` with schema `0019` at 18:37 UTC on 17 October.

### Left to the owner from this batch

Three paragraphs of `HANDOVER.md`'s section 7 as this batch wrote them: **confirm or reject #609's deviation**, «Размытие под шторкой»
pressable under battery saver; **let a session merge its own pull requests in auto mode**, with
the `autoMode.allow` snippet you were given, since the classifier refused the session's own edit
of the settings; and **delete the three leftover worktree folders**, `lessons-476`,
`lessons-427` and `lessons-deps`. #445's wording stays yours, as before.

## What the batch before added: #451 merged, five dependency bumps in #452, the branches pruned, Discussions opened and pointed at (#472), fifteen issues filed, and this file brought up to date

Written on 16 October 2026 and carried by #473, a draft from `docs/handover-2026-10-16` to
`main` on milestone 11, which holds this close-out and the refresh of the rest of this file and
nothing else. No revision goes with the batch: the schema stays at `0019`, and
`EXPECTED_REVISION` with it.

- **Sub-project 4's pull request A is in `main`** (#451): merged at 17:32:10 UTC as `8564b09`,
  pinned to head `17f69ec`, and GitHub's commit status read «Vercel: success» on the merge. Its
  own close-out rode in it and is in `docs/history.md` now, «What the batch before added:
  sub-project 4's first pull request…».
- **The five dependabot pull requests went in as one, #452**, merged at 19:46:14 UTC as
  `2d6fb4f`, pinned to head `4fd8b75`, on milestone 7. Its branch, `deps/2026-10-16`, merged
  dependabot's own five branches, and GitHub then closed #446–#450 as merged by itself:
  - #450, the Gradle wrapper 9.8.0 → 9.8.1, the jar and the distribution URL;
  - #449, Kotlin 2.4.20 → 2.4.21; KSP 2.3.12 is versioned on its own and did not move;
  - #446, SQLAlchemy ≥ 2.1.4, #447, asyncpg 0.32.0, and #448, FastAPI 0.143.0, each in
    `requirements.in` and the lock as dependabot wrote them.

  The merge of #447's branch, asyncpg's, conflicted with the merge of #446's, SQLAlchemy's,
  just before it, on neighbouring lines of `requirements.in`, and the resolution kept both
  floors.
- **`server/pyproject.toml` carries the same three floors** (`4fd8b75`). Dependabot never
  touches that file, so all three server pull requests had been red on
  `test_requirements_mirror`, which the old file reproduced locally as 1 failed, 7 passed. The
  commit changes no lock, and the host lock pins none of the three.
- **The merged branches are gone, and the unmerged ones were kept for a reason.** The owner
  asked for the merged branches deleted and the finished ones merged. 44 remote branches were
  deleted, each only after `git merge-base --is-ancestor` showed its head in `origin/main`, so
  every commit stays reachable from `main`, and the local merged branches went with them. Kept:
  `main`; `dev`, which the `github-pr` skill names; and `pending/recovered-designs`, neither
  merged nor deleted («What was deliberately left alone»). `deps/2026-10-16` and
  `docs/discussions-and-closeout` were deleted after their merges, and dependabot's five were
  gone by 20:46 UTC, so the remote holds `main`, `dev`, `pending/recovered-designs` and
  `docs/handover-2026-10-16` (#473). `delete_branch_on_merge` is still `false` on the
  repository.
- **Discussions are open, with three categories and four posts**, set up and filled «без
  воды», as the owner asked:
  - «📣 Announcements», an announcement category: «Releases and news from maintainers. What a
    server must do on an upgrade is in the release notes and docs/deploy.md.»;
  - «💡 Ideas», open-ended: «An idea not yet ready for the Proposal issue form. Once it can fill
    that form, it becomes an issue.»;
  - «❓ Q&A», answerable: «Vulnerabilities: SECURITY.md, never here. Bugs: issues. Ask here
    about using the app, keeping a class, building the APK or running a server.»

  General, Polls and Show and tell were deleted: they were empty, and there is no traffic yet.
  Categories are edited in the web UI alone, because there is no API for them; the posts went
  through GraphQL's `createDiscussion`; and pinning is the UI's alone. The posts are #456,
  «Start here: what goes where», and #455, «Status on 16 October 2026: nothing released yet»,
  both in Announcements and pinned; #453, «How do I run my own server?», in Q&A, pinned and
  answered; and #454, «How does a family connect the app to a class?», in Q&A, answered. They
  are in English, drafted from facts four readers gathered, then each fact-checked, cut for
  length and checked for public safety: no operator named, no secret, and vulnerabilities sent
  to SECURITY.md. **#455 is dated** and describes `main` at `8564b09`: when the README's
  «Honest status» moves, the post is replaced rather than left to drift.
- **Questions and ideas are pointed at Discussions from every page a reader asks from**
  (#472), merged at 20:23:57 UTC as `a1135d5`, pinned to head `5bb5e17`, on milestone 12, and
  GitHub's commit status read «Vercel: success» on the merge. The issue chooser has contact
  links for Q&A and Ideas; the README's «Documentation», `CONTRIBUTING.md` and
  `docs/guide.md`'s «If something is wrong» each have a paragraph, and `docs/README.md`'s
  «Where to start» a row; and a new form, `.github/DISCUSSION_TEMPLATE/q-a.yml`, asks who is
  asking, the question and the version, with two required checkboxes: no class data, and no
  secret.
- **Fifteen issues found while the Discussions were drafted are filed, #457–#471**: thirteen
  defects and two chores, #460 and #471. Each was
  checked by an independent agent against `main` at `8564b09`, none is a duplicate, and all are
  on board 6 with Status, Priority, Size, Estimate and a start date of 16 October 2026. All are
  P2 but #457 and #469, which are P1. Ten are on milestone 12:
  - #457: the only private channel for vulnerability and conduct reports is a security-advisory
    form, switched off for everyone outside the repository; closed on 17 October, when it was
    switched on;
  - #458: bug reports sent from the app arrive with no label at all, because GitHub drops
    `from-app` for anyone without push access and the browser path never sends one;
  - #459: `docs/deploy.md`'s Option 2 says phones can reach the server at its plain local
    address, which the release APK refuses;
  - #460: the README sends readers to CI artifacts for the APK without saying that they expire
    after a day and that no debug-signed build updates another;
  - #462: the issue forms and the security policy name only the Petersburg diary, not «Сетевой
    город» or the school directory;
  - #465: SECURITY.md says the app allows plain HTTP to every host, though since #202 the
    release build refuses cleartext except to localhost, and that the debug key is the same for
    everybody, though `apk.yml` makes a new one per build;
  - #467: the documents and the APK run summary say a build without «Войти через GitHub» cannot
    file a bug report, while «Открыть issue на GitHub» works in every build;
  - #469: an APK built from a fork offers this repository's releases as its updates, and files
    its users' bug reports in this repository's tracker;
  - #470: `docs/deploy.md` presents Vercel's Hobby plan as the free way to serve a class, without
    saying that Hobby is for personal, non-commercial use or that its allowance runs out;
  - #471: the deployment guide and the README describe one deployment as the project's own —
    its proxy provider, its cron job, its Sentry and its Vercel accounts.

  Five are on milestone 11:
  - #461: the README and this file say «Войти через GitHub» and «Отправить письмом» are in no
    build, though both secrets `apk.yml` reads have been registered; #473 corrects this file's
    half, in sections 5 and 7, and the README's is still open;
  - #463: `CONTRIBUTING.md` says production is at revision `0017` and `CODEOWNERS` says `0013`,
    while the head is `0019`, and the head-revision test reads neither file;
  - #464: `docs/deploy.md`'s list of the settings compose forwards leaves out `SENTRY_DSN` and
    `GITHUB_READ_TOKEN`;
  - #466: the README says that linking a phone to Telegram makes the app an editor, but the app
    has no way to add homework, substitutions or events;
  - #468: `docs/deploy.md` says an `OWNER_IDS` that reads as no id is announced nowhere, but
    Vercel and the host target refuse to start on it.
- **This file is brought up to date in a pull request of its own, #473**, which the owner asked
  for once #472 had merged: the close-out of this batch, and a refresh of every current-state
  claim in the file. Before it was written, thirteen auditors checked 654 claims in this file
  against `main` and GitHub, and a skeptic per chunk challenged each proposed change: 75 changes
  were confirmed and one reached no verdict. The 75 are applied — two by their stated intent, because
  their replacement text had been copied from the change beside them, and two reconciled with
  what GitHub said on a re-read («What nobody has verified in this batch») — and the one
  without a verdict is not. One fact the audit corrected in `HANDOVER.md`'s section 7, that no route in `docs/diaries/` had
  been seen answering, stood in its section 5 too and is corrected there as well. #428's section
  moved to `docs/history.md`, and two paragraphs to its new parts «Moved out of section 5 on 16
  October 2026, after #451, #452 and #472» and «Moved out of section 7 on 16 October 2026,
  after #451, #452 and #472».

### Gates

- **#452, at `4fd8b75`**, in that worktree's own venv installed from the lock (FastAPI 0.143.0,
  SQLAlchemy 2.1.4, asyncpg 0.32.0): **ruff** clean; **mypy**, no issues in **240** source
  files; **`pytest -q -n auto`**, **3326 passed, 6 skipped**, which is **3332**. Android, with
  `--max-workers=2` and one task at a time: **`./gradlew test --rerun`**, `:core:model` 125,
  `:core:data` 625, `:core:designsystem` 196, `:widget` 126, `:app` 668, **1740**, no failure;
  **`assembleDebug`**, **`assembleRelease`** and **`detekt`**, each `BUILD SUCCESSFUL`. CI on
  `4fd8b75` was green, with «Contract (Buf)» skipped by its path filter.
- **#472, at `5bb5e17`**: CI green, with «Android» and «Contract (Buf)» skipped by their path
  filters.
- **#473**: from `server/`, `test_ci_paths.py`, `test_env_example.py` and
  `test_schema_version.py`, which read the documents, with `-p no:xdist`: **22 passed**, after
  the documents were written. CI's server job runs the whole suite on the push, because
  `docs/*.md` is in its path filter.
- **The counts did not move**: 3332 on the server and 1740 on Android, in the seven places the
  `handover` skill names, all of which already said so.

### What was deliberately left alone

- **`pending/recovered-designs`, neither merged nor deleted.** One reviewer and two independent
  skeptics judged it. It holds one commit, `3c60612` of 8 October, with three files under
  `docs/specs/pending/` and no pull request, and it is the only copy of two documents: the
  design for signing in on the diary's own side, which #434 points at and whose sections 1–5
  the owner approved on 5 October, its written text waiting for the owner's review; and the
  notes on the languages of Russia. Merging it would publish an unreviewed design in
  `docs/specs/` as if agreed, and a Russian working note in `docs/`; deleting it would lose
  both. Two things in it are to reconcile when it is picked up, though a trial merge is free
  of conflicts: whether its new `SIGN_IN_METHOD_PROVIDER_PAGE = 3`, the next free value, is
  needed beside `SIGN_IN_METHOD_SESSION_ADOPT = 2` (`proto/lessons/v2/diary.proto:208`), which
  already names a session the phone opened elsewhere; and its milestone, v0.9.0, against
  #434's, v1.0.0.
- **`delete_branch_on_merge`**, still `false`: nobody changed it, so a merged branch stays until
  somebody deletes it.
- **`docs/app/`, the in-app guide**, which #472 did not touch: a change there needs Russian and
  English text and a manifest bump.
- **The fifteen issues**, filed and not fixed. #473 corrects only what #461 says of this file.
- **The change that reached no verdict**: `HANDOVER.md`'s section 6's sentence that rewriting the history would move «the
  release tags» was challenged and reached no verdict, so it stands as written.
- **What the audit found stale outside this file**: the `github-pr` skill's copy of the
  milestone table, which stops far short of the one under `HANDOVER.md`'s «The milestones», and the KDoc in
  `SchoolDayWithDetails.kt` and `TimetableRepositoryImpl.kt` that still names `replaceAll`.
  #473 edits `HANDOVER.md` and `docs/history.md` alone, so both are filed instead: #475 for
  the skill's table and #474 for the KDoc, on milestone 11.

### What nobody has verified in this batch

- **FastAPI 0.143.0, SQLAlchemy 2.1.4 and asyncpg 0.32.0 have not met PostgreSQL**: CI and the
  local run are SQLite, and #411's PostgreSQL run was not repeated.
- **No APK from #452 has been installed** on a device or an emulator.
- **The Q&A form has not been seen rendered.** GitHub reads `q-a.yml` from `main`, so it applies
  only from #472's merge on.
- **Which commit is served by the deployment this repository's maintainer runs for testing**
  was not read: its warmup answered at 20:46 UTC, after the commit status of `a1135d5` read
  «Vercel: success».
- **The audit's changes rest on its auditors' and skeptics' reads** of `main` and GitHub on 16
  October. This session read again the three merges and their commit statuses, the remote
  branches, the fifteen issues, milestone 7, the «APK» runs, the private-reporting setting and
  the warmup, and nothing else of the 654 claims. Those reads changed two of the audit's
  texts: the «APK» workflow lists no run after 1 October, so run #41, which the gate of 10–11
  October installed on the emulator, can no longer be read, and «no APK from Actions holds the
  developer mode» is said of the runs of `main` only.

### Left to the owner from this batch

Two paragraphs of `HANDOVER.md`'s section 7 as this batch wrote them: **switch on private vulnerability
reporting (#457)**, which was off when read at 20:46 UTC on 16 October, and was switched on by
the owner's word on 17 October — it reads `{"enabled":true}`, #457 is closed, and the paragraph
is in `docs/history.md`, «Moved out of section 7 on 17 October 2026, after #457 closed»; and
**review the diary sign-in design on `pending/recovered-designs`** before #434 is built.

## What the batch before added: sub-project 4's first pull request, `LessonsPreferences` and `GithubRepositoryImpl` split, and the two-worker cap

Merged as #451 (`8564b09`, 16 October 2026), from `android/decomposition-a`, on milestone 11,
`Refs #273`; it closes no issue. The branch was cut from `main` at `6354c3d`, the merge of #422, and
merged `main` once, at `014b1c0`, as `0a8662d`, without a conflict. It carries the plan, one
commit per task, a fix to four comments and this close-out. Written on 11 October 2026. No
revision goes with it: the schema stays at `0019`, and nothing under `server/` changes.

The design is `docs/specs/2026-10-05-android-decomposition-design.md`, approved on 5 October;
the plan is `docs/specs/2026-10-11-android-decomposition-a-plan.md`, twelve tasks, each built
and reviewed before the next. Every move is verbatim but for the lines the plan names, and a
line-by-line move check, a tool outside the repository, held each commit to that. What a move
widened from `private` to `internal` is the plan's «What is widened» table and nothing else.

- **The plan** (`f431817`): pull request A in the design's order (decision 8), the two
  characterization tests before the moves, and every count in it a grep's.
- **Every Gradle run on the maintainer's machine carries `--max-workers=2`, and runs alone**
  (`1d6dee5`; `docs/build.md`, «Two workers, on the maintainer's machine»). Fewer tasks at once
  is fewer simultaneous peaks on a machine with faulty memory; it caps no memory. It goes on the
  command line, by the owner's answer of 5 October (#306, question 1): `android/gradle.properties`
  is CI's too, and `~/.gradle/gradle.properties` holds the signing passwords.
- **Every setting's round trip is held before its two halves move** (`0332bb0`).
  `SettingsRoundTripTest` writes a value that differs from the defaults in every field, reads it
  back through a second store over the same file, and holds by reflection that the value really
  does differ everywhere, so a field added to `AppSettings` or `AlertPreferences` without a key
  fails; an empty file reads as `AppSettings()`. Seen failing with one key's write removed. It
  goes through the store's internal constructor, which has been the seam since #201, so
  `AppSettingsTest`'s note that there was none is corrected.
- **The bundle tags, the schedule's fingerprint and the remembered roles are held before they
  move** (`3ad874a`). `BundleTagsAndRolesTest`: a tag read back under its own signature only;
  class 1's sweep sparing classes 12 and 100; a sweep outside a set sparing the set, the
  fingerprint and the roles; the fingerprint forgotten on a switch of class; and a role kept per
  class, forgotten with `null`, and gone at a sign-out while the tags stay. Seen failing with the
  trailing separator removed. The tag sweep `docs/history.md` records as written and never run
  has run now.
- **The shell's and the diary's keys have files of their own** (`d687cc9`): `ShellKeys.kt` and
  `DiaryKeys.kt`, verbatim, beside the code that reads them. Nothing was widened.
- **The settings', the roles' and the tags' keys are `PreferenceKeys`** (`f96991f`), an
  `internal object` shaped like `MembershipKeys`: the 62 members of the class's private
  companion, verbatim, and its 130 references to them, on 129 lines, qualified and nothing else.
  `rememberRole`'s line, which the qualifier took to 131 characters, names the key once in a
  local rather than joining the baseline.
- **The settings' two halves sit side by side in `SettingsCodec`** (`0546a05`): `toSettings`,
  and `putSettings`, the write half of `updateSettings` with its 56 key writes. `updateSettings`
  keeps the transaction and the read-modify-write, and calls the pair.
- **The bundle tags and the fingerprint have a class of their own over the store** (`5bb5e30`):
  `BundleTags`, the seven calls the sync makes, verbatim but for `store.`. It writes through
  `LessonsPreferences.write`, so every write still refreshes the credentials; `write` and the
  `preferences` flow become internal while `dataStore` stays private, and
  `removeKeysStartingWith` becomes a top-level internal function. `LessonsPreferences` keeps the
  seven as one-line delegates, so `LessonsContainer` and `SchoolAlerts` change nothing.
- **`LessonsPreferences`' detekt findings moved with their code** (`8c2493d`):
  `:core:data:detektBaseline` alone, read line by line. Six entries went and six came back under
  the same rule for the same code — `updateSettings`' `LongMethod` is `putSettings`' now — and
  the module's file holds 201, as before.
- **`GithubRepositoryImpl` is four classes** (`284538d`): `GithubDeviceFlow` (the client id, the
  state flow, the lock, the polling job and the login requests, with `pollUntilDecided`,
  `PollOutcome` and `PollVerdict` beside it), `GithubPullRequests`, `GithubIssues` and
  `GithubPermissions`. They share `GithubPreferences`, which holds no token in memory, and one
  lazy user agent; `TAG`, `HTTP_CREATED` and `HTTP_UNAUTHORISED` are internal and top-level,
  because four files read them. The repository builds the four and delegates, and `signOut`
  still cancels the flow, then clears.
- **Its detekt findings moved with it** (`d4aa77a`): 201 entries become 202. Seven moved; the
  one `TooGenericExceptionCaught` for `Throwable` became three, one per class its three catch
  sites went to; the eighth, `TooGenericExceptionCaught …$failure: Exception`, stayed in
  `GithubRepositoryImpl.kt` with `signOut`; and the repository's `TooManyFunctions` is gone, as
  the design expected, since it keeps six functions.
- **The comments say which collaborator reads the token and which forgets it on a `401`**
  (`ce03781`), from Task 9's review: the device flow writes the token and never reads or clears
  it, and the pull requests read it once and clear it only on a `401` that `get` receives. Four
  KDoc sentences, and no line of code.
- **The counts, the documents and this close-out** (this commit): 1740 Android tests in the four
  places that carry the Android count, a row in `docs/architecture.md`'s test table for the two
  new tests, `docs/build.md`'s baseline totals recounted from the five files, and the programme
  design's line on the workers cap pointed at `docs/build.md`.

### Gates

On the merged tree at `ce03781`, from `android/`, each alone and in that order, with
`--max-workers=2`:

- **`./gradlew test --rerun`**: `BUILD SUCCESSFUL in 1m 21s`. `--rerun` reaches only the task it
  follows, and in an Android module `test` is the aggregate, so
  `:core:designsystem:testDebugUnitTest`, whose inputs had not changed, still came `FROM-CACHE`;
  it was run again alone with `--rerun`, `BUILD SUCCESSFUL in 21s`. Counted from the JUnit
  reports: `:core:model` 125, `:core:data` 625, `:core:designsystem` 196, `:widget` 126, `:app`
  668, **1740**, every failure and error 0. That is ten more than 1730, all in `:core:data`:
  five in `SettingsRoundTripTest` and five in `BundleTagsAndRolesTest`. The legal parity
  tests ran in it on edition 5 (`LegalDocumentsTest` 11, `LegalLinksTest` 10).
- **`./gradlew assembleDebug`**: `BUILD SUCCESSFUL in 16s`.
- **`./gradlew assembleRelease`**: `BUILD SUCCESSFUL in 1m 56s`, R8 and resource shrinking
  included, signed with the debug key because no release key is configured on that machine.
- **`./gradlew detekt`**: `BUILD SUCCESSFUL in 8s`, all five modules, nothing beyond their
  baselines.
- **What the branch touched under `android/`**: the eleven Kotlin files under `datastore/` and
  `github/` (two modified, nine created), `SettingsRoundTripTest.kt`, `BundleTagsAndRolesTest.kt`
  and `AppSettingsTest.kt`, and `android/core/data/detekt-baseline.xml`, the only baseline.
- **The baselines**: 493 entries across the five files, one more than 492 — `:core:data` 202,
  `:app` 184, `:core:designsystem` 73, `:widget` 21, `:core:model` 13 — most of them `MagicNumber`
  (218), `ReturnCount` (81) and `MaxLineLength` (65). `docs/build.md`, «detekt», says so.
- **No document names a moved declaration where it no longer is**: the plan's `git grep` over
  everything but `docs/history.md` and `docs/specs/` printed nothing.
- **The server**: no code changed. `test_env_example.py`, `test_ci_paths.py` and
  `test_schema_version.py`, which read the documents, **22 passed** with `-p no:xdist`, after
  the documents were written. CI's server job runs the whole suite, because `docs/*.md` and
  `.claude/*.md` are in its path filter.
- **CI on the head** is read before the merge.

### What was deliberately left alone

- **Pull request B**: `ManagementViewModel` (its state types, then per-sheet collaborators over
  shared plumbing) and `SettingsViewModel` (its characterization test, then its collaborators;
  decision 5).
- **Pull request C**: `OnboardingScreen`, one file per step, with `OnboardingPromisesTest`'s path
  and anchor (decision 3); `FloatingToolbar`'s split by concern; and `HomeShell`'s pure rules,
  with the body left inline (decision 4).
- **What sub-project 5 rewrites**: the network layer — the Retrofit interfaces, the v1 DTOs, the
  failure classifiers — and the container's bindings. Nothing here splits or touches them, and
  `GithubApi.kt` and `GithubDtos.kt` stay as they are.
- **A seam for the GitHub client.** Making `GithubApi.client` or `API_BASE` injectable, so that a
  mock server could reach the four classes, is a change rather than a move, and belongs to a pull
  request of its own if anybody wants it.
- **detekt with type resolution**, and the 93 rules it would switch on (`docs/build.md`,
  «detekt»).
- **The cap anywhere but the command line**: neither `android/gradle.properties`, which CI
  reads, nor `~/.gradle/gradle.properties`, which no agent opens.
- **`docs/history.md`'s note** that the tag sweep was written and not run. It is a record of its
  time; `BundleTagsAndRolesTest` is what answers it now.
- **Feature Gradle modules and the package cycles**, which the programme rejected for this
  sub-project.
- **`repositoryPermissions`' own KDoc**, moved verbatim, which still says a `401` forgets the
  token «as every other call does». It is older than the split, and `ce03781` corrected only the
  four sentences the split wrote.
- **«Twelve» «Сетевой город» regions through the proxy**, in `CLAUDE.md`, `docs/deploy.md`,
  three lines of `HANDOVER.md`'s sections 5 and 7, and two test comments: the regions served are eleven,
  since twelve hosts are marked `via_proxy` and Altai's takes no password. #451 touches none of
  those lines; a documents pass does.

### What nobody has verified in this batch

- **No test reaches the four GitHub classes.** Their check was the compile, `DeviceFlowPollTest`,
  the move check and review.
- **No APK from this branch was installed** on a device or an emulator.
- **What the workers cap saves is unmeasured.**

### After #428's merge: the merge, the required check, production, #430, and the owner's order

None of this is code in #451, and a close-out never gets a close-out of its own,
so it is written here. The source is the controller's notes of 11 October 2026 and GitHub,
read the same day.

- **#428 merged by the session** at 15:10:44 UTC on 11 October 2026 as `f26fdb7`, after the five
  checks on head `6c47cb8`: eight check runs, the new «CI» among them, and the Vercel status, all
  success; mergeable `CLEAN`; milestone 11; the only comment the Vercel bot's. It closed #423,
  #424 and #425. Its review, by opus, came back «with fixes»; the fix round, `6c47cb8`, made the
  close-out true at the merge — #427, #429, #430, and CI's cached legal tests — and the re-review
  found all of it addressed. Its close-out named itself as the only thing open; this is the SHA
  it left for the next one.
- **«CI»'s first real runs were green**: `gates: success success success success success`, on
  run 38148509706 and on `6c47cb8`'s run. It has not yet met a pull request where «Host» is
  skipped, which needs one that changes only `android/`.
- **`main` requires «CI»**: ruleset 24883111, «main: «CI» must pass», created by the session
  right after the merge with the owner's permission («попытайся сделать сам», 11 October).
  Enforcement is active, on the default branch; it requires the check «CI» from GitHub Actions
  (integration 15368, which posted «CI» on `6c47cb8`); the repository admin role may bypass it,
  always; and strict mode is off, so a branch need not be up to date with `main`.
- **Production deployed `f26fdb7`: READY**, read from Vercel shortly after 15:11 UTC.
  `/api/v1/warmup` answered `ok`, schema `0019`, `"v2": true`.
- **The board**: #423, #424, #425 and #428 are Done, and the three issues are labelled
  `status:done`.
- **#430 merged after #428**, as `014b1c0`, from the owner's account at 15:32 UTC on 11
  October, on milestone 12, from the other session «Политика конфиденциальности и EULA для
  Дневника». Its branch had merged `main` first (`1590ff3`, «keeping edition 5's legal texts over
  edition 4's»). It made both legal texts edition 5, effective 2026-10-11, kept #425's Sentry
  point and the `[SENTRY]` marker (checked on `main`), and closed #429 at 15:32:02 UTC. It wrote
  no close-out of its own and left that to the next one, which is this. What its description
  says it did not cover is in `HANDOVER.md`'s section 5 now: no lawyer has read edition 5, nobody has opened it
  on a phone, and its counts of regions per platform will drift; the separate consent form it
  did not write is #431.
- **The owner's order of 11 October**, given after #428 merged: after #451 and before
  sub-project 4's B and C, the software is to let any deployment meet 152-ФЗ without
  changing the code. It is epic #438 on milestone 12, with #431–#437. The owner's position is
  that the project is impersonal open source: the repository names no operator, and whoever
  deploys a server is its operator.
- **#435 is decided: option C**, recorded on the issue the same day. The core runs on a Russian
  VPS, RUVDS, with PostgreSQL on it, and the bot reaches Telegram through an SSH tunnel to a
  machine abroad; option B is C with that setting left empty. On 11 October the RUVDS VPS could
  not open a TCP connection to `api.telegram.org`. The comparison of the options becomes
  `docs/specs/2026-10-11-data-in-russia-design.md`, and #407's recipe is written for it.
- **Still open**: #427 (milestone 11), the legal tests restored from the build cache, which #451
  does not touch; #426 and #421 (Backlog).
- **Stale lines found on `main`**: section 6 of `HANDOVER.md` named `setup-android` `v4.0.1`, while
  both workflows pin `v4.0.4` since #166, and the programme design said the workers cap goes in
  `gradle.properties`; both are corrected here. The «twelve regions» lines are left, as «What was
  deliberately left alone» says.
- **Left in place**: the plan workspace `.superpowers/sdd/2026-10-11-android-decomposition-a-plan/`,
  which git ignores, and the move check and the test counter, in a temporary directory outside
  the repository.

`HANDOVER.md`'s section 7, «Next for the programme», says what follows.

## What the batch before added: an event's kind carries «covers the lesson», one required check, and Sentry in the privacy policy (#423, #424, #425)

Merged as #428 (`f26fdb7`, 11 October 2026), from `fix/kind-ci-sentry`, on milestone 11. It
closes #423, #424 and #425. The branch was cut from `main` at `6354c3d`, the merge of #422, and
carries one commit per issue and this close-out. Written on 11 October 2026. No revision goes
with it: the schema stays at `0019`.

All three were filed on 11 October from what #422's review and the owner's questions of that
day left open. The owner left #423's rule to the session, asked for «Host (pyvoy)» and «Host
(hypercorn)» to become required, which #424 does another way, and wrote a brief for a lawyer
the same day, which #425 corrects edition 3 ahead of: another session wrote edition 5 from
that brief, as draft #430.

- **An event's «covers the lesson» follows its kind until somebody sets it apart** (#423,
  `92d93cb`). An `UpdateEvent` that turned a trip into a canteen break kept the trip's
  `covers_lesson`, so the break went on replacing the lessons it overlapped, while a break
  created as one would not (the 3b-5 list's Ruling 79). The rule now, the session's call of 11
  October: on an update that changes the kind and does not name `covers_lesson`, a stored value
  equal to what the **old** kind means becomes what the **new** kind means, and any other is
  kept, because somebody decided it for this event; a `covers_lesson` named in the same update
  always wins, and `None` there is what the new kind means, as before. It lives in
  `services/events.update`. Only v2 changes a kind: v1's `PUT /events` always creates and the
  bot's «📅 Событие» only creates, so neither needed a change. `event.proto`'s comment on
  `UpdateEvent` says the rule, Buf regenerated `event_connect.py`'s four docstrings and nothing
  else, and `docs/api.md` says it beside the masked-field rule.
- **One summary check, «CI», for a ruleset to require** (#424, `9883f2d`). `ci.yml` ends with a
  job that needs every other one, runs `if: always()`, and passes only when each succeeded or
  was skipped. The gates are not required by their own names because «Host» is a matrix: a job
  its `if:` skips is reported once, under the unexpanded `Host (${{ matrix.server }})`, so a
  required «Host (pyvoy)» would never arrive on a pull request that changes only `android/`.
  `server/tests/test_ci_required.py` holds the job's `needs` to every other job in the file and
  runs its step's script under bash. `CLAUDE.md`, `docs/build.md` («The check `main`
  requires»), `docs/README.md`, `CONTRIBUTING.md`, the `gates` skill and the `build-ci` agent
  say so, and say that `main` requires it through the ruleset that requires it, which the
  repository admin role can bypass. The ruleset is created on GitHub after #428's merge.
- **The privacy policy names Sentry, as edition 4** (#425, `f74cbbc`). Edition 3 said there was
  no automatic sending of crash reports from the app or the server, and did not name Sentry,
  which the server has used since #359. «Чего сервер не хранит» now says the app sends no crash
  report by itself and the server, if its operator set it up so, sends reports of its own errors
  to Sentry without personal data; «Третьи стороны» has a Sentry point after the hosting —
  the error's type, the place in the code, the route, the server's version and how long some
  requests took leave; requests' contents, headers and parameters, your data and your IP address
  never do; this operator's Sentry data is kept in Germany (`de.sentry.io`). Each claim was
  checked against `app/observability.py`, and the 5 % sample of timings is why the text says
  «на часть запросов». The English twin matches block for block. The FORK comment gains
  `[SENTRY]`. `legal.json` is edition 4, effective 2026-10-11, and `docs/deploy.md`'s Sentry
  section says the policy names it.
- **Two documents' nits from #422** (this close-out): «Петербург» in `docs/api.md`'s English
  prose is Petersburg, and the milestone table's backlog row names #421 and #426.

### Gates

- **The full suite on PostgreSQL 18**, at `f74cbbc`, the last commit of code, with
  `LESSONS_TEST_DATABASE_URL` and `pytest -q -n 4`: **3325 passed, 7 skipped**, in 3 min 59 s.
  That is **3332** collected, twelve more than #422's 3320 — five for #423 and seven for #424 —
  and the seven places the `handover` skill names say 3332. The SQLite suite is CI's, on this
  pull request.
- **ruff** clean; **mypy**, no issues in **240** source files.
- **The tests first, seen failing.** #423: the two service tests that change a kind alone and
  the v2 test through `UpdateEvent` failed on the old rule (`(200, True) == (200, False)`); the
  two that hold a value set apart and a value named beside the kind passed either way, as they
  should. #424: all seven of `test_ci_required.py` failed with `KeyError: 'ci'` before the job
  existed.
- **The focused runs.** `test_services_homework_events.py`, `test_v2_event_writes.py`,
  `test_v2_events.py`, `test_api_extended.py` and `test_contract.py`, **137 passed**;
  `test_contract.py`, `test_contract_json.py` and `test_contract_mirror.py`, **98 passed**;
  `test_ci_required.py`, `test_ci_paths.py`, `test_host_job.py`, `test_env_example.py` and
  `test_schema_version.py`, **33 passed, 1 skipped** (the host-live check); and
  `test_schema_version.py`, `test_corrections_per_child_revision.py`,
  `test_deployment_config.py` and `test_observability.py`, **82 passed**.
- **Buf 1.73.0**: `buf lint` clean; `buf generate` changed `event_connect.py`'s four docstrings
  and nothing else; `buf breaking` against `6354c3d` printed nothing. CI's «Contract» job runs
  all three on the push.
- **Android**: the legal tests alone, `./gradlew :core:data:testDebugUnitTest --rerun --tests
  'com.lumenpearson.lessons.core.data.legal.*'`: `LegalDocumentsTest` 11 and `LegalLinksTest`
  10, all passed, on edition 4. The first run without `--rerun` was restored from the build
  cache, because the task does not declare `docs/legal/` as an input, so it proved nothing
  (#427). **CI's run was restored from the cache as well**: #428's «Android» job (run
  38148509706) logged `:core:data:testDebugUnitTest FROM-CACHE`, because
  `android/gradle.properties` sets `org.gradle.caching=true` and `setup-gradle` restores the
  cache. So CI never ran the parity tests on edition 4, and edition 4's parity rests on this
  local `--rerun`. Nothing else under `android/` changed: the count stays **1730**.
- **CI on the head** is read before the merge.

### What was deliberately left alone

- **v1 and the bot's event flows**: neither changes an event's kind, so the rule has nowhere
  else to go. An event created with `covers_lesson` set to what its kind means anyway cannot be
  told from one that took the default, so it follows its kind like any other.
- **The ruleset itself**: it is created on GitHub by the session after the merge, and nothing in
  the repository can check that it exists. The summary job's `if: always()` also judges a run
  cancelled by a newer push, which then reads red on a superseded commit; that is a run nobody
  merges.
- **Sentry's retention period** is not stated in the policy. What the owner's brief for a
  lawyer asks for is draft #430's, edition 5.
- **The proxy point's «если из страны, где работает сервер, дневник не отвечает»**: the owner
  asked after #422 whether edition 4 should reword it. #425 did not touch it; #429 names it,
  and draft #430 answers it in edition 5.
- **`.claude/settings.json`**: the owner's two allow lines are in the session's working tree,
  not in #428, since a session does not edit its own permissions.

### What nobody has verified in this batch

- **The «CI» job on a pull request that skips «Host».** #428's own run, 38148509706, was its
  first and was green — it printed `gates: success success success success success` — but every
  gate ran there, so the case the job exists for, a matrix its `if:` skipped, has not been met
  on GitHub; that half rests on the test's run of the script under Git Bash.
- **The legal parity tests on CI** (#427): #428's «Android» job restored them from the build
  cache, so they did not run there on edition 4.
- **The event rule from a client**: no phone calls `UpdateEvent` yet (sub-project 5).
- **Edition 4 in the app**: nobody has opened the bundled sheet or the link on a phone.
- **An error event in Sentry**, as before: what edition 4 says leaves is checked against the
  code, not against an event Sentry received.

### After #422's merge: the merge, production, and the owner's answers

None of this is code in #428, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 11 October 2026.

- **#422 merged by the session** at 13:48:33 UTC on 11 October 2026 as `6354c3d`, after the
  five checks on head `f395971`: seven check runs and the Vercel status, all success;
  mergeable `CLEAN`; milestone 11; the only comment the Vercel bot's. It closed #406, #419 and
  #420. Its close-out named itself as the only thing open; this is the SHA it left for the next
  one.
- **Production deployed `6354c3d`: READY.** `/api/v1/warmup` answered
  `{"status":"ok","api_version":1,"schema":"0019","v2":true}`, and `GET
  /api/v2/diary/capabilities` answered `200` with `egress: DIARY_EGRESS_PROXY`: Petersburg
  through the proxy, and of «Сетевой город» zabaikalsky, kamchatka, leningrad, ingushetia, komi,
  mari-el, mordovia, yakutia, samara, sakhalin and ulyanovsk through it, amur, kchr, buryatia,
  ryazan and tomsk direct.
- **The production bot's «📊 Проект»**, read at 17:02 Moscow: commit `6354c3d`, all four checks
  ✅, the proxy answering in 450 ms, no region line because no region is in use, one class and
  two accounts. That settles the one look at «🩺 Состояние» `HANDOVER.md`'s section 7 asked for
  after the merge.
- **The board**: #406, #419, #420 and #422 are Done, and the issues are labelled `status:done`.
  #421 is in the backlog (Someday, P2, S).
- **The owner's answers of 11 October**, which `HANDOVER.md`'s section 7 now carries: Android
  Studio was restarted; the two `pytest` allow lines were added to `.claude/settings.json`, and
  the `deny` for `~/.gradle/gradle.properties` was not, by choice; rotating the release signing
  passwords is not important; #144 is decided, no default server, a server being chosen when
  the app is built, through the build console (sub-project 6); #423's rule was left to the
  session; and the required checks became #424. The owner also has a brief for a lawyer,
  written on 11 October and kept outside the repository; another session wrote edition 5 of
  both texts from it, draft #430, which closes #429.
- **Left in place**: the plan workspace `.superpowers/sdd/2026-10-11-diary-routes-plan/`, which
  git ignores; its rulings are in #422's body and in #406's section, in `docs/history.md` now.
- **Draft #430 merged after #428**, as `014b1c0`, from the owner's account at 15:32 UTC on 11
  October 2026: edition 5 of both legal texts, which kept #425's Sentry point and closed #429.
  It wrote no close-out of its own; «After #428's merge», in `HANDOVER.md`'s section on
  sub-project 4's first pull request (#451), records it.

`HANDOVER.md`'s section 7, «Next for the programme», says what follows.

## What the batch before added: the diaries through the proxy, by region (#406)

Merged as #422 (`6354c3d`, 11 October 2026), from `server/diary-routes`, on milestone 11. It
closes #406, #419 and #420. The branch was cut from `main` at `a28473e`, the merge of #418, and
carries the plan, four tasks of code and the documents. Written on 11 October 2026. No
revision goes with it: the schema stays at `0019`, and the region checks fit `health_checks`'
32-character names.

The owner decided four things on the morning of 11 October, before a line was written: widen
the RUVDS Squid ACL to every «Сетевой город» host («Расширить ACL, я разрешаю»), route **by
region** from what that proxy reaches («По регионам»), give a region's alert a hint on what to
do («С подсказкой, что делать»), and name the proxy in the privacy policy's «Третьи стороны».
The plan is `docs/specs/2026-10-11-diary-routes-plan.md` (`032a3c0`), five tasks, each built
and reviewed before the next.

- **`DIARY_EGRESS` is the deployment's choice of how it reaches the diaries** (`87ff938`,
  `config.py`): `direct`, `proxy` or `relay`, optional and never a reason to refuse to start.
  Unset, unusable or `proxy`, it is the proxy where `DIARY_PROXY_URL` is usable and direct
  otherwise, which is what production already did, so production sets nothing. `direct` sends
  nothing through the proxy, Petersburg included; `relay` is read as `direct` until the relay
  exists (#408). The startup log says only what does not take effect as written, and never
  repeats a value.
- **The route is a static table, the owner's probe of 11 October** (`87ff938`).
  `Region.via_proxy` is true for the twelve «Сетевой город» hosts whose school search answered
  through RUVDS, `Row.via_proxy` for Petersburg, and `registry.route` and `registry.proxy_for`
  are the one answer to «how does this deployment reach this server». The five password regions
  that refused the proxy or did not answer — Бурятия, Амурская, Томская, Рязанская, КЧР — stay
  direct, as every region was before.
- **#419: the suite no longer reads a developer's proxy** (`87ff938`). `conftest.py` sets
  `DIARY_PROXY_URL` and `DIARY_EGRESS` empty, because `Settings` reads `server/.env` too and
  the environment wins only for a name it holds; a proxy in a developer's `.env` would have
  carried the suite's requests to real regional servers.
- **Both diary clients take each server's route** (`c191974`). «Сетевой город» keeps two
  pools, one direct and one through the proxy, and `client_for(region)` picks one on every
  call — `_send`, `terms_search`, the keep-alive and the bot's school search all go through it;
  Petersburg's one pool is built with `proxy_for(PETERSBURG)`. `shared_client()` keeps its
  meaning, the direct pool, so every existing test fake still holds.
- **v2's `GetDiaryCapabilities` says the route** (`2082f1a`): `DiaryCapabilities.egress = 3`,
  the deployment's mode as it takes effect, and `ProviderCapabilities.routes = 5`, one
  `DiaryRoute` per server. Additive, v2 only; v1's answer keeps its shape. No phone reads them
  yet.
- **The self-check probes each «Сетевой город» region in use, by its route** (`91087b2`): one
  `diary_region:<key>` row per region a class is bound to or a live session is on, probed with
  `GET /webapi/logindata` and the diary client's headers. A refusal or no answer is `failing`;
  a proxied region that fails while `diary_proxy` fails reads `unknown`, so a dead tunnel is
  one alert; at most 17 diary probes a tick, all at once inside the checks' budget; a region
  that leaves use loses its row; `diary_proxy` reads `unknown` under `direct` or `relay`. A
  «down» and its reminder carry a hint by the route the probe took, and «🩺 Состояние» and
  `/health` draw a line per region.
- **#420: a warmup test's class-wide patch no longer depends on fixture teardown order**
  (`279a369`): Task 4's new autouse fixture flipped the order, and `no_stamp`'s cleanup met the
  `OperationalError` the test simulated. `80cce89` then made the region-probe fixture fail
  loudly if its seam ever moves.
- **The documents and the privacy policy** (`6dd0e74`). `docs/deploy.md` has the routes, the
  probe's results, the modes and the new monitoring row, including that **a region dropped
  from use while failing goes silent**, with no «up», which is not a recovery; `docs/diaries.md`,
  `architecture.md`, `api.md`, `bot.md`, `CLAUDE.md` and the README follow. «Третьи стороны»
  and «Third parties» each gain one point, the operator's intermediary server in Russia at
  RUVDS: an HTTP proxy and a TLS tunnel that sees the diary's address and the time, may log
  them, and never sees a login, a password, a session or a mark. `legal.json` is edition 3,
  effective 2026-10-11.

### Gates

- **The full suite on SQLite**, at the end of Task 4, `pytest -q -n 4`: **3312 passed, 6
  skipped**, in 36 min. That is **3318** collected, 78 more than #418's 3240, and the seven
  places the `handover` skill names say 3318.
- **The full suite then ran once on PostgreSQL 18**, at `7ee7fda`, with
  `LESSONS_TEST_DATABASE_URL` and `pytest -q -n 4`: **3311 passed, 7 skipped**, in 3 min 52 s —
  the seventh is the directory test that is SQLite-only since #418. It covers `80cce89`, the
  branch's last commit of code before this close-out, which the SQLite full run above also
  covers.
- **At this branch's head**, after `80cce89`: ruff clean; mypy, no issues in **240** source
  files; `test_health.py`, `test_health_tick.py`, `test_diary_egress.py`, `test_diary_proxy.py`
  and `test_project_screen.py`, **140 passed**; and the tests that read the documents this
  batch edits — `test_env_example.py`, `test_compose.py`, `test_schema_version.py`,
  `test_test_imports.py` and `test_ci_paths.py` **28 passed**, `test_deployment_config.py`,
  `test_rpc_errors.py`, `test_contract_json.py`, `test_roles.py` and `test_database_url.py`
  **140 passed**.
- **Android**: the legal tests alone, `./gradlew :core:data:testDebugUnitTest --tests
  'com.lumenpearson.lessons.core.data.legal.*'`: `LegalDocumentsTest` 11 and `LegalLinksTest`
  10, all passed, on the privacy texts of edition 3. `:core:data:test` refuses `--tests`,
  being the aggregate of the two variants. Nothing else under `android/` changed or ran: the
  count stays **1730**.
- **The contract**: `diary_pb.py` was re-derived by Buf after the crash below and matched the
  committed file byte for byte; CI's «Contract» job runs `buf lint`, `buf breaking` and the
  generated-code check on the push.
- **CI on the head** is read before the merge.

### What was deliberately left alone

- **The relay (#408)**: `relay` reads as `direct`, and the capabilities never answer
  `DIARY_EGRESS_RELAY`.
- **The Android side**: no phone reads `egress` or `routes` yet; that is sub-project 5.
- **A dynamic fallback**, trying one route and then the other: the owner chose a static table.
- **The `verified` flags and the APK's bundled region catalog**: the probe answered a school
  search, not a sign-in, so no region is marked verified.
- **Probing Petersburg directly under `direct`** (`diary_proxy` reads `unknown` there and
  nothing asks the city), and «📊 Проект» showing each healthy region's route.
- **The Squid ACL stays at all nineteen hosts**, the seven direct ones included, so a region
  can move onto the proxy by one line in `regions.py` with nothing changed on the VPS.
- **`docs/specs/2026-10-10-deployment-scenarios-design.md`**, a record, is not edited.

### What nobody has verified in this batch

- **A real call through the proxy for any of the eleven newly routed password regions.** Only
  the school search was asked, by hand, from the VPS; no sign-in, read or keep-alive has taken
  the route, and whether every path passes through Squid unchanged is unknown.
- **The region probe from a deployment.** It has run only against `httpx.MockTransport`; the
  first tick after the merge is its first live run, and which regions production has in use is
  unknown, possibly none, in which case it draws no region row at all.
- **The five direct password regions from Vercel's `fra1`**, as before; the new checks will say.
- **A `CONNECT`**: the tests tell the pools apart through httpx's private
  `_transport_for_url`, as `test_diary_proxy.py` already did.
- **The region alert in a real chat**: its hint and reason have been rendered by the tests'
  sender only.

### After #418's merge: the merge, the ACL, and two crashes

None of this is code in #422, and a close-out never gets a close-out of its own,
so it is written here. The source is the controller's notes of 11 October 2026.

- **#418 merged by the session** at 08:54 UTC on 11 October 2026 as `a28473e`, after the five
  checks on `3fc7f54`: CI green (What changed, Server, Host ×2, Vercel and Vercel Preview
  Comments, with Contract and Android skipped). It closed #411. Its close-out named itself as
  the only thing open; this is the SHA it left for the next one.
- **The RUVDS Squid ACL was widened** at 08:21 UTC, on the owner's grant, after a backup to
  `/etc/squid/squid.conf.before-netschool-20261011T082105Z`: the 19 «Сетевой город» hosts were
  added, Squid reconfigured, and Petersburg still answered 200 through it. Twelve hosts
  answered the school search; obr03, obramur, prim-edu, tomedu and edu71 answered a WAF's 403;
  `e-school.ryazan.gov.ru` and `sgo.kchgov.ru` did not answer.
- **Squid logs**: `access_log daemon:/var/log/squid/access.log`, line 27 of `squid.conf`,
  checked at 09:06 UTC. So the privacy text's «и может записать их в свой журнал» stays true.
- **The development machine crashed twice**: at 11:05 Moscow (`0x7F`, a double fault) and at
  12:49 Moscow (`0x1A` `0x41792`, PTE `0x4`, the faulty-RAM signature). The second zero-filled
  this worktree's git index and `COMMIT_EDITMSG` in the middle of Task 3's commit. The index
  was rebuilt with `git reset`, `git fsck` came back clean, and `diary_pb.py` was re-derived by
  Buf and matched byte for byte; the worktree, the git directory and `server/.venv` were
  scanned, and no other file was hit.
- **Issues filed**: #419 and #420, both on milestone 11, both closed by #422.

`HANDOVER.md`'s section 7, «Next for the programme», says what follows.

## What the batch before added: the server suite on PostgreSQL, and sub-project 3's live-verification gate (#411)

Merged as #418 (`a28473e`, 11 October 2026), from `checks/postgres-suite`, on milestone 11. It
closes #411. The branch was cut from `main` at `1eb134e`, the merge of #410, and carries one commit of
code, `910f4cc`, then two merges with `main`: `3b4aba4`, at `7ce4677` (#413), and `d7ebd6c`, at
`4211839` (#417). Written on 11 October 2026. No revision goes with it: the schema stays at
`0019`.

The owner set the gate on 8 October: everything recorded as unverified in sub-project 3 is
checked on the development machine before sub-project 4 starts. It ran on the night of 10–11
October, against a throwaway PostgreSQL 18.6 (`postgres:18-alpine`, on 127.0.0.1:55432, fsync
off) under Docker Desktop 29.8.2, with an emulator beside it; the source is the controller's
notes of that night. The one change it needed in the code is #411's, because the suite could not
be pointed at PostgreSQL at all.

- **`LESSONS_TEST_DATABASE_URL` runs the whole server suite on a local PostgreSQL** (`910f4cc`,
  `server/tests/conftest.py`). Each xdist worker gets a database of its own, the schema is built
  once per worker, and the tables are emptied with `TRUNCATE … RESTART IDENTITY CASCADE` between
  tests. A URL naming any host but this machine is refused before a single import, because every
  test empties every table. `docs/build.md`, «The suite on PostgreSQL», says how; CI does not run
  it, as a check rather than a gate.
- **The tests that pinned SQLite's behaviour were fixed or skipped.** The first run on
  PostgreSQL had 31 failures, and every one was the tests' own:
  - 28 write-counting tests compared the captured SQL with rules written in SQLite's `?`
    placeholders, where asyncpg sends `$1::TIMESTAMP WITHOUT TIME ZONE`; the capture now folds
    the placeholders to `?`;
  - `test_bot_editor`'s long split slot put a 37-character room into a `VARCHAR(32)`, which no
    way in can produce: the paste grammar and the button editor cut at `ROOM_MAX` 32, v1's schema
    caps it, and v2's `CreateSubstitution` refused 44 characters when asked live. It now uses 31;
  - `test_project_screen` asserted SQLite's empty catalogue, and now asks each database its own
    question;
  - `test_directory`'s burst that waits for SQLite's write lock is skipped on PostgreSQL.
- **The suite then passed on PostgreSQL 18: 3233 passed, 7 skipped** (the six host tests and the
  SQLite-only one), in 3 min 54 s. So every v2 method the suite calls answers there as it does on
  SQLite, the journal's keyset pagination and the cascades and bulk statements behave as the tests
  claim, and the savepoints hold: `test_v2_terms.py`, which asserts that a refused `UpdateTerm`
  leaves none of the terms `terms.ensure` seeded inside its savepoint, passed through both shells
  (#354's scenario).
- **The migration chain reproduces the models on PostgreSQL 18.** `alembic upgrade head` on an
  empty database reached `0019` with 27 tables, and `alembic check` found one difference:
  `classes.is_public` is in the database and not in the model, kept on purpose by `0010`
  because dropping a column is not additive.
- **The row locks and the races ran on PostgreSQL, with real concurrent sessions.**
  - #370's `FOR UPDATE`: a second session asking for a pending access request 0.3 s after the
    first had locked it waited 1.22 s, until the first committed, and then found nothing pending.
  - The daily counter: 25 racers for a cap of 10 took exactly 10, and two racers for the last
    unit got `[True, False]`.
  - The self-check's alert claim: eight concurrent `health.claim_alert` calls had one winner.
- **`x-vercel-forwarded-for` reached the join limiter's bucket end to end**, on a local server
  with `VERCEL=1`. Five failed joins from three addresses, over v1 and v2, each with a forged
  `X-Forwarded-For`, filled three buckets of 3, 1 and 1. So v1 and v2 share one budget per
  address (decision 11), the forged header bought nothing, and every key, at 64 characters, fits
  PostgreSQL's `VARCHAR(64)`.
- **Connect answered a local instance on PostgreSQL**: `MeService/GetMe` gave the same body over
  `buf curl` (binary), Connect JSON, Connect GET and its REST twin, `GET /api/v2/me`.
- **Real notices went through the test bot**, from a local server on PostgreSQL, and were read
  off the owner's screen at about 23:46–23:47 Moscow on 10 October:
  - v2's `DeclineAccessRequest` and `ApproveAccessRequest`: «✕ Запрос доступа в классе 9Б
    отклонён.» and «✅ Доступ выдан: Редактор в классе 9Б. Откройте /start.», the role in bold;
  - `CreateEvent`'s notice to the class, with its author left out: «📅 Событие: Проверка
    уведомлений завтра, 11 октября (воскресенье), 10:00–11:00»;
  - one evening digest from two concurrent ticks, whose bodies said `evening: 0` and
    `evening: 1`, with `last_evening_sent` set once: «🌙 Добрый вечер! Домашних заданий на
    понедельник, 12 октября нет.»;
  - the self-check: no alert on the first tick, «🔴 Схема базы не совпадает с кодом» once
    `alembic_version` was set back to `0018`, and «🟢 Схема базы снова совпадает с кодом,
    простой 1 мин» once it was restored.

  Everything rendered, no tag showed and nothing was refused. The bot's token came from BotFather
  on the owner's Telegram, with screen access granted, and neither it nor the chat id was
  printed.
- **`docker compose up` came up for the first time**, from `3b4aba4`, with a throwaway root
  `.env` (a fake bot token, `RUN_BOT=false`) deleted afterwards. The image built from
  `server/Dockerfile` (414 MB), `db` (PostgreSQL 16.15) became healthy, `migrate` ran
  `alembic upgrade head` inside the image and exited 0 at `0019` with 27 tables, and `server`
  answered `/api/v1/health` and `/api/v1/warmup` (`ok`, `0019`, `v2` `true`) on port 8000. The
  stack was torn down with `down -v`.
- **Dependabot's `uv` entry has regenerated the lock, twice.** #346 (fastapi) and #345
  (sqlalchemy), both merged on 6 October, changed `requirements.in` and `requirements.txt`
  together, and #346's `# via` annotations moved as only `uv pip compile` moves them.
- **The geometry pass was seen on an emulator** (Pixel 10 Pro XL image, API 37, 1344×2992 at
  480 dpi): the debug APK of `7ce4677`'s code, through the first run in Russian, joined to class
  «7А» on the local server. The weekday strip fills the width and ends on the switcher's line,
  as «Подробно →» does; groups are 28 dp with 4 dp rows inside; month cells are 12 dp; and «О
  приложении» is a group, whose server badge read «Сервер на связи», «API v1», «Схема 0019». The
  main screens were taken in light and dark, and six shots went to the owner.
- **Two defects were confirmed or found live.** #357: a linked owner's `ClassService/GetClass`
  answered `200` over Connect GET and Connect POST with no `Cache-Control`, while
  `GET /api/v2/class` answered `private, no-store`. #412: four live «Сетевой город» servers,
  asked for «школа» with no account, answered 33, 199, 98 and 77 schools, and none sends the
  `addressString` the client reads.

### Gates

At `910f4cc`, the branch's one commit of code:

- **The suite on SQLite**, `pytest -q -n 4`: **3234 passed, 6 skipped**, in 36 min. That is 3240
  collected, and the seven places the `handover` skill names still say 3240.
- **The suite on PostgreSQL 18**: **3233 passed, 7 skipped**, in 3 min 54 s.
- **mypy**: no issues found in 240 source files.
- **ruff check**: clean.
- **Android** did not run here, because `910f4cc` changes nothing under `android/`. The count is
  **1730**, from #417's gate: `:core:model` 125, `:core:data` 615, `:core:designsystem` 196,
  `:widget` 126, `:app` 668. The four places that carry an Android count (this file's
  cheat-sheet, the README, `docs/architecture.md` and the `gates` skill) say 1730.
- **This close-out** touches Markdown only. The two server test files that read the documents
  it edits, `test_schema_version.py` and `test_ci_paths.py`, ran on its working tree: **17
  passed**.
- **CI on the head** is read before the merge.

### What was deliberately left alone

- **CI stays on SQLite.** The PostgreSQL run is a check to make by hand before a change to how
  the database is used, as `docs/build.md` says, not a gate.
- **#412's fix**, in the backlog: `address` was null in all 407 rows, so nothing is lost today.
- **#357's fix**, on milestone 11: confirmed, not fixed.
- **`classes.is_public`** stays in the database and out of the model, by `0010`'s decision.
- **#406's code.** The groundwork was laid on the morning of 11 October, on the owner's grant.
  - The RUVDS Squid ACL now allows the 19 «Сетевой город» hosts beside Petersburg. The config was backed up as `/etc/squid/squid.conf.before-netschool-20261011T082105Z` before 08:21 UTC.
  - Checked through the proxy: Petersburg still answered 200, Якутия 200, Амурская 403 from the regional WAF, and a host off the list was refused by Squid.
  - From the VPS, 12 regions answered the school search, 5 blocked the datacenter with a WAF 403 (Бурятия, Амурская, Приморье, Томская, Тульская), and 2 answered nothing (Рязанская, КЧР).
  - The owner then chose routing by region, the next batch's work. Nothing in the code uses the wider ACL yet.

### What nobody has verified in this batch

- **The real diaries**: no account was at hand, so neither diary's sign-in was tried, nor any
  read of Petersburg's. Only the «Сетевой город» school search met live servers, and Primorye's
  did not answer from this machine («Электронный дневник не отвечает»).
- **A live DaData** and **the app's pull request flow to GitHub** were not reached.
- **An error event in Sentry.** Read through the Sentry connector, the errors dataset held no
  error event in the thirty days to 10 October, which a server without errors and a transport
  that never delivers one would both produce. `SENTRY_DSN` is a sensitive Vercel variable that
  cannot be read back, so no local run can send one.
- **Cold starts** were read, not measured. The last 55 minutes of production's runtime logs, on
  `1eb134e` at 20:50 UTC on 10 October, held two cold starts, both on a cron tick; the
  import-time line came 0.04 s after the request's own stamp in one and 4.7 s in the other, and
  logs alone cannot say what that stamp marks. Both ticks spent about 5.8 s of their 10.4 s
  between the startup line and the GitHub check's answer.
- **A `client_version` from an APK**: no APK sends `X-Lessons-Client` yet.
- **An upgrade in place.** The emulator's release install is `apk.yml` run #41, built from
  `261450e` on `server-v2/3c` and signed with the runner's throwaway debug key, as a branch build
  is by design (#330). A local release build under the owner's key was refused over it with
  `INSTALL_FAILED_UPDATE_INCOMPATIBLE`, as documented, and the class «11А» was left as it was. A
  real check needs two builds signed by one key.
- **TalkBack, the widget's twelve rungs and its third sentence** were not reached, nor were
  Postman and the legal read.
- **The stack under compose with the bot polling**: `RUN_BOT` stayed `false`, and nothing past
  the warmup was asked of it.
- **The emulator's `system_server` aborted once**: ART heap corruption in its GC, a SIGABRT in
  HeapTaskDaemon, and Android restarted. No crash of our package was logged. It is noted beside
  the machine's known faulty RAM, and unexplained.

### After #413's merge: the merge, two Android pull requests, and production

None of this is code in #418, and a close-out never gets a close-out of its own, so
it is written here. The source is the controller's notes of 10 and 11 October 2026.

- **#413 merged by the session** at 21:37:43 UTC on 10 October 2026 (00:37 Moscow, 11 October)
  as `7ce4677`, after the five checks on head `861708e`:
  - CI green: What changed, Server, Host (pyvoy), Host (hypercorn), Android, Vercel and Vercel
    Preview Comments, with Contract skipped;
  - `mergeStateStatus` clean;
  - milestone 12;
  - no review waiting;
  - the gates run locally at `36e4a0b`, and Markdown only after it.

  Its close-out is `e7ed3c7` and `d768754`, with the pull request's number written in `861708e`.
  It closed #404.
- **#415 merged by the session** at 22:34:29 UTC on 10 October as `47e7da5`, after the five
  checks on `2497540`, on milestone 12. It closes #414, filed first from the owner's look at the
  emulator at about 01:05 Moscow: «сжав длину кнопок … отступы по горизонтали равны
  вертикальным», then «Исправь по всему приложению».
  - **The cause.** `ToggleButton` draws 40 dp inside a 48 dp touch target, so a segment sat 8 dp
    from its tray's top and bottom and 4 dp from its ends and its neighbours.
  - **The fix.** `SegmentedPicker` adds the slack across, so every inset reads 8 dp.
    `SegmentedPickerGapTest` runs under NATIVE and was red on the old code («from the tray's
    start expected 8 but was 4»); `WeekScreenEdgeAlignmentTest`'s derived inset went from 4 to
    8, and `docs/design.md` follows.
  - **Gates:** 1728 tests, detekt and both assembles. Seen on the emulator at 8 dp all round,
    and the shot went to the owner.
- **#417 merged by the session** at 08:07:50 UTC on 11 October as `4211839`, after the five
  checks on `6758fd3`, on milestone 12. It closes #416, filed first from the owner's look at
  about 01:35 Moscow, which circled the empty band between the «2026/27» chip and the arrows.
  The owner chose the period panel, and an overflow that grows in height, then said «Продолжай
  автономно».
  - **The change.** `ScheduleHeader` holds the title row, a `FlowRow` with the «Сегодня» pill
    shown only away from today, over a full-width panel, «‹ period / term · year ▾ ›», in the
    switcher's skin; pressing the period opens the year picker. An overflow wraps and grows,
    with a non-breaking space between a number and its month.
  - **The tests.** `CalendarHeaderTest` moved to NATIVE, with new tests for the period between
    the arrows, the year picker and the 2× font at 320 dp. The guides, Russian and English, and
    `docs/design.md` follow.
  - **Gates:** **1730 tests** (`:app` 668), detekt and both assembles. Seen on the emulator at
    font scales 1 and 2; two shots went to the owner, and the emulator's font scale was put back
    to 1.0.
- **Neither #415 nor #417 carries a close-out of its own**: this is it for both of them.
- **Production.** `7ce4677` and `47e7da5` deployed READY. `4211839`'s production deployment
  read `success` on GitHub at 08:08:20 UTC on 11 October, and the warmup answered
  `{"status":"ok","api_version":1,"schema":"0019","v2":true}` at 08:09 UTC. The schema did not
  move.
- **Issues filed:** #411, milestone 11, which #418 closes when it merges; #412,
  backlog, open; #414 and #416, milestone 12, closed by #415 and #417.

`HANDOVER.md`'s section 7, «Next for the programme», says what follows.

## What the batch before added: one geometry for the whole app — corners, list rows and insets (#404)

Merged as #413 (`7ce4677`, 10 October 2026), from `android/ui-geometry`, on milestone 12. It
closes #404. The branch was cut from `main` at `00fb20e`, the merge of #403, and merged with
`main` at `1eb134e` (#410, documents only) as `be8f259`; it carries 21 commits before this
close-out, that merge among them. Written on 11 October 2026. No revision goes with it and
nothing under `server/` changed: the schema stays at `0019`.

The owner asked for it on 10 October, with a screenshot of «Календарь»: «а также, выровни
скругления, элементы в списках и отступы по всему приложению». They chose cards 24, tiles 12,
rows 12 and buttons 56, then asked for the choices to be checked against the guidelines and
improved where they could be, without a review of the plan («скорректируй мои решения …
проанализировав гайдлайны … Если всё в порядке - оставь как выбрал я, но если можно что-то
улучшить - сделай и приступай к работе без моего ревью плана»). The check kept 12, 12 and 56
and moved groups to 28, because 24 is on no Material scale while the theme's sheets and dialogs
were already 28. The design is `docs/specs/2026-10-10-ui-geometry-design.md` (`d4c75fc`, and
`4894462` for the guideline check), and its four tasks are in `eec7810`. They were built one at
a time, each reviewed before the next: Task 3's review failed on five Majors, and one fix round
and a scoped re-review cleared it. A review of the whole branch found nothing Critical, five
Important and ten Minor. One fix wave and a follow-up ruling on the week strip's gap answered
them, and the wave was re-reviewed: every finding addressed, and nothing broken.

- **One corner scale, of four Material tokens** (`theme/Shape.kt`): Row 4, Cell 12, Group and
  Hero 28, Pill and Tile full; a standalone field is 28.
- **The floating action buttons are the scale's one exception**: Material's 20 dp FAB corner,
  shared by the two «День» FABs, which makes the small one a circle.
- **One row rhythm, `RowPadding` 16 × 12.** `GroupItem` keeps `ListItem`'s own floor of 56, 72
  and 88 dp, and the hand-built rows carry `heightIn(56)`.
- **Chips sit on the 4 dp grid**, with a 48 dp touch target.
- **One `SegmentedPicker` skin**; the day panel's action placed where its ink lands rather than
  where its button's box does; onboarding's acknowledgement card inset once; and «О приложении»
  drawn as a group.
- **The week strip fills the width when its days fit**: 48 dp tiles 4 dp apart, so seven fit
  from a 392 dp window.
- **`GeometryScaleTest` refuses four things**: a raw corner literal, a `CircleShape` on a button
  or a chip, a private `…Corner`, and a read of `shapes.medium` or `shapes.large` by name. Its
  corner and role allowances are empty.
- **The documents**: `docs/design.md`, «One scale for corners, rows and insets», says why, and
  the README's honest status says what nobody has seen.

The commits, in order:
- Task 1, `e4d155c`: the tokens and `GeometryScaleTest`.
- Task 2, `4fca627`: the row rhythm, the chips' padding and the 48 dp target.
- Task 3, `9356dcd`, `303f47e` and `fccbb05`: the calendar's edges, cells and tray, the sheets,
  onboarding and join. Its fix round: `5b3bcfd`, `3fb741f` and `9c836f5`.
- Task 4, `c01ee1f`: the documents.
- The final review's fixes: `c58a390`, `5f03140`, `a571b4b`, `2fce85a`, `4fc2136`, `8c28e63` and
  `36e4a0b`.
- The documents again, `1499220`.

### Gates

One invocation from `android/`, at `36e4a0b`, the head of the final fix wave:
`./gradlew test detekt assembleDebug assembleRelease -Pkotlin.compiler.execution.strategy=in-process --no-parallel`.
BUILD SUCCESSFUL.

- **`./gradlew test`: 1728 Android tests**, 0 failures: `:core:model` 125, `:core:data` 615,
  `:core:designsystem` 196, `:widget` 126, `:app` 666. The documents said 1684, already stale
  before this batch (#398 and #399's gates counted 1687). Of the seven places the `handover`
  skill names, the four that carry an Android count — this file's cheat-sheet, the README,
  `docs/architecture.md` and the `gates` skill — say 1728; `CLAUDE.md`, `CONTRIBUTING.md` and
  the `server-tests` agent carry none.
- **detekt**: clean, with no baseline touched.
- **Both assembles** passed, the release through R8.
- **After `36e4a0b`** the documents (`1499220`), the merge with `main` (`be8f259`) and this
  close-out touch Markdown and `docs/specs` only. The two server test files that read the
  documents this close-out edits, `test_schema_version.py` and `test_ci_paths.py`, ran on its
  working tree: **17 passed**.
- **The server** is untouched and was not run: 3240 tests, 6 of them `-m host`.
- **CI on the head** was pending at the time of writing; it is read before the merge.

### What was deliberately left alone

- **Margins that widen with the window (#405, backlog).** Material asks for 24 dp at medium and
  expanded widths, but `ScreenPadding` is a constant read in places that are not composable, so
  a margin that depends on the window is a change of its own.
- **The widget's corners.** Glance has its own arithmetic (`WidgetSizeClass.innerCorner()`,
  from a 24 dp surface), and the widget was not in the owner's screenshot.
- **Typography and colour**, which the request did not name.
- **Older insets the pass did not reach**, still off the 4 dp grid: 10, 14 and 6 dp in a few
  chip strips, the «сейчас» separator and the empty-state hero.
- **The month grid's gap stays a literal**; the week strip names its own `WeekdayTileGap` (4 dp)
  beside it.
- **`HANDOVER.md`'s section 5, the bullets that say every test ran on SQLite.** The live-verification gate ran the
  suite on PostgreSQL the same night, and its results are #411's close-out to write.

### What nobody has verified in this batch

- **No screen of this pass has been seen on a device**, on an emulator or a phone. Robolectric
  measures sizes and judges nothing; `docs/design.md`, «What nobody has looked at on a device»,
  lists the screens and the likeliest surprises, and `HANDOVER.md`'s section 5 carries them.
- **The FABs' shared radius and the four fields at 28 dp have no test.** Both corners are
  Material defaults inside a component, which neither a layout test nor the source scan can
  read.
- **`GroupSliderItem` and `GroupSegmentedItem`'s 56 dp tests pin behaviour and guard nothing**:
  their controls are taller than the floor.
- **CI on the final head**, pending at the time of writing.

### After #396's merge: four more merges, production read, and the issues

None of this is code in #413, and a close-out never gets a close-out of its own,
so it is written here. The source is the controller's notes of 10 and 11 October 2026.

- **#396 merged by 3c's session** at 10:25:16 UTC on 10 October 2026 as `80d1281`, with CI all
  green on its head `39b6ce4`. It closed #395, and sub-project 3 is complete. Production, read
  at 10:25 UTC:
  - `/api/v1/warmup`: `ok`, schema `0019`, `v2` `true`;
  - `WatchClass` over Connect with no token: `200`, ending `unauthenticated` with
    `DEVICE_TOKEN_INVALID`;
  - native gRPC: `415` under `/api/rpc`, `404` at the root;
  - `ListCorrections` `401`, and `GetDiaryCapabilities` over REST `200`.
- **#398 and #399** merged before it, at 09:11:59 and 09:11:49 UTC, as `65e7a39` and `3741309`;
  3c's close-out describes both («After #394's merge», in the section on #396, in
  `docs/history.md` now). Production caught up with 3b-8
  (#394, whose `d985ffa` Vercel never deployed) through `65e7a39` at 09:12.
- **#403 merged** at 12:35:44 UTC as `00fb20e`, on milestone 12. It keeps «Классика» and
  «AMOLED» only, sixteen icons, and removes the six other styles — 48 catalogue lines and
  aliases and 192 resources; `export_android.py` writes only the two. It closed #402, filed
  first, because `TestCatalog` needed three styles. This branch was cut from its merge.
- **#410 merged by the owner** at 15:29:42 UTC as `1eb134e`, on milestone 11: the deployment
  plan. `docs/specs/2026-10-10-deployment-scenarios-design.md` describes six scenarios — the
  core on a VPS, on Vercel or in the app, and the diary through a proxy, the relay or directly —
  and seven protections for the relay. It also edits the one-contract design: where the host
  lives is decided (Selectel or RUVDS), the console's Deploy tab knows the scenarios, and
  sub-project 7 is added. It filed #406–#409. This branch took it in as `be8f259`.
- **Production is on `1eb134e`** (deployment READY). Its warmup, read at 20:49 UTC on 10
  October, answered `200` three times, in 0.21–0.28 s.
- **#357 confirmed live** on 10 October, against a local server on PostgreSQL: `GetClass` over
  Connect GET answered `200` with no `Cache-Control`, and its REST twin `private, no-store`.
- **Issues filed:** #404, closed by #413; #405, #409 and #412, backlog; #406, #407, #408
  and #411, milestone 11. #402 closed with #403.

`HANDOVER.md`'s section 7, «Next for the programme», says what follows.

## What the batch before added: the host target, its stream and its CI job — stage 3c of sub-project 3 (#273)

Merged as #396 (`80d1281`, 10 October 2026), from `server-v2/3c`, on milestone 11, and on
project 6. It closes #395, and refers to #273. The branch was cut from `main` at `d985ffa`,
the merge of #394, and carries 18 commits before this close-out, to `682ac58`. Written on 10
October 2026. No revision goes with it: the schema stays at `0019`. This is stage 3c of
`docs/specs/2026-10-05-server-v2-design.md`, the last, built by
`docs/specs/2026-10-05-server-v2-3c-plan.md`, one task at a time, each reviewed before the
next — Tasks 1 and 5 each had one fix round, the rest were approved first time — then a review
of the whole branch found nothing Critical, one Important (one stream per device), and one
fix wave of four changes; a scoped re-review found every item addressed and nothing new above
Minor. Two residuals were filed rather than fixed here (#400, #401), two findings were parked
(N3, N4: the raw-SQL walk could be fooled by `UPDATE ONLY` or a `WITH … DELETE`, which nothing
in `app/` writes today; and two claims that stay untested), and three wording overstatements
the final review found are fixed in this close-out's own first commit (N1, N2). With it the
design is delivered: v1 answers as before, v2 serves every unary method on both targets, and
the host target serves native gRPC and `WatchClass` besides.

- **The class-changed bus, `app/watch.py`.** It listens to the session, so the bot, v1 and v2
  are heard alike: before each flush it collects the class of every row written to a table a
  window is read from — `bot_users` among them, since every window carries the caller's role —
  and publishes them at the transaction's outermost commit, never at a savepoint's release. A
  bulk statement touches it, and a walk of all of `app/` holds that, widened in the final fix
  wave to raw SQL and Core's table methods beside the ORM's; the bot's «-» on a weekday, a bare
  delete in its handler, goes through `structure.apply_timetable` now.
- **`WatchClass` streams** where `LESSONS_STREAMING=true` and the target is not Vercel: the
  class's revision on open, on every change, and every thirty seconds; `call.stream` asks the
  gate again, in a scope of its own, before every message after the first, so a revoked phone
  or a deleted class ends its stream, and no watcher holds a pooled connection. A phone holds
  one stream: a newer one under the same device token ends the one it held before, cleanly,
  and leaves every other phone's alone — the final review's one Important finding, fixed in
  `c2a46e1`.
- **The host, `python -m app.host`**: the app under pyvoy (one thread, lifespan required,
  gzip), or hypercorn on `--server hypercorn`; native gRPC answered at the root too. #395:
  pyvoy's own Envoy took the client's address from `X-Forwarded-For`; `app.host` turns that
  off — recognising Envoy's connection manager by its `typed_config` type rather than its name
  — and refuses a configuration it cannot correct.
- **The marker and the switch.** `LESSONS_TARGET=host`, set by the root `Dockerfile` alone,
  makes the settings refusal apply as on Vercel; any other value is refused. The suite forces
  streaming off and drops the marker.
- **The host's lock and image.** `server/requirements-host.txt`, compiled against
  `requirements.txt` for every platform and held equal to it on every shared pin; the root
  `Dockerfile` installs both and the package without its floors, as a user of its own.
- **CI's «Host» job**, under pyvoy and under hypercorn: the host on SQLite, asked over native
  gRPC by `tests/test_host_live.py`, which every other run skips. First green at `b77d435`
  under both servers; on #396's final head, `db1d86f`, «Host (pyvoy)» took 51 s and «Host
  (hypercorn)» 48 s, both passing.
- **The image, checked live.** `lessons-host:3c`, built from the root `Dockerfile` at
  `261450e` (545 MB, about a minute to build, runs as the non-root user `lessons`, with zone
  data from the base image), was run once against a throwaway `postgres:18-alpine`, with the
  owner present: `scripts.init_db` built the schema and stamped `0019`, and the live tests gave
  6 passed under pyvoy — grpcurl got a native gRPC answer with `server: envoy` — and 6 passed
  under hypercorn, once the join budget the pyvoy run had spent was cleared, confirming #395
  holds against thirty forged addresses. These were the first runs of the stream tests on
  PostgreSQL; everything but the image was torn down afterwards.
- **`watch.proto`** says, in comments only, what a stream sends and when it ends.

### Gates

The full suite ran twice, alone with `-n 4`: at `b77d435`, the head of the seven code tasks,
**3227 passed, 6 skipped** in 1914.68 s (549 warnings); and at `db1d86f`, the head of the final
fix wave, **3231 passed, 6 skipped, 1 failed and 2 errors** in 2049.81 s. All three problems
were in files 3c never touched — `test_corrections_per_child_revision.py` (refiled),
`test_services_directory.py` (sentences) and one parity case of `test_services.py` — and a
rerun of those three alone gave **20 passed**. The error text was not kept: suspected memory
pressure, unconfirmed. The documents (`e891543`) and this close-out's own three wording fixes
(`682ac58`) changed no Python, and ran their own files again (below). CI runs on the head the
merge is made from, and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed, at `682ac58`.
- **mypy**: no issues found in 240 source files, at `db1d86f`, with pyvoy and hypercorn
  installed.
- **The server suite.** **3240 collected** (3233 + the final fix wave's 7), 6 of them
  `-m host`. The seven places the `handover` skill names say 3240.
- **The host by hand.** `lessons-host:3c`, built from the root `Dockerfile` (545 MB, about a
  minute to build, runs as the non-root user `lessons`, with zone data from the base image),
  was checked live at `261450e` against a throwaway `postgres:18-alpine`, with the owner
  present: `scripts.init_db` built the schema and stamped `0019`, and `pytest -m host` gave
  **6 passed** under pyvoy — grpcurl got a native gRPC answer with `server: envoy` — and
  **6 passed** under hypercorn, once the join budget the pyvoy run had spent was cleared; that
  confirmed #395 holds, thirty forged addresses having landed under one key. These were the
  first runs of the stream tests on PostgreSQL. Everything but the image was torn down
  afterwards.
- **The contract**: `buf lint` exit 0; `buf breaking --against .git#ref=origin/main` exit 0;
  `buf generate` reproduces the committed files, `watch_connect.py`'s docstrings and
  `watch_pb.py`'s field comments the only change.
- **CI on the head** is read before the merge; the «Contract» job runs, since `proto/`
  changed, and the two «Host» jobs ran green for the first time at `b77d435`, and again at
  `db1d86f` — every job green there.
- **Android** was not run, because nothing under `android/` changed; its count stands.

### What was deliberately left alone

- **A deployment of the host**, which waits for a phone that needs it (the design's
  question 3); a host inside Russia would also be the egress #235 waited for.
- **The image beyond the one live check**: built and run once, by hand, against a throwaway
  PostgreSQL, with the owner present, then torn down; CI itself starts `python -m app.host`
  from the same two locks rather than from the image, and the image has not been pushed
  anywhere.
- **`device_tokens` on the bus**: a phone's link reaches it at its next sync, because every
  call writes `last_seen_at` there.
- **Dependabot for the host's lock**: a bump of Vercel's lock that moves a shared pin fails
  `test_host_image.py` until the host's is regenerated (the `github-pr` skill).
- **`server/Dockerfile`**, compose's, which still installs `pyproject.toml`'s floors rather
  than the lock (said in the 3c plan, not filed).
- **The app's side of the stream**, sub-project 5's stage 5c.

### What nobody has verified in this batch

- **The host anywhere but a CI runner, the development machine, and the one live check.**
  `python -m app.host` has run on a CI runner and on the development machine, on SQLite, and
  once, live, as its own image against a throwaway PostgreSQL, with the owner present
  (`lessons-host:3c` at `261450e`, torn down afterwards) — never behind a TLS proxy, never
  with a real bot's webhook pointed at it, and never left running.
- **A stream held for hours**: the longest held in a test is seconds; Envoy's five-minute idle
  timeout is answered by the heartbeat on the strength of its documentation and an
  eighty-second probe.
- **A phone over native gRPC**: no APK speaks it before sub-project 5's stage 5c.
- **The three problems at `db1d86f`'s full run** (one failed, two errors), beyond a rerun that
  passed all three alone: suspected memory pressure, unconfirmed.

### After #394's merge: the merge, production, and two Android pull requests

None of this is code in #396, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 10 October 2026.

- **The merge, by this session.** #394 merged at 04:27:46 UTC on 10 October 2026 as `d985ffa`,
  after the five checks on head `bd90e1b`: CI green on that exact head (Server, Contract
  (Buf), What changed, Vercel Preview Comments; Android skipped), `mergeStateStatus` clean,
  milestone 11, no review waiting, and the gates run locally (full runs at `1c0a362`, 3140,
  and at `f2bfea1`, 3142). It closed #393.
- **A claim checked before the merge.** A docs-claims check of `9f6e02a` found one overstated
  sentence — `docs/api.md` said an empty batch succeeds for any pupil, when a pupil with no
  scope gets `CORRECTIONS_UNAVAILABLE` even for an empty batch — fixed in `496ed2f` before the
  close-out `bd90e1b`.
- **Production did not deploy at once (#349's shape).** Vercel made no production deployment
  for `d985ffa`: the commit status stayed «pending» with no Vercel context, and the project's
  last production deployment stayed `11ee629` (#392's merge) while previews built for
  `bd90e1b` and `bb8e705`. Read at 04:32 UTC, `/api/v1/warmup` still answered
  `{"status":"ok","api_version":1,"schema":"0019","v2":true}` and all eight correction routes
  — four REST, four Connect — answered `501`: production was still running 3b-7's code. This
  session did not redeploy production itself.
- **#395 filed at 04:40 UTC** by 3c's plan: milestone 11, a sub-issue of #273, on the board at
  Now/P1/S/2. Branch `server-v2/3c` was cut from `d985ffa`, and the plan was committed as
  `bb8e705` and pushed.
- **Production caught up at 09:12 UTC**, with no manual redeploy needed: it deployed `65e7a39`
  (the merge of #398, which carries `d985ffa`). Read then: warmup `ok`, schema `0019`, `v2`
  `true`; the four REST correction routes and the four Connect methods all answered `401` with
  `WWW-Authenticate: Bearer` and `DIARY_TOKEN_INVALID`. The `501` window ran from 04:27 to
  09:12 UTC.
- **#398 merged by this session as `65e7a39`** («Show the app's mark without the flat plate a
  launcher needs under it», milestone 12). The owner asked for the in-app icon without its
  white background, everywhere, and only for the flat plates (Классика, Край в край, AMOLED):
  `AppIconStyle.flatGround`, `AppIconImage` skipping that ground, `AppIconGroundTest`, and
  `design.md`.
- **#399 merged by this session as `3741309`** (milestone 9; `Closes #397`). #397 was filed
  first: the pull-to-refresh loader was cut off at the status bar's lower edge, because
  Material3 clips at the indicator's layout top and #224 had laid the loader out below the
  status bar. The loader is now laid out from the window's top, with `maxDistance` lengthened
  by the status bar; `PullToRefreshUnderStatusBarTest` fakes a 120 px status bar, and reads
  120 dp where 0 is expected against the old layout.
  Neither #398 nor #399 carries a close-out of its own: this is it for both of them
  (`CLAUDE.md`: a close-out names what merged).
- **Local Android gates for #398 and #399 together:** `./gradlew test detekt assembleDebug`
  built successfully, 1687 tests (app 659, model 125, data 615, designsystem 162,
  widget 126), 0 failures.
- **The owner's machine, readied for the host.** Docker Desktop 4.94.0 and grpcurl 1.9.4 are
  installed; the worktree's `server/.venv` has the host packages again; the
  `.claude/settings.json` deny rule was narrowed to the real `.env` files by the owner,
  committed as `261450e` on `server-v2/3c`. Firefox's 14 GB starved the JVMs once
  (`errno 1455`); Gradle could not start until the owner closed the emulator.
- **The host image was checked live** (`lessons-host:3c` at `261450e`, with a throwaway
  `postgres:18-alpine`): 545 MB, non-root user `lessons`, zone data from the base image. Under
  pyvoy, 6/6 live tests passed, and grpcurl got a native gRPC answer with `server: envoy`.
  Under hypercorn, 6/6 passed after the join budget was cleared. These were the first runs of
  the stream tests on PostgreSQL.
- **Issues filed:** #397 (fixed by #399); #400, a vanished phone holds its stream for about
  fifteen minutes (Backlog); #401, `watch.proto` is silent on a clean end (milestone 11).

## What the batch before added: the diary's corrections over v2, a batch at a time and all or none — stage 3b-8 of sub-project 3 (#273)

Merged as #394 (`d985ffa`, 10 October 2026), from `server-v2/3b-8`, on milestone 11. It closes
#393, and refers to #273 and #391. The branch was cut from `main` at `11ee629`, the merge of
#392, and carries 11 commits before this close-out, to `9f6e02a`. Written on 10 October 2026.
No revision goes with it: the schema stays at `0019`. This is stage 3b-8 of
`docs/specs/2026-10-05-server-v2-design.md`, built by the task list for it in
`docs/specs/2026-10-05-server-v2-3b-plan.md`, one task at a time, each reviewed before the
next — Tasks 1 to 4 were each approved first time — then a review of the whole branch found
nothing Critical, one Important test gap, and one fix wave of five changes. v1 answers as
before, but for the defect; v2 now answers every unary method of the contract, seventy-five.

- **The corrections are written by whoever calls.** `services/diary_corrections`'
  `put_override`, `drop_override` and `drop_overrides` commit no longer; v1's three write
  routes commit after the call, and v2's `invoke` once for a whole request. Two parents
  correcting one field at once land on one row inside a savepoint, where the old retry rolled
  the caller's transaction back and committed itself; a test pins that such a lost race keeps
  the batch's earlier writes.
- **v1's rules for corrections are `services/`'s**: `listed`, `correct`, `reset` and `clear`,
  over `diary_overrides.check_correction`. A child the diary lists outside its own numbering
  is refused a write and given none to list or take off; every correction of a request is
  checked before any is written, in v1's order; v1's four sentences are `app/wording.py`'s.
- **One defect filed and fixed here:** #393, a target whose number was spelled any way but the
  read path's own — `hw:id:007`, a superscript or an Arabic-Indic digit — was stored and
  matched by nothing for ever; it is refused now, by v1 and v2 alike.
- **Four methods, and with them every unary method of the contract, seventy-five:**
  - `ListCorrections`, v1's `GET /overrides`;
  - `BatchUpdateCorrections`, up to 200 a request, all or none, each correction refused by
    its index and its part before the diary is asked anything, a key named twice keeping the
    later, and `CORRECTIONS_UNAVAILABLE` for a pupil who can have none;
  - `ResetCorrections`, up to 200, all or none, the same answer whether or not there was
    anything to take off, and `ClearCorrections`.
- **The error table gains one row**, `CORRECTIONS_UNAVAILABLE` in v1's words, read back on both
  paths by a named test. It was the last reason nothing produced: `LATER` and `STAGES` are
  empty.
- **`diary.proto`** says, in comments only, the order of a batch's checks, the cap, where a
  refused correction's index counts from, a key named twice, what a pupil who can have none
  gets, and `CorrectionKey`'s limits.

### Gates

The full suite ran twice, alone with `-n 4`: at `1c0a362`, the head of the four code tasks,
and at `f2bfea1`, after the final review's fix wave — the documents (`9f6e02a`) came after the
second, and their own files ran again. CI runs on the head the merge is made from, and the
merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed, at `9f6e02a`.
- **mypy**: no issues found in 238 source files, at `9f6e02a`.
- **The server suite.**
  - `pytest -q -n 4`, run alone from `server/` at `1c0a362`, the head of the four code tasks,
    gave **3140 passed** in 1960.27 s (545 warnings).
  - After the final review's one fix wave, the same run at `f2bfea1` gave **3142 passed** in
    2098.58 s (549 warnings). The seven places the `handover` skill names say 3142.
  - The documents' own files (`9f6e02a`) ran again, focused: **226 passed**.
- **The contract**: `buf lint` exit 0; `buf breaking --against .git#ref=origin/main` exit 0;
  `buf generate` reproduces the committed files, `diary_connect.py`'s and `diary_pb.py`'s
  docstrings the only change; a reviewer regenerated the contract independently and found no
  difference.
- **CI on the head** is read before the merge; the «Contract» job runs, since `proto/`
  changed.
- **Android** was not run, because nothing under `android/` changed; its count stands from
  #388.

### What was deliberately left alone

- **3c**, the host target and `WatchClass`'s streaming beta.
- **v1's behaviour**, but for #393: `PUT /overrides` and `POST /overrides/reset` are served
  by the router's own route class, so a body their schema refuses still gets FastAPI's
  default `422`, repeating the value as `input`; a correction is a family's own text, not a
  credential, so v1 stays as it is, and v2 never repeats it.
- **A feature for corrections**: none is declared or asked for, since every provider has
  the schedule and the homework they lie over.
- **Smaller test-coverage notes**: no `Cache-Control` assertion on the batch POST
  (Ruling 135); a key named twice in a reset tested at service level only; a negative number
  in a target refused by the regex but not pinned by a test; a NetSchool-scoped batch and
  `ListDiaryHomework`'s read-back not tested over v2, both reusing code v1's per-child tests
  cover; two read-side copies of the «no scope» rule; `test_corrections_per_child_revision`'s
  own-engine harness, which carries no savepoint listener, cannot detect a missing caller
  commit on an insert.

### What nobody has verified in this batch

- **The four methods against PostgreSQL**: every test ran on SQLite, the race staged by a
  read that answers «none» once.
- **The four on Vercel** beyond the post-merge read, without a token.
- **Behaviour against a real diary**: the corrections are laid over reads every test fakes.

### After #392's merge: the merge, and production read

None of this is code in #394, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 10 October 2026.

- **The merge, by this session.** #392 «Serve the diary over v2: its registry as a table, its
  sessions and its reads — stage 3b-7» merged at 01:53:14 UTC on 10 October 2026 as
  `11ee6291c1c3410b6b2918e43915e40b6263a145`, pinned to `a434c9c`, after the five checks:
  Server (API + bot), Contract (Buf), What changed and Vercel green on `a434c9c`, Android
  skipped; `mergeable_state` clean; milestone 11; no review waiting. It closed #389 and #390.
  #391 (deprecation warnings) stays open in the backlog; #393, this batch's defect, was filed
  for 3b-8 after #392 opened, so #392's own close-out did not name it.
- **Production.** Vercel's status on the merge commit turned success by 01:53:24 UTC; read at
  01:53:24:
  - `/api/v1/warmup` `{"status":"ok","api_version":1,"schema":"0019","v2":true}`;
  - `GET /api/v2/diary/capabilities` `200`, `Cache-Control: private, no-store`, `enabled`
    true, petersburg `SIGN_IN_METHOD_PASSWORD` and seven features, netschool the same way in,
    its sixteen regions, and four features — the table, so the new code runs;
  - `POST /api/v2/diary/sessions` with `{}` `400` `VALIDATION_FAILED` on `credential`;
  - `DELETE /api/v2/diary/sessions/current`, `GET /api/v2/diary/students`,
    `…/students/1/scheduleDays` and `…/students/1/turnstileEvents` each `401` with
    `WWW-Authenticate: Bearer`, Google's body, reason `DIARY_TOKEN_INVALID`;
  - Connect `DiaryService/ListStudents` `401` `unauthenticated`; `CreateDiarySession` `400`
    `invalid_argument`;
  - no `501`.

## What the batch before added: the diary's registry as a table, its sessions and its reads over v2 — stage 3b-7 of sub-project 3 (#273)

Merged as #392 (`11ee629`, 10 October 2026), from `server-v2/3b-7`, on milestone 11. It closes
#389 and #390, and refers to #273 and #391. The branch was cut from `main` at `6c96003`, the
merge of #388, and carries 14 commits before this close-out, to `ac167a2`. Written on 10
October 2026. No revision goes with it: the schema stays at `0019`. This is stage 3b-7 of
`docs/specs/2026-10-05-server-v2-design.md`, built by the task list for it in
`docs/specs/2026-10-05-server-v2-3b-plan.md`, one task at a time, each reviewed before the
next — Tasks 1 and 2 had one fix round each, Tasks 3 to 5 were approved first time — then a
review of the whole branch found nothing Critical, two Important test gaps and one fix wave of
seven changes, and filed #391, not fixed here. v1 answers as before, but for the two defects;
v2 now answers seventy-one methods.

- **The diary's registry is a table.** `providers/diary/registry.py`'s `TABLE` holds a row per
  provider — its key, its implementation and a regional provider's allow-list, both imported on
  first use, what a binding needs, the ways in, the features, how a child's corrections are
  scoped, whether the tick keeps its sessions open, and how what a phone hands over is sealed —
  and the binding, the corrections' scope, the keep-alive's claim and the bot's provider step
  read it. A feature is declared exactly when the provider's connection asks the diary for it:
  «Сетевой город» declares the schedule, the homework, the marks and the periods, and Петербург
  those and the subjects, the teachers and the turnstile.
- **v1's session and read rules are `services/diary.py`'s**: `target`, `sealed_form`,
  `register` and its counting, `window`, and `DiaryService`'s `student`, `child` and reads of
  one pupil, which v1's routes now call. `_open_row` and `sign_out` leave their commits to
  their callers; a registered session is committed with the attempt that counts it.
- **Two defects filed and fixed here:**
  - #389: a session of a provider the deployment does not know — a provider is a value, not a
    migration, so a rollback past the release that added one leaves its sessions — was read
    through Petersburg's diary, its credential sent there as Petersburg's cookie. It is now
    refused as an unknown token and left for the release that can read it.
  - #390: `POST /api/v1/diary/login` repeated a password over two hundred characters in its
    `422`; it is served through `_NoEchoRoute`, as `/session` always was.
- **Ten methods, `DiaryService` whole but its corrections:**
  - `CreateDiarySession` (`201`, never cached), on v1's budget and v1's counting, validated by
    v1's own schemas, and `DeleteDiarySession`, v1's `/logout`;
  - `ListStudents`, `ListPeriods`, `ListDiarySubjects`, `ListTeachers` and
    `ListTurnstileEvents`; a feature the session's provider does not declare is
    `FEATURE_UNSUPPORTED` before the diary is asked anything;
  - `ListScheduleDays`, `ListDiaryHomework` and `ListMarks`, a window from the diary's own
    today, with the family's corrections laid over the lessons and the homework;
  - and `GetDiaryCapabilities` fills `sign_in_methods` and `features` from the table, which
    sub-project 5 waits for before it moves the diary.
- **The error table gains ten rows**, each read back on both paths by a named test:
  `THROTTLED` and a region not served in v1's words, `DIARY_CREDENTIALS_REJECTED`,
  `DIARY_NO_STUDENTS`, `DIARY_REAUTH`, `DIARY_UNAVAILABLE` with `upstream`,
  `DIARY_UPSTREAM_UNREADABLE` twice, and an unknown pupil as `RESOURCE_NOT_FOUND`. The five
  diary reasons left `LATER`, and 3b-7 left `STAGES`; `CORRECTIONS_UNAVAILABLE` is 3b-8's.
- **`diary.proto`** says, in a comment only, how `ListScheduleDays` lists its days and that a
  refused window and an undeclared feature are refused before the diary is asked.

### Gates

The full suite ran twice, alone with `-n 4`: at `1c05d1f`, the head of the five code tasks,
and at `9c57a6d`, after the final review's fix wave — the documents (`ac167a2`) came after the
second, and their own files ran again. CI runs on the head the merge is made from, and the
merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed, at `ac167a2`.
- **mypy**: no issues found in 238 source files, at `ac167a2`.
- **The server suite.**
  - `pytest -q -n 4`, run alone from `server/` at `1c05d1f`, the head of the five code tasks,
    gave **3090 passed** in 1939.68 s (434 warnings).
  - After the final review's one fix wave, the same run at `9c57a6d` gave **3094 passed** in
    1848.00 s (455 warnings). The seven places the `handover` skill names say 3094.
  - The documents' own files (`ac167a2`) ran again, focused: **215 passed**.
- **The contract**: `buf lint` exit 0; `buf breaking --against .git#ref=origin/main` exit 0;
  `buf generate` reproduces the committed files, `diary_connect.py`'s docstrings the only
  change.
- **CI on the head** is read before the merge; the «Contract» job runs, since `proto/`
  changed.
- **Android** was not run, because nothing under `android/` changed; its count stands from
  #388.

### What was deliberately left alone

- **3b-8**, the corrections, and **3c**.
- **v1's behaviour**, but for #389 and #390: `/login` still signs in with a password here, the
  reads still answer an empty list for a feature a diary does not have, and `_guard` still
  words the diary's failures as v1 always did.
- **The bot's region and school steps** of «📒 Дневник», which stay «Сетевой город»'s own
  screens; a second regional provider would bring its own.
- **`SIGN_IN_METHOD_SESSION_ADOPT`**, declared by no provider until the provider-side sign-in
  (the owner's decision of 5 October) is built.
- **`DIARY_FEATURE_ATTENDANCE`, `MEAL_ACCOUNT` and `FINAL_MARKS`**, declared by none: no
  method reads them yet.
- **A token of a provider this deployment does not know, on a write.** v1's `/logout` and
  v2's `DeleteDiarySession` now answer `401` where they answered `204` and deleted the row; the
  row waits for the TTL purge instead, following #389's rule (refuse as an unknown token, read
  by nobody).
- **The error table's `Throttled` row** is keyed on the generic base class and speaks the
  diary's sentence; a future limiter that raises bare `Throttled` would answer with it. No
  limiter does today, and changing `DiaryAttempt`'s raising was out of scope.
- **`zone_for` has no production caller now** (v1's tests pin it; the stage does not edit v1's
  tests).
- **`NoStudents` from a read** would answer `403` on v2 and `401` plus reauth on v1 —
  unreachable today, since `bootstrap` runs only in sign-in and adopt.
- **Smaller test-coverage notes stay in the ledger**: the homework v1/v2 comparison fields,
  NetSchool's success over REST only, and the bot's alert texts.
- **#384 and #391**, as filed, neither fixed here.

### What nobody has verified in this batch

- **The ten methods against a real diary**: every test drives a fake upstream (Petersburg
  through the proxy in production, «Сетевой город» directly), or none; no session has been
  registered over v2 from a phone.
- **The ten against Postgres**: every v2 test ran on SQLite, the limiters' counting under both
  versions among them.
- **The ten on Vercel** beyond the post-merge check, which asks the capabilities, six routes
  and two Connect methods once, without a token.
- **«Сетевой город» over v2 at all** beyond its features' refusal: its periods, its week walk
  and its adoption have never met a live server through either version.

### After #388's merge: the merge, and production read

None of this is code in #392, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 9 and 10 October 2026.

- **The merge, by this session.** #388 «Let the reader choose the launcher icon among the
  sixty-four «Пятёрка» variants» merged at 22:04:24 UTC on 9 October 2026 as
  `6c960036353e284dae29fb604442f70bcb288b88`, pinned to `c5442d7`, after the five checks:
  Android, Server (API + bot), What changed and Vercel green on `c5442d7`, Contract skipped;
  `mergeable_state` clean; milestone 12; no review waiting. It closed #386 and #387, both found
  inside the branch. Android-only: no server change, no revision.
- **Production.** Vercel's status on the merge commit turned success by 22:04:42 UTC;
  `/api/v1/warmup` answered `{"status":"ok","api_version":1,"schema":"0019","v2":true}` at
  22:04:43 UTC.
- **The next owner step for the icons** stands as #388 left it: choose which of the 64
  variants to keep; a session then takes the rest out (catalog line, alias and four resources
  each; the tests survive a trim to the default).
- **The owner's standing order of 9 October evening**: once #388 merged, finish sub-project 3
  (3b-7, 3b-8, 3c), then its live tests, then sub-project 4 and onwards, autonomously until
  11:00 Moscow on 10 October 2026 — that is what this batch and the next are.

## What the batch before added: the launcher icon chosen in the app, sixty-four «Пятёрка» variants behind activity-aliases (#388)

Merged as #388 (`6c96003`, 9 October 2026), from `android/app-icons`, on milestone 12. It
closes #386 and #387. The branch was cut from `main` at `e88e1c8`, the merge of #385, and carries
19 commits before this close-out, to `7fc97d6`. Written on 9 October 2026. Nothing under
`server/` changed and no revision goes with it: the schema stays at `0019`, and
`EXPECTED_REVISION` did not move. The design is `docs/specs/2026-10-09-app-icons-design.md`,
agreed with the owner before any of it was built, and the plan beside it,
`docs/specs/2026-10-09-app-icons-plan.md`, has seven tasks, each implemented and reviewed before
the next; then came a review of the whole branch, one wave of fixes, a scoped re-review and one
commit that changed only the wording of comments.

- **A new mark, «Пятёрка», in sixty-four variants**: eight styles by eight palettes.
  «Значок приложения», a page reached from a row on «Оформление», chooses which one the launcher
  shows. It has a preview under a circle and a rounded square, one group per style, tiles that
  only select, and «Применить», which applies once.
- **Each icon is an `<activity-alias>` of `MainActivity`, and exactly one is enabled.** Only
  «Классика · Мята», the default, is enabled in the manifest. `MainActivity` is no longer a
  launcher entry and is never disabled, because the widget and the alerts start it by class
  name.
- **The component state is the only record of the choice**, with no preference beside it.
- **A switch is one ordered write of only the components that change.** `LauncherAliases`, pure
  Kotlin, decides it. `PackageManagerComponents` writes it as one batch from Android 13, and
  below 13 as enable-then-disable, with `DONT_KILL_APP`. `AppIconStore` runs every read and
  write off the main thread behind one lock, and publishes the icon in use.
- **A reconcile brings the launcher back to exactly one entry.** It runs on
  `MY_PACKAGE_REPLACED` (`PackageReplacedReceiver`) and at every process start
  (`LessonsApplication`, the fourth reason in its class KDoc): the default when none is on, and
  the first non-default in catalog order when several are.
- **Every place that shows the icon draws the one in use.** «О приложении», the first-run mark
  and the row on «Оформление» draw it with `AppIconImage`, which draws both layers of the
  adaptive icon. The splash screen no longer pins a drawable. The old book icon is gone, and the
  application icon is the default.
- **The logo's generators are in `android/logo/`**, moved from the owner's OneDrive design
  folder, under `android/` rather than in a top-level folder, as the owner asked.
  `export_android.py` rewrites the 256 icon resources: vectors for six styles, and 432 px WebP
  for «Матовое стекло» and «Размытие». `android/pack/`, where the kit generators write their own
  output, is git-ignored.
- **Taking a variant out is three deletions**: the catalog line, the alias and the four
  resources. `AppIconCatalogTest` names any piece left behind, a shared monochrome layer
  included, and the other icon tests run on a synthetic catalog. With the real catalog cut to
  the default alone, the icon tests gave 38 passed, 3 skipped by `assumeTrue`, and 0 failed.
- **Two defects filed and fixed here**, both found inside the branch and never on `main`. Both
  are `type:bug`, `area:android`, on milestone 12, sub-issues of #127, and on the board.
  - #386: corrections to the app-icon page's strings never reached the export, because
    `strings_app_icon.xml` was missing from `AppStringFiles`. `TranslationXmlTest` found it on
    task 6's full gate; fixed in `8a7a176`.
  - #387: a launcher-icon switch whose caller is cancelled left the app naming the old icon.
    Task 4's review found it; fixed in `d082a2e`.

### Gates

- **Android.**
  - `./gradlew test`: **1684** tests, 0 failed, at `b8a5a30`. It was 1635; only `:app` gained
    tests, and it has 657. `7fc97d6` changed comments only, and `MarqueeClockTest` and
    `AppIconScreenTest` were run again, green, there. The places the `handover` skill names that
    carry an Android count — this file's cheat-sheet, the README, `docs/architecture.md` and the
    `gates` skill — now say 1684.
  - `./gradlew detekt`: no finding, no baseline change.
  - `./gradlew assembleDebug assembleRelease`: BUILD SUCCESSFUL at `b8a5a30`.
- **The server** was not run, because nothing under `server/` changed; its 3000 tests and mypy
  over 238 modules stand from #385.
- **CI on `b8a5a30`**, read while this was written: What changed, Server (API + bot), Android
  and Vercel passed, and Contract (Buf) was skipped. `7fc97d6` and this close-out were not yet
  on the remote branch; CI on the head the merge is made from is read before the merge.
- **`CONTRIBUTING.md`'s count of the app's screens composed under Robolectric** says thirty-two
  now, counted as it was first counted, by the files under `:app`'s tests that name a compose
  rule. It said twenty, which was already ten short before `AppIconRowsTest` and
  `AppIconScreenTest` made it thirty-two.

### What was deliberately left alone

- **Which variants to keep.** That is the owner's choice and the next thing; then they are
  taken out, three deletions each.
- **A «сейчас» mark on the tile of the icon in use.** The final review suggested it and it was
  not built, because the design is silent and it would be new UI with new strings. It is in the
  pull request as a suggestion.
- **The splash after a start from the widget or an alert shows the application icon**
  («Классика · Мята»), whatever was chosen. Only a start from the launcher follows the choice;
  making the others follow would need a splash theme per variant.
- **A switch that fails halfway below Android 13.** The page says «Не удалось сменить значок»
  while the store names the icon the launcher shows, the one the next reconcile keeps. After a
  failed switch away from the default, «Применить» therefore rests, and the duplicate entry
  stays until the next process start.
- **A switch back to the default, or between two non-default icons, that dies between its two
  calls** is undone by the reconcile, which keeps the icon being left. The launcher still has
  exactly one entry, and the window is milliseconds.
- **Minors the reviews deferred, none blocking:**
  - nothing ties `AliasPackage` to the Gradle namespace (a drift fails safely, as a refused
    switch);
  - a failed background reconcile leaves no log line;
  - `PackageManagerComponentsTest` compares end states only;
  - the receiver tests never reach `goAsync`/`finish()`;
  - the `{ { DeveloperScreen } }` construct in `SettingsSectionScreen`, a ReturnCount
    workaround;
  - each `rememberCurrentAppIcon` call site refreshes on its own;
  - `runCatching` in `AppIconViewModel` also swallows `CancellationException`, which is harmless
    on a cleared ViewModel.
- **3b-6's deferred minors still stand:** the `HTTP_422_UNPROCESSABLE_ENTITY` deprecation
  warnings in `api/edit.py`; `put_day` deleting a mark on an explicit `kind=None`; two pragma
  comments that overstate (`special_days.py`, `substitutions.py`); the
  `SHORTENED_WITHOUT_BELLS` alert blaming the default for an old empty day schedule; `create()`
  mapping any `IntegrityError` to `SubstitutionExists`; `Written.notice` typed `str | None`; and
  the mask-before-lookup order in `UpdateSubstitution` and `UpdateDay`.

### What nobody has verified in this batch

Nothing in it ran on a device or an emulator. These need one, and `HANDOVER.md`'s section 5 carries them:

- **any real launcher**: how Pixel Launcher, One UI and MIUI place, re-index and clip the icon
  when the alias changes;
- **themed (monochrome) icons** on Android 13 and later;
- **the edge-to-edge styles** under a launcher mask smaller than the standard circle;
- **whether the app stays open, and stays in Recents, after «Применить»** disables the alias it
  was started through;
- **whether «Значок приложения» stutters when it opens** on a low-end phone, since 64 tiles
  inflate vector drawables on the main thread;
- **whether the 112 dp preview is sharp** now that each drawn icon has its own drawable state;
- **the lost home-screen shortcut** on an update from a build where `MainActivity` was the
  launcher entry. This is expected; nothing has been released, so only development installs
  meet it.

### What only the owner can do

Both are in `HANDOVER.md`'s section 7 too.

- **Choose which of the sixty-four variants to keep.** Then a session takes the rest out.
- **One pass on a device or an emulator** for the list above. An API 31 and an API 34 emulator
  are enough: switch twice, press Home, open Recents, then tap the widget from a cold start.

### After #385's merge: the merge, the read of production, and the development machine

None of this is code in #388, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 9 October 2026.

- **The merge, by the session.** #385 merged as `e88e1c8` at 15:46:16 UTC on 9 October 2026.
  Before it, Contract, Server, What changed and Vercel had passed on `2534c13`, with Android
  skipped, and `mergeable_state` was clean. It closed #382 and #383. #384 stays open, on
  milestone 11.
- **The read of production.** Vercel's status on the merge commit turned success at about
  15:46:27 UTC. A read at 15:45:56 still saw `501 UNIMPLEMENTED`, which was the old code. The
  read at 15:46:34 saw the new code:
  - `/api/v1/warmup` answered `ok`, schema `0019`, `v2` `true`;
  - REST `GET` and `PATCH ?allowMissing=true` on `/api/v2/class/days/2026-09-14`, `GET` and
    `POST /api/v2/class/substitutions`, and `DELETE /api/v2/class/substitutions/1` each
    answered `401` with `WWW-Authenticate: Bearer`, Google's body and the reason
    `DEVICE_TOKEN_INVALID`;
  - Connect `SubstitutionService/ListSubstitutions` answered `401` `unauthenticated`.
- **The development machine.** After the moves the last close-out recorded, the owner cleared
  temporary files, old VS Code and Discord versions and crash dumps; C: then had 32.1 GB free,
  against 8.3 GB before the moves. A script that points Android Studio's system folder at F:
  through `idea.properties` was handed to the owner, and whether they ran it is not confirmed.
  A Gradle build from a Claude session still needs three things:
  - `ANDROID_HOME` on F:;
  - a worktree `android/local.properties` with `sdk.dir` on F:, which this batch wrote in its
    own worktree and which is git-ignored;
  - `JAVA_HOME` at JDK 21, because the user-level `JAVA_HOME` is JDK 17.
- **The owner's standing order of this evening.** Once #388 has merged, finish sub-project 3:
  3b-7, 3b-8 and 3c. Then its live tests, the gate before sub-project 4 that the owner set on
  8 October. Then sub-project 4 and onwards, autonomously until 11:00 Moscow on 10 October
  2026.

## What the batch before added: days and substitutions over v2, one rule for the bot, v1 and v2 — stage 3b-6 of sub-project 3 (#273)

Merged as #385 (`e88e1c8`, 9 October 2026), from `server-v2/3b-6`, on milestone 11. It closes
#382 and #383, and refers to #273. The branch was cut from `main` at `801a350`, the merge of
#380, and carries 9 commits before this close-out, to `93f9525`. Written on 9 October 2026.
No revision goes with it: the schema stays at `0019`. This is stage 3b-6 of
`docs/specs/2026-10-05-server-v2-design.md`, built by the task list for it in
`docs/specs/2026-10-05-server-v2-3b-plan.md`, one task at a time, each reviewed before the
next. v1 answers as before, but for the race it answered with a 500; v2 now answers sixty-one
methods.

- **A day's mark is one write.** `special_days.put_day` holds the checks v1's `PUT /days` held
  in its router — a schedule the day names is this class's and rings something, and a
  shortened day names one — as facts each shell words. v1 calls it through `set_day`, v2
  through `update_day`, and the bot's «🏖 Особые дни» for every mark it writes, where
  `special_days.mark` asked none of the three. A class whose bells ring nothing can no longer
  be marked shortened from the bot.
- **A substitution's three questions are asked once**, in `services/substitutions.py`: whether
  the day draws lessons, with the reason `timetable_edit.no_lessons_on` now answers beside its
  sentence; whether it rings the number, of a new row only; and whether a lesson is underneath.
  v1's `PUT /overrides` and the bot's «🔄 Замены» both ask them; the bot never asked the third.
- **Two defects filed and fixed here:**
  - #382: two phones writing one date's mark, or one lesson's substitution, at the same moment
    — the second answered 500. Both writes insert inside a savepoint now, and the loser becomes
    the change it would have been a moment later.
  - #383: the bot cancelled a lesson the day's template does not have, which v1 refused; it
    was stored, announced to every subscriber and drawn nowhere.
- **Seven methods, `DayService` and `SubstitutionService` whole, all an editor's:**
  - `GetDay`, every date's kind, a date nobody marked an ordinary day;
  - `UpdateDay` (masked, with `allow_missing`): without it a date nobody marked is
    `RESOURCE_NOT_FOUND`, and with it `DAY_KIND_NORMAL` on such a date writes nothing; v2
    writes the four kinds v1 wrote;
  - `ListSubstitutions` and `GetSubstitution`;
  - `CreateSubstitution` (`201`), which refuses a lesson that already has one with
    `RESOURCE_EXISTS`, where v1 upserted;
  - `UpdateSubstitution` (masked), which skips the bell, so a row at a number that no longer
    rings stays editable, and `DeleteSubstitution`, v1's `"clear"`.

  Each write is announced to the class once committed, in v1's words and never to its author;
  an update that changes nothing writes nothing and tells nobody.
- **The error table gains six rows**, each read back on both paths by a named test:
  `ScheduleNotInClass` and `ShortenedNeedsSchedule`, `VALIDATION_FAILED` on
  `day.bell_schedule_id`; `NoLessonOnDay`, `NoBellForLesson` and `LessonNotOnTimetable`, their
  own reasons, which leave `LATER`; and `SubstitutionExists`, `RESOURCE_EXISTS`. 3b-6 left
  `STAGES` with them.
- **`day.proto`, `errors.proto` and `substitution.proto`** say, in comments only, what
  `allow_missing` and a masked field left unset mean, that a row at a number that no longer
  rings stays editable, and that each write is announced; `errors.proto`'s `RESOURCE_NOT_FOUND`
  names `"day"`.

### Gates

The full suite ran once, at `920bb87`, the head of the six code tasks. #383's fix (`e596114`)
and the documents (`93f9525`) came after it, and their own files ran again. CI runs on the head
the merge is made from, and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed, at `93f9525`.
- **mypy**: no issues found in 238 source files, at `93f9525`.
- **The server suite.**
  - `pytest -q -n 4`, run alone from `server/` at `920bb87`, gave **2996 passed** in 1918 s
    (261 warnings), four workers rather than `-n auto` to spare the machine's faulty RAM.
  - `e596114` adds four tests, run with their files (242 passed over eight files). Collection
    counts **3000**, the number the seven places the `handover` skill names now say.
- **The contract**: `buf lint` exit 0; `buf breaking --against .git#ref=origin/main` exit 0;
  `buf generate` reproduces the committed files, `day_connect.py`'s, `errors_pb.py`'s and
  `substitution_connect.py`'s docstrings the only change.
- **CI on the head** is read before the merge; the «Contract» job runs, since `proto/`
  changed.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand
  from before.

### What was deliberately left alone

- **3b-7 and 3b-8**, each summarised in the 3b plan, and **3c**.
- **v1's behaviour**, but for the race of #382: `PUT /days` still tells the class of a mark
  every time it is set, sent twice or not, and `PUT /overrides` still upserts and tells the
  class every time.
- **v1's notice seams**, `edit._tell` and `requests._tell`, which build and close their bot
  outside their guard (#377); v2's `notify_class` does not.
- **The bot's own words and lines.** The bot keeps its journal lines and its notices for a
  chat, and its own sentence for the bell; the other two refusals it says in v1's.
- **A schedule on a day that is not shortened**, which v1 and v2 store as sent and the
  resolver rings, and which the bot's screen never sends.
- **`clock.window`** is still the homework's; 3b-7's diary windows need their own.
- **#384, filed during 3b-6's task reviews and not fixed here**: a write that changes a row
  another writer deletes at the same moment still answers 500 — a `StaleDataError` out of the
  commit, in v1, the bot and v2 alike. It predates 3b-6, and #382 fixed only the
  insert-against-insert race. The fix is cross-cutting: `invoke`, or each update service,
  would answer `RESOURCE_NOT_FOUND`, and v1 and the bot would answer «not found».

### What nobody has verified in this batch

- **The seven methods against Postgres**: every v2 test ran on SQLite, the two new savepoints
  among them, and the races of #382 were staged by a read that answers «none» once.
- **A notice through Telegram itself**: the tests hand `telegram_send` a bot that records
  what it was asked to send.
- **The seven on Vercel** beyond the post-merge check, which asks five REST routes and one
  Connect method once, without a token.
- **The bot's new refusals through Telegram itself**: a cancellation of an added lesson and a
  shortened day on bells that ring nothing were pressed by the tests' fakes only.
- **A phone using any of them**: no APK calls v2 yet.
- **Whether #384's race reaches the day's mark or a substitution**: it predates 3b-6 and is
  not fixed here, so nothing here has asked whether `UpdateDay` or `UpdateSubstitution` meets
  the same `StaleDataError` a concurrent delete would cause.

### After #380's merge: the merge, the read of production, one issue filed, and the development machine's disk

None of this is code in #385, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 9 October 2026.

- **The merge, by the session**, after the five checks. #380 merged as `801a350` at 11:57:34
  UTC on 9 October 2026, pinned to `ad842d1`. CI was green on that head: Contract, Server, What
  changed and Vercel; Android was skipped. It closed #381.
- **Production built the merge itself and was read at 12:25 UTC** (Task 9 Step 10 of 3b-5):
  - `/api/v1/warmup` answered `ok`, schema `0019`, `v2` `true`;
  - REST `GET /api/v2/class/homework`, `GET /api/v2/class/events`, `POST /api/v2/class/homework`
    and `DELETE /api/v2/class/events/1` each answered `401` with `WWW-Authenticate: Bearer`,
    Google's body and the reason `DEVICE_TOKEN_INVALID`;
  - Connect `HomeworkService/ListHomework` and `EventService/ListEvents` answered `401`
    `unauthenticated`;
  - no `501`, so the merge is what runs.
- **#382 and #383 were filed** while the 3b-6 task list was written, before any fix. #385
  closes both.
- **#384 was filed during 3b-6's task reviews**: «A write that changes a row another writer
  deletes at the same moment answers 500». It is on milestone 11, under #273, and not fixed
  here — it is a `StaleDataError` out of the commit, in v1, the bot and v2 alike, predating
  3b-6; #382 fixed only the insert-against-insert race. The fix is cross-cutting: `invoke`, or
  each update service, answers `RESOURCE_NOT_FOUND`, and v1 and the bot answer «not found».
- **The development machine's disk, 9 October.** C: was short of space; the owner had its
  caches moved to `F:\MovedFromC\…` behind junctions — Gradle's caches and wrapper, `.m2`,
  `.cargo`, `.rustup`, the Android SDK, VS Code's data, CapCut, ms-playwright and pnpm-cache —
  and C: went from 8.3 to 32.1 GB free. The Claude desktop app is an MSIX package, and a process
  it starts cannot follow a junction under `AppData` to another volume (error 649), although
  the owner's own programs follow it fine, so a Gradle build started from a Claude session
  needs `ANDROID_HOME` set to `F:\MovedFromC\Users\lumen\AppData\Local\Android\Sdk`, and
  `sdk.dir` in a worktree's `android/local.properties` likewise; this matters for the device
  check before sub-project 4. Junctions under the profile root, such as `~\.gradle\caches`,
  resolve inside Claude too.

## What the batch before added: homework and events over v2, and v2's first notices to the class — stage 3b-5 of sub-project 3 (#273)

Merged as #380 (`801a350`, 9 October 2026), from `server-v2/3b-5`, on milestone 11. It closes
#381, and refers to #273 and #377, which it does not fix. The branch was cut from `d3e28cc`, the
head of #379, whose content `main` holds since #379's merge (`e30a71e`), and carries 15
commits before this close-out, two of them merges of `main` that changed nothing, to `415cbb4`.
Written on 9 October 2026. No revision goes with it: the schema stays at `0019`. This is stage
3b-5 of `docs/specs/2026-10-05-server-v2-design.md`, built by the task list for it in
`docs/specs/2026-10-05-server-v2-3b-plan.md`, one task at a time, each reviewed before the next.
v1 answers as before; v2 now answers fifty-four methods.

- **#373 went first**, in a pull request of its own (#379), as the controller ruled: SQLite
  keeps a savepoint inside its transaction now, as Postgres does. Two tests of this batch need
  it, and every new test reads the database from a session of its own.
- **The rules v1's `edit.py` held for homework and events moved into `services/` first**, with
  v1 calling them:
  - `homework.put` and `delete`;
  - a new `services/events.py`, with `create`, `delete` and `event_of`.

  Each writes its line in the journal and words its notice through `app/wording.py`. The
  window v1's `GET /homework` held moved to `clock.window`, which refuses with a fact,
  `WindowRefused`, beside `homework.due_between` and `events.between`.
- **The class notice is an effect.** `telegram_send.notify_class` is registered by each handler
  module's `_announce` and runs once the write is committed. It never runs on a refusal, never
  tells the author, and never raises: Task 3's review found that it could, reading an expired
  row in a log line, and that its no-token test could not fail, and a round of fixes closed
  both. `tests/test_announcements.py`'s walk now follows a call through what a file imports,
  finds v2's call sites as it finds v1's, and is held never to find fewer than the old walk.
- **Ten methods: `HomeworkService` and `EventService` whole.**
  - `ListHomework` and `GetHomework`, any phone's, each row with its owner's tick.
  - `CreateHomework` (`201`). It refuses a subject that already has homework that day with
    `RESOURCE_EXISTS`, where v1 upserted.
  - `UpdateHomework` (masked), which refuses a move onto such a pair the same way.
  - `DeleteHomework`, which takes the ticks with it.
  - `ListEvents`, `GetEvent`, `CreateEvent` (`201`), `UpdateEvent` and `DeleteEvent`, all an
    editor's. `UpdateEvent` is masked; one time is held against the other, and a move to
    another day is announced once, on the new day.

  An update that changes nothing writes nothing and tells nobody.
- **The error table gains two rows**, each read back on both paths by a named test:
  - `clock.WindowRefused`, `VALIDATION_FAILED` on the edge at fault;
  - `homework.HomeworkExists`, `RESOURCE_EXISTS`.

  No reason is new, and 3b-5 left `STAGES`.
- **`homework.proto` and `event.proto`** say, in comments only, what a masked field left unset
  means, that a move onto a taken pair is refused, and that each write is announced.
- **Two defects filed:**
  - #381, fixed here (`0effe86`). The final review found that `homework.update` set the row's
    fields before its savepoint, whose flush then ran the update outside it, so a racing
    twin's clash aborted the caller's transaction.
  - #377, on the backlog and not fixed here: v1's notices to the class can turn a saved write
    into a 500. Task 3's review added a second way to it, as a comment.

### Gates

The full suite ran once, at `d6280b8`, the head of the eight code tasks. #381's fix (`0effe86`)
and the documents (`415cbb4`) came after it, and their own files ran again. CI runs on the head
the merge is made from, and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed, at `415cbb4`.
- **mypy**: no issues found in 235 source files, at `415cbb4`.
- **The server suite.**
  - `pytest -q -n 4`, run alone from `server/` at `d6280b8`, gave **2926 passed** in 1930 s,
    four workers rather than `-n auto` to spare the machine's faulty RAM.
  - The plan expected 2917 from a base of 2839. #379 added seven tests before this branch,
    and Task 3's round of fixes two.
  - `0effe86` adds one test, run in its file with the four beside it (107 passed). Collection
    counts **2927**, the number the seven places the `handover` skill names now say.
- **The contract**, at `d6280b8`: `buf lint` exit 0, `buf breaking --against
  .git#ref=origin/main` exit 0, and `buf generate` reproduces the committed files, with
  `homework_connect.py`'s and `event_connect.py`'s docstrings the only change.
- **CI on the head** is read before the merge; the «Contract» job runs, since `proto/`
  changed.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand
  from before.
- **Reviews.** Each of the eight code tasks was reviewed on its own, Tasks 3 and 5 by the
  stronger model, which also gave the branch a final review.

### What was deliberately left alone

- **3b-6 to 3b-8**, each summarised in the 3b plan, and **3c**.
- **v1's behaviour.** `PUT /homework` still upserts, and tells the class «обновлено» when it is
  sent again unchanged. `PUT /events` still inserts on every retry (#268).
- **v1's notice seams**, `edit._tell` and `requests._tell`, which build and close their bot
  outside their guard (#377); v2's `notify_class` does not.
- **The bot's homework and events flows**, which keep their own lines and their own words for a
  chat, and call `homework.upsert` and write `DayEvent` as before.
- **`edit._check_date`**, which v1's substitutions and days still call until 3b-6.
- **The order of checks of the two masked updates.** `UpdateHomework` validates before it looks
  the row up, and `UpdateEvent` after, because it holds one stored time against the other. So
  an unknown id with a bad field is `VALIDATION_FAILED` for homework and `RESOURCE_NOT_FOUND`
  for an event.
- **An event's kind changed by an update keeps its own `covers_lesson`** unless that field is
  masked and left unset (the list's Ruling 79). `HANDOVER.md`'s section 7 asks the owner.
- **`clock.window` is the homework's.** It defaults to 21 days and words its refusals in the
  homework's sentences. 3b-6's substitutions can share it as it is; 3b-7's diary windows (14
  days, their own sentence) need their own.

### What nobody has verified in this batch

- **The ten methods against Postgres.** Every v2 test ran on SQLite, with #373's fix, the
  homework's unique pair and its two savepoints among them.
- **A notice through Telegram itself**: the tests hand `telegram_send` a bot that records
  what it was asked to send.
- **The ten on Vercel**, beyond the post-merge check, which asks four REST routes and one
  Connect method once, without a token.
- **A phone using any of them**: no APK calls v2 yet.

### After #379's merge: the tick's new commit in production

None of this is code in #380, and a close-out never gets a close-out of its own, so it is
written here. The source is the session's own reads of 9 October 2026.

- **The merge, by the session**, after the five checks. #379 merged as `e30a71e` at 05:52:02
  UTC on 9 October 2026, pinned to `d3e28cc`. CI was green on that head: Server, What changed
  and Vercel; Android and Contract were skipped. It closed #373 and #354.
- **Production built the merge itself.** Vercel reported the production deployment of
  `e30a71e` successful at 05:52:46 UTC. `/api/v1/warmup` answered `ok`, `0019`, `v2` `true`.
- **The tick ran on Postgres with its new commit.** At 05:56:19 UTC the self-check recorded all
  four checks `ok`, the `deploy` check reading «running main's head e30a71e». The commit before
  the sweep therefore ended its transaction without error on the database production runs,
  which #379 had only reasoned about.
- **The diary proxy** had failed once more and recovered at 05:20:27 UTC, before the merge
  (#365).

## What the batch before added: on SQLite a savepoint behaves as it does on Postgres (#373, #354)

Merged as #379 (`e30a71e`, 9 October 2026), from `fix/sqlite-savepoint`, on milestone 11. It
closes #373 and #354, and refers to #378. The branch was cut from `2f99ef6`, the head of #376,
whose content `main` holds since #376's merge, and carries 2 commits before this
close-out, to `bb9fce5`. Written on 9 October 2026, after #376 merged. No revision goes with it:
the schema stays at `0019`. It is the fix the 3b plan asks for before stage 3b-5, whose
`CreateHomework` writes through `homework.upsert`'s savepoint.

- **The defect.** pysqlite, and aiosqlite over it, sends no `BEGIN` before a `SELECT`. So on a
  session that had only read, `session.begin_nested()`'s `SAVEPOINT` opened the transaction
  itself, and its `RELEASE` committed it; a later rollback undid nothing. Every savepoint in
  `services/` met it, and on the test suite's and a developer's SQLite a refused write could
  keep a row that Postgres, which production runs, rolls back. #354 was the same defect, seen
  through a refused `UpdateTerm`.
- **The fix**, in `server/app/db.py`, for SQLite only: a `savepoint` listener sends `BEGIN`
  first when the driver has no transaction open, so a savepoint nests inside a transaction
  as it does on Postgres. Reads stay as the driver handles them.
- **Why not SQLAlchemy's documented recipe** (no implicit `BEGIN` from the driver, an explicit
  one on every transaction). Under it every transaction holds SQLite's lock from its first
  `SELECT`. The bot's middleware reads on every update, and the FSM storage then commits on a
  connection of its own: it waited out the busy timeout and failed «database is locked» on
  every step after a read. With write-ahead logging, 24 of 771 interleaving tests read
  snapshots older than the request they had just made, which Postgres would not.
- **One production change, in the tick** (`server/app/api/cron.py`): it commits before its sweep
  of stale conversations. A transaction this fix begins keeps its lock until it ends. The
  reminders' digest opens one at its savepoint, and the sweep commits on another connection,
  so on SQLite the tick waited thirty seconds and failed. Every claim of the tick has
  committed by then, so on Postgres the new commit ends an empty transaction.
- **Seven new tests.**
  - The issue's own probe: a savepoint that opens the transaction, then a rollback, leaves
    nothing.
  - A guard on the bot's busiest path: the middleware reads, the FSM storage commits, then
    the handler writes. It fails under either form of the recipe.
  - A tick that sends a digest and still sweeps a stale conversation.
  - The three commits #373's comment asked for: v1's `/me`, v1's
    `POST /homework/{id}/done`, and the bot's tick handler. Each test closes the session
    without that commit and finds no write.
  - The bot's tick put on is committed before its redraw.

  `test_v2_terms.py`'s refused term now asserts that no row is left, as #354 asked.
- **One defect filed**, #378: on SQLite a commit refused as «database is locked» goes back to
  the pool unfinished, and the next session commits it. It is the driver's handling, with or
  without this fix.

### Gates

All at `bb9fce5`, the head before this close-out. CI runs on the head the merge is made from,
and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed.
- **mypy**: no issues found in 231 source files.
- **The server suite.** `pytest -q -n 4`, run alone from `server/` at `57e281b`, gave **2846
  passed** in 1422 s, four workers rather than `-n auto` to spare the machine's faulty RAM.
  The seven places the `handover` skill names say 2846.
- **A mutation check.** With the three commits removed from v1's `me` and `homework_done` and
  from the bot's tick, sixteen tests fail on this engine, `test_me_issues_a_link_code_once_and_repeats_it`
  among them. On the old engine they passed.
- **A smoke check.** `uvicorn` on a fresh SQLite file answered `/api/v1/health` `ok`, and
  `/api/v1/warmup` `degraded` with schema `unknown`, the documented state of a database made by
  `create_all`. `scripts.init_db` then `scripts.seed_demo` made the demo class.
- **Review.** A review of the fix by the stronger model, the tick's change included, before
  the pull request.
- **The contract and Android** were not run: nothing under `proto/` or `android/` changed.

### What was deliberately left alone

- **#378**: it is not this defect, and neither causes nor cures it.
- **SQLAlchemy's recipe and write-ahead logging**, for the reasons above.
- **v1's notice seams** (#377).

### What nobody has verified in this batch

- **Postgres.** The listener does nothing there. The tick's new commit was reasoned about,
  not run, on Postgres: production runs it from the merge on.
- **The bot's long polling against a real token** on a local SQLite file: the smoke check ran
  with no token.

### After #376's merge: stage 3b-4 in production

None of this is code in #379, and a close-out never gets a close-out of its own, so it is
written here. The source is the session's own reads of 9 October 2026.

- **The merge, by the session**, after the five checks. #376 merged as `8cb3261` at 04:01:23
  UTC on 9 October 2026, pinned to `2f99ef6`. CI was green on that head: Server, Contract
  (Buf), What changed and Vercel; Android was skipped. It closed #374.
- **Production built the merge itself.** Vercel reported the production deployment of
  `8cb3261` successful at 04:02:32 UTC. A read a minute earlier still answered `501`
  `UNIMPLEMENTED` from the code before the merge. Read again at 04:02:21 UTC, after the
  deployment:
  - `/api/v1/warmup` answered `ok`, `0019`, `v2` `true`;
  - REST `GET /api/v2/me/tasks`, `GET /api/v2/me/calendarFeed`, `POST /api/v2/me/linkCodes`
    and `DELETE /api/v2/me/homeworkTicks/1` answered `401` `DEVICE_TOKEN_INVALID` with
    `WWW-Authenticate: Bearer`;
  - Connect `MeService/ListTasks` answered `401` `unauthenticated`.
- **#377 was filed** while writing 3b-5's task list: v1's notices to the class can turn a saved
  write into a 500. It is on the backlog.

## What the batch before added: a phone's own over v2 — its link, the calendar feed, its tasks and its homework ticks — stage 3b-4 of sub-project 3 (#273)

Merged as #376 (`8cb3261`, 9 October 2026), from `server-v2/3b-4`, on milestone 11. It closes
#374, and refers to #273, #373 and #375. The branch was cut from `main` at `128fe15`, the merge
of #372, and carries 10 commits before this close-out, to `39fcef0`. Written on 9 October 2026,
after #372 merged. No revision goes with it: the schema stays at `0019`. This is stage 3b-4 of
`docs/specs/2026-10-05-server-v2-design.md`, built by the task list for it in
`docs/specs/2026-10-05-server-v2-3b-plan.md`, one task at a time, each reviewed before the next.
v1 answers as before; v2 now answers forty-four methods.

- **Six services stopped committing**, by the controller's ruling for 3b-4, which 3b-8
  reuses: `tasks.add_task`, `set_done`, `delete_task` and `toggle_homework_done`,
  `calendar.ensure_calendar_token` and `linking.issue_link_code`.
  - v1's routers commit after the call.
  - The bot's handlers commit before they tell Telegram. The middleware's own commit comes
    after the handler, and a reply Telegram refuses would roll the write back. `CLAUDE.md` and
    the `server-bot` agent now say so.
  - The two retries that relied on a failing commit, a link code drawn twice and a racing
    tick, concede inside a savepoint. Four tests of `test_services.py` that read the service's
    own commit now make the caller's.
  - Task 1's review found the savepoint untested and a foreign-key violation swallowed. Its
    round of fixes added three tests showing that a collision keeps what the caller wrote
    earlier in the transaction. A tick on a homework deleted meanwhile now raises, instead of
    being reported as done.
- **The rules v1's `public.py` held moved into `services/` first**, with v1 calling them:
  - `tasks.create_task` and `update_task`: a task's homework of this class only, its
    reminder on the class's clock, and a patch with `done` through `set_done`;
  - `set_homework_done`, a tick set rather than toggled, and `LIST_MAX`;
  - `homework.homework_of`;
  - `linking.link_code_for`, `deep_link` and `unlink_self`;
  - `calendar.feed_url`, which the bot builds with too;
  - three sentences in `app/wording.py`.
- **Eleven methods, `MeService` whole:**
  - `UnlinkMe`, which on a phone that is not linked writes nothing and keeps its code;
  - `CreateLinkCode`, the code v1's `/me` shows, never cached; `GetMe` still mints nothing;
  - `GetCalendarFeed` and `CreateCalendarFeed`, for a linked account only. They give v1's
    address on `PUBLIC_BASE_URL`, `FEATURE_UNSUPPORTED` (`feature` `calendar_feed`) without
    it, and the minted address is never cached. Production sets `PUBLIC_BASE_URL`; Preview
    does not;
  - `ListTasks`, `GetTask`, `CreateTask` (`201`), `UpdateTask` (masked; v1's `POST …/done`
    is it with `done`) and `DeleteTask`. Somebody else's task is not found, the same as one
    that never was;
  - `CreateHomeworkTick` and `DeleteHomeworkTick`, either asked twice landing on one answer.
- **The error table gains one row**, `tasks.HomeworkNotInClass` as `VALIDATION_FAILED` on
  `task.homework_id`, read back on both paths by a named test. No reason is new, and 3b-4
  left `STAGES`.
- **`me.proto`** says, in a comment only, what the feed methods answer on a deployment with
  no public address.
- **Three defects filed:**
  - #374, fixed here: `CLAUDE.md` said nothing under `services/` commits, and it now says
    which writes still do, and why;
  - #373, not fixed here: on SQLite a savepoint that opens the transaction commits when it is
    released. It gets a pull request of its own before 3b-5;
  - #375, not fixed here: the bot's feed rotation commits before its journal line.

### Gates

The full suite ran once, at `c809eb7`, the head of the seven code tasks. The documents
(`39fcef0`) came after it, with one docstring in `services/linking.py`, and their own files
ran again. CI runs on the head the merge is made from, and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed, at `39fcef0`.
- **mypy**: no issues found in 231 source files, at `39fcef0`.
- **The server suite.**
  - `pytest -q -n 4`, run alone from `server/` at `c809eb7`, gave **2839 passed** in 1509 s,
    four workers rather than `-n auto` to spare the machine's faulty RAM.
  - The plan expected 2836. The three more are the tests of Task 1's round of fixes.
  - At `39fcef0`, `test_services.py` (126) and the document-reading tests (94) ran again.
  - The seven places the `handover` skill names say 2839.
- **The contract**, at `d4303f9`: `buf lint` exit 0, `buf breaking --against
  .git#ref=origin/main` exit 0, and `buf generate` reproduces the committed files, with
  `me_connect.py`'s four docstrings the only change.
- **CI on the head** is read before the merge; the «Contract» job runs, since `proto/`
  changed.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand
  from before.
- **Reviews.** Each of the seven code tasks was reviewed on its own, Task 1 by the stronger
  model, with one round of fixes. A final review of the whole branch found nothing to fix
  before the merge, and five things this close-out and the documents now say.

### What was deliberately left alone

- **3b-5 to 3b-8**, each summarised in the 3b plan, and **3c**.
- **v1's behaviour**. `GET /me` and `GET /calendar` still mint on a read. Any phone of the
  class still mints the feed over v1, and v1 builds its address on the request's own host
  when `PUBLIC_BASE_URL` is unset.
- **The services that still commit inside themselves**:
  - `linking.link_device` and `calendar.rotate_calendar_token`, which only the bot calls;
  - the diary's corrections, which are 3b-8's;
  - those `rpc/call.py` names, which commit on purpose.
- **#373**. Its fix changes how every SQLite transaction begins, and turns the suite's
  interleaved-session tests into lock waits, so it wants a run of its own.
- **#375**: v2 has no rotation.
- **A tick racing the deletion of its homework.** v2 answers `INTERNAL`, logged at error level
  and so reaching Sentry; v1 answers 500 and the bot shows its error, as before. Mapping
  `IntegrityError` in the error table would misclassify every other one.
- **A `remind_at` sent with an offset** is converted, as v1 converts it, though the contract
  writes a wall time.
- **The bot's own homework lookup** in its tick handler stays. The bot calls
  `toggle_homework_done` and commits after it.

### What nobody has verified in this batch

- **The eleven methods against Postgres.** Every v2 test ran on SQLite, the link code's and
  the tick's savepoints among them, and on SQLite a savepoint that opens the transaction
  commits when it is released (#373).
- **Three commits, on SQLite** (#373). v1's `/me`, v1's `POST /homework/{id}/done` and the
  bot's tick handler commit what a savepoint wrote as the transaction's first write. SQLite
  commits that on release, so their tests would stay green without the commit. #373 says how
  to test them once it is fixed.
- **The bot committing before it answers, through Telegram itself.** The tests hand the
  handlers a chat that reads the database from a session of its own whenever they speak.
- **The eleven on Vercel**, beyond the post-merge check, which asks four REST routes and one
  Connect method once, without a token.
- **A phone using any of them**: no APK calls v2 yet.

### After #372's merge: stage 3b-3 in production, a second host that could not reach the diary, and the owner's order

None of this is code in #376, and a close-out never gets a close-out of its own, so it is
written here. The source is the session's own reads of 8 and 9 October 2026 and the owner's
answers.

- **The merge, by the owner.** #372 merged as `128fe15` at 20:32:43 UTC on 8 October 2026,
  with CI green on `a2a69a4` (Server, Contract (Buf), What changed, Vercel; Android skipped).
  It closed #367, #369 and #370.
- **Production built the merge itself.** Vercel reported the production deployment of
  `128fe15` successful at 20:33:25 UTC. Read at 20:33:28 UTC:
  - `/api/v1/warmup` answered `ok`, `0019`, `v2` `true`;
  - REST `/api/v2/class/accessRequests` and `/api/v2/schools` answered `401`
    `DEVICE_TOKEN_INVALID`;
  - `/api/v2/schoolRegions` with «шк» answered `400` `VALIDATION_FAILED` on `query`, «Введите
    хотя бы 3 символа названия школы», which asks the directory nothing;
  - Connect `AccessRequestService/ListAccessRequests` answered `401` `unauthenticated`.
- **A second host for the diary's proxy could not reach the diary (#365).** The owner rented a
  VDS at Selectel, in St Petersburg, and the session set it up as the RUVDS one is: SSH by key
  only, and Squid by the same script.
  - From its address the diary dropped every TCP connection, on 443 and on 80, and so did
    `petersburgedu.ru`, `gov.spb.ru`, `gu.spb.ru`, `gosuslugi.ru`, `esia.gosuslugi.ru` and
    `kremlin.ru`. `mos.ru`, `nalog.gov.ru`, `ya.ru` and `vk.com` answered.
  - Every geolocation database read placed the address in Russia, so the cause is not
    geolocation. It is Selectel's own rule: access from its infrastructure to the
    e-government's public subnets is blocked, and «Нельзя разблокировать доступ к подсетям
    электронного правительства для VDS серверов» (`docs.selectel.ru`, «Заблокированные порты и
    интернет-ресурсы»). The press of September 2026 describes government portals filtering
    whole data-centre networks.
  - The owner deleted the server. Production stays on RUVDS, which still reaches the diary.
    The findings are on #365.
- **The owner's order for what follows**, given on 8 October: finish sub-project 3; then have
  the phone read the diary itself, for both diaries, in sub-project 4 if that breaks nothing in
  the plan, or else in 5 or 6; and before sub-project 4 starts, check live on the development
  machine everything the project records as unverified, installing what that needs.

## What the batch before added: access requests and the school directory over v2, and the first notices as effects — stage 3b-3 of sub-project 3 (#273)

Merged as #372 (`128fe15`, 8 October 2026), from `server-v2/3b-3`, on milestone 11. It closes
#367, #369 and #370, and refers to #273, #368 and #371. The branch was cut from `main` at
`5d2e530`, the merge of #366, and carries 11 commits before this close-out, to `0c14e9f`.
Written on 8 October 2026, after #366 merged. No revision goes with it: the schema stays at
`0019`. This is stage 3b-3 of `docs/specs/2026-10-05-server-v2-design.md`, built by the task
list for it in `docs/specs/2026-10-05-server-v2-3b-plan.md`, one task at a time, each reviewed
before the next. v1 answers as before; v2 now answers thirty-three methods.

- **The rules v1's routers held moved into `services/` first**, with v1 calling them:
  - answering yes, `requests.approve`: the role sent or the one asked for, through
    `access.approve_request`, whose `GrantRefused` now says `why` (`role_too_high` or
    `member_senior`) and looks each shell's sentence up in `app/wording.py`;
  - the anonymous directory's door, `directory.school_regions`: its order of checks, one
    bucket for both versions, and facts (`DirectoryThrottled`, `DirectoryDisabled`,
    `DirectoryUnavailable`) where v1 refused inline.

  The short query's sentence and the region hint's ceiling are `services/schools.py`'s
  (`QUERY_TOO_SHORT`, `MAX_REGION`), and the requests' and the directory's sentences are
  `app/wording.py`'s.
- **Five methods.**
  - `ListAccessRequests`.
  - `ApproveAccessRequest`: the ladder of «👥 Доступ»; `ROLE_GRANT_REFUSED` with `why`; the
    answer's `role` is the role the member holds.
  - `DeclineAccessRequest`.
  - `ListSchoolRegions`: anonymous, on v1's budget of twenty searches and its anonymous share;
    `THROTTLED`, `DIRECTORY_DISABLED`, `DIRECTORY_SPENT` and `DIRECTORY_UNAVAILABLE` in v1's
    words.
  - `ListSchools`: one search a call; AIP-158 paging, by a token that names the first school
    of the next page; the provider's own sentence when the directory is not configured or
    fails.
- **The first effects.** Whoever asked for a role is told in Telegram once the answer is
  committed (`Call.after_commit`, through `telegram_send.send`), never on a refusal, and a
  notice Telegram refuses leaves the decision standing. v1's notices keep their own
  `_build_bot` seams, which have built through `telegram_send` since #359, and no v1 test
  changed. The class notice is 3b-5's.
- **Two answers to one request at the same moment cannot both win (#370).** `pending_one`
  reads the request `FOR UPDATE`, for v1, the bot and v2 alike, so on PostgreSQL the second
  answer waits for the first one's commit and then finds nothing pending. Task 4's review found
  the race on `main`. The final review found that the bot still held the new lock across a
  call to Telegram when it refused a grant, and the handler now rolls back before the alert
  (`0e57004`).
- **The error table gains eight rows**, each read back on both paths by a named test.
  `ROLE_GRANT_REFUSED`, `DIRECTORY_DISABLED`, `DIRECTORY_SPENT` and `DIRECTORY_UNAVAILABLE`
  left `LATER`, and 3b-3 left `STAGES`.
- **`directory.proto`** says, in comments only, that the region is a hint and what a page size
  and a page token do (#369).
- **The suite empties `DADATA_TOKEN`**, so a key in the shell sends none of the sweeps'
  queries to the real directory.
- **The layering test's v1 routers include `app.api.directory`**, which v2 now serves the twin
  of, and `CLAUDE.md` names the directory's provider among what `rpc/` may import.
- **Defects filed**: #369 and #370, fixed here; #368, which is not; and #371, older than this
  branch, which is not either.
- **#367**, fixed at the branch's start (`9c944e4`): the tick's comment, `docs/architecture.md`
  and `docs/deploy.md` said the self-check runs before the diary keep-alive because the
  keep-alive goes through the Petersburg diary's proxy, which it never does; they now give the
  true reason, a regional «Сетевой город» server that hangs.

### Gates

The full suite ran once, at `5a10e5c`, the head of the six tasks; the final review's fix
(`0e57004`) and the documents (`0c14e9f`) came after it, and their own files ran again. CI runs
on the head the merge is made from, and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed, at `0c14e9f`.
- **mypy**: no issues found in 231 source files, at `0c14e9f`.
- **The server suite.** `pytest -q -n 4`, run alone from `server/` at `5a10e5c`, gave **2766
  passed** in 1702 s, four workers rather than `-n auto` to spare the machine's faulty RAM. The
  plan expected 2765; the one more is #370's test, which the plan predated. `0e57004` adds one
  test, run in its file with the five files around it (218 passed), and collection counts
  **2767**, the number the seven places the `handover` skill names now say.
- **The contract**, at `5a10e5c`: `buf lint` exit 0; `buf breaking --against
  .git#ref=origin/main` exit 0; `buf generate` reproduces the committed files.
- **CI on the head** is read before the merge.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand from
  before.

### What was deliberately left alone

- **3b-4 to 3b-8**, each summarised in the 3b plan, and **3c**.
- **v1's behaviour and its notice seams**: `_build_bot` and `_tell` stay in `api/edit.py`,
  `api/manage/requests.py` and `api/cron.py`.
- **The class notice** over `notify_subscribers`, which no 3b-3 method sends: 3b-5's, whose
  handlers are its first v2 callers.
- **#368**: v1's answer, the bot's card and the notice name the role asked for when a
  member already above it is approved; v2's answer names the role held.
- **#371**: every notice, v1's and v2's, waits up to aiogram's 60 seconds for Telegram, past
  the function's 30, so a committed decision can reach the phone as a `504`. It is older than
  this branch, and the fix is one timeout in `build_bot` for every sender at once.
- **A `role` no value of `Role` names, sent in JSON**, reads as no role and grants the one
  asked for: proto3's parser drops it before the handler, on both transports.
- **The two page tokens**, `ListAuditEntries`' and `ListSchools`', share no helper: their
  numbers mean different things, and the audit's has tests of its own.

### What nobody has verified in this batch

- **The five methods against Postgres**: every v2 test ran on SQLite, the directory's throttle
  and its allowance's upsert among them.
- **#370's lock on Postgres**: the test compiles the statement for PostgreSQL and finds
  `FOR UPDATE` in it, and the bot's test watches the transaction end before the alert; two
  transactions racing for one row were never run.
- **A notice through a real bot**: every v2 test hands `telegram_send` a fake. v1's same notice
  has gone out in production.
- **`ListSchoolRegions` and `ListSchools` against DaData itself**: every v2 test replaces the
  search.
- **The five on Vercel** beyond the post-merge check, which asks each service once without a
  token, and the anonymous search with a query too short to be counted.

### After #366's merge: production on the bumps, the proxy's next host, and a lost worktree

None of this is code in #372, and a close-out never gets a close-out of its own, so it is
written here. The source is the session's own reads of 6 to 8 October 2026 and the owner's
answers.

- **The merge, by the session**, after the five checks. #366 merged as `5d2e530` at 21:16:06
  UTC on 6 October 2026, with CI green on `0ca9b46` (Server, What changed, Vercel; Android and
  Contract skipped).
  - #345 and #346 closed as merged.
  - #344 closed a second after the merge without being marked merged, although its commit,
    `a0243d8`, is in `main`; a comment on it names #366.
- **Production built the merge itself.** Vercel reported the deployment ready at 21:16:22
  UTC, and `/api/v1/warmup` answered `ok`, `0019`, `v2` `true`. The `deploy` check still read
  «running main's head 5d2e530» at 19:20 UTC on 8 October.
- **The diary proxy still fails at times (#365).** The self-check's last recovery of it was at
  16:20:31 UTC on 8 October. The owner decided that the proxy moves to another host, Timeweb
  Cloud in St Petersburg, which waits for the new server's address. After it, a design for the
  phone reading the diary itself is to be written for the owner's approval.
- **#367 was filed** while mapping the diary's flow for that design, and fixed at this branch's
  start.
- **A worktree was deleted under the session** on 8 October at about 19:04 UTC, from outside
  it. Every branch survived, because refs live in the main repository. Two drafts kept only in
  git-ignored files were rebuilt from a session transcript and committed to the branch
  `pending/recovered-designs`, under `docs/specs/pending/`: the design for signing in to the
  diary on the provider's side, which the owner asked for on 5 October and has not reviewed
  yet, and the notes on the languages of Russia. 3b-3's own work had all been pushed, and
  lost nothing.

## What the batch before added: three dependency bumps, and the monitoring's first evening

Merged as #366 (`5d2e530`, 6 October 2026), from `deps/2026-10-06`, on milestone 7. It folds
#344, #345 and #346. The branch was cut from `main` at `c292c74`, the merge of #363, and
carries 9 commits before this close-out, to `620afac`. Written on 6 October 2026, after
#363 merged. No revision goes with it: the schema stays at `0019`.

- **Three bumps, merged from dependabot's own branches**, never retyped: `cryptography`
  50.0.2, the `sqlalchemy[asyncio]` floor at 2.1.2, and `fastapi` 0.142.2.
  - The lock's one conflict was `sentry-sdk`, which #359 added, beside `sqlalchemy`'s pin. It
    was resolved by taking both sides.
  - The lock was compiled again with the command in its header and came out unchanged, so no
    pin in it was edited by hand.
- **`server/pyproject.toml`'s floors match `requirements.in` again**, as
  `test_requirements_mirror.py` asks; dependabot does not touch that file.
- **`fastapi` 0.142.2 depends on `opentelemetry-api`**, which the lock already held for
  `pyqwest`. The cold-start test still passes.

### Gates

All at `620afac`, the head before this close-out, on the bumped versions installed from the
lock. CI runs on the head the merge is made from, and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed.
- **mypy**: no issues found in 228 source files.
- **The server suite.** `pytest -q -n 4`, run alone from `server/`, gave **2713 passed** in
  1580 s (26 min 20 s), four workers rather than `-n auto` to spare the machine's faulty RAM. The count
  did not move, and the seven places the `handover` skill names say 2713.
- **The contract** was not run: nothing under `proto/`, `buf.*` or `server/app/contract/`
  changed.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand from
  before.

### What was deliberately left alone

- **The three changelogs** were not read. The suite on the installed versions is the check.

### What nobody has verified in this batch

- **The bumped versions on Vercel**, until the merge deploys; the read after it is the next
  close-out's.

### After #363's merge: the monitoring's first evening

None of this is code in #366, and a close-out never gets a close-out of its own, so it is
written here. The source is the session's own reads of 6 October 2026 and the owner's
screenshots.

- **The merge, by the owner.** #363 merged as `c292c74` at 17:36:15 UTC on 6 October 2026,
  with CI green on `561d946` (Server, What changed, Vercel; Android and Contract skipped). It
  closed #362.
  - Vercel reported the deployment ready at 17:36:58 UTC.
  - `/api/v1/warmup` answered `ok`, `0019`, `v2` `true` at 17:39 UTC.
  - The `deploy` check read «running main's head c292c74» at 17:40:33 UTC.
- **The first real alerts reached the owner.** The diary proxy failed in the ticks of 17:12
  and 17:16 UTC, again at about 17:52, and at 18:00, each time with «no answer through the
  proxy: TimeoutError». The owner's chat got:
  - «🔴 Прокси дневника не отвечает» at about 17:12 UTC, and «🟢 Прокси дневника снова
    работает, простой 8 мин» at about 17:20;
  - the same pair at about 17:52 and 17:55, «простой 4 мин».

  So an alert goes out, its recovery follows with the downtime, and the claim on Postgres is
  cleared after it, at least in sequence.
- **Why the proxy failed (#365): two causes.** The alerts went on through the evening, a
  failure of three to eight minutes every half hour to two hours. `PetersburgClient` has the
  same five-second connect budget, so a family would have seen the same failures.
  - **The connection never reached the VPS** (17:12, 17:16, 17:52, 18:00 UTC: no line in
    Squid's log). It is not only Vercel's path: an SSH connection from the owner's home line
    timed out the same way at 20:42 UTC. That is the network in front of the VPS, and it is
    the owner's question for RUVDS.
  - **The tunnel opened and stalled for five seconds** (18:36 and 20:40 UTC, 5067 and 5065
    ms). The diary's A record lives an hour, so Squid resolves it again about hourly, and 8.8.8.8
    lost the A answer twice in 25 when it came paired with an AAAA one. Squid waited five
    seconds before asking again. At 20:44 UTC the session set Squid's
    `dns_retransmit_interval` to 1 second and put 9.9.9.9, which lost none, first. The old
    configuration is kept beside the new one on the VPS.
  - Filed as #365, with both causes and the options.
- **Sentry was off in production, and now is not (#364).**
  - Every cold start since #359's deploy had logged «SENTRY_DSN is set but unusable».
  - The shape check refuses only what `sentry_sdk` itself refuses, so the value was wrong. The
    owner pasted it into Vercel again.
  - The session redeployed production from the same commit. The next cold start, at 18:00:55
    UTC, logged nothing of the kind.
  - A transaction, `/api/v1/cron/tick`, reached Sentry at 18:04:13 UTC. #364 closed.
- **«📊 Проект» after #363 has not been looked at.** Whether Telegram still links
  `docs/deploy.md` there is unverified.

## What the batch before added: «📊 Проект» links nothing (#362), and #359 in production

Merged as #363 (`c292c74`, 6 October 2026), from `fix/project-screen-link`, on milestone 12. It
closes #362 and refers to #127. The branch was cut from `main` at `55314b6`, the merge of #359,
and carries 2 commits before this close-out, to `48c5522`. Written on 6 October 2026, after
#359 merged. No revision goes with it: the schema stays at `0019`.

- **«📊 Проект» names `docs/deploy.md` in `<code>`.** Telegram links a bare `name.tld` by
  itself, from the text alone, and `.md` is Moldova's domain, so the screen's first look at
  production drew `deploy.md` as a link to a stranger's site. Inside `<code>` Telegram links
  nothing. A test renders the screen with every kind of block and finds nothing shaped like
  `name.tld` outside `<code>`; it failed on the old sentence.
- **The `bot-message` skill names the trap** beside the other two of its kind, because no test
  of a renderer's markup can see a link Telegram adds.
- **One defect, filed before its fix**: #362, found from the owner's screenshot of the screen's
  first look at production.

### Gates

All at `48c5522`, the head before this close-out. CI runs on the head the merge is made from,
and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed.
- **mypy**: no issues found in 228 source files.
- **The server suite.** `test_project_screen.py` with `test_bot_commands.py` gave 127 passed,
  and `pytest --collect-only -q` counts 2713 tests, which the seven places the `handover` skill
  names say. The full suite was not run locally: the change is one constant and one test, and a
  full run on this machine is 26 minutes of its faulty RAM. CI's run on the head is the run of
  all 2713.
- **The contract** was not run: nothing under `proto/`, `buf.*` or `server/app/contract/`
  changed.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand from
  before.

### What was deliberately left alone

- **The monitoring plan's quotation of the old sentence**
  (`docs/specs/2026-10-06-monitoring-plan.md`), which records what was planned.
- **A check over every screen the bot sends.** A grep of the renderers for file- and host-shaped
  words outside docstrings found this one sentence; the new test covers «📊 Проект» alone.

### What nobody has verified in this batch

- **The changed sentence in a Telegram client**: nobody has looked at the screen since.

### After #359's merge: the monitoring in production

None of this is code in #363, and a close-out never gets a close-out of its own, so it is
written here. The source is the session's own reads of 6 October 2026.

- **The merge, by the session.** #359 merged as `55314b6` at 16:51:58 UTC on 6 October 2026,
  from `monitoring` at head `6b9b58c`. It closed #349, #358, #360 and #361.
  - The five checks held first: CI green on `6b9b58c` (Server, Vercel, What changed; Android
    and Contract skipped), `mergeable_state` clean, the gates local, milestone 12, no review.
  - The owner had allowed the session's merge in Claude Code's permission rules, after #356's
    had been refused by the auto-mode classifier.
- **Vercel deployed it by itself**: «Vercel: pending» four seconds after the merge, at
  16:52:02 UTC, and the deployment completed at 16:52:41. #349 did not recur.
- **Production read after it:**
  - `/api/v1/warmup` answered `status` `ok`, `schema` `0019`, `v2` `true` from 16:52:21 UTC,
    which closed the «База впереди кода» window `0019` had opened at 16:28;
  - `/api/v1/health` answered `200`.
- **The first tick on the new code, at 16:56:19 UTC**, wrote four rows of `health_checks`, all
  `ok`, and told the owner nothing:
  - `deploy` «running main's head 55314b6»: Vercel's system variables reach the function, and
    the read of GitHub with `GITHUB_READ_TOKEN` works. The tick at 17:04:14 UTC got
    `304 Not Modified` from GitHub, so the `ETag` held in the process works too;
  - `diary_proxy` «HTTP 200», in 609 ms;
  - `schema` «at 0019»;
  - `v2` «mounted».
- **«📊 Проект» and `/health` on production**, from the owner's screenshot at about 17:04 UTC.
  Every block drew:
  - the four checks ✅, since 19:56 Moscow time;
  - commit `55314b6`, with `main`'s head ✅; `fra1`, Python 3.12.14; the instance 11 minutes
    old;
  - the database at `0019`, 9.4 MB and two connections, so the two Postgres catalogue queries
    work;
  - the proxy ✅ in 428 ms; the last tick at 20:04 Moscow time, and the one before three
    minutes earlier;
  - no digests today, which is true: neither account has a morning or an evening digest
    switched on;
  - one class, two accounts, one phone in a day and three in a week, four phones with no build,
    and v2 on.

  The one wrong thing on it is #362. A first `/health` seemed to answer with the whole screen.
  Its message had most likely been rewritten by the buttons pressed under it («‹ Меню», then
  «⚙️ Класс» → «📊 Проект»): the webhook's log shows eight updates in thirty seconds, and
  `/health` draws only «🩺 Состояние» with «‹ Меню». Nobody asked the owner which buttons they
  pressed.

## What the batch before added: the deployment says when it is broken — monitoring (#349, #120)

Merged as #359 (`55314b6`, 6 October 2026), from `monitoring`, on milestone 12. It closes #349,
#358, #360 and #361, and refers to #120, #127 and #269. The branch was cut at `8035e54`, the head of
#356, before #356 merged — the session could not merge it, and the owner did — and `main` was
merged into it at `0b19609` once #356 had merged as `089accf`. It carries 16 commits after
`089accf` before this close-out, to `7218ee2`. CI then failed on one test, filed as #361 and
fixed in `5052df1`, after the close-out's first commit (`4b0cd19`). Written on 6 October 2026, after #356 merged.
The schema head moved from `0018` to `0019`, which the session applied through the Neon
connector to the branch `preview` at 15:35 UTC on 6 October 2026 and to production at
16:28 UTC, both before the merge. This is `docs/specs/2026-10-05-monitoring-design.md`,
built by the plan beside it, `docs/specs/2026-10-06-monitoring-plan.md`.

- **Every cron tick runs a self-check** (`services/health.py`) after the digests and the
  sweeps and before the diary keep-alive, because the keep-alive goes through the diary's
  proxy and can hold the request to its own hard stop when the proxy hangs. It asks four
  things: the schema, v2, the diary's proxy, and whether production runs `main`'s head. Each
  says `ok`, `failing` or `unknown`, and `health_checks` (revision `0019`) keeps what it said
  last.
  - The owner, every `OWNER_IDS` account, is written to when a check starts failing, when it
    comes back with how long it was down, and every six hours while it stays failing; never
    once per tick, and never for `unknown`. The rule is one pure function, `decide`.
  - An alert is claimed by a compare-and-set, so two ticks tell once, and a claim nobody
    received is given back.
  - It runs in its own guard, and a failed self-check rolls the session back so the
    keep-alive still runs. The tick's body is otherwise unchanged.
  - The self-check stops at 28 seconds of the request, and its checks stop five seconds
    before that, so an alert always has time to go out. A check the tick cut short that times
    out reads `unknown`, never a false alarm.
- **The schema check** reads a database ahead of the code — the window a revision applied
  before its merge opens — as `ok`, as `/api/v1/warmup` reads it, and behind as `failing`
  (#360).
- **The `deploy` check is #349's cure.** It reads `main`'s head from GitHub with an `ETag`
  held in the process, and production's commit from Vercel's system variables, which
  `config.deployment()` reads from the environment alone.
  - With the optional `GITHUB_READ_TOKEN`, a fine-grained read-only token, the request is
    authorized and its `304`s are free.
  - Without it GitHub is asked anonymously, and an anonymous `304` counts against the sixty an
    hour (the Task 4 review read GitHub's documentation).
  - A refusal is `unknown`, never `failing`. It names the setting when the token is missing,
    and says «the token was refused» when one was sent.
- **A neutral sender**, `app/telegram_send.py`: `build_bot`, `close_bot` and `send`, which
  never raises. The tick and v1's two notice seams build through it, and `app.bot.bot`
  imports `build_bot` back. 3b-3 reuses it, and the 3b plan says so now.
- **Sentry**, where `SENTRY_DSN` is set and nowhere else (`app/observability.py`).
  - Each error goes with its type, its stack, its route template, the commit and
    `VERCEL_ENV`, and 5 % of requests go as a route and a duration.
  - Two hooks rebuild every event from a list of what may leave, and a request carrying a
    diary token and a child's name leaves with neither (152-ФЗ).
  - Release-health sessions and client reports are off, and a caller cannot force the sample.
  - Without the setting nothing of Sentry is imported. A malformed `SENTRY_DSN` is announced
    as off and never stops the start.
- **«📊 Проект» in the bot**, `/project` and `/health`, and a button on «⚙️ Класс», for an
  `OWNER_IDS` account alone. To anybody else they answer as an unknown command. It reads
  and writes nothing.
- **The external clock's documents**: `docs/deploy.md` says the owner set up cron-job.org on
  5 October, names its failure email, after three failures in a row, as the one alarm for a
  server that is down, and lists the dashboards.
- **Three defects, each filed before its fix**:
  - #358: `test_client_version_revision.py` pinned the head to `0018`. It asks for `0018`'s
    own place in the chain now.
  - #360: the schema check's alarm in the window above, found by the whole-branch review.
  - #361: `test_project_screen.py`'s helper read the clock a second time for the instance's
    start, so the screen said «Экземпляр жив: 11 мин» for twelve wherever consecutive
    readings differ. That is CI's Linux, every run, and never this Windows machine, where
    99,957 of 99,999 consecutive readings were equal. It failed CI on `4cb751a` and on
    `4b0cd19`, unseen the first time because the machine went down; every local run passed.
    The helper reads the clock once now.
- **The whole-branch review answered «with fixes»**, with no Critical finding, and two commits
  made them (`4fe6f3d`, `c12daa8`; `7218ee2` then counted the tests):
  - #360;
  - a «🟢» that a tick had no time to send now clears its claim, instead of being sent later
    with the wrong downtime;
  - `send` keeps what it delivered when closing the bot raises;
  - an expired `GITHUB_READ_TOKEN` says so;
  - `0019`'s own test no longer pins the head a second time;
  - the Sentry SDK's import is inside the start's guard;
  - the docstrings say where the self-check runs.

  The machine went down during that fix's first full run, at 39 %, and the session after it
  checked the tree for zero-filled files, found none, reviewed the uncommitted fix, ran each
  new test red against the code before it, and then committed it.

### Gates

All at `7218ee2`, the head before this close-out. CI runs on the head the merge is made from,
and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed.
- **mypy**: no issues found in 228 source files.
- **The server suite.** `pytest -q -n 4`, run alone from `server/`, gave **2712 passed** in
  1583 s (26 min 23 s). It used four workers rather than `-n auto`, to spare the machine's faulty RAM.
  The seven places the `handover` skill names say 2712.
- **The contract** was not run: nothing under `proto/`, `buf.*` or `server/app/contract/`
  changed.
- **CI on the head** is read before the merge.
- **After the close-out**, `5052df1` changed one test helper and nothing else. On it,
  `test_project_screen.py` with `test_bot_commands.py` gave 126 passed, and
  `test_project_screen.py` under a clock that moves a microsecond per call gave 7 passed,
  where it failed before the change; ruff is clean.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand from
  before.

### What was deliberately left alone

- **v1's `_tell` helpers**, for 3b-3, which reuses `telegram_send`.
- **v2's own `INTERNAL` answers** reach no Sentry: `invoke` turns the exception into a
  `ConnectError` before any integration sees it.
- **The exceptions the tick catches and logs itself** — the keep-alive's and the self-check's
  — are logged and not sent to Sentry; the logging integration is off on purpose.
- **A send that times out after one owner got the alert** gives the claim back, so that owner
  can get it twice on the next tick (T4-m6, accepted).
- **A recovery during two ticks at once can go untold.** A tick with no time left clears the
  «up» it cannot send, and a tick overlapping it that could have sent it then finds the claim
  gone and stays silent. A recovery that does not get through is logged and not repeated
  either way; found by the final fix's review, and accepted.
- **Request counting in the database**, which the design rules out: the request graphs are
  Vercel's and Sentry's.
- **#120's `DADATA_TOKEN` half**, which is the owner's.

### What nobody has verified in this batch

- **The self-check in production** until the post-merge read, and a real alert in the
  owner's chat.
- **Anything of it on Postgres**: the claim's compare-and-set on `last_alert_at`, the two
  catalogue queries of «📊 Проект», and the screen itself.
- **Two ticks at once**: they are tested in sequence, not concurrently.
- **Vercel's system variables reaching the function**, and `VERCEL_REGION` at runtime.
- **An event reaching Sentry.** The DSN is set, for Production, by the owner on 6 October.
  Nobody has seen an event arrive, or knows whether the SDK's background transport sends
  before a frozen Vercel instance is reaped: nothing flushes after a request (T6-w1). If the
  owner's first real error never shows in Sentry, a bounded `flush` is the remedy.

### After #356's merge: stage 3b-2 in production, and what followed

None of this is code in #359, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 6 October 2026.

- **The merge, by the owner.** #356 merged as `089accf` at 10:40:19 UTC on 6 October 2026,
  from `server-v2/3b-2` at head `8035e54`. It closed #353.
  - The session ran the five checks at 08:39 UTC: CI green on `8035e54` (Server, Contract, the
    Vercel preview; Android skipped), `mergeable_state` clean, the gates local, milestone 11,
    no review.
  - Its merge call was refused by Claude Code's auto-mode permission classifier, and the
    owner merged it by hand.
- **Vercel deployed it by itself**: the production deployment of `089accf` was created at
  10:40:22 UTC, three seconds after the merge. #349 did not recur.
- **Production read at 11:55 UTC:**
  - `/api/v1/warmup` answered `status` `ok`, `api_version` 1, `schema` `0018`, `v2` `true`;
  - REST `/api/v2/class`, `/class/bellSchedules`, `/class/timetable` and `/class/terms`
    without a token answered `401` in Google's body, with `DEVICE_TOKEN_INVALID`;
  - Connect `BellService/ListBellSchedules` answered `401` `unauthenticated`;
  - `/api/v1/health` answered `200`.

  Before the merge, at 08:13 UTC, the same four REST paths and the Connect call answered
  `501`.
- **What the owner did and decided on 6 October:**
  - answered the plan's four questions: close #349 with #359; the GitHub token left to the
    session, which added it; Sentry for Production only; cron-job.org's failure email after
    three failures in a row;
  - set `SENTRY_DSN` in Vercel for Production, and `GITHUB_READ_TOKEN` for Production, Preview
    and Development, read back by the session as keys, never values;
  - gave a standing yes to every additive, non-cascading revision, `0019` among them, and
    kept a conversation for the destructive or cascading ones.

## What the batch before added: bells, the timetable and the class over v2 — stage 3b-2 of sub-project 3 (#273)

Merged as #356 (`089accf`, 6 October 2026), from `server-v2/3b-2`, on milestone 11. It closes
#353 and refers to #273 and #354. The branch was cut from `main` at `09e17bd`, the merge
of #350, and carries 11 commits before this close-out, to `c83d532`. Written
on 6 October 2026, after #350 merged. No revision goes with it: the schema stays at `0018`.
This is stage 3b-2 of `docs/specs/2026-10-05-server-v2-design.md`, built by the task list for
it in `docs/specs/2026-10-05-server-v2-3b-plan.md`. v1 answers as before; v2 now answers
twenty-eight methods.

- **The rules v1's routers held moved into `services/` first**, with v1 calling them:
  - the bells' patch, `bells.update`: the rename, then the rows, then the default, with
    `DefaultRequired` for `is_default` false;
  - the timetable's import, `timetable.import_paste`, which also previews without writing,
    with `PasteEmpty` for a paste with no day;
  - the class card's patch, `classes.update`, and `classes.timezone_label`.

  The sentences v1 and v2 both answer with are `app/wording.py`'s, `PUT /days`' refusal of an
  empty schedule included.
- **Fifteen methods.**
  - `ListBellSchedules` and `GetBellSchedule`.
  - `CreateBellSchedule`: `201`.
  - `UpdateBellSchedule`: one masked update for v1's two writes; `silenced_lessons` counted
    once; `EMPTY_BELL_SCHEDULE`, and `VALIDATION_FAILED` on `schedule.is_default`.
  - `DeleteBellSchedule`: `RESOURCE_IN_USE`, with what uses the schedule.
  - `GetTimetable`, and `ImportTimetable` with `validate_only`, a preview that writes nothing.
  - `GetClass`, `UpdateClass` (masked; a join mode masked and left unspecified is refused) and
    `GetClassStats`.
  - `DeleteClass`, the owner's, after which the caller's token is dead.
  - `GetTermScheme` and `ListTerms`, which never seed; `UpdateTermScheme` and `UpdateTerm`, with
    `TERM_BOUNDS_REFUSED` in the service's own sentence.
- **The error table gains eight rows**, each read back on both paths by a named test.
  `EMPTY_BELL_SCHEDULE` and `TERM_BOUNDS_REFUSED` left `LATER`, and 3b-2 left `STAGES`. A
  violation of a whole message now names the message (`errors._where`).
- **The class card is never cached**: `GetClass` and `UpdateClass` answer with
  `Cache-Control: private, no-store`, because the card carries the join code.
- **`timetable.proto`** says what a preview counts, in comments only.
- **One defect, filed before its fix**: #353, three tests of 3a that took `GetClass` for
  a method nobody serves and would have failed once it was served. They take a method out of
  `HANDLERS` for their own run now.
- **The whole-branch review answered «ready to merge», with no Critical or Important
  findings, and one commit made a final fix** (`c83d532`): two proto comments, regenerated;
  the «send a mask» sentence in `docs/api.md`; `rest/__init__.py`'s docstring naming what is
  no-store, and #357; and two pinned refusals the review found untested.

### Gates

All at `c83d532`, the head before this close-out. CI runs on the head the merge is made from,
and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed.
- **mypy**: no issues found in 221 source files.
- **The server suite.** `pytest -q -n auto`, run alone from `server/` at `c83d532`, gave 2621
  tests: 2620 passed, and one xdist worker crashed on
  `test_v2_window.py::test_a_matching_tag_answers_not_modified_on_both_paths[weak]` — the
  machine's own fault, a known condition of its faulty RAM, not the test's. That file passed
  alone, 18/18. The seven places the `handover` skill names say 2621.
- **The contract**: `buf lint` exit 0; `buf breaking --against .git#ref=origin/main` exit 0;
  `buf generate` reproduces the committed files.
- **CI on the head** is the clean run at `c83d532`, and the controller reads it before the
  merge.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand from
  before.

### What was deliberately left alone

- **3b-3 to 3b-8**, each summarised in the 3b plan, and **3c**.
- **v1's behaviour**: `/manage/terms` still seeds on a read, and v1's two bell writes stay two.
- **An `UpdateBellSchedule` or an `UpdateClass` without a mask that sends the resource as it
  was read** writes what it sends: a schedule's rows again, with a `bells.edit` line, and a
  line for each of the card's fields, as v1's `PATCH` would.
- **`ImportTimetable`'s preview counts the lessons the paste holds**, not those an apply would
  write: a lesson with no bell is found only on apply, as in the bot's preview.
- **`substitutions_upcoming` counts substitutions and special days together**, as v1's
  `overrides_upcoming` did.
- **#354's fix is left for its own pull request**: it changes every SQLite test's transaction
  shape, because the savepoint `terms.ensure` seeds commits on release instead of rolling
  back.
- **The bot's device page can still draw fewer phones than the buttons under it** (#352): 3b-2
  touches neither the bot nor the page.

### What nobody has verified in this batch

- **The fifteen methods against Postgres**: every v2 test ran on SQLite, the import's bulk
  delete and insert, the bells' bulk delete and the class's cascade among them.
- **The year's turn on 1 September for a class in a zone far from Moscow**: `current_year`
  reads the class's own clock, and every test ran on the day it ran.
- **The card's `Cache-Control` through Vercel's edge**: the tests read it from the app.
- **A refused `UpdateTerm` keeping nothing**, which is Postgres's behaviour and no test's: on
  SQLite, where every test ran, the year's set `terms.ensure` seeded in a savepoint stays
  (#354), and the test allows it.
- **The fifteen on Vercel** beyond the post-merge check, which calls each new service once
  without a token.
- **#355's cause**: `test_an_admin_may_revoke_the_phone_in_their_hand` failed once in a full
  parallel run, passed alone, and did not reproduce in two further parallel runs of the v2 and
  rpc files.

### After #350's merge: stage 3b-1 in production, and what followed

None of this is code in #356, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 6 October 2026.

- **The merge.** #350 merged as `09e17bd` at 22:20:15 UTC on 5 October 2026, pinned to the
  head `dae140c` that was checked first. The five checks:
  - CI green on that head: Server, Contract, and the Vercel preview;
  - `mergeable_state` clean;
  - the gates run locally;
  - milestone 11;
  - no review requested.
- **Vercel deployed it by itself this time.** «Vercel is deploying» showed 24 s after the
  merge, and production served the new code by 22:21:00 UTC. #349, the dropped deploy of
  #342's merge, did not recur. Keep #349 open: the monitoring design's `deploy` check is its
  cure, and one good deploy does not close it.
- **Production read at 22:21 UTC:**
  - `/api/v1/warmup` answered `status` `ok`, `api_version` 1, `schema` `0018`, `v2` `true`;
  - REST `/api/v2/class/auditEntries`, `/class/devices` and `/class/subjects` without a token
    answered `401` in Google's body, with `DEVICE_TOKEN_INVALID`;
  - Connect `SubjectService/ListSubjects` answered `401` `unauthenticated`;
  - `/api/v1/health` answered `200`.
- **The window `0018` made** («База впереди кода» from 22:06 UTC, when `0018` went on) closed
  at that deploy.
- **The owner did nothing in `HANDOVER.md`'s section 7 between the merges**, so nothing moves
  out of it. They are asleep, and this batch ran overnight.

## What the batch before added: the class's records over v2 — stage 3b-1 of sub-project 3 (#273)

Merged as #350 (`09e17bd`, 5 October 2026), from `server-v2/3b`, on milestone 11. It closes
#347, #348, #351 and #118, and refers to #273 and #349. The branch was cut from `main` at
`8d779ef`, the merge of #342, and carries 14 commits before this close-out, to `a1a52b6`.
Written on 6 October 2026, after #342 merged. The schema head moved from `0017` to `0018`,
which the session applied through the Neon connector to the branch `preview` at 21:26 UTC on
5 October and to production at 22:06 UTC, both before the merge. This is stage 3b-1 of
`docs/specs/2026-10-05-server-v2-design.md`, built by the plan beside it,
`docs/specs/2026-10-05-server-v2-3b-plan.md`, which also summarises 3b-2 to 3b-8. v1 answers
as before; v2 now answers thirteen methods.

- **The manage routers' shared rules moved into `services/` first**, with v1 calling them:
  the member names and the class's wall clock (`services/manage/classes.member_names`,
  `services/clock.wall`), the dictionary read that adopts nothing
  (`subjects.dictionary_of`, which v1's `/subjects` now reads too), the rename-then-details
  patch (`subjects.update`), and a page of the journal keyed on its last line
  (`audit.older_than`, `journal.page_after`). The sentences v1 and v2 both answer with are
  `app/wording.py`'s.
- **Nine methods.**
  - `ListAuditEntries`: AIP-158 paging, with an opaque token that names the last line
    served, so a line written between page turns moves nothing.
  - `ListClassDevices`.
  - `RevokeClassDevice`: idempotent, one audit line.
  - `UnlinkClassDevice`: `CLASS_DEVICE_NOT_LINKED`.
  - `ListSubjects` (no adoption) and `GetSubject`.
  - `CreateSubject`: `201`; `RESOURCE_EXISTS`.
  - `UpdateSubject`: AIP-134's mask, read once for every `Update…` by `rpc/masks.py`, in
    lowerCamelCase over JSON; `SUBJECT_RENAME_CLASH`.
  - `DeleteSubject`: `RESOURCE_IN_USE`.
- **Each phone's last app version**, `device_tokens.client_version` (revision `0018`,
  additive). The gate writes it beside `last_seen_at` and on its clock, and v1 never does.
  It shows in v2's `ClassDevice` (a new optional field) and as «сборка N» in the bot's
  «📱 Устройства». v1's `/manage/devices` keeps its shape.
- **The error table's later reasons name the stage that brings each** (`STAGES`, `LATER`,
  `HELD_BY`). A stage takes itself out of `STAGES` when it is done, so a reason it forgot
  in `LATER` fails.
- **Three defects, each filed before its fix**: #347, #348 and #351.
  - #347: the 3a plan's quoted `/warmup` answer, which the head test read as a claim once the
    head moved.
  - #348: a v2 test patched `get_settings()` while the served app reads the `Settings` the
    dishka container cached. After any of eight modules cleared the cache, a minimum-version
    patch missed the gate, depending on test order. The `served_settings` and
    `settings_cache_cleared` fixtures fix it, and the regression test fails on a fixture that
    reverts.
  - #351: the contract and `docs/api.md` promised that a device's owner was never the
    Telegram id, while the owner falls back to the numeric id on purpose (an id is what an
    admin can act on). The documents were corrected, and the behaviour was kept.
- **The whole-branch review asked for fixes, and three commits made them** (`94b2896`,
  `259fb55`, `a1a52b6`): #351's wording; the read tests now assert the write rule they claim
  (a write happened, and none falls outside the one rule, which is a `conftest.py` fixture);
  the no-echo sweep reaches into message fields; the audit keyset states `created_at <=` the
  anchor so Postgres can bound the index range; and the counts.
- **The documents say what Preview is** (#118): `docs/deploy.md` lists Preview's own
  variables and the four it shares with Production, and says a revision goes to the Neon
  branch `preview` when its pull request is pushed and to production before the merge. It also
  says that cron-job.org drives the tick since 5 October and `reminders.yml` is the fallback.

### Gates

All at `a1a52b6`, the head before this close-out. CI runs on the head the merge is made from,
and the merge waits for it to be green.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed.
- **mypy**: no issues found in 218 source files.
- **The server suite.** `pytest -q -n auto`, run alone from `server/`, gave **2527
  passed**, the run the final fix's commit records. The seven places the `handover` skill
  names say 2527. The run at `fb94f5e` gave 2521 in 787.80 s (13 min 7 s), and the final fixes
  added six tests.
- **The contract**: `buf lint` exit 0; `buf breaking --against .git#ref=origin/main` exit 0;
  `buf generate` reproduces the committed files.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand from
  before.

### What was deliberately left alone

- **3b-2 to 3b-8**, each summarised in the 3b plan with what it moves, its errors, its effects
  and its open questions, and **3c**.
- **v1's `/manage/devices` without `client_version`**: the design changes no v1 answer, and a
  phone that speaks only v1 never sends the header (the 3b plan, Ruling 7).
- **v1's manage list still adopts**, and v2's does not (decision 10).
- **An `UpdateSubject` without a mask that sends a subject as it was read** writes a log line
  per field it sends, as v1's `PATCH` does.
- **v2 still gives an unnamed member's numeric id as `owner`** (#351): decided as wording, not
  behaviour, and put to the owner.
- **The bot's device page can draw fewer phones than the buttons under it** when owners have
  long full names (#352): filed, and not fixed in #350.

### What nobody has verified in this batch

- **The nine methods against Postgres**: every v2 test ran on SQLite, the journal's keyset
  query among them. On Postgres the stamps compare as timestamps, where SQLite compares them
  as strings.
- **`X-Lessons-Client` from an APK**: none sends it yet, so every `client_version` in
  production is null and «сборка» shows on no phone.
- **The nine on Vercel** beyond the post-merge check: it calls each new service once without
  a token.
- **A preview of this branch** was not read: the session's Vercel connector lacks the team's
  scope, so a protected preview URL answers it `403`. CI's Vercel check reported the preview
  built.

### After #342's merge: stage 3a in production, and what the owner answered

None of this is code in #350, and a close-out never gets a close-out of its own, so it is
written here. The source is the controller's notes of 5 October 2026.

- **Vercel built no production deployment for the merge (#349).**
  - The merge happened at 14:54:09 UTC. The only build was a Preview, from the `dev` push of
    the same commit at 14:57:43, and production served `175ff42` until the owner promoted
    that Preview at 15:40 UTC.
  - Vercel never started on the push to `main`: `8d779ef` has no «Vercel is deploying» status
    before the `dev` push's, and no deployment from `main`, not even a canceled one.
  - So the Ignored Build Step did not skip it, and the Production Branch is `main`, because
    #335, merged the same way that morning, built from `main` three seconds after its merge.
  - The push event did not reach Vercel, or was not acted on. The monitoring design's
    `deploy` check is the cure; until it exists, read production after every merge.
- **Production after the promote:**
  - `/api/v1/warmup` reported `status` `ok`, schema `0017` and `"v2": true`;
  - REST `/api/v2/diary/capabilities` answered `200` with `private, no-store`;
  - Connect answered `200` in JSON and in binary (`application/proto`, 180 bytes);
  - native gRPC got `415` with the guard's sentence, so Vercel's bridge reports HTTP/1.1;
  - `/api/v2/me` without a token answered `401 DEVICE_TOKEN_INVALID` in Google's body;
  - `/api/v1/health` answered `200`.
- **The diary proxy went down from about 15:20 to 16:06 UTC.**
  - The VM was up and its outbound traffic worked, while nothing inbound arrived, not even
    ping.
  - The owner's password reset in the RUVDS panel had rebooted it and regenerated its SSH host
    key, which the console confirmed.
  - From 16:13 UTC everything answered again, and production's made-up Petersburg session
    got `409` through the proxy again.
- **The owner answered:**
  - **Preview first held Production's variables, and by that evening had its own (#118).**
    - Its own `DATABASE_URL`, on the Neon branch `preview`, which was made from production at
      18:55 UTC with its data: one class and 22 devices.
    - A second bot's `BOT_TOKEN` and `BOT_USERNAME`, and its own `WEBHOOK_SECRET` and
      `DIARY_SECRET`.
    - No `CRON_SECRET`, `DADATA_TOKEN` or `PUBLIC_BASE_URL`.
    - The shared keys are `RUN_BOT` (`false`), `OWNER_IDS`, `TIMEZONE` and `DIARY_PROXY_URL`.
    - These were read as keys only, with no value decrypted.
    - Every revision now goes to `preview` when its pull request is pushed, then to
      production before the merge, and `0018` was the first to go that way.
  - **The real Petersburg account's password is right, but the account needs a code from SMS
    or MAX.** The app has no second-factor step and tells the parent the password is wrong:
    #343, on milestone 10, a sub-issue of #109, `needs:device`.
- **The external cron is connected** (#120's first half). The owner set up cron-job.org at
  about 18:45 UTC. Production has `CRON_SECRET`: a tick without it answers
  `403 Bad cron secret`. Whether the service sends the matching secret shows only in its own
  run history, which the owner reads; `200` with JSON means yes.
- **Sentry, for the monitoring work to come.** The owner connected Sentry. At the owner's
  request the session created the project `lessons` in the organisation `hubdpi`, in the EU
  region. Its DSN went to the owner for Vercel's `SENTRY_DSN`, and no code reads it yet.
- **Decided by the owner, not yet built.** Diary sign-in moves to the diary's own page in an
  in-app browser, which takes only the diary's session; this reverses the «no WebView, no
  Госуслуги» decision for the diaries, and keeps it for ТОР. The app is also to gain the
  languages of Russia, in settings in the style of Essentials. Each comes as its own design
  and pull request.

## What the batch before added: v2 served beside v1 — stage 3a of sub-project 3 (#273)

Merged as #342 (`8d779ef`, 5 October 2026), from `server-v2/3a`, on milestone 11. It closes #336, #337, #338, #339, #340 and #341, and
refers to #273. The branch was cut from `main` at `175ff42`, the merge of #335, and carries 23
commits before this close-out, to `d501b42`. Written on 5 October 2026, after #335 merged.
The schema head did not move. This is stage 3a of `docs/specs/2026-10-05-server-v2-design.md`,
built by the plan beside it: v1 answers exactly as before, and v2 now answers too, four
methods of it.

- **The v1 rules v2 needs moved into `services/` first**, with v1 calling them: the join flow
  (`services/join.py`), the window's tag and v2's school year (`services/window.py`), the
  class's clock and the date bounds (`services/clock.py`), a device's access
  (`linking.Access`), and the four limiters with the device cap and the diary's attempt
  (`security.py`, one instance each). `caller_bucket` reads header lines and a peer host.
- **`app/rpc/` and `app/rest/` serve v2**: one method table read from the descriptors, one
  gate (client version, the diary's switch before any token, the bearer, the link, the role),
  one `invoke` per call (scope, handler, the one commit, then effects), one error table, the
  seventeen Connect apps at `/api/rpc` behind a `415` for native gRPC and a decoding guard,
  and the REST transcoder under `/api/v2`. `main.mount_v2` answers `503` there if v2 will not
  import.
- **Four methods**: `GetScheduleWindow` (a school year, terms computed rather than seeded,
  a strong tag and `not_modified`), `GetMe` (no code minted), `GetDiaryCapabilities` (v1's
  answer in v2's shape), `CreateDevice` (v1's flow, on v1's budget). `WatchClass` refuses with
  `FEATURE_UNSUPPORTED`. `MIN_CLIENT_VERSION` is a new optional setting.
- **`google/rpc` is generated** beside `google/api`, pinned to `buf.lock`'s googleapis commit.
- **`/api/v1/warmup` gains an additive `"v2": true|false`**, so a v2 that fell back to its
  `503`s is visible. Its `status` is not changed by it.
- **`Cache-Control: private, no-store`** goes on REST answers of the diary's GETs, of
  `GetCalendarFeed` (its answer is a secret URL) and of `CreateDevice` (its answer is a device
  token). The window keeps v1's answer: an ETag and no `Cache-Control`.
- **The `v2` test harness**: `v2.connect`, `v2.rest` and `v2.both`, which asserts one outcome
  on both transports. An unreadable answer is never equal to another.
- **Six defects were found on the branch, each filed before its fix:**
  - #337: a body claiming gzip that was not gzip gave a `500`;
  - #338: a header or query that is not UTF-8 gave a `500` quoting the exception. It is now
    read as latin-1, as v1 reads it;
  - #339: a REST JSON body with a lone surrogate decoded where Connect refused it, then gave a
    plain-text `500`;
  - #340: REST read any body as JSON, so a cross-site simple POST could spend the join budget
    v1 and v2 share. REST now takes `application/json` or `+json` only;
  - #341: REST now refuses a compressed body, and Connect's encode failure is a logged
    `INTERNAL` with the fixed sentence;
  - #336: a sentence of the documents left `DIARY_PROXY_URL` out of what compose forwards.
- **How it was built and reviewed**: eleven tasks, each with a review of the spec and the
  quality; further review rounds on Tasks 5, 6, 7, 8, 9 and 10; and a review of the whole
  branch, «Ready to merge: Yes», whose six Minors are all fixed in `d501b42`. The ledger is
  git-ignored scratch and is not in the repository.

### Gates

All at `d501b42`.

- **ruff**: `ruff check app tests scripts migrations`, all checks passed.
- **mypy**: no issues found in 214 source files.
- **The server suite.** `pytest -q -n auto`, run alone from `server/`, gave **2437 passed** in
  731.59 s (12 min 11 s). The seven places the `handover` skill names say 2437.
- **The contract**, per the review of the whole branch: `buf lint` exit 0;
  `buf breaking --against .git#ref=175ff42` exit 0; `buf generate` reproduces the 48
  committed files.
- **CI on the head** is read before the merge.
- **Android** was not run, because nothing under `android/` changed; its 1635 tests stand from
  before.

### What was deliberately left alone

- **Stage 3b**: the other 71 unary methods, the per-provider diary registry, and the Telegram
  notices as effects. **Stage 3c**: the host, native gRPC, and `WatchClass`'s stream.
- **#302 is not 3a's**: #303 fixed v1 on 5 October 2026, and v2's gate asks the diary's switch
  before any token on its own.
- **Ruled out of scope during review**, each with its reason in the ledger:
  - `404`, `405` and `307` under `/api/v2` come in FastAPI's `{"detail"}` shape;
  - connectrpc's own messages repeat the caller's own `Connect-Protocol-Version`,
    `Connect-Timeout-Ms` and `Content-Encoding` header values;
  - the native-gRPC guard keys on `http_version`;
  - the window sends no `Cache-Control`: RFC 9111 §3.5 keeps shared caches off answers to
    requests that carry `Authorization`, and `no-store` would defeat the ETag;
  - an unusable `MIN_CLIENT_VERSION` fails at import, as `TRUSTED_PROXY_HOPS` does;
  - a websocket scope under `/api/rpc` gets no explicit close;
  - a raising `rollback()` masks a refusal.
- **v1's `/join`** stays reachable through a body with no `Content-Type` until v1 is retired
  (sub-project 5). #340 closed that door for REST v2 only.
- **An import-time ceiling** in `test_cold_start.py` (the design's decision 8).

### What nobody has verified in this batch

- **v2 on production, and Connect on any deployment.** `connectrpc`, the generated contract,
  `protobuf-py-ext` and `pyqwest` do import on Vercel, and `mount_v2` mounted v2 there: Vercel's
  Preview deployment of `d501b42`, `lessons-git-server-v2-3a-codeilluminators.vercel.app`,
  behind Vercel Authentication, was read by the owner in their own browser on 5 October. It
  answered `/api/v1/warmup` with `"v2": true`, and REST `GET /api/v2/diary/capabilities` with
  JSON naming the NetSchool regions. Only those two were read; Connect was not called. The
  production deployment is checked after the merge, Task 11 Step 10 of
  `docs/specs/2026-10-05-server-v2-3a-plan.md`, and the fail-safe mount is there for a failure.
- **v2 against Postgres**: every v2 test ran on SQLite.
- **`x-vercel-forwarded-for` reaching a v2 call's bucket**: held by unit tests of
  `caller_bucket`, never through Vercel's proxy.
- **What `http_version` Vercel's Python bridge puts in the ASGI scope.** The native-gRPC
  guard steps aside only for `"2"` and `"3"` and reads a missing one as HTTP/1.1, as ASGI
  does; a bridge that said `"2"` for a request it carried over HTTP/1.1 would let native
  gRPC through to the library's `500`. The check after the merge sends no `application/grpc`.
- **`X-Lessons-Client` from an APK**: no APK sends it yet.
- **A segfault in a native extension at import cannot be caught by `mount_v2`.** It turns an
  import that raises into the `503`; an interpreter that crashes raises nothing to catch.

### Outside the pull request, the same day

None of this is code in #342, and all of it is state the next session needs.

**The Petersburg diary's proxy (#235, #334) is set up and verified in production.**

- **The VPS** is RUVDS, Rucloud Korolyov, on Ubuntu 24.04. Its address stays out of this
  public repository, like the proxy's URL and every password; the owner has them.
- **Squid on 23128** allows `CONNECT` to `dnevnik2.petersburgedu.ru:443` only, and only with
  the password. ufw allows 22, 2222 and 23128, and fail2ban runs.
- **SSH** is by key only, on 22 and 2222. The owner's home line blocks outgoing 22, so the
  session used 2222.
- **Checked from outside**:
  - six allow-and-refuse checks pass, both from Russia and through Amsterdam;
  - `PetersburgClient` reached the diary through the proxy (`TCP_TUNNEL/200`);
  - check-host.net reached 23128 from Frankfurt, Nuremberg, Amsterdam, Helsinki, Los Angeles
    and Moscow.
- **`DIARY_PROXY_URL`** is set by the owner in Vercel for Production, Preview and Development.
- **Production**, asked with a made-up Petersburg session:
  - before the redeploy it answered `503`, «Дневник не ответил вовремя»;
  - after the owner's redeploy at 13:20 UTC it answered `409`, «Дневник не принял эту сессию
    с нашего сервера — дело не в пароле.» — the diary judging a session instead of not
    answering;
  - a live tunnel ran from AWS Frankfurt through Squid to `46.243.177.102`.

  This is recorded as a comment on #235, which had already closed.
- **The root password** was rotated by the owner afterwards. The host key changed, and was
  confirmed through the RUVDS console.

**A real Petersburg account in the app: not confirmed.** On the emulator, with the debug build
pointed at production and a temporary route to the diary through the Russian line, the diary
answered `401` («Неверный логин или пароль») to an account the owner supplied. The same
request sent directly got `401` too, and so does a made-up account: the same 772-byte HTML. So
the answer does not tell a wrong password from another refusal. Further probing of the diary's
sign-in was refused by the session's safety check and was not pursued. The owner is to try
that login on the diary's own site, with the VPN off, since the site is fenced to Russia
(section 7).

Also observed: tapping «Войти» on the diary sign-in screen did nothing three times, while the
keyboard's «Готово» submitted. It is not yet confirmed as a defect, because confirming it costs
more attempts on a real account.

## What the batch before added: the Petersburg diary can go through a Russian proxy (#334)

Merged as #335 (`175ff42`, 5 October 2026), from `feat/diary-proxy`, on milestone 10, beside
#235. It closed #334 and refers to #235 and #273; GitHub closed #235 at the same merge.
Written on 5 October 2026, after #333 merged. The schema head did not move, and nothing under
`/api/v2` exists yet.

- **`DIARY_PROXY_URL`, optional and empty by default, routes the Petersburg diary through an
  HTTP proxy.** It goes as a `CONNECT` tunnel, so TLS stays end to end and the proxy sees the
  host name, never the family's credential. This is the server's half of the owner's
  decision on #235: the bot and the API stay on Vercel and Neon, and only the diary's requests
  go through a RUVDS VPS in Russia. Nothing else uses the proxy: the bot, Telegram, the
  database, DaData and the NetSchool diaries go direct.
  - **Empty means direct**, today's behaviour and right for a deployment inside Russia. It
    is not announced and not in the deployment refusal's list, so a fully configured
    deployment still announces nothing.
  - **An unusable value is treated as unset rather than raised.** That means not `http://` or
    `https://`, no host, or a port that is not a number. httpx would refuse it when the client
    is built and take the diary down. The startup log says it is unusable, and never quotes it,
    because it can carry the proxy's password.
- **`test_diary_proxy.py` (14 tests)** holds the setting's reading, the announcement without
  the value, and the client's route, read off the client httpx built. The route test failed
  without the client change.
- **`docker-compose.yml` hands the server the setting.** `test_compose` caught it on the first
  full run.
- **`.env.example`, `docs/deploy.md` and `CLAUDE.md`** name it.
  `docs/deploy.md`'s «The electronic diary» says what the proxy must refuse: anything but
  `CONNECT` to `dnevnik2.petersburgedu.ru:443`, and anyone without the password.
- **After #333's merge**, `dev` was fast-forwarded to `2f529af`, Vercel reported the deploy
  successful, and production answered `/api/v1/warmup` with
  `{"status":"ok","api_version":1,"schema":"0017"}`. The board reads Done for #333 and #330.

### Gates

- **The server suite.** `pytest -q -n auto`, run alone from this worktree's own venv, gave
  2221 passed and one failure, `test_compose`, which the compose line fixed. `test_compose`,
  `test_diary_proxy` and `test_env_example` then gave 21 passed. The suite is **2222**, which
  the seven places the `handover` skill names now say.
- **ruff and mypy** are clean; mypy covers 197 modules.
- **Android** is unchanged, 1635 tests.

### What was deliberately left alone

- **The NetSchool diaries** go direct: no evidence says their regions drop foreign addresses,
  and opting them in is one line when there is.
- **Buying and setting up the VPS** is the owner's (section 7 then; done the same day, and in
  `docs/history.md`, «Moved out of section 7 on 5 October 2026», now).

### What nobody has verified in this batch

- **No request has gone through a real proxy.** One request through the owner's VPS to the
  diary is the test that closes #235. It was verified in production on 5 October, after the
  merge: «Outside the pull request, the same day», in the section on #342 above.

## What the batch before added: the owner approved the four designs and decided #330, and an APK is signed with the real key only on main or a `v*` tag

Merged as #333 (`2f529af`, 5 October 2026), from `chore/owner-decisions`, on milestone 12,
because #330 is. It closed #330 and refers to #273. Written on 5 October 2026, after #332 merged. The schema head did not
move, and nothing under `/api/v2` exists yet.

- **The owner answered in the working session on 5 October.** The owner was away from the
  computer and asked the session to do everything left to them. The two decisions among those
  were put to the owner as one question each, and answered:
  - every question of the four designs, with its recommendation;
  - #330 as option 3.

  The answers are posted on #301, #306, #307, #308 and #330, and written into each design's
  status line. Each design's branch took `main`, passed CI on its exact head, and merged:
  #301 as `36b30e1`, #306 as `5847a00`, #307 as `f7658f1`, #308 as `fb96fa3`.
- **#330: `apk.yml` signs with the real key only on `refs/heads/main` or `refs/tags/v*`.**
  «Decode keystore» hands any other ref no keystore and says so in a notice, and the Build
  step no longer gets the passwords for it. A tag without the secrets still fails before the
  build. The `build-ci` agent's review found nothing critical, and its points are in:
  - only `v*` tags count;
  - the passwords are gated like the keystore file;
  - `docs/build.md` stops promising the real key to every build, and sends a branch to
    `build_type: debug`, whose `.debug` id installs beside the real app;
  - the `release` skill and two agents say the checks run on `main` or a tag.

  The guard stops an accident, not somebody with push access, and `docs/build.md` says so.
  The GitHub Environment that would make it a rule is in `HANDOVER.md`'s section 7.
- **What the session could not do for the owner**, refused by Claude Code's own safety
  classifier and left in `HANDOVER.md`'s section 7:
  - changing the signing password, as a write to the secret store;
  - the three lines in `.claude/settings.json`, as self-modification.

  Setting up the external cron (#120) needs an account in a third-party service and a copy of
  `CRON_SECRET`, the same class of action, and was not attempted.
- **`DADATA_TOKEN` works in production** (#120's second half). Production's anonymous
  `GET /api/v1/directory/school-regions` answered `200` for «гимназия 1 Казань» with
  Татарстан and a real school, so the key is set and DaData answers. «лицей 1535», the
  example in `docs/api.md`, came back empty from the live register. Whether the external cron
  calls the tick could not be read: the Vercel connector has lost the project's scope
  (`HANDOVER.md`'s section 7).
- **Hosting in Russia, researched for #235** and posted there:
  - Telegram is blocked from Russian data centres since March 2026, so the server cannot
    move to Russia without a proxy abroad for the bot.
  - The recommendation is a small Russian VPS as an HTTPS proxy for the diary's calls alone:
    RUVDS «Старт», 149 ₽ a month on 5 October.
  - Free tiers cannot keep a process up; the start grants last 60 days.
  - **The owner chose it the same day, with RUVDS as the provider:** the bot and the API stay
    on Vercel and Neon, and only the diary's requests go through Russia. The server's support
    for a diary proxy is the next small batch; buying the VPS is the owner's.
- **After the designs merged**, `dev` was fast-forwarded to `fb96fa3`, Vercel reported the
  deploy successful, and production answered `/api/v1/warmup` with
  `{"status":"ok","api_version":1,"schema":"0017"}`. Epic #273 and the board say the four
  designs are approved and merged.

### Gates

- **`apk.yml`** parses, and its keystore step carries `REF` and `REF_TYPE`.
- **The three Android tests that read the workflow** were forced to rerun on it (`--rerun`),
  because Gradle does not count a file a test reads as an input and called them up to date:
  `BuildPropertyReachTest` 3, `LegalBuildPropertyTest` 5 and `AboutCardTest` 12, all passed.
- **The server's `test_env_example`**, with the other document tests, gave 21 passed.
- **Nothing under `server/app` or `android/` changed**, so the suites stand at 2208 and 1635.

### What was deliberately left alone

- **Stage 3a and sub-project 4's pull request A** are the next batches, not this one.
- **The password, `settings.json`, the cron, the GitHub Environment and the Vercel scope**:
  `HANDOVER.md`'s section 7.

### What nobody has verified in this batch

- **The new condition in `apk.yml` has never run.** The first manual run on `main` should sign
  with the real key; the first on a branch should not.

## What the batch before added: tonight's documentation fixes reach every place that said the old thing (#331)

Merged as #332 (`a895923`, 5 October 2026), from `fix/doc-followups`, on milestone 11. It closed #331 and refers to
#273. Written on 5 October 2026, after #329 merged. The schema head did not move, and nothing
under `/api/v2` exists.

- **An independent review of the night's five merges** (#311, #313, #319, #328, #329) read
  every changed claim against the tree. It found the Android change clean and every new count
  right. It also found that four corrections had stopped at the first document, and that four
  sentences written tonight were wrong in their own way. They were filed as #331 and are fixed
  here:
  - **Carried further:**
    - the edit routes, in `AGENTS.md`, the Copilot instructions and two docstrings;
    - the repository's `onDataChanged` as the sender of `DATA_SYNCED`, in five places;
    - «О приложении → Перевод», in the README;
    - the seven places a test count lives, in `CLAUDE.md`.
  - **Corrected:**
    - `docs/build.md` cited #320 for the password in a transcript, which is #318;
    - `docs/design.md` said nothing in the interface named Onest, and the about screen did;
    - `CLAUDE.md` said the app *calls* only four routes, leaving out its reads;
    - the security reviewer named one variable outside `LESSONS_KEYSTORE_*`, not two.
  - **Smaller:**
    - `WEBHOOK_SECRET` is asked about only once `BOT_TOKEN` is set;
    - `test_ci_paths.py` names the new reader of `docs/deploy.md`;
    - `CONTRIBUTING.md`'s suite time matches the other documents.
- **#330 asks the owner whether a manual `apk.yml` run should sign with the real key**, from
  any branch. Today it does, and publishes the APK as an artifact (#320 described it).
  Recommended: only a run on `main`. It is in section 7.
- **After #329's merge**, `dev` was fast-forwarded to `dbf25c9`. Vercel reported the deploy
  successful, and production answered `/api/v1/warmup` with
  `{"status":"ok","api_version":1,"schema":"0017"}`. CI's Android job passed on #329's head,
  and the board reads Done, P2, S, 2 for #329, #326 and #327.

### Gates

- **The server suite.** `pytest -q -n auto`, run alone from this worktree's own venv, gave
  **2208 passed** in 9 minutes 38 seconds. Only two docstrings and one test's table changed
  under `server/`. ruff is clean.
- **Android** is unchanged since #329, 1635 tests.

### What was deliberately left alone

- **Two wording points from the review.** Onest's notice names two addresses, and the sheet
  links the first. On Android 8–9 the app draws everything in Onest, which the Google Sans
  Flex credit does not say. Each would cost the Android gates for a nuance.
- **`.claude/settings.json`**, still the owner's (section 7).

### What nobody has verified in this batch

- **That a third pass would find nothing.** The first two found forty facts and the review
  found twelve more in the fixes themselves; the rate is falling, not zero.

## What the batch before added: the app credits Onest, and says an admin's phone writes the timetable too (#326, #327)

Merged as #329 (`dbf25c9`, 5 October 2026), from `fix/onest-credit-and-about-fact`, on milestone 12, `v1.0.0 — A
build somebody else can install`, because both are text a second family would read. It
closed #326 and #327 and refers to #273. Written on 5 October 2026, after #328 merged. The
schema head did not move, and nothing under `/api/v2` exists.

- **The «Лицензии» sheet credits Onest (#326).** Onest draws every Russian word in the app,
  and its notice travelled in the APK, but the sheet named only Google Sans Flex. Onest has
  a row now, after Google Sans Flex, linked where its own notice points
  (`github.com/simpals/onest`). Google Sans Flex's note says it draws the Latin letters and
  the digits, rather than the whole app. With ten rows over six hues, GMS Flags moves to
  slot 9, and the comment says where that wrap lands.
- **«О приложении» says the timetable is written from the bot and an admin's phone (#327)**,
  not the bot alone. The same app's «Управление» writes it, and the fact keeps its point:
  the server has no page for it.
- **`README.md` and `docs/design.md`** stop calling either a gap.
- **After #328's merge**, `dev` was fast-forwarded to `912821f`, Vercel reported the deploy
  successful, production answered `/api/v1/warmup` with
  `{"status":"ok","api_version":1,"schema":"0017"}`, and the board reads Done, P2, M, 5 for
  #328 and #320–#325.

### Gates

- **Android**, on this machine, one Gradle job at a time with `--max-workers=2`, on JDK 21:
  `./gradlew test` passed with **1635** tests and no failure (`:core:model` 125, `:core:data`
  615, `:core:designsystem` 161, `:widget` 126, `:app` 608, read from the result files);
  `ResourceTranslationTest` ran on the new strings; both assembles and `./gradlew detekt`
  passed. Many tasks came from Gradle's build cache, which is why the test run took under
  two minutes.
- **The server** is unchanged, 2208 tests, because nothing under `server/` changed.

### What was deliberately left alone

- Nothing that was found. This batch closes the last two defects filed tonight.

### What nobody has verified in this batch

- **The sheet and the fact on a device or an emulator.** The row is data in a list every
  other row already draws.

## What the batch before added: the documents say what the code and CI do (#320–#325), and the refusal points at a real heading

Merged as #328 (`912821f`, 5 October 2026), from `fix/doc-facts`, on milestone 11. It closed #320–#325 and refers to
#273. Written on 5 October 2026, after #319 merged. The schema head did not move, and nothing
under `/api/v2` exists.

- **A sweep of `docs/` and `README.md` against the tree** found about thirty stale or wrong
  facts, after the sweep of `.claude/`. They were filed as six issues by document, and a
  `docs-keeper` agent corrected them after checking each against the code; every line of its
  diff was reviewed here. The ones that mattered:
  - **#320: signing.** Every `apk.yml` run signs with the real key once the secrets are set,
    a manual dispatch as much as a tag, and puts the APK in the public `lessons-apk`
    artifact; only the Release waits for a tag. `docs/build.md` said only a tag signs. It
    also now warns at its signing passage never to read `~/.gradle/gradle.properties`.
  - **#321: the v1 API.** There is no `/api/v1/edit`, which `CLAUDE.md` and
    `docs/architecture.md` named; the edit routes are `/api/v1/homework`, `/overrides`,
    `/events` and `/days`. `docs/api.md` corrects six behaviours.
  - **#322: deployment.** An empty `OWNER_IDS` and an unset `TIMEZONE` pass the refusal on
    purpose (`test_an_empty_owner_ids_is_left_alone`), which `docs/deploy.md` and `CLAUDE.md`
    denied. The migrate service does call `get_settings()`, and `docker-compose.yml`'s
    comment said otherwise too. **The refusal's message pointed at «Переменные окружения»**,
    a heading the translation of `docs/deploy.md` removed; it names «Secrets» now, and
    `test_the_refusal_names_a_heading_the_document_has` holds the pointer, red on the old
    message and green on the new.
  - **#323–#325**: `docs/bot.md`'s editor entry and class card; the guide's paths, the
    widget's broadcast sender and the design's fonts; and counts, among them Android's
    per-module counts, which summed to 1579 under a total of 1635.
  - **Beyond the list**: `CLAUDE.md` and `docs/architecture.md` now say the app calls only
    `/join`, `/me/unlink`, `/manage` and the diary. Homework, substitutions and events come
    from the bot, which they had called «a button on a phone».
- **Two product strings were found wrong and filed, not changed**, because each needs the
  Android gates: **#326**, the licences sheet credits Google Sans Flex and not Onest; **#327**,
  «О приложении» says the bot is the only way to write the timetable. Both are on milestone
  12, `Ready`.
- **#301's stage 3a plan was repointed at the worktree's own venv** (`db807ff`, on
  `server-v2/design`). It had prescribed the main checkout's venv under `python -m`, which
  #313's guard now refuses, so every step of it would have stopped at exit 4.
- **After #319's merge**, `dev` was fast-forwarded to `580b475`, Vercel reported the deploy
  successful, production answered `/api/v1/warmup` with
  `{"status":"ok","api_version":1,"schema":"0017"}`, and the board reads Done, P2, M, 5 for
  #319 and #314–#318.

### Gates

- **The server suite.** `pytest -q -n auto`, run alone from this worktree's own venv, gave
  **2208 passed** in 9 minutes 39 seconds: 2207 and the new test. The seven places the
  `handover` skill names say 2208.
- **ruff** is clean. mypy was not rerun: the only change under `app/` is a string.
- **Android** is unchanged, 1635 tests, because nothing under `android/` changed.

### What was deliberately left alone

- **The detekt findings behind the baselines' 492 entries** were not recounted; that takes a
  detekt run, and `docs/build.md` says so.
- **#326 and #327**, above.

### What nobody has verified in this batch

- **That every corrected sentence is the last stale one.** Two sweeps found forty facts
  between them; a third would find fewer, not none.

## What the batch before added: the agents are told what the tree and CI actually do (#314–#318)

Merged as #319 (`580b475`, 5 October 2026), from `fix/agent-facts`, on milestone 11. It closed #314, #315, #316,
#317 and #318 and refers to #273. Written on 5 October 2026, after #313 merged. The schema
head did not move, and nothing under `/api/v2` exists.

- **A sweep of `.claude/`, `AGENTS.md` and `CONTRIBUTING.md` against the tree** found ten stale
  facts after #309 and #310. Each was filed before the fix, grouped by kind, and is corrected
  here:
  - **CI's gates (#314).** Eleven places still gave `python -m pytest -q -n auto`, because #310
    had fixed the `gates` skill alone; they give the bare command now. Seven Android gate lists
    left out `./gradlew detekt`, which CI fails on; each has it now.
  - **The check for Russian in Kotlin (#315)**, in `CLAUDE.md`, `android-strings`,
    `android-ui` and the `strings` skill. `*/src/main` never reached `core/*/src/main`,
    matched every comment that quotes Russian, and in Git Bash does not run without a UTF-8
    locale. Corrected, and run as written, it finds only the documented exceptions. Every hit
    in `:core:designsystem` sits inside its file's previews.
  - **Code described wrongly (#316).** `ScheduleEngine` resolves no template, and the
    server's mirror is `SchoolYear`; `_resolve_day` asks `off_reason_for`; the two fonts are a
    pair.
  - **Counts and states (#317):** 1635 Android tests, 2207 server, `0017`, the `androidTest`
    source set, two hooks, and eleven string files. The `handover` skill now names the seven
    places a test count lives rather than three, which is why four of them had drifted.
  - **The passwords' file (#318).** `android-build` says never to read or print it, and the
    README says what the deny list holds and that this file is not on it.
- **`docs/history.md`'s two newest sections**, #311's and #305's, now name `HANDOVER.md` where
  they say «section 5», «7» or «8», as the `handover` skill asks of a moved sentence. The moves
  had left six such references pointing at sections of a file they are no longer in.
- **After #313's merge**, `dev` was fast-forwarded to `c070b97`, production answered
  `/api/v1/warmup` with `{"status":"ok","api_version":1,"schema":"0017"}`, and the board reads
  Done, P2, S, 3 and 2026-10-05 for #313 and #312.

### Gates

- **Documents only.** The tests that read them (`test_schema_version.py`, `test_ci_paths.py`,
  `test_env_example.py`) gave **21 passed** from this worktree's own venv. The suite stays
  2207, as #313's two runs counted it. CI's server job runs on the change, because
  `CLAUDE.md`, `.claude/*.md` and `CONTRIBUTING.md` are on its filter.
- **The corrected Russian-in-Kotlin check** was run as written, from `android/`.
- **`:core:model`'s «125 tests, in ten files»** in `docs/architecture.md` was counted again
  (`@Test` across its ten test files) and stands.

### What was deliberately left alone

- **`.claude/settings.json`.** A session may not edit its own permissions, so three changes
  are in `HANDOVER.md`'s section 7 for the owner.
- **The `github-pr` skill's `dev → main`**, which the sweep noted: every merge to `main`
  tonight came from a named branch, with `dev` fast-forwarded after. That is practice drifting
  from the skill, not a fact the skill states wrongly, and it is the owner's to settle.

### What nobody has verified in this batch

- **That agents follow the corrected text.** Nothing can test an instruction.

## What the batch before added: the server's tests refuse another checkout's code (#312), and the four designs agree with one another

Merged as #313 (`c070b97`, 5 October 2026), from `fix/tests-import-own-tree`, on milestone 11. It closed #312 and
refers to #273. Written on 5 October 2026, after #311 merged. The schema head did not move,
and nothing under `/api/v2` exists.

- **The server's tests refuse to run against another checkout's code (#312).** `tests/` has no
  `__init__.py` and the bare `pytest` CI runs adds no current directory, so `app` comes from
  the venv, whose editable install is the checkout it was made in. A worktree borrowing the
  main checkout's venv ran its tests against the main checkout's `app`; the document tests run
  for #311 did exactly that. `conftest.py`'s `pytest_configure` now raises `pytest.UsageError`,
  before any test and before an xdist worker starts, on either of two answers: `app` is not
  this tree's `server/app` exactly, or an editable install of `lessons-server` records another
  tree as its source. The second catches `python -m pytest` with a borrowed venv, where the
  current directory supplies `app` but the borrowed finder still answers for any module this
  tree lacks. It reads every install record, because the build leaves a
  `lessons_server.egg-info` without one in `server/`, first on that path. The `gates` skill,
  `docs/build.md` and `CLAUDE.md` («Commands», which now gives CI's install with `-r`) say a
  worktree needs a venv in its own `server/`, and this worktree has one now, on Python 3.12 as
  CI runs.
- **Reviewed before the merge by the server-tests agent**: no Critical or Important finding,
  and no legitimate setup it refuses (CI's install, `python -m pytest`, xdist workers, Windows
  case and 8.3 names, junctions, single files, the suite's child processes). Its two Minor
  findings on what the guard let through, `app` installed non-editable under `server/` and the
  borrowed finder under `-m`, are the two questions above. Its wording point is in the message.
- **A sweep of the agents' instructions against the tree** found ten stale facts, filed as
  **#314–#318** on milestone 11 for the next batch: eleven places still give `python -m pytest`
  as CI's gate and seven Android lists leave out detekt (#314); the documented check for
  Russian in Kotlin never searches `core/*` and matches comments (#315; run corrected, it finds
  only the documented exceptions); three agents describe changed code (#316); stale counts and
  states, and the `handover` skill naming three of the seven places a count lives (#317); the
  Gradle agent naming the passwords' file without the rule never to read it (#318).
- **The four design drafts were cross-checked against one another**, by an agent that read
  them beside the programme, the proto and the code, and **every seam it found was fixed on its
  own draft branch, none merged**:
  - **#307** (`714cd52`): the APK's streaming flag reads `LESSONS_APP_STREAMING`, because
    `LESSONS_STREAMING` is the host's switch and the console runs both on one machine; question
    1 no longer misquotes #301's decision 12 and asks whether a 5a release goes onto the phones;
    the stages start after sub-project 4 merges, as the programme orders; `DiarySignInProblem`
    reads the three reasons it maps from 502 and 401 today; a reasonless 501 is «no v2» too.
    Its title now says six remotes, as its text always did.
  - **#306** (`39cc47f`): sub-project 5's error mapping no longer «lands» in its collaborators,
    and the workers cap is `--max-workers=2`, the spelling the console strips.
  - **#308** (`403a930`): a CI job added later gets its console row in the same pull request,
    6c carries the host's row and «Prepare» variant, every Gradle run carries the cap, and 6c
    waits for 5c for the gRPC and streaming APKs.
  - **#301** (`7676d70`): the host's marker is set by the `Dockerfile`, never by `app.host`,
    because decision 7's settings refusal would otherwise stop decision 13's own CI job against
    SQLite (a contradiction inside #301, which the code confirmed); a device's last client
    version would be written inside the `last_seen_at` touch, so reads still write nothing else.
- **Production after #311's automatic deploy** answered `/api/v1/warmup` with
  `{"status":"ok","api_version":1,"schema":"0017"}` and `/api/v2/me` with `404`. The board reads
  Done, P2, S, 3 and 2026-10-05 for #311, #309 and #310.

### Gates

- **The server suite.** `pytest -q -n auto`, run alone on this machine from a venv made in this
  worktree's own `server/` (Python 3.12.13, installed as CI installs), gave **2207 passed** at
  `de61d77` in 10 minutes 6 seconds, and again at `cf8964d`, the guard as reviewed, in 11
  minutes 30 seconds. No test was added.
- **ruff and mypy.** Both are clean; mypy covers 197 modules.
- **The refusal**, on one test file, in six ways: this worktree's venv bare, under `-m` and
  with `-n 2` passed; the main checkout's venv bare, under `-m` and with `-n 2` printed the
  `ERROR:` line and exited 4, naming the wrong `app` for the first and third and the wrong
  editable install for the second.
- **Android** is unchanged, 1635 tests, because nothing under `android/` changed.

### What was deliberately left alone

- **A test of the refusal.** No test may import `conftest.py`, and one that starts a second
  pytest against a second tree was not written; CI proves the passing side on every run.
- **The review's third Minor finding**: `conftest.py` imports `app.db` and `app.models` above
  the hook, so another tree whose modules cannot satisfy those imports fails with «ImportError
  while loading conftest» into that tree, and the guard never speaks. It still fails loudly.
- **#314–#318 are filed, not fixed**: they are the next batch.
- **The four drafts are revised, not approved**: they still wait for the owner, with the same
  number of questions each.

### What nobody has verified in this batch

- **Whether the local suites run earlier in this session imported this tree's `app`.** Those
  that used `python -m pytest` did, by the current directory; the bare runs depended on the venv.
  Every merged head was proved by CI, which installs its own checkout.

## What the batch before added: the signing values and CI's test command are named exactly where agents learn them (#309, #310), and sub-projects 4, 5 and 6 are drafted for the owner (#306, #307, #308)

Merged as #311 (`8497766`, 5 October 2026), from `fix/agent-instructions`, on milestone 11. It closed #309 and #310
and refers to #273. Written on 5 October 2026, after #305 merged. The schema head did not
move, and nothing under `/api/v2` exists.

- **The signing values are named as they are (#309).** `apk.yml` checks four repository
  secrets, `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`, and Gradle
  reads four variables, `LESSONS_KEYSTORE_FILE`, `LESSONS_KEYSTORE_PASSWORD`,
  `LESSONS_KEY_ALIAS` and `LESSONS_KEY_PASSWORD`. `CLAUDE.md`, four agents, the `release`
  skill, `.github/SECURITY.md` and `docs/build.md` called all of them `LESSONS_KEYSTORE_*`,
  which matches two of the variables and none of the secrets, so a redaction written from it
  left the key's own password in the clear. The `build-ci` agent's review of the console's
  design (#308) found it.
- **`CLAUDE.md` and the security reviewer say never to read or print
  `~/.gradle/gradle.properties`.** On 5 October 2026 an agent of this session, looking in that
  file for a Gradle setting, printed a signing password into the session's transcript. It
  entered no file, issue, commit or pull request; what to do about it is the owner's, in
  `HANDOVER.md`'s section 7.
- **The `gates` skill gives the command CI runs (#310).** It said `python -m pytest -q -n
  auto`, the form `CLAUDE.md` («Commands») explains once let a test pass here and fail at
  collection on CI; it now says bare `pytest -q -n auto`, and why.
- **Three more designs of the programme are drafted and wait for the owner**, each a draft on
  milestone 11, **none merged**, each revised the same night for every finding of an
  independent review:
  - **#306**, sub-project 4, the Android splits, from `android/decomposition-design`:
    `docs/specs/2026-10-05-android-decomposition-design.md`. Pure moves in three pull requests,
    the detekt baseline rewritten in a commit of its own, `HomeShell` giving up only its pure
    rules, the large view models split into collaborators behind one view model. Three
    questions.
  - **#307**, sub-project 5, the app on v2, from `android/transports-design`:
    `docs/specs/2026-10-05-android-transports-design.md`. Six remotes behind the repositories,
    one error contract for all three transports, the bearer chosen per method rather than per
    path, golden files for the wire, stages 5a to 5d. Four questions.
  - **#308**, sub-project 6, the build console, from `console/design`:
    `docs/specs/2026-10-05-build-console-design.md`. A closed table of tasks held level with
    `ci.yml` both ways, one heavy job at a time on this machine, redaction of every signing
    name. Six questions.

### Gates

- **The server suite** was not run in full on this machine: the batch changes no code and no
  test. The tests that read the changed documents (`test_schema_version.py`,
  `test_ci_paths.py`, `test_env_example.py`) gave **21 passed**. The total stays 2207, as
  #305's run counted it.
- **CI on `66c7ba1`**, the batch's first commit, started the server job on a change confined
  to `CLAUDE.md`, `.claude/` and `docs/build.md`, which is #295's filter doing what it was
  written for (`HANDOVER.md`, section 5).
- **ruff, mypy and Android** are unchanged, because nothing they read changed.

### What was deliberately left alone

- **`docs/history.md` keeps `LESSONS_KEYSTORE_*`** where it records what was true then.
- **A `Read(~/.gradle/gradle.properties)` deny rule in `.claude/settings.json`** would hold the
  file tools to the new sentence mechanically. Editing the agent's own permissions is not a
  session's to do, so it is in `HANDOVER.md`'s section 7; a shell `cat` would pass it either way.
- **#301, #306, #307 and #308 are not merged and not executed**: they wait for the owner.

### What nobody has verified in this batch

- **That an agent obeys the new sentence.** Nothing can test an instruction.

## What the batch before added: a form no longer takes «/week@» for an answer (#276, #304), and CI runs the server's tests when a document they read changes (#295)

Merged as #305 (`26769c6`, 5 October 2026), from `fix/breakout-mention-and-ci-documents`, on milestone 11. It closes
#276, #295 and #304 and refers to #273. Written on 5 October 2026, after #303 merged. The
schema head did not move, and nothing under `/api/v2` exists.

- **An open form is dropped by «/week@», as aiogram dispatches it (#276).** The breakout's
  `_COMMAND` accepted a mention only with a name, while aiogram reads «/week@» as «/week»; so
  the form stayed open and an editor at «Теперь пришлите текст задания:» got an assignment
  called «/week@», committed, audited and announced. The pattern is now
  `^\s*/[A-Za-z0-9_]+(@[A-Za-z0-9_]*)?(\s|$)`, no looser than aiogram: «/week@@», «/ week» and
  «/недели» are still text.
- **Leading whitespace counts as well (#304).** #276's own test found it: aiogram splits on
  whitespace before it looks, so «  /week» is a command to it. It was filed that night and
  fixed in the same pull request, because the pin cannot hold without it.
- **The two readings are pinned against each other.** `test_bot_commands.py` sends a 24-row
  table both to `looks_like_command` and to each of aiogram's 26 `Command` filters in the real
  dispatcher, discovered rather than listed, plus a real-dispatcher test that «/week@» at the
  homework step drops the form. A comment in `bot/handlers/__init__.py` on the ticks router's
  position was rewritten: the position no longer decides anything.
- **CI's server job runs when a file the suite reads outside `server/` changes (#295).**
  `ci.yml`'s server `case` arm names `docs/*.md`, `.claude/*.md`, `proto/*`, `buf.yaml`,
  `vercel.json`, `.vercelignore`, `.python-version` and the root documents; found by grep and
  confirmed under an `open`/`scandir` audit hook. Comment and filter only: no step, job, `if:`
  or output is new. `server/tests/test_ci_paths.py` (3 tests) holds the patterns level with the
  suite; `_documents` moved into `conftest.py` as the `head_documents` fixture; `docs/build.md`,
  «Path filters», and `.claude/agents/build-ci.md` say so.
- **Reviewed before the merge by the build-ci agent**: ready, no Critical or Important
  finding. A commit that touches only `docs/history.md` now runs the server job, which is
  acceptable, runners being free on a public repository.

### Gates

- **The server suite.** At `5b7f5cb`, `pytest -q -n auto`, run once and alone on this machine
  on 5 October 2026, gave **2207 passed** in 9 minutes 1 second: 2175 plus 32 (29 in
  `test_bot_commands.py`, 3 in `test_ci_paths.py`). The README, `docs/architecture.md`,
  `CLAUDE.md`, `CONTRIBUTING.md`, the `gates` skill and the cheat-sheet at the end of
  `HANDOVER.md`'s section 8 say 2207.
- **ruff and mypy.** Both are clean; mypy covers 197 modules.
- **Android** is unchanged, 1635 tests, because nothing under `android/` changed.
- **CI on #305's head** is not claimed here.

### What was deliberately left alone

- **Moving the ticks router into `content`'s router** is a change of its own and not done.
- **A guard that sees a new file under an already-listed root**: the root-name check reads only
  the first part of a path, and a stronger one was not written.
- **#301 is not merged and its plan is not executed.** It was reviewed independently (ready
  after fixes: `MIN_CLIENT_VERSION` also in `docker-compose.yml`, a guard that every error-table
  row has a both-path test, nine Minor findings, the client header accepting ten digits up to
  2,100,000,000, and the join's sentences living in `app/wording.py`), every finding was applied
  (`aa2253d`), and it waits for the owner's approval.

### What nobody has verified in this batch

- **The new filter on a GitHub runner**, beyond #305's own CI, as `HANDOVER.md`'s section 5
  says.
- **Whether Telegram delivers a message that starts with whitespace** (#304), as
  `HANDOVER.md`'s section 5 says.

## What the batch before added: a deployment without a diary key keeps its sessions (#302), and the design of serving v2 is drafted for the owner (#301)

Merged as #303 (`aba88f8`, 5 October 2026), from `fix/diary-secret-keeps-sessions`, on
milestone 10, `v0.9.0`, because the fix is the diary's. It closed #302. Written on the night of 4 to 5 October 2026, in the same
session that merged #300. The schema head did not move, and nothing under `/api/v2` exists.

- **A deployment without `DIARY_SECRET` no longer expires every diary session it is asked
  about (#302).** The independent review of sub-project 3's design (#301) found it, and it was
  filed as an issue before the fix: with no key, every sealed credential looked unreadable, so
  the first read of a session deleted it for good, and the key coming back could not bring it
  back. `services/diary.unusable` now expires a session only when a configured key cannot open
  it, and with no key it expires nothing. `api/diary.current_diary` answers `503` with
  `X-Diary-Unavailable: disabled` before the token is looked at, and the bot's `_session_for`
  shows no session and keeps the row.
- **Three tests, each failing on `main` before the fix**: the service in
  `test_diary_crypto.py`, the endpoint in `test_diary_api.py`, the bot in `test_bot_diary.py`.
  `docs/api.md`'s diary error table and `CLAUDE.md`'s «The diary needs `DIARY_SECRET`…» say so.
- **The design of sub-project 3 was drafted and is waiting for the owner**, as #301, a draft on
  milestone 11, from `server-v2/design`, **not merged**:
  `docs/specs/2026-10-05-server-v2-design.md`, and the implementation plan of its stage 3a,
  `docs/specs/2026-10-05-server-v2-3a-plan.md` (11 tasks). Every module and test the plan
  quotes was built and run in a scratch copy: 165 new tests and 4 in existing files, ruff and
  mypy clean there; the full suite was not run in it. The design was revised after an
  independent review the same night, and again where writing the plan proved it wrong. It ends
  with five questions for the owner: the stages; a complete host or a sidecar; where the host
  runs; a missing `X-Lessons-Client`; browsers and CORS. A read-only count on production (Neon,
  5 October) found 35 timetable rows in one class, none without a `subject_id`, and the design
  records it. **Nothing that serves v2 merges before the owner approves it.**
- **Production after #300's automatic deploy** answered `/api/v1/warmup` with
  `{"status":"ok","api_version":1,"schema":"0017"}` and a `/api/v2/…` path with `404`. The
  board reads Done, P2, M, 8 and 2026-10-04 to 2026-10-04 for #300, #298 and #299.

### Gates

- **The server suite.** At `7525818`, `pytest -q -n auto` gave **2175 passed** in 8 minutes 42
  seconds on this machine, on 5 October 2026: 2172 plus the 3 tests above. The six diary test
  files gave 222 passed on their own. The README, `docs/architecture.md`, `CLAUDE.md`,
  `CONTRIBUTING.md` and the `gates` skill say 2175.
- **ruff and mypy.** Both are clean; mypy covers 197 modules.
- **Android** is unchanged, 1635 tests, because nothing under `android/` changed.

### What was deliberately left alone

- **The v2 half of #302**, the gate's own diary check, is in #301's design and not built,
  because nothing serves v2.
- **#301 is not merged and its plan is not executed**: it waits for the owner's approval.

### What nobody has verified in this batch

- **The app's handling of a `503 disabled` on a diary read with a token has not been checked
  on a device.** The app parses `X-Diary-Unavailable` for every diary call, but a read that
  carries a token and is still answered «disabled» is a case it had not met.
- **Every module in #301's plan ran in a scratch copy**, not in the repository, and the full
  suite did not run there.
- **The five answers #301 waits for are guesses until the owner gives them.**
- **After #303's merge**, a security review made before it had found no other path that loses a
  session without the key, `dev` was fast-forwarded to `aba88f8`, and production's
  `/api/v1/warmup` answered `{"status":"ok","api_version":1,"schema":"0017"}`. The board reads
  Done, P1, M, 5 and 2026-10-05 for #303 and #302 (#302 started on 2026-10-04).

## What the batch before added: the v2 contract held to what its documents promise — the JSON, the v1 mirror and the Buf gate (#298, #299)

Merged as #300 (`ab646ad`, 4 October 2026), from `contract/coverage`, on milestone 11. It refers to #273 and closes #298 and
#299. Four agents took the four things sub-project 2 left unverified on 5 October 2026. It
serves no v2: nothing under `/api` answers differently, v1 is untouched and the schema head did
not move.

- **The documented JSON is read against the runtime that will write it.**
  `server/tests/test_contract_json.py` (13 tests) runs `docs/api.md`, «What the values look
  like», through protobuf-py: names are lowerCamelCase, 64-bit integers are strings, enums are
  written by name with `UNSPECIFIED` as an absent key, a Timestamp is RFC 3339 in UTC, and a
  JSON unknown name refuses the message unless parsed leniently. Every claim held. It pins one
  behaviour no document said: a relayed unknown enum value is written as its number.
- **The v1 mirror is held field by field.** `server/tests/test_contract_mirror.py` (58 tests)
  compares the 54 messages that name a v1 schema with that schema. Every rename, drop and
  addition carries a reason naming the row of the plan's table or the proto comment that decided
  it, and none was undocumented; a field added to v1 during the transition now fails there until
  v2 has it.
- **`buf breaking` was run, for the first time, against a base that has a contract** (`main`
  at `45f0680`), over 25 mutations in a scratch copy. It found two defects, each filed as an
  issue before its fix.
  - **#298**: the one documented way to remove a field, with its number and name reserved,
    failed FILE's `FIELD_NO_DELETE`. `buf.yaml` swaps that rule for
    `FIELD_NO_DELETE_UNLESS_NUMBER_RESERVED` and `FIELD_NO_DELETE_UNLESS_NAME_RESERVED`,
    checked against all 25 mutations: the reserved removal passes, an unreserved removal and a
    renumbering still fail. `test_the_gate_lets_a_reserved_removal_through_and_nothing_else` in
    `test_contract.py` holds the configuration.
  - **#299**: «Evolving the contract» said Buf refuses a change to a method's HTTP binding.
    Buf reads no options, so the resource map in `test_contract.py` is the only check on a
    binding, a credential and a role. The design, `docs/api.md` and `CLAUDE.md` now say so, and
    `docs/build.md` has a table of what catches what.
- **The contract was generated once for Android, as a dry run.** protocolbuffers java and
  kotlin v36.2 (lite) and connectrpc/kotlin v0.9.0, the spike's versions: no clash and no
  warning. A suspected javalite problem was ruled out from the jar, since protobuf-javalite
  4.36.2 carries `DescriptorProtos.MethodOptions`. What sub-project 5 inherits is in the
  programme design's section 3, «What a dry generation found».
- **A read-only smoke collection exists outside the repository**, «lessons — API smoke
  (read-only)», with an environment «lessons — production», in the owner's **personal**
  Postman workspace («My Workspace»). Folder «Anonymous»: health, warmup (the schema compared
  with `expectedSchema`, `0017`), diary capabilities and two `401`s. Folder «With a device
  token»: `/bundle` with its `ETag`, the same with `If-None-Match` expecting `304`, and `/now`;
  it skips itself unless `deviceToken` has a current value, which stays on that machine. It
  never writes, never calls `/join`, a diary sign-in, the school directory (DaData's anonymous
  quota) or the cron tick. It is not in the repository on purpose: running it needs Postman or
  Newman, and the project has no Node.

### Gates

On this machine, 5 October 2026:
- **The server suite.** At `ded3da2`, `pytest -q -n auto` gave 2175 passed in 10 minutes 29
  seconds. A review of #300 then removed three test cases that duplicated
  `test_contract.py`'s sweep of every enum, which leaves **2172**:
  - 2100;
  - plus 1 in `test_contract.py`;
  - plus 13 in `test_contract_json.py`;
  - plus 58 in `test_contract_mirror.py`.
  The full suite, run again after that change, gave 2172 passed in 10 minutes 38 seconds. The
  README, `docs/architecture.md`, `CLAUDE.md`, `CONTRIBUTING.md` and the `gates` skill say 2172.
- **ruff and mypy.** `ruff check` is clean. mypy is clean on 197 modules; tests are outside its
  scope.
- **Android.** Unchanged, 1635 tests, because nothing under `android/` changed.
- **`buf breaking`.**
  - Against `45f0680`, run locally over 25 mutations, as above.
  - Then in CI, on `ded3da2`, its first real comparison (run 37239214776), which passed.

### What was deliberately left alone

- **`ruff format` is not a gate.** `test_contract.py` on `main` would reformat, and nothing was
  reformatted.
- **`java_outer_classname` was not set on every file**, which the Kotlin agent suggested. It
  would be a FILE breaking change now, and nothing references the outer classes.
- **v1 schemas named only in field-level comments** (`SubjectSavedOut`, `ClassDeleteIn`,
  `RequestDecisionIn`, `AuditPageOut`) are not compared by the mirror test.
- **Serving v2 is still sub-project 3**, which needs its own design, approved by the owner
  before any code.

### What nobody has verified in this batch

- **The Android generation was never compiled.** It was generated and read, no more.
- **The Postman collection was never run in Postman.** The same anonymous requests were made
  with curl against production and answered as its tests expect; the second folder has not
  been exercised at all.
- **CI's first real `buf breaking` comparison** is #300's own run, and nothing here claims its
  result.
- **v2 is served by nothing**, so every behaviour above is a property of the contract and the
  runtime library, not of a deployment.

## What the batch before added: the v2 contract written down — `proto/lessons/v2`, its Python, and Buf in CI (sub-project 2 of #273)

Merged as #297 (`45f0680`, 4 October 2026), from `contract/spec`, on milestone 11. Sub-project 2 of
`docs/specs/2026-10-03-one-contract-design.md`, built from
`docs/specs/2026-10-04-contract-v2-design.md`, which the owner approved on 4 October 2026,
by the plan beside it. It refers to #273 and closes nothing. It adds a contract and serves
none of it: nothing under `/api` answers differently, v1 is untouched and the schema head
did not move.

- **The design and its plan came first.** `docs/specs/2026-10-04-contract-v2-design.md` and
  the plan beside it are in the pull request. Writing the plan amended the design: decision
  10 (canonical proto3 JSON on both transports) and the renames in decision 7 are what it
  found, each with its reason. The close-out added one sentence to decision 7: `ListHomework`,
  `ListSubstitutions` and `ListEvents` default to 21 days and refuse more than 62.
- **The toolchain was proved before anything was written.** Task 0 ran Buf 1.73.0 with the
  remote Python plugins (protobuf-py 0.6.0 and connectrpc 0.12.1) over a throwaway proto and
  found the path the well-known-types import must take; the plan's later tasks
  rely on what it measured.
- **The contract exists**: `proto/lessons/v2/`, seventeen services in twenty files,
  seventy-six methods. Each method carries its REST route (`/v2/…`, served under `/api`
  once something serves it), its credential (`(lessons.v2.auth)`), its least role on the
  class (`(lessons.v2.min_role)`) and its idempotency. `ErrorReason` has thirty-three reasons
  (thirty-four values, with `UNSPECIFIED`): the design's twenty-three and ten more, each
  found in a v1 refusal.
- **Its Python is generated and committed** into `server/app/contract/` by two pinned remote
  Buf plugins. `connectrpc` and `protobuf-py` joined `pyproject.toml`, `requirements.in` and
  the lock, which also gained `protobuf-py-ext`, `pyqwest` and `opentelemetry-api`: five
  packages, and no pin already there moved. Ruff and mypy skip the tree.
- **`server/tests/test_contract.py`** holds what Buf cannot, in 25 tests. Every method's
  route, credential, role and idempotency are read back from the descriptors and pinned
  against the design's resource map, row for row. The generic rules hold too (standard
  verbs, `POST …:verb`, path fields that exist, no client streams). It also checks that the
  generated code was written by the pinned plugins and keeps its imports inside
  `app.contract`, and that `app.main` imports none of it, in both deployment configurations.
- **CI gained a «Contract (Buf)» job**, run only when the contract changes (or the workflow
  does, or the commit range is unknown). It does `buf lint` (STANDARD), `buf breaking`
  against the base (FILE), and regenerates and diffs. It reads no secret. Its first run, in
  the pull request (37230983817), was green, with the «no buf.yaml» notice that skips
  `buf breaking` on the pull request that adds the contract. The «What changed» job took 4 s.
- **The documents say so**: «v2: the contract» ends `docs/api.md`, `CLAUDE.md` names `proto/`
  and `server/app/contract/` and gives the three commands, and the README's «Honest status»
  has a row for the job. Reviewing the CI documents cost one fix round, and it is the only
  one in the whole sub-project: Task 8's documents. The close-out folded in the last
  corrections the reviews deferred: `CONTRIBUTING.md`, `AGENTS.md` and
  `.github/copilot-instructions.md` now say what CI runs and when the Contract job runs,
  `ci.yml`'s `changes` comment says it decides three outputs, and three proto comments say
  why `CreateCalendarFeed` has no `min_role`, why `UpdateTermScheme` has no `update_mask` and
  what an unset `page_size` of `ListSchools` means.
- **How it was done.** A fresh implementer and a fresh reviewer per task, and one fix round
  in all. A whole-branch review (opus) found nothing Critical or Important, and its minors
  were fixed before the merge — including `next_school_day` dropped from `ScheduleWindow`,
  its field 4 reserved, because a window is a school year and the field could never be filled.

### Gates

At the head before this paragraph:
- `ruff check app tests scripts migrations` clean;
- `python -m mypy` clean, 197 source files;
- `pytest -q -n auto`: 2100 passed in 9 minutes 1 second on this machine on 4 October (2075 before the
  batch, 25 more in `test_contract.py`; a full run takes nine to twelve minutes here, against the
  documented four on CI);
- `buf lint` clean, and `buf generate` into a scratch directory differs from
  `server/app/contract/` by nothing;
- the Contract job's first run, 37230983817, green;
- Android not run, because nothing under `android/` changed.

### What was deliberately left alone

- **Serving v2** is sub-project 3. Kotlin and Java lite are sub-project 5, with the bindings
  that use them (the design's decision 3); every file already carries the Java options.
- **v1 is unchanged.** #268, #269 and #270 stay open: they are v1 defects the contract
  avoids, not ones it fixes.
- Extending `tests/test_service_layering.py` to `rpc/` and `rest/`: those packages do not exist
  yet. The generated tree has its own stricter rule.
- `ruff format` is not a gate and was not run. `buf format` is not asked for by the design,
  and the action's format step is off.

### What nobody has verified in this batch

- **Vercel's proxy in front of Connect.** The route is written down; nothing has been sent
  through it.
- **Buf's unauthenticated rate limit in CI**, which one run did not meet.
- **`buf breaking` against a base that has a contract**: the first run of it is the next
  pull request that touches `proto/`.
- **Every behaviour the proto comments describe**: they are sub-project 3's handlers to make
  true.
- **Anything on a device.**

## What the batch before added: the tracker's documents caught up with thirteen milestones and a board a local session fills (#293)

Merged as #294 (`d243624`, 4 October 2026), from `tracker/milestones-and-board`, on
milestone 11. Two sessions wrote it. The one that created milestones 12 and 13 and filled the board on 3
October opened it on 4 October and held it for #277. A session on the owner's machine took
`main` into it after #277 and again after #296, and wrote this section. It carried
`Closes #293`.

- **The `github-pr` skill's milestone table matches the API again.** It gains rows 12,
  `v1.0.0 — A build somebody else can install`, and 13, `Backlog — not scheduled`; the
  fifteen issues back-filled into milestones 1, 2, 6 and 8 (#278–#292); #119 in the ninth and
  #235 and #236 in the tenth, which the old rows missed; and row 11 as it stands after #296.
- **`CLAUDE.md` names four open version milestones (9–12)** and the two buckets that are not
  versions (7 and 13), and says which one is being worked on: the eleventh.
- **Both tell a remote session from a local one about the board.** A remote session still
  cannot reach project 6. A local session has `gh` with the `project` scope, and there
  putting an item on the board and setting its Priority, Size, Estimate and dates is part of
  filing it, because no rule on the board does. The skill's new section «The board» has the
  commands and points at the project's README for the rule each field follows.
- **«Auto-add to project» filters on `is:issue,pr` now**, not `is:issue,pr is:open`, so an
  issue back-filled closed in one step arrives by itself. Changed on 4 October in GitHub's
  interface, from the owner's machine with the owner signed in, and read back after a
  reload; the documents say so.
- **#277's Target date is set**: 4 October, its merge, by the README's rule. It was the one
  field #277 lacked; *Done* the board set by itself.
- **The board is level with the repository again**, 296 items, filled by the README's rule on
  the owner's word: #296 P1, XL, 34 (10 347 lines changed), 4 October to 4 October; #271,
  #272 and #275 a Target date of 4 October and 2 points each, Size S, re-measured from the
  commits that name them (94 lines for #271; 134 split between #272 and #275), where their
  Estimates had been set before those commits existed. #294's own item, which auto-add had
  made but neither the board's views nor its item list showed, was deleted and added again:
  *In progress*, P2, M, 5, from 4 October.
- **`HANDOVER.md`'s milestone table** gains rows 12 and 13, and loses the sentence that #142–#144
  are on no milestone: #142 and #144 are in the twelfth, #143 in the thirteenth.

### Gates

No code changed. The four server test modules that read `CLAUDE.md` and the skills
(`test_schema_version`, `test_test_imports`, `test_diary_provider_revision` and
`test_corrections_per_child_revision`) pass on this branch: 31 tests. CI's server job skips
this branch (#295), so that local run is the only check of them.

### What was deliberately left alone

- **#295 is filed and not fixed.**

### What nobody has verified in this batch

- **Why #294's first item did not show on the board.** It read back through the pull
  request's `projectItems`, on project 6 and not archived, while the project's own item list,
  295 items, left it out; the item added in its place shows. Nor has anybody yet seen the new
  filter take a closed back-fill.
- **Nothing about the skill's `gh project` commands**: `item-add`, `item-edit` and
  `item-delete` were each run as written on 4 October, and every value read back.

## What the batch before added: the bot's long modules split into feature modules, and the cold start that imported aiogram (#271, #272, #275)

Merged as #296 (`92dbd0b`, 4 October 2026), from `server-decomposition`, on milestone 11. It
is the first sub-project of the milestone's programme, the one the plan merged as #277
described. It closed #271, #272 and #275, and it refers to #276 and #273.

- **The callback census covers all of `app.bot`.** It is the prefix-collision check — no two
  `CallbackData` classes share a prefix — plus the check that every button the class menu
  draws is a packed payload, and it never looked at `editor_keyboard` or `diary_keyboard`; it now walks every module of
  the package and counts 30 payloads where it counted 27 (#271).
- **A fresh interpreter proves aiogram stays off the API's cold start**, in both
  configurations, the bot switched off and on (#272).
- **Every Vercel cold start imported 736 aiogram modules, and no longer does.**
  `app/api/telegram.py` imported aiogram at its top and Vercel always mounts the webhook; it
  now imports it where an update is handled. The comment above the mount had said the
  opposite (#275).
- **The announcement and throttle tests are keyed by object, not by file path**, so a module
  can move without the test going quiet, and five handler-order pins hold the pairs of
  handlers that only registration order tells apart.
- **The corrections laid over the diary live in `services/diary_corrections.py`**, beside
  `diary_overrides.py`, and no longer in `services/diary.py`.
- **Keyboards and renderers are one module per feature.** Each feature outside «⚙️ Класс» has
  its own `*_render.py` and `*_keyboard.py` beside `render.py` (which still re-exports
  `app/wording.py`) and `keyboards.py`.
- **`handlers/content/` and `handlers/start/` are packages**, one module per concern,
  included in one written-down order like `handlers/manage/`.
- **The homework ticks sit beside the homework**, on a router of their own at the tasks'
  old position in the dispatch order, because of #276, which is filed and not fixed here.
- **`manage_render/` and `manage_keyboards/` hold one module per screen**, as the handlers
  they serve do.
- **A final wording pass** made the comments the moves carried say where things are now, and
  pinned each cold-start case to its configuration. In `docs/bot.md`, `clamp` and
  `more_line` are now said to live in `app/wording.py`, which `render.py` re-exports.
- **How it was done.** One fresh implementer and one fresh reviewer per task, thirteen tasks
  and a wording pass. Every move was checked by a syntax-tree comparison and by a diff of the
  177-handler dispatch order. The machine switched itself off once, during Task 1; a scan of
  10,409 files found nothing zero-filled. Task 11's first implementer was stopped by the
  owner mid-task and a second finished from the working tree.

### Gates

At the head before this paragraph: `ruff check app tests scripts migrations` clean;
`python -m mypy` clean, 197 source files; `pytest -q -n auto` 2075 passed in 9 minutes 51 seconds on
this machine on 4 October, against the documented four minutes (`2065` before the batch, ten
more tests since: one for the census, three for the cold start, five order pins and one
more in the ticks' task). The dispatch order, 177 handlers, differs from the first baseline in
exactly the two homework handlers relabelled from `tasks:` to `content:` at the same
positions and the move of the `start:back_root` callback within the start package.

### What was deliberately left alone

- **`api/public.py`, `api/diary.py`, `api/edit.py`, `models.py`, `schedule.py`, the providers
  and Android are not split**: v2 replaces the API's three, and the others are long but
  cohesive.
- **#276 is filed and not fixed**: aiogram's `Command` reads `/week@` as a command and
  `CommandBreakoutMiddleware` does not. The ticks keep their place in the dispatch order
  for it; once it is fixed they can join `content`'s router.
- **Revision `0017`'s text stays as the record** of the key it files corrections under.
- **No old name is re-exported**, except `render`'s wording names. `ruff format` would
  reformat seven files in the new packages; it is not a gate and it was not run.
- **Milestones 12 and 13 exist**, created by another session; its pull request, #294,
  describes them, and `HANDOVER.md`'s milestone table does not.

### What nobody has verified in this batch

- **The cold-start fix on Vercel itself.** The 736 modules were measured on Windows, in a
  fresh interpreter, under Vercel's settings; no deployment has been read.
- **Anything on a device.** Nothing here touches the phone.
- **The whole-branch review has run.** The final review, on the most capable model over all 13
  commits, approved the branch with three small fixes (two stale test counts, three HANDOVER
  sentences, one comment in `manage_render/__init__.py`), which the last commit makes. It
  re-checked the dispatch order against the first baseline, that every moved function binds
  the same objects, the import graph, the monkeypatches' reach, the census and the cold start
  (736 → 0 aiogram modules).

## What the batch before added: the spike's answers, and the plan for the server decomposition (#275, #276)

Merged as #277 (`746acc3`, 4 October 2026), from `plan/server-decomposition`, on milestone 11, after the owner's review
of the plan. The same session as #274, after the owner approved the design and created the
milestone: «майлстоун создал, утверждаю».

- **The spike ran and was thrown away.** On the owner's machine and the API 37 emulator, from
  the local branch `spike/connect-grpc` (never pushed; the worktree is
  `.claude/worktrees/agent-ab1fed3b13df7822c`). Everything it answered was run: Buf's remote
  plugins without a login, `connectrpc` mounted inside the real FastAPI app under Uvicorn's
  HTTP/1.1 with every existing route unchanged and 61 ms more cold import, the
  `google.api.http` annotation read at runtime by a sixty-line transcoder, native gRPC from the
  same app under `pyvoy` and `hypercorn`, and `connect-kotlin` 0.9.0 under AGP 9.4.1 and
  Kotlin 2.4.20 calling all three protocols from the emulator, minified included. The design
  gains «What the spike found», and every passage that waited on it now says what it decided.
- **Three things the spike found that the design now answers**: `connectrpc` turns a native
  gRPC request under HTTP/1.1 and an undecodable body into a `500` with a traceback; the
  minified app fails at runtime without a keep rule for `GeneratedMessageLite`; and the release
  APK grows by 611 KB, +13.8 %, most of it `kotlin-reflect` at 2.2.21 against a 2.4.20
  standard library.
- **The plan for sub-project 1**, `docs/specs/2026-10-03-server-decomposition-plan.md`:
  thirteen tasks, guards first — the callback census over all of `app.bot` (#271), a
  fresh-interpreter cold-start test in both configurations (#272), the path-keyed tests made
  symbol-keyed, the three pairs of handlers only registration order tells apart pinned — then
  the moves, each checked by a syntax-tree comparison and a diff of the dispatcher's
  177-handler order. Drafted by a planning agent and reviewed here; its two placeholder issue
  numbers were replaced by the real ones.
- **#275, filed before its fix, which the plan's Task 2 is: every Vercel cold start imports
  aiogram.** `app/main.py` imports `app.api.telegram` whenever the webhook is enabled, which on
  Vercel it always is, and that module imports aiogram at its top. Re-measured here before it
  was filed: 736 aiogram modules and 3.07 s for `import app.main` under Vercel's settings. The
  comment above the mount says the opposite.
- **#276, filed, not fixed in this sub-project**: aiogram's `Command` reads `/week@` as the
  command `week`, and `CommandBreakoutMiddleware` does not, so a form step takes it as its
  answer. Checked in the venv before it was filed.
- **On the emulator, the spike's agent made one mistake, which it reported.** It tried to
  install over the owner's `com.lumenpearson.lessons` (versionCode 32); the install was refused
  as a downgrade, so nothing changed, but it then launched that app three times and
  force-stopped it each time. It also restarted `Pixel_10_Pro_XL` with `-memory 3072
  -no-snapshot` after emulator-5554 had gone, uninstalled its own packages, removed its
  `adb reverse` rules and shut the emulator down. The design's console now says it never
  installs over the owner's app.

### Gates

No code changed. The eight server test modules that read the documents pass against this
branch; the full gates are CI's on #277.

### What was deliberately left alone

- **The plan is not started.** It waits on the owner's review and on the choice of how it is
  run.
- **#276 is not in the plan's scope**; the plan keeps the homework ticks' place in the dispatch
  order because of it, so fixing it later changes nothing the plan moves.

### What nobody has verified in this batch

- The plan as a whole: its commands were checked inline while it was drafted (the census, 30
  payloads against 27; the walker, 12 functions; the order dump, 177 handlers; the cold-start
  probe, 736 modules), not run end to end.
- Vercel's own proxy in front of a deployment, and Buf's rate limits in CI — the spike could not
  try either.

## What the batch before added: one proto contract agreed before anything is built, and the survey's defects filed (#268–#273)

Merged as #274 (`9d75e68`, 3 October 2026), from `spec/one-contract` rather than `dev`, which was carrying #267 while this
ran, on milestone 11, `v0.10.0 — One contract: REST v2, Connect and native gRPC, build
console`, which the owner created for it. A new session, on the owner's request of 3 October
2026: «необходимо разобраться с god-файлами в проекте … Сделать API RESTFUL, привнести gRPC.
Перед этим составь план, подумай и спроси». Nothing in it is code.

- **Four read-only surveys came first**: the HTTP API (71 route registrations, 45 called by
  the current APK, 26 by nothing in the repository's history), the server's long files, the
  Android ones, and whether gRPC can run where this server does. Their findings are in the
  spec and are not repeated here, but two are worth knowing before anything else is planned:
  - **Native gRPC cannot be served from Vercel.** Its Python runtime runs the app under
    Uvicorn with HTTP/1.1 and passes no response trailers, which gRPC carries its status in;
    Vercel lists gRPC as unsupported and points at the Connect protocol.
  - **Line counts overstate the god files here**, because 40–60 % of a long file is comments.
    The files that really hold several concerns are named in the spec; `models.py`,
    `schedule.py`, `api/edit.py`, `DiaryViewModel` and the widget bodies are long but
    cohesive.
- **The owner's decisions, asked one round at a time**: both deploy targets, chosen at build
  time (Vercel with Connect, and a long-running host with native gRPC and a streaming beta);
  REST v2 and RPC side by side; v1 may break, because only the family's phones carry an APK;
  REST transcoded from `google.api.http` annotations, so that one handler serves both; a
  local Textual console; and the order of six sub-projects.
- **`docs/specs/` is new**, for the design, and `docs/README.md` and `CLAUDE.md`'s tree name
  it. Two sections were added at the owner's request after the first draft: the rules by
  which the contract grows without breaking, and how the diary grows across all 19 platforms
  `docs/diaries.md` maps — which names the four places today's code is shaped for exactly two
  providers.
- **Filed before any fix, on milestone 11, each re-read in the code first**: #268
  (`PUT /api/v1/events` duplicates on a retry), #269 (`GET /api/v1/cron/tick` has side
  effects), #270 (the app tells «not linked» from «role required» by English text), #271 (the
  callback-prefix check never looks at `editor_keyboard` or `diary_keyboard`) and #272
  (nothing fails when aiogram reaches the API's cold start). **#273** is the programme's
  epic, with the six sub-projects as its checklist.
- **A throwaway spike runs beside the review**, in a worktree on the local, unpushed branch
  `spike/connect-grpc`: code generation, `connectrpc` mounted beside FastAPI under HTTP/1.1,
  `google.api.http` read at runtime, native gRPC under an HTTP/2 ASGI server, `connect-kotlin`
  under AGP 9.4.1 and Kotlin 2.4.20, R8 and the APK's size, and a call from the emulator. What
  it finds amends the spec's parts marked *spike decides*; its code is not kept.

### Gates

No code changed. Against this branch, the two test modules that read the documents,
`tests/test_schema_version.py` and `tests/test_env_example.py`, pass: 18 tests. The full gates
are CI's on #274, and the counts in section 8 of `HANDOVER.md` and the README stand as #267 left them.

### What was deliberately left alone

- **None of the five defects is fixed here.** #271 and #272 are the first work of
  sub-project 1, because the moves it makes would widen both; #268–#270 go with the v2
  contract.
- **`api/public.py`, `api/diary.py`, `api/edit.py` and the Android network layer will not be
  split**: v2 replaces them, so splitting them first would be work thrown away.

### What nobody has verified in this batch

- Everything in the spec. It is a design: nothing has been run against Vercel, a device or a
  second host, and the spike had not reported when this was written.

## What the batch before added: one bottom bar for the whole shell, morphing between screens (#264, #265, #266)

Merged as #267 (`b327eb0`, 3 October 2026), from `dev`, on milestone 9. The same session as #241–#263, on the owner's request of 3
October 2026: «сделай так, чтобы нижняя таблетка во всём приложении трансформировалась, а не
имелись каждая на своем экране … как в GMS Flags Reborn при переходах». The owner filmed the
build twice while it was being made, and the second time said «всё отлично!».

- **#264: the bar is one bar, drawn once above the pages, and it morphs into each page's form.**
  `HomeShell` used to draw a bar inside each page of its `AnimatedContent`, so at every change
  of page two bars passed each other.
  - **In the shell.** The bar is drawn after the pages' `AnimatedContent`, fed the page being
    travelled to, and measured once. `ShellScaffold` takes that height and no longer has a
    toolbar slot.
  - **Faces carry their own data.** `PillFace` is the back button with its title, or a set of
    tabs. The face on its way out shows what it showed, though the shell hands a settings page
    no tabs at all.
  - **Back to back.** The back button is one face whatever its title says; the title crosses
    over in place and the arrow stays.
  - **The button beside the pill** (`ActionSlot`) grows in, shrinks out and changes its icon.
    It no longer switches between Material's two toolbar overloads, which used to throw the bar
    away and build another, as it did on a reader's settings with no debug page.
  - **Direction.** `LessonsFloatingToolbar` takes a `depth`, and a deeper page's form arrives
    from the right.
- **#265: the pill came back from settings as a tall oval. Filed, then fixed.** With no
  Material button slot anywhere any more, every pill went through Material's toolbar without a
  slot. That toolbar pads its content by the interactive alignment lines inside it, and the
  back button sliding out of a morph turned its line into 126 px of height that stayed. The
  pill is a container of the bar's own now (`PillContainer`), with Material's shape, colour,
  height and shadow.
- **#266: confirming a new order of tabs replayed the row. Filed, then fixed.** The tabs face
  was keyed by its labels in order, so the confirmed order was a new face and the old row faded
  out over the new one. It is keyed by the set now.
- **On the API 37 emulator, in landscape:**
  - the tabs morph into «← Сегодня» and back at their own height;
  - a carried tab passes over its neighbour and the order is confirmed without a second
    movement.

### Gates

On `045d558`, `./gradlew test assembleDebug assembleRelease detekt` passes. `./gradlew test`
runs **1635** tests (`:core:model` 125, `:core:data` 615, `:core:designsystem` 161, `:widget` 126, `:app` 608), 6 more than #263's 1629. All the new tests are in `ToolbarMorphTest`, and five of its six were red
on `main`'s toolbar:
- the tabs staying on the pill while it becomes a back button;
- one title giving way to the next;
- the button growing in;
- the pill's height after coming back;
- a reordered row drawn once.

The sixth asks that, with animations off, everything happens at once. The server was not
touched.

### What was deliberately left alone

- **The shell's pages still slide the way they did.** Only the bar stopped travelling with
  them.
- **Material's toolbar a11y actions are gone with its container.** These were expand and
  collapse, which this bar never offered: its `expanded` is always on in the shell.

### What nobody has verified in this batch

- The morph on a phone.
- The morph in portrait on the emulator since the last build; the owner's two recordings and
  this session's were in landscape.

## What the batch before added: a tab's icon that no longer jumps after its label has closed (#262)

Merged as #263 (`059da7d`, 3 October 2026), from `dev`, on milestone 9. The same session as #241–#261, on the owner's
report the morning after #261 merged: «проблема всё равно осталась, это будто бы из-за
исчезающих лейблов у кнопок … запоздало исчезают и без анимаций, оставляя после себя место
рядом с иконкой». It came with a recording from the device, and the recording showed what a
frame-by-frame render did.

- **#262: the icon jumped 4 dp, in one frame, a moment after its label had closed. Filed,
  then fixed.**
  - **The slack.** A tab's icon slot is 48 dp round a 24 dp icon, so it has 8 dp to spare,
    and an open label takes that as its gap.
  - **The cause.** The label's box took "whatever the row has left", so however shut the
    label was, it filled that slack. The icon sat off-centre beside an empty space until the
    spring reached zero. Then the label left the composition and the icon jumped to the
    centre.
  - **Why it showed only now.** #261's spring without a bounce made the jump come last,
    about a quarter of a second after everything else had stopped. The old bounce had crossed
    zero mid-motion and hidden it.
  - **The fix.** The gap and the label have explicit widths now, both following the spring:
    `LabelGap` times how far the label is open, and `labelWidth`. The icon glides to the
    centre as the label closes.
  - **The test.** A new case in `ToolbarLabelRevealTest` follows the leaving tab frame by
    frame and refuses any frame in which its icon moves while the tab holds still. It was red
    on `main`: «frame 35: icon moved 4.0 px in a tab that moved 0.0 px».
- **How it was seen.** `adb screenrecord` drops runs of frames on this emulator (#261). So
  the bar was rendered in Robolectric with native graphics, one PNG per frame, from a
  throwaway test that is not in the tree: Homework, Calendar, Today, from the third tab to
  the first, at xxhdpi. The owner's own recording from the device then showed the same jump
  at the same point.

### Gates

On `2a575d4`, `./gradlew test assembleDebug assembleRelease detekt` passes. `./gradlew test`
runs **1629** tests (`:core:model` 125, `:core:data` 615, `:core:designsystem` 155, `:widget`
126, `:app` 608), one more than #261's 1628.

This machine's RAM showed up again, so the gates had to be taken in parts:
- **Two orphaned test workers.** Workers left behind by the daemon that died overnight still
  held `:core:designsystem`'s `classes.jar`; they were stopped.
- **The whole-gate run failed twice.** A test JVM died with `EXCEPTION_ACCESS_VIOLATION`,
  and R8 failed inside itself with a `ClassCastException`. Last time it was a
  `NoSuchElementException`, so R8 has failed a different way each time.
- **On a fresh daemon, each part passed.** That was `:core:designsystem`'s tests, then
  `assembleRelease`, then `assembleDebug` with `detekt`. The other four modules had passed
  in the whole run.

The server was not touched.

### What was deliberately left alone

- The label still fades by its width, so its last few pixels of room close after its text
  is all but gone; the icon now moves with them rather than after them.

### What nobody has verified in this batch

- The fix on a phone. The emulator has the build, and the owner's eye is the check that
  remains.

## What the batch before added: the selection slides as one pill, a carried tab is glass, and the bar no longer flinches (#258, #259, #260)

Merged as #261 (`1ec2ada`, 3 October 2026), from `dev`, on milestone 9. The same session as #241–#257, on four more reports
from the owner on the night of 2–3 October 2026:
1. The first asked to take on the pale icon that #249 had left alone: «значок уходящей
   вкладки бледнеет … сделано? если нет, то займись этим».
2. The second came with a recording: «всё ещё телепортируется иконки при смене вкладок, всё
   записал».
3. A second recording: «прошлая вкладка и затрагиваемая вкладка — дергаются и
   телепортируются».
4. A last word on the build after it: «теперь дергает один раз, а не несколько как раньше».

- **#258: halfway through a change of tab, both icons faded into their own discs. Filed, then
  fixed, at the third attempt.**
  - **The cause.** A selected tab is an unselected one inverted, the bar's colour on white
    against white on the bar's colour. A cross-fade of both pairs meets in the middle whatever
    the easing; the new test measured the icon's contrast falling to 1.14.
  - **First attempt: a disc grown from the middle.** It kept the contrast, but its last
    pixels sat inside the leaving icon as a white spot for the slow end of the easing.
  - **Second attempt: a straight wipe across each tab.** It cut both pills with a hard edge.
    The owner: «стало хуже».
  - **What shipped.** Asked, the owner chose a sliding pill. One white pill (`SelectionPill`)
    is drawn behind the row and slides from the tab left to the tab chosen, heading for that
    tab's bounds as they are on each frame. Every tab it passes over is drawn the selected way
    only where it is covered (`inkedUnder`), the tabs in between included. At rest the
    selected tab wears its own disc as before.
- **The pill's state is snapshot state, written in composition.** The first build had plain
  fields there. The tabs learned of a slide from their recomposition, but nothing invalidated
  the row's drawing until the effect moved the pill. On the emulator that was four frames of
  icons inked the bar's colour over a pill not yet drawn. No unit test saw it, because a test
  steps its frames together with the effect.
- **#259: a tab making room for the carried one seemed to teleport. Filed, then fixed.**
  - **What the recording shows.** Frames 342–352: «Сегодня» stood still while the carried
    «Календарь» slid over it, vanished, and was back a slot away two frames later.
  - **The cause.** The carried tab is about 53 dp on a 56 dp pitch, drawn above its
    neighbours on an opaque body. The neighbour's whole slide happened beneath it.
  - **The fix.** Its body, and the white disc when the selected tab is the one carried, is
    now glass at `HeldBodyAlpha` 0.6. Filmed on the emulator, «Календарь» is seen passing
    beneath the carried «Задания».
- **The bar's springs no longer bounce.** The owner's second recording showed neighbours
  overshooting their places and coming back as the pill arrived: «Сегодня» went from 215 to
  342 px and back to 322. `toolbarSpring` was `DampingRatioMediumBouncy` on purpose, to give
  the selected tab a flourish. It is `DampingRatioNoBouncy` at `StiffnessMediumLow` now. The
  pill's own spring stops at a thousandth of the way rather than a hundredth, which on a slide
  two tabs long was a three-pixel snap on its last frame.
- **#260: a tap two tabs away selected the tab between, for part of the scroll. Filed, then
  fixed.**
  - **The cause.** The bar read `pagerState.currentPage`, and `animateScrollToPage` passes
    through the page between. That was the one flinch left after the bounce went.
  - **The fix.** The bar reads `targetPage` now, and so does the guide's bar. The pill also
    sets off on the tap instead of when the page is halfway across.
  - **The test.** `BarSelectionTest` holds the two facts this rests on: during
    `animateScrollToPage(2)` the page in front passes through 1, and the target never does.
- **Two things measured on the way, so nobody re-measures them.**
  - **The emulator's own frame pacing is the same with or without the pill.** Eight changes
    of tab gave a 90th-percentile frame of 27–29 ms on this branch and 30 ms on `main`'s build.
  - **`adb shell screenrecord` on this emulator drops whole runs of frames.** It showed the
    pill arriving in one step while `dumpsys gfxinfo framestats` had the app drawing a frame
    every 16.7 ms. The owner's own screen recordings are what show motion here.
- **#249 may have been this same report.** In #249 the owner's words were «поведение
  соседних кнопок при анимации выбора». They were read as the selection's fade, and #249
  fixed a real defect that was visible in that recording. «Всё ещё» now suggests the
  arranging mode was what was meant then too.

### Gates

On `2388684`: `./gradlew test assembleDebug assembleRelease detekt` pass; `./gradlew test`
**1628** (`:core:model` 125, `:core:data` 615, `:core:designsystem` 154, `:widget` 126, `:app`
608), eight more than #257's 1620. Of the seven new toolbar tests, every one was red on
`main`'s toolbar:
- the two contrast cases, which fell to 1.14;
- the two direction cases;
- the pill passing over the tab between;
- the glass rule and the bar showing through the carried tab.

The eighth, `BarSelectionTest`, pins the behaviour of Compose's pager rather than the bar.

This machine's RAM showed up again (`EXCEPTION_ACCESS_VIOLATION` in `jvm.dll`):
- two test JVMs and one Gradle daemon died, and their `hs_err` reports were moved out of the
  tree;
- the run after the daemon's death failed once inside R8 with a `NoSuchElementException`, and
  `assembleRelease` on its own then built clean.

The server was not touched.

### What was deliberately left alone

- **A badge would take the bar's colour under the passing pill,** because the tint is
  all-or-nothing. No tab carries a badge today.
- **Two tabs that swap on a line still cross.** The neighbour now passes beneath glass rather
  than beneath an opaque disc, and over the white disc the carried body is faint. 0.6 was
  chosen by eye on the emulator.

### What nobody has verified in this batch

- The pill and the glass on a phone.
- The pill in the dark theme on a device: the two contrast tests cover it, and the emulator
  was in the light theme.
## What the batch before added: a fresh build walked in the light theme and in English, and the three defects it found (#254, #255, #256)

Merged as #257 (`446cc13`, 2 October 2026), from `dev`, on milestone 9. The same session as #241–#252, on the owner's
«собери новую сборку и тестируй уже ее». It built `main` at `2caf480` and installed the build
on an API 37 emulator whose data had been wiped. It went through onboarding in English, in the
light theme, and walked what the last batches had left unverified.

- **Seen, with nothing to change:**
  - **#251's split lines, in English and with the correction mode on.** At a font scale of
    1.6, «Homework for» held still while «Monday, 5 October» scrolled. One outline went
    round the whole line. A long press on the date opened `today_homework_for` whole, and a
    correction to «Homework set for %1$s» moved the held words with it.
  - **#243's settings trail across a rotation and a killed process,** on a build of the
    same code just before. «Разрешения» came back with «← Уведомления», and back went one
    screen at a time.
  - **#237's reveal.** Seven taps on the version raised the toast and put «For developers»
    in the settings. Its signed-out page says, in a build with no GitHub client id, that
    this build cannot sign in.
- **#254: the light theme's discs passed through grey. Filed, then fixed.**
  - The fade #249 gave a tab's disc ran between `scheme.background` and `Color.Transparent`,
    which is black at zero alpha. A colour animation moves lightness and alpha apart, so
    halfway was a half-transparent grey.
  - In the light theme that showed as a grey pill under the leaving label and a dark disc
    under the arriving one. #249 was filmed in the dark theme, whose background is nearly
    black, so it did not show there.
  - The unselected disc is now the background at zero alpha, so only the alpha moves. At
    rest it is as invisible as before, so #226's carried tab still takes no bite out of the
    white disc.
- **#255: two English strings of the developer mode quoted Russian names in guillemets.
  Filed, then fixed.** One sent an English reader to «О приложении», a section the English
  interface calls “About”. `ResourceTranslationTest` now refuses a guillemet in any English
  string. The Russian names the English quotes on purpose, such as the bot's buttons,
  already use “ ”.
- **#256: the developer page's explanations were one-line titles. Filed, then fixed.**
  - Signed out, the page's first row was the whole rule of who may open the mode, sliding
    past and cut at both ends. Hidden, its only row was the sentence saying how to bring it
    back.
  - Each is now a short title with the sentence in the subtitle, which wraps.
  - The new `RowTitleSentenceTest` reads which string each group row is titled with and
    refuses one whose Russian ends a sentence. Of 118 rows, it found these two and nothing
    else.

### Gates

On `d6c49a1`, `./gradlew test assembleDebug assembleRelease detekt` passes. `./gradlew test`
runs **1620** tests (`:core:model` 125, `:core:data` 615, `:core:designsystem` 147, `:widget`
126, `:app` 607), four more than #252's 1616.

Each new test was red first:
- `ToolbarDiscFadeTest`'s light-theme case found discs up to 34 steps of 255 off the line from
  the bar to white, on frames 4 to 11 after the tap.
- `ResourceTranslationTest` named the two strings.
- `RowTitleSentenceTest` named the two rows.

The fixed build was filmed on the emulator in the light theme. The discs now fade through a
lighter blue, which is white over the bar, and through nothing else. The server was not
touched.

### What was deliberately left alone

- **Tab labels are dropped above a font scale of 1.25** (`LabelFontScaleLimit`), so at 1.6
  the bar showed icons only. That is the design, not a defect.
- **`developer_access_failed` puts GitHub's reason for a failed check into a row's title,**
  where a long reason scrolls the same way. It is data, the reason GitHub gave, and only an
  account that has signed in reaches that row — which no build here can.
- **The about card read «Server: database and code disagree» against the local server.**
  That is the demo database, made by `create_all` with no `alembic_version`. Production
  answers `0017`.
- **The stray `C:\Program Files\Git\tmp_ml.kt` is gone.** #251's section had left it to the
  owner.

### What nobody has verified in this batch

- The fades and the developer page on a phone.
- The developer page past sign-in, which needs an APK with `LESSONS_GITHUB_CLIENT_ID`.

## What the batch before added: a header's words held still while only its data scrolls (#251)

Merged as #252 (`2caf480`, 2 October 2026), from `dev`, on milestone 9. The same session as #241–#250, on the owner's next
request: the headers should not scroll whole, only the data in them — the day, the time, the
lesson, the teacher, whatever the server fills in.

- **`DataLine`** in `:core:designsystem` (`text/DataLine.kt`) is a line in two parts.
  **`correctedLine(id, args)`** makes one from a string resource: it formats and registers
  the sentence as `correctedString` does. It splits at the length of the pattern's words
  before its first argument, reading the corrected pattern when there is a correction. It
  does not split when the line starts with its data, or when the formatted words no longer
  match.
- **`MarqueeText`, `SectionHeader`, `GroupItem` and `PillChip` take a `DataLine`.** Their
  String forms are now the same layout with no lead. The lead is laid out at its own width,
  the data takes the rest and scrolls, and a space's width sits between them. The pair is
  described as the whole sentence (`clearAndSetSemantics`), so TalkBack reads it once and
  the seven `:app` tests that find «Ветка main», «Выйти из класса «9Б»» or «Урок 2» by their
  whole text pass as before.
- **Twenty-seven places draw such a line and now pass `correctedLine`:**
  - the «Сегодня» homework header and «ещё N»;
  - the diary's marks range and the region step's school list;
  - the about card's badges and a lesson's index chip;
  - the signed-in rows, and the class and developer screens.
- **Seen on the API 37 emulator**: «Домашнее задание на» still while «понедельник, 5
  октября» scrolls beside it, filmed at two frames a second for eight seconds.
- **#253, found by CI on this pull request — filed, then fixed.** `correctedLine` first read
  its pattern with `stringResource` in `DataLine.kt`. That import is allowed in
  `Corrections.kt` alone, and CI's `CorrectionReachTest` said so. Locally the full suite had
  passed, because on a Windows checkout the test inspected no file at all. It stripped the
  root's absolute path and a `/` from backslashed paths, so no file had `/src/main/` in it,
  and it matched imports ending in a bare line feed, which a CRLF working copy does not
  have. The paths are invariant-separator relative now and the text is CRLF-normalised.
  With the import planted again, the test fails on Windows too. `correctedLine` moved beside
  `correctedString`.

### Gates

On `8d31fbf`: `./gradlew test assembleDebug assembleRelease detekt` pass; `./gradlew test`
**1616** (`:core:model` 125, `:core:data` 615, `:core:designsystem` 146, `:widget` 126, `:app`
604), five more than #250's 1611, all `DataLineTest`'s. Its pixel case — the lead's columns
unchanged and the data's changed, two moments apart while the data scrolls, in native
graphics — was red with the line drawn whole, as before: 217 of the lead's columns moved. One
Gradle daemon died mid-run with `EXCEPTION_ACCESS_VIOLATION` in `jvm.dll`, leaving two test
workers holding a jar until they were stopped; the rerun was clean. After #253, on
`8679cef`, the same gates pass again with the same 1616. The server was not touched.

### What was deliberately left alone

- Only the words *before* the first argument are held. In a line with words between or after
  its arguments, everything from the first argument on scrolls together, because those words
  belong to the data they join.
- The state card's detail line («Далее — Алгебра») wraps rather than scrolls, so it was not
  split.
- `C:\Program Files\Git\tmp_ml.kt` is a stray copy of `MarqueeText.kt` written by a slip of a
  path during the work; the session's safety check refused to delete a file there, and it is
  the owner's to remove.

### What nobody has verified in this batch

- The split lines on a phone, in English, and with the correction mode on: its outline over
  a split line is seen by no test that composes the mode. *(The next batch saw the English
  and the correction mode on the emulator; a phone still has not.)*

## What the batch before added: a tab's disc that fades with the selection (#249), and a slowed emulator that looked like a regression

Merged as #250 (`66801c1`, 2 October 2026), from `dev`, on milestone 9. The same session as #241, #245 and #248, on two
more reports from the owner that evening.

- **«ты сломал кнопки и анимации на главном экране … они всегда подсвечиваются» — not the
  code.** To film #248's frames the session had set the emulator's
  `animator_duration_scale` to 10 and then removed the setting with `settings delete`, which
  leaves the window manager on its cached value. Everything on the emulator ran ten times
  slower, and a tap's ripple lived about three seconds: a grey disc lingered on every tab just
  deselected. A build of `2ae3b37` (before #248), filmed the same way, did the same, and both
  were clean once the scale was put back with `settings put global animator_duration_scale
  1.0`. No code changed for it; the owner was told what it was.
- **#249, the tab losing the selection dropped its disc in one frame — filed, then fixed.**
  The owner's own recording, in the dark theme, showed the old tab still as wide as its label
  with nothing behind it for the length of the spring: its icon alone at the left of an empty
  stretch that closed as the new tab opened. The disc and content colours now fade with the
  selection (260 ms at the reader's speed, instant with «Анимации» off); the carried tab in the
  arranging mode still takes its body at once (#226). Filmed at 30 fps on the emulator at scale
  1.0: the old pill fades as it narrows, the new fades in as it opens, no empty frame.
- **How the bar was filmed**, for whoever needs it next: `adb shell screenrecord` (with
  `MSYS_NO_PATHCONV=1` in Git Bash, or `/sdcard` becomes a Windows path), then `ffmpeg -vf
  "fps=20,crop=…,tile=4x22"` into one sheet of frames. ffmpeg is on the PATH through WinGet.
  This replaces slowing the system, which is what caused the first report.

### Gates

On `98e7248`: `./gradlew test assembleDebug assembleRelease detekt` pass; `./gradlew test`
**1611** (`:core:model` 125, `:core:data` 615, `:core:designsystem` 141, `:widget` 126, `:app`
604), two more than #248's 1609 — `ToolbarDiscFadeTest`, the first test here that captures
pixels, in Robolectric's native graphics. Its first case was red against the toolbar without
the change. The server was not touched.

### What was deliberately left alone

- For a frame or two mid-transition the leaving tab's icon is low in contrast, as its colour
  and its disc both pass through the bar's — the shape of any colour cross-fade, Material's
  navigation bar included.

### What nobody has verified in this batch

- The fade on a phone, and in the light theme on a device: the emulator was in the dark theme
  for the recording.

## What the batch before added: a tab's label revealed rather than squeezed, and every animation under «Анимации» (#246, #247)

Merged as #248 (`a54f1f0`, 2 October 2026), from `dev`, on milestone 9. The same session as #241 and #245, on the owner's
next request of 2 October 2026: no gradient over the selected tab's label while it animates,
more animation of transitions and of elements appearing and leaving, and all of it still
controlled from the settings.

- **#246, a gradient over the selected tab's label on every tap — filed, then fixed.** The
  pill springs open and for its first frames is narrower than the label; `MarqueeText`
  decides from the width it is given, so the fading edges and the marquee came on and went
  off a frame later. The label is laid out at its final width from the first frame and cut by
  the growing pill; it stays while its pill closes, fading with it.
- **#246, found while fixing it: animations that ignored the switch.** The bar's springs, the
  calendar's period slide, the bell, the loading shimmer and the first run's app-mark spin
  went on with «Анимации» off and at any speed. `core/designsystem/.../theme/MotionSpecs.kt`
  is now where specs come from (`springSpec`, `tweenSpec`, `appear`, `disappear`), each a
  snap or no transition when off and scaled by the speed when on. `docs/design.md`, «Every
  animation answers to «Анимации»», says what a new animation has to do.
- **#247, more animation.** Rows under a switch open and close (`Reveal`): vibration
  strength, the motion speed, the blur amount, each notification's options. The items on
  «Сегодня» and «Задания» fade and slide when the list changes (`animatedItem`). The lessons
  on «Сегодня» cross-fade between placeholder, lessons and empty states (`MotionCrossfade`).
- **Seen on the API 37 emulator** with the system animator scale at 10 to catch frames, then
  put back: «Календарь» opening as a clipped, fading «Ка…» with no gradient, and «Сила
  отклика» folding away under «Вибрация» and coming back.

### Gates

On `6bf79bb`: `./gradlew test` **1609** (`:core:model` 125, `:core:data` 615,
`:core:designsystem` 139, `:widget` 126, `:app` 604), nine more than #245's 1600 —
`ToolbarLabelRevealTest` 3 and `MotionSpecsTest` 6; `detekt`, `assembleDebug` and
`assembleRelease` pass. The reveal tests were run against the toolbar before the fix and all
three were red: the label laid out at 0 px for 34, the tab 49 px of 83 three frames in with
animations off, the same width at either speed. Robolectric gives Cyrillic text no width, so
those labels are Latin. The server was not touched.

### What was deliberately left alone

- The page transitions in the shell and the onboarding already read `LocalMotion` and were
  not changed. The wave, the theme circle and the motion blur keep their own switches under
  «Эффекты».
- Settings pages' list items do not use `animatedItem`: they rarely change while open, and
  their conditional rows have `Reveal`.

### What nobody has verified in this batch

- The new item animations on «Сегодня» and «Задания» frame by frame, and the lessons'
  cross-fade, on any device.
- A phone's GPU under the extra fades; the emulator's says nothing about a cheap phone.

## What the batch before added: back one settings page at a time, and a back pill that names where it goes (#243, #244)

Merged as #245 (`2ae3b37`, 2 October 2026), from `dev`, on milestone 9. The same session as #241, after its merge, on the
owner's next two requests from the emulator that afternoon.

- **#243, back skipped the page a page was opened from — filed, then fixed.** The shell kept
  one open section (`openSectionName`), so «Разрешения», opened from «Уведомления»,
  overwrote it and back landed on the root; and `docsBack()` closed the whole settings tree
  on purpose, so the guide, opened from «О приложении», returned to the tabs. The shell now
  keeps the path of pages open over the root (`navigation/SettingsTrail.kt`, saved as their
  names): a page is opened *from* a page, back closes exactly the last one, and the guide's
  back returns to the page it came from. A row tapped on a page still sliding away opens from
  that page. A section's depth grows with its level, so the slide's direction follows; the
  guide is deeper than any. Each page's saved state is held by a `SaveableStateHolder` while
  another is over it and forgotten when it closes, so back lands where the page was left, and
  each section has its own scroll-offset holder now that two are composed during a slide.
- **#244, the back pill names where back goes.** It named the page on screen, under that
  page's own heading; the owner asked for the page before. A section opened from the root
  reads «← Настройки», «Разрешения» reads «← Уведомления», and the root reads the tab it was
  opened from — «← Сегодня», or the diary's tab on the diary home. `backLabel` is the rule.
- **Seen on the API 37 emulator** (`Release_Check`, 420 dpi, the debug build of `4b9b9f7`):
  every label above; back from «Разрешения» onto «Уведомления»; the guide's arrow onto
  «О приложении»; the root back scrolled rather than at its top.
- **C: was given room**, because it had fallen to 3.0 GB with more builds to come. Moved to
  `F:\MovedFromC`, where they can be put back: 3.0 GB of Visual Studio installer payloads
  left in `%TEMP%\bousvcyu` on 27 September, 0.46 GB of program crash dumps
  (`%LOCALAPPDATA%\CrashDumps`), and 0.21 GB of Android Studio 2024.1's caches. Deleted,
  because their programs rebuild them: NVIDIA's shader caches (0.92 GB), two Robolectric
  native runtimes and five PyInstaller leftovers in `%TEMP%` (0.6 GB), and Gradle 9.7.1's
  distribution and caches (3.1 GB) once its idle daemon was stopped — the project builds
  with 9.8.0 since #239. Nothing of a browser's or a messenger's was touched. C: had 11.3 GB
  free after.

### Gates

On `4b9b9f7`: `./gradlew test assembleDebug assembleRelease detekt` BUILD SUCCESSFUL;
`./gradlew test` **1600** (`:core:model` 125, `:core:data` 615, `:core:designsystem` 130,
`:widget` 126, `:app` 604), thirteen more than #241's 1587, all `SettingsTrailTest`'s. They
ask the path and the label as pure rules, so none of them could be run red against the old
shell — it had no path to ask; what the old shell did is the failure scenario in #243, and
the walk above is what checks the wiring. The server was not touched.

### What was deliberately left alone

- The guide still opens only from «О приложении», and is one destination: its sections stay
  peers on a pager, and back from any of them is back out of the guide.
- `F:\MovedFromC` was not deleted: it is the owner's to keep, put back or remove.

### What nobody has verified in this batch

- A rotation or a process death in the middle of a path: the path is saved by name and its
  decoding is tested, the restore is not seen.
- The diary home's root pill, which names the diary's tab.
- Any composition of the shell in a test: `HomeShell` still has none.

## What the batch before added: #201 and #202 on two emulators, and a bottom bar that follows its text (#240, #242)

Merged as #241 (`c21f601`, 2 October 2026), from `dev`, on milestone 9. Made on the owner's machine on 2 October 2026, with
the API 37 emulator, a local server and production read only. The owner asked for everything
the last build needed to be tested to be run; while that walk was under way `main` moved from
`eb0ab94` to `4d792df` (#234 and #239), so the walk was run again on a build of `4d792df`;
and twice the owner, watching the emulator, reported the bottom bar.

- **#240, the pill 16 dp taller without a button beside it — filed, then fixed.** Every
  settings page of a reader who does not manage the class drew the pill holding «←» and the
  title 80 dp tall, where the tab bar it morphed from, and the same page beside the debug
  button, drew 64 dp. Only Material's overload *without* a button runs
  `minimumInteractiveBalancedPadding`, which pads the pill vertically by twice the amount the
  content's interactive side inset exceeds its top one; since #183 the pill's ends were inside
  our rows and its top and bottom outside them, so the 48 dp back button read as 8 dp in from
  the side and 0 from the top. All of Material's padding is now inside the rows, on four
  sides, and a bar without a button keeps the 80 dp slot Material gives one with a button, so
  the pill does not drop 8 dp as settings open either — which the extra height had hidden.
  Measured at 420 dpi: the settings pill 210 px before, 168 px after, as the tab bar's.
- **#242, a short label in a box much wider than itself — filed, then fixed.** The back
  pill's title was never under 100 dp and the selected tab's label never under 80 dp (the
  floor #227 kept), so «← Sync» was as wide a pill as «← Settings» and «Today» half filled
  its tab. Neither floor is left. The owner set the ceiling the same afternoon, asked and
  answered in the session: a label or a title grows with its text until, on a tablet
  (smallest width 600 dp and up), it reaches 30 % of the window, and on a phone until it
  fills what the row leaves it; past that it scrolls, as `MarqueeText` already did. The
  documentation's scrolling bar takes the same rule. Seen on the emulator in English and in
  Russian: «Today», «← Sync», «← Settings», «← Настройки», «← Взаимодействие», each as wide
  as its text.
- **#201 on a real upgrade, twice.** The debug build installed before #201 (27 September,
  this machine's debug key) was cleared, joined to a local `seed_demo` class «9А» with
  `DEMO24`, and its preferences read with `run-as`: `session_list` held the membership as JSON
  with `token` in plain text. The debug build of `eb0ab94`, and later of `4d792df`, was
  installed over it with `install -r`: the class stayed, the first request after the upgrade
  was a `304` with the migrated token, and the token now starts `gcm1:` over a 72-byte
  payload whose first byte, the IV's length, is 12. After a `force-stop`, and after a reboot,
  the server still answered `304`; a made-up bearer gets `401` on the same route, so the
  `304` is the sealed token opening. Only the shape of the stored value was printed, never
  the token.
- **#201 and #202 on the release build signed with the owner's key.** The release APK built
  here and the one the APK workflow built from `4d792df` (`versionCode` 39) are both signed
  `CN=lumenpearson`. Neither installs over the release on the first AVD, which CI signed with
  a throwaway key in #186 and which is linked to production's «11А» as owner, so a second
  AVD, `Release_Check` (Pixel 9 profile, 1080×2424 at 420 dpi, on F:), took a fresh install.
  `http://10.0.2.2:8000` was refused at the address field — «The app connects to the server
  only at a secure address…», «Save» disabled — and `http://127.0.0.1:8000` accepted; «9А»
  joined (`/join` 200, the year 200, then 304); the class came back after a `force-stop` and
  after a reboot, each time with a `304`, so the Keystore key survives both. Pointed at
  `https://lessons-ruddy-zeta.vercel.app`, «About» read «Server is up»: the first time a
  release build met the real server over TLS. The address went back to the local one at once.
- **#209's splits, walked on both builds.** The nine settings pages, the calendar's week,
  month and day ribbon, homework and «Сегодня» opened with no `FATAL EXCEPTION`; on
  `4d792df` the week list carries #220's «сейчас» line.
- **«Обновить сейчас» against a host that does not answer** says «Не удалось обновить
  расписание» after about twenty seconds. On the old build the snackbar came and went
  between two screenshots, which looked like silence and was not.
- **`ToolbarOnDeviceTest`**: 3 of 3 on `eb0ab94` and again on `4d792df`.

### Driving the emulators from a shell

- **`10.0.2.2` does not reach the host from the emulator on this machine**: `nc` times out,
  while the machine's LAN address answers. `adb reverse tcp:8000 tcp:8000` with
  `http://127.0.0.1:8000` is what works, and it is also the one cleartext address a release
  build accepts.
- **The local server ran from the scratchpad, never from `server/`.** `app.config` reads
  `.env` from the working directory, and the one in `server/` belongs to the deployment; the
  server took `DATABASE_URL` pointing at a SQLite file, `RUN_BOT=false`, and an empty
  `BOT_TOKEN` and `WEBHOOK_SECRET`, from its environment.
- **A fresh AVD's Gboard opened its stylus tutorial** over the first text field and swallowed
  `input text`; `settings put secure stylus_handwriting_enabled 0` ends it.
- **Screens were read through `uiautomator dump`**, not through screenshots. A tap has to
  wait for a sheet or the keyboard to settle, or it lands where the button used to be.
- **One Gradle daemon died** with `EXCEPTION_ACCESS_VIOLATION` in `jvm.dll`, and the second
  AVD's first boot exited 139 just after «Boot completed». Both ran clean the second time;
  the machine still holds the four DIMMs #214's section blamed, and two more unexpected
  shutdowns were logged on 28 September.

### Gates

On `40889c2`: `./gradlew test assembleDebug assembleRelease detekt` BUILD SUCCESSFUL;
`./gradlew test` **1587** (`:core:model` 125, `:core:data` 615, `:core:designsystem` 130,
`:widget` 126, `:app` 591), eight more than #239's 1579 — `ToolbarPillHeightTest` 3 and
`ToolbarLabelFitTest` 5. Each was run against the toolbar before its fix first: the pill
80 px for 64 and its centre 40 px for 48; then 84 px for a 4 px «Sync», a 128 px tab for
«Today», and 322, 322 and 776 px where the caps said 379, 388 and 348. The server was not
touched, so its gates were not run.

### What was deliberately left alone

- The first AVD's release build, linked to production's «11А» as owner, was not uninstalled
  to make room for the owner-signed build: a second AVD cost 5 GB on F: and nothing the owner
  had set up.
- C: was not cleaned: it stayed between 4.5 and 7 GB free and nothing needed more.
- The developer mode (#237) was not opened.

### What nobody has verified in this batch

- The pill beside the debug button after #240's fix: the local class gives no manager.
  Material holds that pill at 64 dp by construction.
- #242 on a tablet: the 30 % cap is held by `ToolbarLabelFitTest` only. Nor was a title long
  enough to reach a phone's cap seen scrolling.
- #201 on a phone, a restore onto another phone, a wiped Keystore, and the diary's bearer,
  which is sealed the same way and needed a diary session nobody opened.
- A release build joined to a production class: «11А» takes invitations only, and nothing
  here wrote to production.

## What the batch before added: a developer mode (#237) with a request console, and the Petersburg diary out of the server's reach (#235)

Merged as #239 (`4d792df`, 2 October 2026), from `dev`, on milestone 9; #238, from
`agents/dazzling-davinci-qtw4n8`, is its first two commits and was marked merged with it. Made by two cloud sessions on 2 October 2026. The first began as a
scheduled status check, turned into the owner's report that the real diary would not open,
and ended with a developer mode to find out why next time. The second, asked by the owner for
«отправки конкретных запросов с разными заголовками на разные эндпоинты», «ограничь нашим
сервером и дневниками», found the mode already pushed and added the console to it rather
than writing a second one.

- **The production server cannot reach Petersburg's diary (#235), measured rather than
  assumed.** `POST /api/v1/diary/login` on `lessons-ruddy-zeta.vercel.app` with a made-up
  login answered `503`, `X-Diary-Unavailable: upstream`, «Дневник не ответил вовремя», in
  5.9 s: the 5-second connect timeout, before any password was judged. From a cloud
  container outside Russia, `dnevnik2.petersburgedu.ru`, `petersburgedu.ru` and `www.spb.ru`
  all hang at TLS, while `www.gosuslugi.ru` and `ya.ru` answer. The city's network does not
  answer foreign addresses, and Vercel is in Frankfurt. The phone's own sign-in does not get
  around it, because registration's `adopt` and every diary read are made from the server.
  No code was changed for it. The options and the recommendation, a Russian egress for diary
  traffic only, are in the issue.
- **A phone's sign-in that showed nothing for over a minute (#236)** was filed, then closed
  as a duplicate of #233. #234 had merged that morning with a 25-second deadline over the
  whole exchange; the phone almost certainly ran an older APK.
- **A hidden developer mode (#237).** Seven quick taps on the version in «О приложении» list
  «Для разработчиков». Its tools open only for a GitHub account with `admin`, `maintain` or
  `push` on this repository, asked through `GET /repos/lumenpearson/lessons` with the
  existing device-flow token. The verdict stands a day, for that login, in its own
  preferences file. **The gate is not a lock**, and `CLAUDE.md` says so. Behind it:
  - a network record on all three clients, with masked paths, query names only, an allow
    list of headers, and requests in flight with a running clock;
  - an activity record of lifecycle, pages, sign-in steps, sync and widget redraws;
  - checks from the phone's network, each bounded at 20 s: server, diary hosts, GitHub,
    Keystore round trip, transports (VPN warns), notifications, exact alarms, the periodic
    sync, widgets, build;
  - a layout grid, text at twice the scale, and stretched strings through `AppCorrections`;
  - a plain-text report to copy or share;
  - **a request console** (`RequestConsole`, second session): any method, path, headers and
    body, to our server or a diary origin the catalog allow-lists, and nowhere else.
    `planConsole` judges the resolved URL, so no spelling of a path leaves the origin; its
    own client keeps no cookie, follows no redirect and guards the origin again; a bearer
    («Устройство» or «Дневник») goes to our server only, chosen rather than typed, read as
    the request leaves. The answer is on the page only, never in the report.

  `docs/architecture.md` has the section «The developer mode, and why its gate is not a lock».

  **The documentation was brought level before the merge**, at the owner's request:
  `docs/build.md` gains «Putting the client id into a build» — the Actions secret, the line
  for `~/.gradle/gradle.properties`, how to tell from the phone whether a build carries it,
  and what the developer mode needs beyond it; `docs/guide.md` gains «For the project's own
  developers» (the in-app guide does not mention the section, on purpose); `docs/design.md`'s
  «Signing in through GitHub is for one thing» is now «… for reports, corrections and
  developers»; the README's honest status says the mode has never run on a device; and the
  index in `docs/README.md` names the console and the client id.

### Gates

The first session could not install the Android SDK, and ran detekt-cli and 27 pure-JVM tests
by hand under kotlinc, with three mutations caught; its commit message has the detail. The
second ran the project's gates on `30c5938`, the console on top of #238:

```text
./gradlew test assembleDebug assembleRelease detekt   → BUILD SUCCESSFUL
tests: 1579, 0 failures (:core:model 125, :core:data 615, :core:designsystem 122,
       :widget 126, :app 591) — 1523 before the batch, 44 from #238 and 12 from the console
RequestConsoleTest's 12, with the diary allow-list check in planConsole disabled → 1 red
```

The first run of `detekt` found three findings in the console and two more after them, all
fixed rather than baselined. The server was not touched.

### What was deliberately left alone

- **#235 has no code.** A Russian egress is a setting, `DIARY_PROXY_URL`, plus a VPS, and
  which host to rent is the owner's decision.
- **The developer page has no composed screen test.** Its network group ticks a clock while a
  request is in flight, which is the kind of composition `MarqueeClockTest` makes a test
  argue for; what is tested is everything under it — the gate, the records, the report, the
  stretched strings, the taps, the listing.
- **The console has no composed screen test either**, and no history: one request at a time,
  the last answer only. A settings change between planning and sending is refused by the
  client's guard rather than planned again.
- **The checks ask Petersburg's host and the signed-in region's, not every region in the
  catalog.** A developer's check is no reason to knock on sixteen regional servers.

### What nobody has verified in this batch

- **None of the developer mode has run on a device** (it has now been built and tested
  locally, not run):
  - the reveal gesture and the toast;
  - the page;
  - the grid, the large text and the stretched strings over real screens;
  - the Keystore round trip;
  - the connectivity, notification and alarm checks;
  - the widget count;
  - the request console, against the real server or any diary.
- The GitHub permission call has never been made against a real account. A build without
  `LESSONS_GITHUB_CLIENT_ID` cannot open the mode at all.
- The in-flight row relies on the recorder sitting inside OkHttp's call. A sign-in stuck
  before the request leaves, in a coroutine, shows on the activity record as a step that never
  ended, and not as a row.
- #235's measurement is from Frankfurt and from a cloud container. Whether the city's network
  answers a Russian VPS — the fix's premise — is unasked.

## What the batch before added: fifteen defects from the owner's phone, #219–#233

Merged as #234 (`f2cebbd`, 2 October 2026), from `dev`, on milestone 9. The owner sent twenty screenshots from their phone
on 2 October 2026, marked up in red, and asked for every defect to be fixed, merged into `dev`
fix by fix, then into `main`, and tested synthetically before they check it by eye. Four
read-only agents traced the causes in parallel; every fix was written and tested here, one
branch per fix.

- **«Сегодня» and the calendar (#219, #220).** The running lesson is now the «сейчас» line
  above its row and a gradient of its subject's tint, the same mark a break gets, and the
  row's trailing end carries the diary's marks for it — read from `diary.db`, matched by date
  and the folded subject name, on the first lesson of a subject taught twice. The calendar's
  today, in its list and its day sheet, is marked the same way; it used to pass `now = null`.
- **The widget after school (#221).** The next school day's lessons fill the height under
  the homework on every rung with a list, weighted and clipped rather than counted, with the
  week strip under them; the 4×2 shows the state and plan above its homework.
- **Sheets (#222).** Material's drag-handle slot wraps anything in a tooltip and a ripple, so
  the sheets draw their own pill and pass `null`.
- **Busy states (#223, #224).** A busy action keeps its filled colours, so its spinner is
  onPrimary on primary; three view models lower their refresh flag in a `finally`, and the
  pull-to-refresh indicator comes out below the status bar.
- **The bar (#225, #226, #227).** Every pick-up of a tab is felt; the carried tab stays
  inside the row and an unselected disc is transparent, so it never bites the selected one;
  the selected tab is as wide as its measured label.
- **Settings (#228).** The last role per class is kept in the preferences and drawn until
  `/me` answers, which the shell now asks at start; the debug button is there from the first
  frame after the first answer.
- **Theme reveal (#229).** A wipe on screen is never photographed again, and its job starts
  undispatched so the photograph always comes down.
- **First run (#230, #231, #232).** Step bodies fade under the hero instead of being cut,
  which is what left three dashes above «Дневник»; «Моей школы нет в списке» moved under the
  buttons; the forgotten-password link heads the server block.
- **Sign-in deadlines (#233).** 25 s over the whole diary exchange and 10 s on the preflight
  on the phone, 22 s over the server's upstream adopt, each answered with the message that
  already existed.

### Gates

On `dev` with this close-out on top: `pytest -q -n auto` **2065** passed, one more than
#218's 2064; `ruff` clean; `python -m mypy` clean over 153 source files. `./gradlew test`
**1523** (`:core:model` 125, `:core:data` 571, `:core:designsystem` 122, `:widget` 126,
`:app` 579), twenty-three more than 1500; `assembleDebug` and `assembleRelease` build;
`./gradlew detekt` passes. Every new test was run against the old code where it compiles
there and failed: the sheet handle, the carry and the haptic, the theme reveal, the refresh
flag, the onboarding fade and gap, and the server's adopt deadline. The project's own
meta-tests caught two things in this batch's code — a `maxLines = 1` without a reason and two
compose tests silent about the clock — and `f0c434e` writes the reasons where they ask for them.

### What was deliberately left alone

- The drop of a carried tab still plays `CLOCK_TICK`: changing it to a strength-respecting
  tap would double with the shell's page-change tap when the drop renumbers the current page.
- The welcome step's hero stays FULL; dropping it to COMPACT would free 148 dp but
  `OnboardingFlowTest` pins it, and it is a design question rather than a defect.
- The calendar's lesson rows get the «сейчас» mark but not the diary's marks; only «Сегодня»
  was asked for them.

### What nobody has verified in this batch

- None of it has been seen on a phone: there is no emulator in a cloud container. Every one
  of the fifteen is the owner's to check by eye, which they asked to do.
- #221's weighted list is clipped at its own bottom edge on purpose; how a half-row sits on
  each launcher rung is unseen.
- #230 rests on the owner's welcome page having been scrolled when the dashes showed; the
  glyph arithmetic says so, the phone has not.
- #231 has no test: composing the school step mid-search needs a view model walked there.
- #227: on a 360 dp phone the spare width is about 88 dp, so at the largest text scales
  «Календарь» can still scroll there.
- #233: a deadline landing just after the diary accepted the login leaves a session open on
  the diary's side to idle out.

## What the batch before added: three dependabot bumps, a lock SQLite writers wait for, and #214's close-out

Merged as #218 (`c2f1e94`, 2 October 2026), from `ccr-b537fbdd-oi5djs`, on milestone 10. Made in a cloud session on 2
October 2026, continuing from where the local session that built #214 stopped.

- **Dependabot's three open pull requests are folded in by merging their branches**, so
  each closes as Merged at this merge: the androidx group (#215 — core-ktx 1.19.1,
  navigation 2.10.2, work 2.12.0), the Gradle wrapper 9.7.1 → 9.8.0 (#216), and SQLAlchemy's
  floor in `requirements.in` 2.0.54 → 2.1.1 (#217). The lock already pinned 2.1.1 and
  recompiling it from the new input moved nothing; `server/pyproject.toml`'s floor was
  raised to match, which `test_requirements_mirror.py` asks for. `CONTRIBUTING.md` and
  `docs/build.md` name the new wrapper.
- **A writer waits thirty seconds for SQLite's lock rather than five (#212).** The directory
  limiter's burst test sends a hundred writers at once, and over aiosqlite a transaction
  keeps SQLite's one write lock across every await to its commit; a writer the event loop
  reached late waited past the driver's five-second busy timeout and failed on «database is
  locked» rather than on the limit. Reproduced here by cutting the timeout to twenty
  milliseconds — the test then fails on every run with the issue's exact error — and fixed
  in `app/db.py`, for SQLite only. A new test reads `PRAGMA busy_timeout` through the
  suite's engine and fails on the old code, which answers 5000.
- **This file**: the opening, this section, the batch before it retitled, the widget batch
  (#189) moved to the top of `docs/history.md`, the milestone table, and the server test
  count in its three places.

### Gates

On `f23ae3a`: `ruff` clean; `python -m mypy` clean over 153 source files; `pytest -q -n
auto` **2064** passed, one more than #214's 2063, on Python 3.12 with the lock installed.
`./gradlew test` **1500** (`:core:model` 125, `:core:data` 570, `:core:designsystem` 112,
`:widget` 123, `:app` 570), the same as #214's, on Gradle 9.8.0 and the bumped androidx
libraries; `assembleDebug` and `assembleRelease` build; `./gradlew detekt` passes. Run in
the cloud container against a downloaded SDK, where Maven Central answered 429 often enough
that it took several attempts to fetch everything; no attempt failed on anything but a
download. On GitHub, #218's CI ran both jobs green on `f23ae3a`.

### What was deliberately left alone

- The bumps were taken as dependabot wrote them; nothing else was upgraded alongside.
- The `dev` branch was not moved: this session was given its own branch, and `dev` is level
  with `main` at `eb0ab94`, so the next session fast-forwards it after this merge.

### What nobody has verified in this batch

- #212's fix has not run on the Windows machine where the failure was seen; what was
  verified is the mechanism, on Linux, by shrinking the timeout until it fails.
- The three bumps have not run on a device or an emulator.

## What the batch before added: the external audit of 27 September, #190–#211

Merged as #214 (`eb0ab94`, 27 September 2026), from `agents/audit-batch-190-211`, on milestone 10. An external audit of the
repository filed twenty-two issues on 27 September 2026. Nine agents fixed them in parallel,
each on a branch of its own in a worktree of its own, and this branch merges the nine and
adds four commits found while merging them. Every defect was fixed test-first — the new
test run red against the old code, then green — and every refactor changes no behaviour,
with the existing tests as its proof and, for the three server splits, an OpenAPI dump and
the aiogram handler order compared before and after.

### The server

- **#190.** `docker-compose.yml` takes the Postgres password from `POSTGRES_PASSWORD` and
  refuses to start without one, where it carried the literal `lessons` in a public
  repository. `docs/deploy.md` says where the value goes, that it is spliced into a URL
  unescaped, and that a volume made under the old password keeps it.
- **#191.** A compose deployment hands the server every setting it reads, so the diary, the
  tick and the calendar links work there; before, the list stopped at `TIMEZONE`.
- **#195.** The server container runs as an unprivileged user, and its package is installed
  after its code is copied, so it is whole in site-packages rather than found by accident on
  the working directory.
- **#196.** `/diary/signin` sends `frame-ancestors 'none'` and `X-Frame-Options: DENY` on all
  seven answers it draws, so no other site can frame the one page that takes a password.
- **#193.** Every page after a spent sign-in ticket says the link is spent and names the
  bot's buttons that make the next one, where it said «Попробуйте ещё раз».
- **#198.** A «Сетевой город» session that will not open reads «today» in Moscow, not on the
  host's clock, which on Vercel was yesterday from midnight to three.
- **#199.** A class code stops minting phones at 300 live devices and answers `409` with a
  Russian `detail`, which the join screen words as «class full»; the throttle forgives it,
  as it does the invite-only `403`.
- **#200.** `/docs`, `/redoc` and `/openapi.json` are served locally and not on Vercel.
- **#197.** Naive UTC is taken one way everywhere, and never through the deprecated
  `datetime.utcnow()`.
- **#194.** A phone invite from the bot is spent with one conditional `UPDATE … WHERE used_at
  IS NULL`, so a retried update cannot redeem it twice.
- **#205.** Nothing under `app/services/` imports `app.bot`, directly or through another
  module. The role ladder moved to `services/roles.py` and the words both shells print to
  `app/wording.py`; `bot/roles.py` and `bot/render.py` re-export them, and
  `tests/test_service_layering.py` follows every import chain to hold the rule.
- **#208, #206, #207.** The three server files one reader could no longer hold are
  packages: `schemas.py` (1573 lines) is seventeen modules behind the same import;
  `bot/handlers/manage.py` (3434) and `api/manage.py` (1516) are one module per screen, over
  a new `services/manage/` that holds the one implementation of every operation both shells
  perform (#206). Where the two copies had drifted, one rule now answers for both: the bot's
  time-zone picker writes its audit line, a removed colour is «убран» from both sides, the
  bot no longer logs a second revoke, its import log says «перестали звонить N», and a
  switch to the value already in force logs nothing. `@needs(Role.X)` gates the 72
  «⚙️ Класс» handlers that each carried their own copy of the role check (#207), and no
  `select(` is left in them.
- **#204.** `CLAUDE.md`, `docs/architecture.md`, `docs/bot.md`, `AGENTS.md` and the Copilot
  instructions say that two shells write over one set of services, where they said the API
  only reads.
- **#192.** `requirements.txt` is a lock: 34 exact pins, transitive ones included, compiled by
  uv for CPython 3.12 on Linux from a new `requirements.in` that mirrors pyproject's runtime
  dependencies. CI installs from it, `test_requirements_mirror.py` holds the two level, and
  dependabot's root entry is `uv`.
- **#210, the server half.** `python -m mypy` is a CI step between ruff and the tests.

### Android

- **#203.** Every request is signed from credentials held in memory and refreshed on IO, so
  no interceptor blocks on DataStore and no coroutine calls `runBlocking`.
- **#201.** The class and diary bearers are sealed in the preferences file with an
  AES-256-GCM key the Android Keystore holds. A DataStore migration seals what an older
  install left in plain text, once; a token that will not open — a restore onto another
  phone, a wiped Keystore — reads as no token, and the phone lands on the join screen or the
  diary's sign-in form.
- **#202.** A release build talks to the server over https only, except to `localhost` and
  `127.0.0.1`; a `src/debug` override keeps cleartext for development. An `http://` address
  is refused where it is typed, and one kept from an older version is named as needing https
  on the join screen, the sync message and the diary's forms. The packaged release APK was
  read back with aapt2 to confirm which file it carries.
- **#209.** The four Android files one reader could no longer hold — the settings pages, the
  calendar, the home shell and the diary — are split, and composables no longer reach the
  `Graph`: the diary home's first refresh belongs to its view model.
- **#210, the Kotlin half.** detekt 2.0.0-alpha.6 reads all five modules and fails CI on any
  finding the module's `detekt-baseline.xml` does not hold. The baselines were regenerated
  on this branch after the merge, because #209 moved code between files.

### The documents

- **#211.** `HANDOVER.md` went from 337 KB to about 95 KB: what every batch before the last
  two added moved verbatim to `docs/history.md`, and a line check found none of the 4,077
  lost. The README and this file stopped contradicting GitHub and #186's walk.

### Found while merging

- **#213.** The test that every document names the schema head walked `.claude/` into the
  agents' worktrees and read nine stale copies of this file; it failed every local run beside
  them, and never on CI. It reads only this checkout's documents now.
- **#212**, filed and **not** fixed: `test_a_parallel_burst_from_one_address_cannot_pass_the_limit`
  fails at random on Windows with SQLite's «database is locked», two runs in three when run
  alone. It passes on CI's Linux.
- The Android comments that named `server/app/schemas.py` name the module each model lives in
  now, the architecture tree shows the package and `app/wording.py`, and the API takes the
  shared words from `app.wording` rather than from the bot.

### The machine crashed under the batch

The machine running the agents blue-screened five times on 26–27 September. Each crash
zero-filled whatever was being written: a git index, a source file in the middle of a
mutation test, Kotlin incremental caches, fifty-five units of `~/.gradle` (the detekt plugin
among them) and one file of a rebuilt venv. Every worktree was checked before work resumed:
no source file was damaged, the mutated files matched their backups byte for byte, and what
was zero-filled was deleted and rebuilt. Two runs of the suite gave false failures of their
own — every test that spawns `python.exe` exited `0xC0000142` — from a run that outlived the
agent that started it; they were run again from a live shell and passed.

### Gates

On `1b0ed1c` with this close-out's documents on top: `pytest -q -n 3` **2063** passed, none
failed — thirty-nine more than `938e59f`'s 2024; `ruff` clean; `python -m mypy` clean over
153 source files, where it was 100 before the three splits. `./gradlew test` **1500**
(`:core:model` 125, `:core:data` 570, `:core:designsystem` 112, `:widget` 123, `:app` 570),
forty-one more than #189's 1459; `assembleDebug` and `assembleRelease` build; `./gradlew
detekt` passes against the regenerated baselines. Every branch ran its own gates before the
merge, and the merge was checked again as a whole. #201, #202 and #203 were also
mutation-tested: every mutation of each fix turned a test red. On GitHub, #214's CI ran both
new steps, `Type check` and `Detekt`, green, and its server job passed 2063 on Python 3.12
in under three minutes.

**The baselines hold only what was already there.** Merged, detekt found twelve things in
this batch's own Kotlin that no baseline held; `05fc5cf` fixes or suppresses each where it
stands, with the reason on the annotation, and `1b0ed1c` regenerates the baselines with
nothing else in the diff, so every entry it adds is one it removes under #209's new file.

### What was deliberately left alone

- `server/Dockerfile` still runs `pip install .`, so a container gets pyproject's floors, not
  the lock. The dev tools, uvicorn, aiosqlite and alembic are not locked either, so a new ruff
  or mypy can still turn CI red on its own.
- `/api/v1/edit` and the bot's day-to-day handlers still write different audit actions for the
  same change (`day.set` against `dayoverride.set`); #206 was «⚙️ Класс» and `/manage` only.
- The API and `main.py` still import `app.bot.bot` inside functions, to build a bot on demand.
  The layer rule binds the services; the API is a shell.
- The first run's school search still words a kept `http://` address as «no server is set»,
  and the diary's sign-in form in a release build refuses `http://127.0.0.1` although the
  request would go through; both sit in screens another branch was splitting.
- `9181796`'s message says detekt was never run through Gradle; `44d49e2` records that it
  has been.
- The six drifts #206 unified are named in its commit body and carry no issues of their own.

### What nobody has verified in this batch

- #201's Keystore key and #202's network configuration have not run on a device: how the
  platform reads the two configuration files is what its documentation says, and the release
  APK has not been pointed at a real server.
- Dependabot's `uv` entry has not opened a pull request, and nothing here runs Docker. The
  lock itself was installed on Linux and Python 3.12 by #214's CI and its Vercel preview.
- `./gradlew check` and `build` running detekt is read from the plugin's source.
- Why two background runs could not start child processes (`0xC0000142`) was not found; it
  did not happen from a live shell.

## What the batch before added: the widget's two smallest sizes, and a widget that did not follow its settings

Merged as `938e59f`, #189 from `agents/widget-small-sizes`, on milestone 9. Two commits, one per issue,
each checked on the API 37 emulator against a local server seeded with `seed_demo`, on a
Sunday, so on the widget's day-off layout.

- **#174, the diagnosis was corrected before the fix.** The issue said a phone's 2×2 (about
  195×226 dp) landed on `LARGE`. It cannot: `LARGE` is 250×250 and does not fit inside the
  box, and both the launcher and `WidgetSizeClass.of` keep only the breakpoints that fit. It
  is `SMALL_TALL`, and the screen said so twice. «4 урока · Алгебра в 08:00» is 25
  characters against that rung's budget of 24, cut from the end, so the time was what went.
  Two homework rows is that rung's count. The correction went into the issue's thread first,
  and `WidgetSizeClassTest` now pins where that 2×2 lands.
- **#174, the fix.** `WidgetStrings.dayPlan` spends the budget on the subject and keeps the
  count and the time; the narrow rungs may give the plan a second line
  (`dayPlanLines`), because at a true 110 dp Glance would otherwise clip it at the pixel.
  `SMALL_TALL` lists three subjects after school: about 130 dp of its 190, 175 at the worst.
  On the 2×1 the label is weighted and the count is not, so at an enlarged font the label
  lost; `tinyCountOf` draws the bare figure from the first step above the default,
  «ДЗ на завтра 3» or «ДЗ на завтра нет» (a new string, `widget_homework_none_short`, with
  its English twin). The step is a choice, not a measurement: Glance measures neither text
  nor the box.
- **#188, found while checking #174.** The app was switched to Russian and the widget stayed
  English. A `304` sync did not redraw it, and only a reinstall (`MY_PACKAGE_REPLACED`) did.
  Nothing redrew the widget on a settings change at all. Filed, then fixed:
  `SettingsRepositoryImpl.update` sends `DATA_SYNCED` when `AppSettings.drawnByWidget`
  moves, beside the alert re-arm it already did the same way, and the widget reads its three
  settings through that projection only. To test it without a DataStore, the repository reads
  a small `SettingsStore` interface, which `LessonsPreferences` implements the way it already
  implements `DiarySessionStore` and `ShellModeSource`.

### On the emulator

The 2×2 read «4 урока · Алгеб… в 08:30» over three subjects, and «4 lessons · Алг… at 08:30»
in English. The 2×5 column (`NARROW`) read the same plan line. The 2×1 read «ДЗ на завтра ·
3 предмета» at font scale 1.0 and «ДЗ на завтра 3» at 2.0. For #188, the 2×1 read «ДЗ на
завтра» before the app was switched to English and «HW for tomorrow 3 subjects» three seconds
after, with nothing else in between.

**Two things about driving the widget from a shell**, which cost time and will again. First,
the shell cannot redraw it: `DATA_SYNCED` is filtered by a receiver the shell cannot reach,
and `APPWIDGET_UPDATE` is a protected broadcast. Second, a pull-to-refresh answered `304` and
redraws nothing, by design. What does redraw it is reinstalling the same APK, because
`MY_PACKAGE_REPLACED` is one of the widget's own triggers. The launcher's resize handles take
`input swipe`: a long press on the widget, then a drag from a handle.

### Gates

On `675cafe`: `./gradlew test` **1459** (`:core:model` 125, `:core:data` 543,
`:core:designsystem` 112, `:widget` 123, `:app` 556), thirteen more than #187's 1446 —
`DayPlanTest` 5, `TinyCountTest` 4, one in `WidgetSizeClassTest`, `WidgetSettingsRedrawTest`
3. `assembleDebug` and `assembleRelease` build. Each new test was run against the old
behaviour first: five fail for #174 and one for #188. The server was not touched, so its
gates were not run.

### What nobody has verified in this batch

- The one-line size **during lessons** at a large font («ПЕРЕМЕНА 7 мин», the same weighted
  label beside a countdown) was not looked at.
- A change of the **system** font scale is a configuration change, not an app setting.
  Whether anything redraws the widget after one was not checked: every render here was forced
  with a reinstall.
- The `fontScale > 1` step was seen at 2.0 on this one emulator.
- At 195 dp the whole «4 урока · Алгебра в 08:30» would fit, and the rung's budget shortens
  it anyway, because the same rung serves 110 dp.

## What the batch before added: the first instrumented tests, and three defects the walkthrough left

Merged as `2a408d8`. Four commits from the night of 26–27 September and one from the
session that picked them up.

- **#110, the first `androidTest`.** `ToolbarOnDeviceTest` in `:core:designsystem` holds a
  tab past the device's own long-press timeout and drags it 0.7 and 0.4 of a slot in one
  touch, in the device's own pixels: the first moves it exactly one place and is not taken
  for a tap, the second puts it back. A third opens the mode, taps the page and checks that
  `ArrangingDismissLayer` closes it and passes nothing through. The JVM tests drag ten
  thousand pixels so that Robolectric's densities cannot move the answer; this is the half
  that asks where half a slot really is. The Compose BOM's `ui-test-junit4` brings Espresso
  3.5.0, which reaches for `InputManager.getInstance` by reflection — API 34 removed it and
  every test failed at its first `onIdle` — so Espresso 3.7.0 and runner 1.7.0 are pinned in
  the catalog, each the `<release>` in Google Maven's metadata on 27 September. Run with
  `./gradlew :core:designsystem:connectedDebugAndroidTest`; **not in CI, on purpose**, since
  CI has no device. `CLAUDE.md`, `docs/build.md`, the README and `docs/architecture.md` say so.
- **#175, the sign-in forms said «по HTTPS, прямо в дневник» twice.** With the diary's host
  known, the sentence naming it now also says the password goes nowhere else, and the
  paragraph under it is only what happens to the session (`diary_password_session`, new, with
  its English twin). Without a host the general notice stands alone, as before. One function,
  `passwordPrivacyParagraphs`, decides the paragraphs for both forms — the diary's own and
  the first run's — so they cannot drift apart again. `PasswordPrivacyTest` counts «HTTPS»
  across what is drawn, in both languages.
- **#176, the join screen kept an error about an address it no longer used.**
  `JoinViewModel` keeps each error with the server address it was an answer from and shows
  it only while that is still the address, which covers a change from the screen's own link
  and one made in the settings alike. A code of the wrong length is about the code, not a
  server, and stays. `JoinErrorAddressTest` fails on the old behaviour. The defect did not
  reproduce the second time on the emulator, so the fix rests on the code path and the test.
- **#171, a join fetched the whole school year twice.** The join screen's own refresh and the
  one-off worker the class switch schedules both asked before either had stored an `ETag`.
  Syncs of one class's year now go through `SingleFlight`, keyed like the tag by class and
  year: a second caller while the first is on the wire takes the first one's answer. Nothing
  is remembered after a run, so a later refresh asks again, and a waiter whose owner was
  cancelled starts its own instead of inheriting the cancellation. The flight is per
  repository object, and that is enough: `LessonsContainer.timetable` is one lazy per
  process, and WorkManager runs the worker in the app's process. `ConcurrentSyncTest` holds
  all three cases. **One hardening was added at review, before the push:** a run that has
  ended is never joined, because a waiter retrying after a cancelled owner could otherwise
  find the same finished run under the key, again and again, until the owner took the lock
  back. None of the three tests reproduces that window — under the test dispatchers the
  owner always finishes its cleanup first — so it is argued from the code, not shown red.

### The branch was nearly lost

The session that picked this branch up found `refs/heads/agents/first-android-test` as 41
NUL bytes, last written in the same second as the fourth commit: `git` printed «ignoring
broken ref», the worktree under `.claude/worktrees/` reported `0000000 (error)`, and the
branch existed on no remote. A file of zeros where a write should be is what a write that
never reached the disk leaves behind, but what interrupted it here is not known. The commits
themselves were intact as dangling objects. The branch's own reflog,
`.git/logs/refs/heads/agents/first-android-test`, still named the tip on its last line, and
writing that SHA back into the ref restored the branch and the worktree whole. **If this
happens again, read the reflog before anything else** — `git fsck --dangling` finds the
commits too, but not which of them was the tip.

The session's move between machines left a `Teleport auto-stash` on the stack (`stash@{0}`, over `c26eace`), and it
is **deliberately not applied**: it holds what the IDE generated, not work — a
`gradle-daemon-jvm.properties` and the foojay resolver plugin from Studio's «update daemon
JVM», a root `gradle.properties` with a heap setting, a JVM crash log from a Gradle daemon
that died after 27 minutes on 26 September, and the spell checker's American spellings over
five of `models.py`'s comments, which are British on purpose. It is the owner's to drop.

### Gates

On `f787357`, this branch's last commit before the close-out: `./gradlew test` **1446**
(`:core:model` 125, `:core:data` 540, `:core:designsystem` 112, `:widget` 113, `:app` 556),
eight more than #186's 1438 — `ConcurrentSyncTest` 3, `JoinErrorAddressTest` 2,
`PasswordPrivacyTest` 3. `assembleDebug` and `assembleRelease` build (JDK 21; the 18
Kotlin warnings they print are all in files this branch does not touch).
`./gradlew :core:designsystem:connectedDebugAndroidTest` on the API 37 emulator: **3 of 3**,
11.5 s. The server was not touched, so its gates were not run.

Gradle on this machine needs `JAVA_HOME` pointed at `jdk-21.0.11.10-hotspot` for a command
line: the variable says JDK 17, and `android/.gradle/config.properties`, which names 21, is
read by Studio alone.

### On the emulator

This branch's debug build, installed over the old one with its data cleared, walked the
first run in English against a local server seeded with `seed_demo`, and joined «9А» with
`DEMO24`. The server's log for the join: `POST /api/v1/join` 200, then `GET
/api/v1/bundle?start=2026-09-01&days=273` **200**, then the same **304**, one after the other
on one connection. So the year was downloaded once — but the second sync began after the
first had finished and stored its `ETag`, so this join never produced the overlap the fix
coalesces, and on a device that half is still shown only by the test.

### What was deliberately left alone

- **#174**, the two small widget sizes, was not started.
- **`createComposeRule` is deprecated** in the Compose version this project builds with, in
  favour of `androidx.compose.ui.test.junit4.v2.createComposeRule`, which runs effects on a
  `StandardTestDispatcher` rather than an unconfined one. The device test uses the old one,
  as every JVM test here does; moving them is one change for all of them, with the clock
  rules in `CLAUDE.md` read again first, not something to start in one file.

### What nobody has verified in this batch

That two **overlapping** syncs make one request is shown by `ConcurrentSyncTest` against a
fake server, not on a device (above). The arranging gesture's device tests have run on one
emulator, at 480 dpi — a phone at another density is the question they exist to answer and
has not been asked. #176's defect never reproduced on demand. #175's single sentence was not
looked at on a screen: reaching a password form needs a region's diary to answer. Nothing
here changes what #186 could not answer: a thumb, a haptic, a real GPU, a real launcher.

## What the batch before added: the first walk of the app on a device, and the twelve defects it found

Merged as `c26eace`. **What #186 moved.** Android: the widget picker's preview draws again
(#167); the widget follows a class switch made inside a live Glance session (#168); a look at
another school year no longer takes the current year's terms away (#169); a server that
cannot be reached is worded by the app, not by OkHttp (#177); «Схема unknown» is gone from
the about card (#172); the one-line widget sizes say «Ничего не задано» rather than «0
предметов» (#173); a toolbar tab's highlight is a circle (#179); a dropped tab is drawn where
the finger left it (#180); the long press that opens the arranging mode also picks the tab up
(#181); a touch anywhere but the bar closes the mode and reaches nothing underneath (#182); a
scrolled section goes under the pill's round end (#183); segments in a picker's tray are as
far apart as they are from its edge (#184); the build scripts use `directories` rather than
the deprecated `srcDirs` (#185). Server: `tzdata` for Windows (#170). Tests: three that failed
on a Windows checkout pass there (#178). Project: shared Gradle run configurations in `.run/`.

**The first batch made on a machine with an emulator (#109).** On 26 September 2026 the owner
handed the session Android Studio, an emulator and the live Telegram bot, and asked for every
«nobody has looked at this» to be looked at. It was walked on the AVD `Pixel_10_Pro_XL`
(API 37, `google_apis_playstore`, x86_64, 1344×2992 at 480 dpi, the emulator's GPU through the
host's RTX 3070), against a local server (`seed_demo`, «9А», plus a second class «10Б» in
Asia/Yekaterinburg) and against production, whose «11А» was driven from the bot in the
owner's own chat. Two builds were used side by side: the debug build from this branch, and
the release build the APK workflow made from `bd7c816`, already installed and joined to
«11А».

### What was seen, by issue

- **#156, crash reports and the backup — confirmed.** A real crash (`am crash`) wrote
  `crash_reports/crash_…_00.log`; `bmgr backupnow` through the local transport, the files
  deleted, `bmgr restore`: a probe file in `files/` and one in the `external` domain came back,
  the report did not. Again with the transport flagged `is_device_transfer=true`: the same.
  The Google transport was put back afterwards. The issue closes on this.
- **#119, warmup and `/start` — read.** On 26 September production's `/api/v1/warmup`
  answered `"schema":"0017"`, read through the Vercel connector, and the bot answered
  `/start` in the owner's chat. Closes.
- **#114, arranging the tabs.** The long press opens the mode (labels fold, the icons wobble);
  a second touch dragging «Задания» to the first slot lands there; the reader stays on
  «Календарь», which moves with its tab; back leaves the mode, not the app; the order
  survives a force-stop. That was the build before #181; since it, the long press carries on
  into the drag, and a recording of one injected touch shows the mode opening and the same
  touch carrying «Календарь» a slot. **Not answerable on an emulator:** whether half a slot
  is right under a thumb, and whether the haptic lands with the mode.
- **#115, the correction mode.** Outlines sit on the app's labels and never on subjects,
  times or rooms; a long press on a row with a switch opens «Исправить строку» and leaves the
  switch as it was; «Установлена v0.1.0» opens as `Установлена %1$s`; a long press inside the
  editor does nothing. The editor lists two keys where two rows share one Russian text
  (`settings_debug`, `debug_reports_open`) — by design, not filed.
- **#116, two classes and the join modes.** Joined, listed with «Показывается сейчас», both
  ways out named. The widget follows a switch — and did **not** follow a second switch made
  inside a live Glance session (#168, fixed). The production class «11А» turned out to be
  invite-only already; its class code gets `403` «Этот класс принимает только по личному
  приглашению из бота», the release phone that joined it earlier still syncs, and the app
  words the refusal as «Этот класс подключает телефоны только по личному приглашению…». A
  personal code from the live bot's «📱 Подключить телефон» (a spoiler, fifteen minutes, one
  phone) linked the release build: «Телефон привязан · Роль: Владелец · можно
  редактировать»; replaying the spent code answered `404`. The `429` was seen for the first
  time: «Слишком много попыток. Попробуйте через 15 минут.» (`Retry-After: 866`).
- **#117, the upgrade path.** A debug build of `fa4fe0c` (before #140) was set up — old first
  run, «9А», tabs rearranged — and `bd7c816` installed over it with `install -r`: the class
  stayed, the first run did not come back, the tab order held, and the first sync was a
  `304`. A later install over a build with a widget on the home screen kept the widget
  drawing without re-adding it. The same APK re-signed with a fresh debug keystore was
  refused with `INSTALL_FAILED_UPDATE_INCOMPATIBLE: … signatures do not match newer version`,
  and the installed app was untouched — which is the sentence `docs/build.md` asserts. Both
  builds were signed with this machine's debug key: the release keystore lives in CI.
- **#113, the widget's sizes.** Four launcher sizes, not twelve rungs, because the launcher
  resizes by cells and the home screen had neighbours: 2×1 «ДЗ на послезавтра · 3 предмета»;
  2×2, about 195×226 dp, which lands on LARGE and cuts «Алгебра в 08:…»; 4×1; 4×2. At font
  scale 2.0 the 4×1 still fits and the 2×1 reads «Д… 3 предмета» (#174). The picker's
  preview was broken on every launcher from API 31 (#167, fixed). Stays open for the other
  rungs and for the corner radii on a real launcher.
- **#111, the ribbon's cost — relative only.** Twelve flings of Monday's ribbon, `gfxinfo`:
  debug SHADER p50 200 ms / NONE 250 ms; release SHADER 150 / NONE 200; the system Settings
  app scrolled the same way at p50 150 ms, 88 % janky. The shader adds nothing measurable
  above this emulator's floor; the floor itself is the emulator. With no lesson running the
  ribbon renders one frame in ten seconds, so nothing redraws per frame when idle. Stays open
  for a phone.
- **The first run, both ways in.** All five steps in Russian and in English; the legal links
  online (GitHub, the English terms) and offline (the bundled «Privacy policy, Edition 1 of
  September 25, 2026»). The diary way: the region list; Алтайский край's Госуслуги-only hand-off
  to `netschool.edu22.info`; Амурская область's school search, which asked that region's live
  «Сетевой город» server over TLS **from the phone** and got its real schools back —
  kindergartens included; the «Моя школа» hand-off to `gosuslugi.ru/school`; the password form
  with its host and the `http://` warning. No password was typed anywhere.
- **The calendar.** Week, month, the day's ribbon and list, «Подробно», the year picker, and
  2025/26 fetched on demand with «Загружаю год». The ribbon did not crash (#79's defect).
- **Offline and the server badge.** The cache stays on screen when the server goes away; the
  about card's badge met a real server for the first time («Сервер: база и код разошлись»
  on a `create_all` database, correctly).
- **Studio's Logcat**, read on the owner's request: the release build's periodic
  `SyncWorker` ran eleven seconds against production, cold start included; WorkManager's
  «onNetworkChanged() not implemented in … SystemJobService» on API 37 is the library's, not
  ours; «Davey! duration=1046ms» opening a lesson sheet is a debug build's JIT on this
  emulator's floor.

### The defects, each filed before its fix

| # | What was wrong | What it does now |
| --- | --- | --- |
| #167 | The picker's preview was «Couldn't add widget.»: a plain `<View>` in `widget_preview.xml` | `FrameLayout`; `RemoteViewsLayoutTest` refuses any class RemoteViews will not inflate |
| #168 | Two redraws inside one Glance session drew the first snapshot: the widget stayed on the class just left | `WidgetRedraws` counts redraws, and a live composition re-reads when it moves |
| #169 | A sync of another year replaced the class row's terms; a `304` never put them back | `replaceWindow` keeps other years' terms and takes the window's own |
| #170 | The server did not start on Windows: no time-zone database | `tzdata` declared for Windows only, and left out of the bundle on purpose |
| #172 | «Схема unknown» on the about card | the server's sentinel is no revision, and draws no chip |
| #173 | «0 предметов» on the one-line widget sizes | «Ничего не задано», from the one place that words the count |
| #177 | OkHttp's English inside «Не удалось подключиться: …» and «Не удалось обновить: …» | the app's own sentences; `SyncMessage.Failed` carries no detail |
| #178 | Three tests failed on a Windows checkout (paths with `/`, a blank line without `\r`) | normalised; `JoinErrorTest` no longer asserts the #177 defect as correct |
| #179 | (the owner's request) a tab's press and focus highlight was a square | drawn inside the tab's `CircleShape`; the press still takes the whole box |
| #180 | (the owner's report) a dropped tab was drawn for a frame in the wrong place: tabs composed by position, and the selection read from the pager's index | tabs keyed by label and animated by where they are; the selection read from the tab being kept on |
| #181 | (the owner's request) picking a tab up took a second touch after the long press | one detector on the initial pass opens the mode and carries the tab; the long press stays a TalkBack action |
| #182 | (the owner's request) a tap outside the bar did not close the mode, and reached the page | `ArrangingDismissLayer` between the page and the bar |
| #183 | (the owner's report) a scrolled section was cut by a straight edge 8 dp inside the pill | Material's side padding moved inside the rows, so the pill's own round clip is what cuts |
| #184 | (the owner's report) segments in a tray 2 dp apart, 4 dp from its edge | the gap is the tray's inset; bare pickers keep Material's connected 2 dp |
| #185 | (the owner's screenshot of a sync) six warnings that `srcDirs` is deprecated in AGP 9.4 | `directories +=` with the same paths; `LegalBuildPropertyTest` matches the new line |

Left open, with their reasons in the issue: **#171** (a join fetches the year twice, three
times once; seen on the build before #140 too), **#174** (small widget sizes), **#175**
(a repeated sentence on the sign-in form), **#176** (a stale join error that did not
reproduce the second time).

Every fix was checked again on the emulator it was found on, except #173's wording, which
the widget at its current size does not draw (`SubjectCountTest` holds it), and #180–#184 —
see the next section.

### The owner's toolbar, checked on the emulator while the owner used it

#180–#184 came in one at a time over the evening and the night, each as a sentence and
most with a screenshot. Each has a Robolectric test that fails on the code before it: the
drop is read on its first frame (horizontal centres, to a dp and a half — the scale and the
jiggle both turn about the centre), the one-touch gesture is driven with the long-press wait
on the composition's clock, the layer is asked with the real bar on top of a page that counts
its own taps, and the two gaps are read as geometry. `ToolbarShellCallerTest` puts the bar
under a caller shaped like `LessonsApp` — the list latched, the order written and read back
some frames later — and asks for one commit and a row that stays where it was dropped.

On the emulator, the check was a screen recording of one injected touch, cut into frames
with `ffmpeg`. It showed the one-touch pickup working, the round end of the pill clipping a
tab that slid out, and **two defects in this branch's own unmerged code**, fixed before the
merge and so not filed: the label that folds as the mode opens was on the bar's bouncy
spring, and with the drag already under way its dip below nothing carried a neighbour out
under the pill's edge for a third of a second (it now folds on `toolbarSettleSpring`); and
keying the tabs had taken the gap after each tab along with it, so a drop that moved the last
tab into the middle landed the tab behind it 8 dp short (the gap is `ToolbarGap` now, owned by
the slot).

It also showed what could not be settled there: **the owner was using the emulator at the
same time.** The injected touch was once cancelled by the system for another device's
(«Canceling pointers for device 4»), the tab order changed between two screenshots with no
command of this session's in between, the guide was open where the calendar had been, and
Google Calendar came to the front mid-check. The final order that recording left in storage
was one no single drag of the injected touch could produce, and the same arrangement in the
JVM gives exactly one commit — so the device run is not evidence either way, and the session
stopped driving the emulator rather than fight for it. **Not seen on the device:** the drop
without its flash (#180), a tap outside closing the mode (#182), and #184.

### The machine, and what it cost

- **The emulator image's SystemUI crash-looped** on `SecurityException: Need
  android.permission.BLUETOOTH_CONNECT` — its runtime permissions had been revoked — which is
  also the Bluetooth crash in the owner's note to the bot. `pm grant` for every denied
  permission fixed the running session; **the Quick Boot snapshot still held the revoked
  state**, so every quick boot brought the crash back, and the long press on the launcher
  stayed dead until a reboot. Saving a new snapshot with `adb emu avd snapshot save` froze
  the emulator — it stalled writing `textures.bin` — and the stuck process had to be stopped;
  the next start was a cold boot and came up healthy, with the grants in place. That freeze
  briefly blocked the owner's own «Run» from Studio.
- **The Quick Boot revert.** A restart of the emulator mid-session quick-booted from a
  snapshot taken before this session, which took back the debug app, its data, the widgets and
  the permission grants: a build installed afterwards met a fresh first run. The release build
  predates that snapshot and kept «11А», probably without the personal-code link made later.
- **C: had about 2 GB free**, which is why the emulator refused to start once («Your device
  does not have enough disk space to run avd»). The AVD alone is 12 GB, 8.5 GB of it the
  Quick Boot RAM image; `./gradlew clean` in this worktree gave back what its builds took.
- **Android Studio is set up** (none of it in this repository, all of it the owner's
  machine): the repository root opened with `android/` linked as a Gradle project on JDK 21
  (`android/.gradle/config.properties`), `.claude/worktrees`, the venvs and the caches
  excluded from indexing, a `server/.venv` for the Python plugin, local run configurations
  for uvicorn, the seed, pytest as CI runs it (no source roots on `sys.path`), ruff and mypy,
  Logcat favourites for this project, Kotlin auto-import, a project dictionary, and a 4 GB
  heap (`studio64.exe.vmoptions` in the config directory). **Waiting for the next restart of
  the IDE:** registering `server/.venv` as the Python SDK, turning the root module into a
  Python one (which quiets «Unsupported Modules Detected»), and disabling the third-party
  «Python Portable» plugin that fails to load on every start — the IDE rewrites those files
  on exit, and the owner was using it.
- **The release keystore** (a folder on the owner's machine, handed over during the session) is PKCS12
  and came without its passwords, so nothing was signed with it and its certificate was not
  compared with the build on the emulator. Before it replaces the key CI signs with: an APK
  signed by a different key does not install over the one already on a phone (above, #117).

### Gates

At this branch's last commit before the close-out: `ruff check app tests scripts migrations`
clean; `pytest -q -n auto` **2024** passed (9 min 56 s here, against CI's four);
`python -m mypy` clean, 100 modules; `./gradlew test` **1438** (`:core:model` 125,
`:core:data` 537, `:core:designsystem` 112, `:widget` 113, `:app` 551); `assembleDebug` and
`assembleRelease` build, and a sync prints no deprecation.

### What nobody has verified in this batch

Everything in the list above that says «emulator» and is a question about a hand: the
threshold under a thumb, the haptics, TalkBack, a real GPU's frame times, Doze on a school
morning, the widget's other eight rungs. No diary was signed in to. Nothing was signed with
the release key. The Python SDK and the plugin change in the IDE wait for a restart. The
owner's toolbar requests are held by JVM tests and, on the device, only as far as the section
above says: #180, #182 and #184 were not seen there.

## What the batch before added: «Сетевой город» on the server, and a way in through your own school's diary

Open as PR #140, from `claude/school-diary-api-routes-cc4o1n`, on milestone 10
(`v0.9.0 — NetSchool e-diary, onboarding via the school's diary`). Twenty-two commits on
`fa4fe0c` when this was written, `4c34cb5` to `8bad211`, then the fixes of the review that
was running on the branch and this close-out. It is two batches on one branch, and both
halves of the project moved.

The second part was planned in design documents and a decision record that stayed in the
session's scratch space, as #134's generator did. What they settled is in the commit bodies,
in #141 and in `docs/architecture.md`, so nothing needs them; but a session that goes looking
for a design document in the repository will not find one.

### Part one: «Сетевой город» on the server (#139)

Seven commits, `4c34cb5` to `9ceef0c`, and their documentation, `42fdf0a`. The project read
one diary, Петербург's, wired straight into `services/diary.py` and `/diary/signin`. This
part puts a seam between the service and the provider, adds a second provider behind it, and
reads either from the same bot and API.

- **A provider-neutral diary seam** lives under `server/app/providers/diary/`: the shared
  models, a `DiaryError` family (`PetersburgError` re-exported as an alias so nothing that
  caught it breaks), a `DiaryProvider` / `DiaryConnection` `Protocol` contract, and a
  `registry.py` whose `binding()` is the single resolver of a class's diary binding.
  Петербург goes behind it **byte-for-byte unchanged**.
- **«Сетевой город»** (`server/app/providers/netschool/`) — ИРТех NetSchool, the main diary
  of about twenty regions, one route set for all. It carries a region **allow-list** (the
  only origins ever contacted — the SSRF guard), windows-1251 salted-MD5 password sign-in,
  the weekly diary mapped onto the existing models (homework is assignment type 3),
  keep-alive, and school search for binding.
- **The service dispatches by provider.** `POST /api/v1/diary/login` accepts optional
  `provider` / `region` / `school_id`, and `services/diary_keepalive.py` keeps every live
  «Сетевой город» session alive from `GET /api/v1/cron/tick` with `GET /webapi/context`,
  within a batch cap and a time budget, never touching `last_used_at`. `TickOut` gained
  `diary_sessions_kept_alive`, `diary_sessions_lost` and `diary_keepalive_failed`.
- **The bot binds and reads either diary.** An admin binds a class to «Сетевой город» through
  a provider chooser → region → school-name search; the read path (`bot/handlers/diary.py`)
  is provider-neutral, and the sign-in card names the bound diary in the genitive.
- **Three diary defects fixed (#136, #137, #138).** Revoking a member drops their diary
  sessions and links, not just invites and subscriptions; `/diary/signin` re-checks the
  class binding at submit and refuses **before** spending the ticket if the diary was unbound
  or rebound after the ticket was issued; four false diary comments corrected and two dead
  type names removed.

Its gates at `9ceef0c`, a record of that commit: `pytest -q -n auto` 1668, `python -m mypy`
clean across 97 modules; Android was not touched.

### Part two: a way in through your own school's diary (#141)

Fourteen commits, `17c0473` to `8bad211`: four on the server, five on the phone, one for CI
and four of documents.

- **The first run has two ways in.** After «Продолжить», the introduction and the
  permissions, a family picks the class code, as before, or its own school's diary: the
  region — all 89, found on every keystroke in Russian or English, by nickname, city, code,
  the wrong keyboard layout or transliteration, or by typing a school's name — then the
  school, searched on the region's own «Сетевой город» server, then the region's systems
  with the recommended one highlighted and «Почему?» beside it, then the sign-in, then the
  import under a wavy progress bar, then a summary. The path is a saved list of steps,
  `OnboardingFlow`, in `android/app/.../ui/onboarding/`.
- **On that path the password never reaches our server.** The phone signs in to Петербург or
  «Сетевой город» itself — over https, only to an origin in the bundled catalog, with no
  redirects and no cookie jar (`core/data/.../upstream/`) — and hands the session to
  `POST /api/v1/diary/session`, which reads once with it from its own address, seals it with
  Fernet and answers with our diary bearer. A `password` key in that body is a `422`. The app
  no longer calls `POST /api/v1/diary/login`; the endpoint stays for older APKs, and
  `docs/api.md` and the bot's `/diary/signin` page now say plainly that on those two routes
  the password passes through this server.
- **The phone knows what the server can do before a password is typed**
  (`GET /api/v1/diary/capabilities`), every diary `503` says why in `X-Diary-Unavailable`
  (`disabled`, `address-refused`, `upstream`), and a session the diary refuses from our
  address is a `409` rather than `/login`'s `401`, because asking for the password again
  would loop. `JoinResponse.diary` hands a joining phone its class's binding.
- **A phone that reads only its diary has a home of its own.** `ShellMode` is none, class or
  diary: a phone in no class with a diary session opens on the diary, whose settings keep
  «Дневник» and «Выйти из дневника» (#151), and periodic class sync is armed only in class
  mode (#152). Every diary failure has its own words through `DiarySignInProblem` and
  `DiaryProblemText` (#153).
- **The phone keeps what it reads.** `diary.db` is a second Room database, written only by
  successful reads; `DiaryImport` fetches pupils, terms, timetable, homework and marks with
  weighted progress and resumes from the phase that failed. The one unprompted read is a
  refresh when the app comes to the foreground and the copy is older than 30 minutes;
  `SyncWorkerSourceTest` fails if the worker or the widget ever names the diary.
- **The widget says which way in a phone took**: a diary-only phone is told «Дневник — в
  приложении» rather than asked for a class code, and a phone with neither is offered both
  ways.
- **The terms and the privacy policy exist and are linked.** «Продолжая, вы принимаете
  Условия использования и Политику конфиденциальности» is always drawn under «Продолжить»;
  `docs/legal/{terms,privacy}.{ru,en}.md` and `legal.json` are bundled in the APK, opened in
  the browser when online and from the bundle otherwise, and also from «О приложении».
  `LESSONS_LEGAL_BASE_URL` / `lessons.legal.baseUrl` becomes `BuildConfig.LEGAL_BASE_URL`,
  https only, one per fork; `apk.yml` derives it from the repository it runs in unless the
  repository variable of that name overrides it.
- **A catalog of all 89 regions** — `server/app/catalog/data/regions.json`, generated by
  `scripts/region_catalog.py` from `docs/diaries/regions.md` and a hand overlay
  (`scripts/region_catalog.toml`): each region's systems, which one is recommended and the
  reason codes for it, and the allow-list's «Сетевой город» origins byte for byte. The phone
  bundles the same file in place as its only source of a diary host, and `--check` and a
  test fail when the survey or the allow-list changes without a regeneration.
- **An anonymous school directory.** `GET /api/v1/directory/school-regions?q=` answers which
  regions a school may be in, from DaData; a name that exists everywhere («Школа № 5») is
  answered `generic` without calling DaData. It is throttled at 20 calls per 15 minutes per
  caller and capped at 4,000 of DaData's 10,000 daily requests, counted per Moscow day in
  `usage_counters` (`services/quota.py`, migration `0016`), so onboarding cannot spend the
  search the bot's create-class step depends on.
- **Known-answer vectors both halves run.** `server/tests/vectors/diary_protocol.json` pins
  both sign-in protocols, the login cleaning and the parsing of raw answers; the Python tests
  and the Kotlin port run every case, so the two implementations cannot drift apart silently.
  That proves they agree, not that either is right.
- **Each CI job runs whenever a file its tests read changes** (#159), not only its own
  folder — `docs/deploy.md`, `docs/build.md`, `docs/diaries*`, `docs/legal/`, the catalog
  and the vectors included.

### The defects, each filed before its fix

Twenty-one, on top of part one's three (#136–#138):

| Issue | What was wrong | Fixed in |
| --- | --- | --- |
| #145 | «📒 Мой дневник» kept reading the «Сетевой город» region a class had been rebound away from | `6fa1c6e` |
| #146 | the keep-alive could overwrite a credential a diary read had rotated while the ping was in flight | `6fa1c6e` |
| #147 | a sign-in without `cacheVer` sent the word `None` upstream as `ver` | `6fa1c6e` |
| #148 | malformed «Сетевой город» sign-in answers escaped the diary errors as `500`s | `6fa1c6e` |
| #149 | the school search kept a result whose id was JSON `true` and bound the class to school 1 or 0 | `6fa1c6e` |
| #150 | comments and documents described a CA bundle, a breaker, a region order and a password route that do not exist, and the bot told families their password went «прямо в дневник» | `6fa1c6e`, `0a9a188`, `6281dea`, `5efca54` |
| #151 | a phone that left its last class kept its diary sign-in but could neither open «Дневник» nor sign out of it | `b19e6b2`, `c032ff2` |
| #152 | a phone in no class had its periodic sync re-armed on every cold start | `b19e6b2`, `c032ff2` |
| #153 | the diary said «HTTP 429», «Дневник не отвечает» for a switched-off diary, and a raw «HTTP 504» | `6fa1c6e`, `b19e6b2`, `c032ff2` |
| #154 | the join screen, settings and the guide promised a default server the APK does not have | `c032ff2`, `5efca54` |
| #155 | the design credit ran into the word before it, «по мотивамEssentials» | `ce9c749` |
| #156 | crash reports went into the cloud backup although the first run says they stay on the phone | `ce9c749` — **stays open** until a phone confirms it |
| #157 | comments and `docs/design.md` described a four-screen first run and a six-character class code | `c032ff2`, `5efca54` |
| #158 | the bot's sign-in page sent a «Сетевой город» family to Петербург's diary on an unreadable answer | `0a9a188` |
| #159 | CI skipped the server tests that read `docs/deploy.md` and `docs/build.md` when only those changed | `ba9170c` |
| #160 | contributor and agent documents quoted a stale test command, stale counts, wrong secret names and milestone facts | `8bad211` |
| #161 | a join whose screen was gone before it landed left its result behind; the next «Добавить класс» sheet closed on it, and the first run could skip the class's diary sign-in | `061a716` |
| #162 | Dependabot and the issue templates applied labels the project does not have, so bumps arrived bare and reports outside `type:` and `status:` | `f31e5ed` |
| #163 | the join and diary sign-in throttles counted before they recorded, so a burst went past them (24 wrong passwords against a limit of 10) | `6b0878f` |
| #164 | the server's checks assumed SQLAlchemy 2.0 while every fresh install resolves 2.1: one test compared SQL without casts, and mypy failed on `main` | `d208251` |
| #165 | a session registered from a phone names its own login, unchecked, and that login keys another family's corrections | `e01443d` — corrections are now the child's, by the owner's decision |

Twelve more, from an adversarial review of the new Android data layer, were fixed in
`9c797a2`, each with a test that failed before its fix. They are listed in that commit's
body and have no issues of their own: they were in code this branch adds, and none of it
had reached `main`. The same holds for the thirty findings of the second review of the
screens (`061a716`, 31 in all, one of them #161) and for twenty of the audit of the server
half (`6b0878f`, 22 in all: #163 fixed there, #165 in `e01443d`). The change for #165 had a
review of its own: five lenses, two refuters per finding, 17 of 23 findings confirmed. All 17
are fixed in the same commit, and its body lists them.

**One commit body is wrong, and the code is right.** `6fa1c6e` says rebinding a class to
another *school* expires its diary sessions. `services/diary.expire_off_binding` expires them
when the provider or the region changes and keeps them for another school in the same region,
because a «Сетевой город» session is an account on the region's server rather than on one
school. The documents follow the code.

### Schema

`EXPECTED_REVISION` is `0017`. Production was at `0014`, three revisions behind, until the
transaction below:

- **`0015`** (`0015_diary_provider_columns.py`) adds five nullable columns to
  `diary_sessions` — `provider`, `region`, `kept_alive_at`, `keepalive_attempted_at`,
  `upstream_ok_at` — and three to `classes` — `diary_region`, `diary_school_id`,
  `diary_school_name`. A `NULL` provider means Петербург, the only diary before the column.
  Its downgrade expires every non-Petersburg session before dropping the columns that tell
  one apart.
- **`0016`** (`0016_usage_counters.py`) creates `usage_counters` and nothing else.
- **`0017`** (`0017_corrections_per_child.py`) is data only (#165). It rewrites
  `diary_overrides.login` from a login to the child's scope: `CHILD:petersburg`, or
  `CHILD:netschool:` and the regional server's host. It deletes the branch-only
  «Сетевой город» hash-keyed rows, which could no longer be read. Where two rows corrected
  one field of one child, it keeps the newest. On PostgreSQL it takes a lock first. It is a
  third shape, «a rewrite of a key»: free where there are no rows, and **after** the merge
  where there are, for the reasons its docstring and `docs/deploy.md` give.

`0015` and `0016` are additive, and rewrite and destroy no row. `0017` would destroy rows
only where there are corrections, and production had none. So all three went on **before**
the merge, together, through the Neon connector. The DDL was taken from the revisions
rendered offline for PostgreSQL, and it matched the models' own DDL statement for statement.
The database's state was read first, and `alembic_version` was stamped in the same
transaction, last.

**Applied on 26 September 2026 at 12:26 UTC, before the merge, as one transaction through
the Neon connector.** The owner had allowed the migrations on one condition: that the code
they serve has no known defect. That was met once #165 was decided and fixed in `e01443d`,
and CI went green on that commit. The database was read twice first, at 11:22 and at 12:25
UTC. Both reads showed head `0014`, none of the eight columns, no `usage_counters`, **0**
rows in `diary_overrides` (0 of them legacy «Сетевой город» keys), **0** diary sessions and
**1** class. The transaction ran the eight `ADD COLUMN`s of `0015` and the `CREATE TABLE` of
`0016`. Then `0017` ran its lock, its two deletes and its rewrite, and last came the stamp
`UPDATE alembic_version SET version_num = '0017' WHERE version_num = '0014'`. Every
statement was taken from the revisions rendered offline for PostgreSQL, which matched the
models' DDL. Read back afterwards: head `0017`, one stamp, all eight columns nullable with
the declared types and widths (`VARCHAR(32)`, `BIGINT`, `VARCHAR(300)`, `TIMESTAMP WITHOUT
TIME ZONE`), and `usage_counters` with primary key `(scope, day)`. There were still 0
corrections, 0 sessions and 1 class, so nothing was rewritten and nothing was destroyed.
Until #140 merges and deploys, the running code is older than the database, and
`/api/v1/warmup` answers «База впереди кода…»: the window the correct order creates. The one
thing the window could lose is a correction typed through the old `/diary/login` before the
deploy, which would be filed under a login. No diary session existed to type one.

### What was deliberately left alone

- **No Госуслуги (ЕСИА) sign-in, no WebView and no cookie capture, anywhere.** A Госуслуги
  session is a session to the person's whole state-services account. ТОР «Моя школа» and the
  three Госуслуги-only «Сетевой город» regions (`altai-krai`, `primorye`, `tula`) hand off to
  the official site instead, and a generator test refuses any catalog field for an in-page
  sign-in. This is the code's answer to #135's second and third questions; the issue stays
  open for the owner to close.
- **A diary-only phone's widget, «Сегодня», «Календарь» and alerts show nothing from the
  diary** —
  #142, `status:next`, no milestone. Feeding them would mean a background read, which would
  count as the family's activity and keep a session alive with nobody behind it.
- **A diary session opened on the phone is invisible to the bot** — #143, `status:someday`,
  no milestone. Phone-registered rows carry no Telegram account and no class.
- **A fresh install has no default server** — #144, a decision for the owner, no milestone.
  The address is asked for where it is first needed; there is no
  `LESSONS_DEFAULT_SERVER_URL`.
- **The class's binding reaches the phone in `JoinResponse.diary` only**; `ClassOut` does not
  carry it.
- **The password routes stay.** The bot's `/diary/signin` and `POST /api/v1/diary/login`
  still pass a password through this server, for the bot and for older APKs, and the texts
  now say so.
- **The phone does not refuse a login longer than the server's 200 characters**; the server
  answers `422` at registration, which the phone reads as an app bug.
- **Left from part one:** the refresh-token grant (LoginType 9) is in the client and
  unverified live, and SignalR reports — final marks, attendance letters — are not read.
- **The older sections of this file quote the milestones' old titles** where that is what
  they were called at the time; the table maps each to its new one.

### Gates

Run, not quoted. The server was run on the branch at `e01443d`, against **SQLAlchemy
2.1.1**, which is what CI and Vercel install now (#164): `ruff check app tests scripts
migrations` clean; `pytest -q -n auto` **2024** passed (1634 on `main`); `python -m mypy`
**Success** across **100** modules (84 on `main`). The alembic chain from nothing lands on
`0017`. The Android tests were run at `061a716`,
and Gradle found every test task up to date against the sources at `f31e5ed`: `./gradlew
test` **1408** (968 on `main`), with `:app` 548, `:core:data` 532, `:core:designsystem` 99,
`:core:model` 125 and `:widget` 104; they were rerun with `--rerun` after the texts of
#165's fix changed, with the same counts. `assembleDebug` and `assembleRelease` were last run
locally at `061a716`, and CI builds both on every push. A checkout set up before 2.1 was
published keeps SQLAlchemy 2.0.54 until it is upgraded. The suite passes on both, and a
mypy run on 2.0 does not see what 2.1's typing sees. `b19e6b2` and `c032ff2` report the
grep for Russian in Kotlin finding nothing new but `UpstreamMarkers.kt`, the diaries' own
words matched in their answers. It was not re-run for this close-out, and no Kotlin has
changed since `061a716`.

### What nobody has verified in this batch

`HANDOVER.md`'s section 5 carries each of these with the reason it is unverifiable. In short:

- **Nothing has met a live diary.** «Сетевой город» has never been signed in to for real, on
  the server or through the phone's port, and Петербург never through the phone.
- **Whether a session opened on a phone is accepted when our Frankfurt server replays it** is
  open for both diaries. A `409` is the designed failure; the owner's first live session
  decides it.
- **Nothing has run on a device**: the first run, the swap between the three homes, the
  handoffs to the browser, the backup exclusion (#156), TLS against the regional servers,
  Android's own windows-1251, `diary.db` on a real phone, the widget's new sentence on a
  launcher.
- **DaData**: whether its company rows carry `region_kladr_id`, the codes of the four regions
  admitted in 2022, and whether its day turns at Moscow midnight.
- **The legal texts have never been read by a lawyer.**
- **The throttles' record-then-count (#163) is proven on SQLite only.** On PostgreSQL it
  rests on READ COMMITTED showing each statement every commit before it, and it has not run
  against a live database. Neither has `alembic upgrade head` on an empty PostgreSQL. The
  permission system refused a local server, so `0015`'s guard for a database that `0001`
  built is proven offline and on SQLite.

## What the batch before added: the electronic diary of every Russian region, and the routes each platform exposes

Merged as PR #134 (`fa4fe0c`), from `claude/school-diary-api-routes-cc4o1n`, in the milestone
then called `v0.8.0 — On a device`; it closed #130. **Documentation only.** No file under
`server/`, `android/` or `.github/` changed, and there is no migration.

The project reads one diary, Петербург's. Until this batch nothing in it said what a school
anywhere else keeps its marks in, how a client signs in there, or which routes it exposes.
So the question #127 names, «что делать, если у нас не Петербург», could not even be scoped.

- **`docs/diaries.md`** maps all 89 federal subjects to the platform their schools use in
  September 2026. It gives what each region left behind and where it is moving, and a table
  of the platforms: how a client signs in today and which open client to read first. It
  describes the sign-in pattern across the country, what the survey means for this project,
  and what it does not cover. The mandatory regions are marked and had a deep check of their
  own: Санкт-Петербург, Москва and the eleven of the «Моя Школа» region picker.
- **`docs/diaries/`** holds one page per platform, nineteen in all, with 1916 routes
  between them. Each row gives the method, path, authentication, parameters and response,
  the client it was read from, and whether it is *current*, *legacy* or *uncertain*.
  `regions.md` beside them carries the quoted, dated evidence for every region.
- **The index, `CLAUDE.md`, `README.md`, `docs/architecture.md` and the `docs-keeper`
  agent** now count nine documents and link the survey.

### How it was made, and how far it can be trusted

It is the method `providers/petersburg/` was written by, at the scale of the country:

- **Routes.** Every open client found on GitHub, GitLab, Codeberg, PyPI and npm was cloned
  and read. A second reader grepped each route back to its source, and a third dated it.
- **Regions.** Every region was researched, then re-checked by an independent pass told to
  refute the first. A completeness critique listed what both passes had missed, and a second
  round went after that list.
- **Official apps.** Two platforms were read from their official apps: ТОР «Моя школа» from
  «Госуслуги Моя школа» 5.0.0.454, and ЭПОС.Школа from «ЭПОС» 1.53. ТОР has no open client;
  ЭПОС.Школа's only one dates from 2022.

**Nothing was tried against a live diary.** Every diary host refuses a connection from a
cloud session. So a route in these pages is what a client's code sends, never what a
server was seen to answer. #121 records the same caveat for the one provider that exists,
and each page dates its clients for this reason.

**The generator is not in the repository.** The pages were rendered from the research data
by scripts that stayed in the session's scratch space, because they read agent transcripts
that exist nowhere else. A later correction is an edit to the Markdown.

**Other people's credentials were redacted.** Several public clients hard-code the OAuth
`client_id` / `client_secret` pairs of Дневник.ру and «Сетевой город». Every one is
`<redacted>` in the pages, and the assembly refused to write a page that still held one.

### What it found that decides the next provider

- **A password is now the exception.** `/diary/signin` is built around Петербург's email
  and password, and that is unusual. In most regions Госуслуги is the only door, and the
  clients that last keep a token a person brought from a browser. A second provider cannot
  reuse `/diary/signin` as it stands.
- **Twenty regions moved to ТОР «Моя школа» on 1 September 2026**, by the official list of
  its first wave. They share one API, and one batched call carries the whole diary. But
  the sign-in is Госуслуги's own and its `client_secret` is signed on Госуслуги's side.
  Nobody outside has got in except through a person signing in inside a WebView. Whether
  that is acceptable under Госуслуги's terms was not reviewed.
- **«Сетевой город» is the largest group that still takes a password.** It is one route set
  on each region's own server, and it is the main diary of 20 regions, though
  some of them allow Госуслуги only. It is the obvious first candidate, and the МЭШ family
  comes after it.

### What was deliberately left alone

- **Provider code.** #130 asked for the map and nothing else. Which provider comes second,
  and how it signs in, is the owner's decision. It is filed as #135 and set out in
  `HANDOVER.md`'s section 7.
- **The teacher's side, and a parent with several children.** The open clients barely touch
  either, and the overview says so rather than guessing.
- **The generator**, for the reason above.

### Gates

No file the gates read changed, so `ruff`, `pytest` and `./gradlew test` were not re-run.
CI's path filter skipped the Server and Android jobs on every head, and «What changed»
passed. What was checked instead, on the final head:

- every relative link and anchor in the new and touched documents resolves;
- every table row has its header's column count;
- the redaction scan finds no credential.

## What the batch before added: the tracker (#128), its rule (#129), and their close-out (#133)

Merged as #128 (`3c3b728`), #129 (`a43c6e8`) and #133 (`5a77d14`). Documentation and agent
configuration only. No model, endpoint, screen or test changed, so the gates stood exactly
where #85 measured them.

- **#128** opened the issue tracker: forty-two issues, #86–#108 closed and #109–#127 open,
  labelled `type:`, `area:`, `status:` and `needs:`. It also moved the work to a local
  machine with an emulator and a phone, and wrote down what that unlocks and what it still
  cannot do. That is the section «Where the work happens from here» in `HANDOVER.md`.
- **#129** made it a standing rule that a found defect becomes an issue before it becomes a
  fix, with one issue per finding, `Closes #NN` in the pull request and both numbers in the
  release notes. The rule is in `CLAUDE.md` and in the `audit`, `github-pr` and `release`
  skills. The owner created the ninth milestone, `v0.8.0 — On a device`, and #129 put its
  number into the tables.
- **#130** was opened by the owner on 23 September: map every region's diary platform and
  the API its open clients use, as a document in `docs/`, with no code. It is `status:now`
  and needs no device, so it is the natural first task for a session that has none; #134
  is that task.
- **#133**, the close-out, fixes two defects that were found while writing it, and each got
  its issue first. **#131**: #129 left the milestone table's `Dependencies` row stranded below
  two paragraphs, so GitHub drew a table without it. **#132**: `CLAUDE.md` still quoted 1610
  server tests, while the other three places say 1634. `CLAUDE.md` is not on the `handover`
  skill's list of places where the count lives, which is how it drifted. The list is left as
  it is: the `Commands` line is the only count in `CLAUDE.md`, and one more place to remember
  is what this issue now records.

**Nothing new has been verified.** Everything in `HANDOVER.md`'s sections 5 and 7 still
stands, and both
already point at their issues. `/api/v1/warmup` has still not been read since #61 (#119).

## What the batch before added: the gesture #84 shipped did nothing, and the variables nobody could find

Merged as PR #85 (`ef07739`), in the milestone `v0.7.0 — Оптимизация`. It is one defect, and
it is the defect that the feature merged an hour earlier did not work: **a tab dragged to
another slot went back where it came from and the order was never stored.** On the screen it
looked right the whole way — the icons slid, the row opened a gap, the neighbours moved —
because all of that is recomputed every frame. Only the drop was wrong, and the drop is the
part that is remembered.

### Why it survived #84's tests

`Modifier.pointerInput` keyed on `Unit` starts its coroutine once and never restarts it, and
its element compares equal on the key alone — so the node is never even handed a newer
lambda. Whatever `detectHorizontalDragGestures` closed over on the composition that opened
the mode is what it still calls minutes later. `held` and `dragPx` survived that, being
state reads through a delegate; **the landing slot did not**, being a plain `val` computed
in the caller's composition. Every drop therefore asked where the tab had been *before* the
finger moved, which is no slot at all: `moveItem` refused the out-of-range index, the order
came back unchanged, and the preferences were written with the order they already held.

Nothing in #84 could see it. `ToolbarReorderTest` asks the arithmetic in pixels with no
composition, and it was right; `ToolbarReorderModeTest` asks which callback a press raises,
and those were right too. **Between the two sat the one question neither asked — whether
the number the gesture computes is the number the gesture reports.** #84 wrote down that the
drag was driven from no test, and gave a good reason (a synthetic swipe of «half a slot»
measures Robolectric's densities rather than the gesture). The reason was sound and the
conclusion was not: a drag of ten thousand pixels lands on the last slot under *any*
density, because `dropIndex` parks a finger that has left the bar at the end. That is what
`ToolbarDragTest` does. Two of its first three went red on the shipped code straight away;
the third passed, and passed for the wrong reason — see the trap below — which is worth more
than the two that failed, because a test that is right by accident is how a defect survives
a batch in the first place.

The fix is `rememberUpdatedState` on the four gesture callbacks — the same pattern
`Corrections.kt` in this module already uses for exactly this reason, which is the part that
stings. Restarting the coroutine instead, by keying `pointerInput` on something that
changes, would cancel the gesture under the finger every time the drag moved a pixel.

### And the frame #84 left deliberately is closed

That close-out recorded a one-frame flicker at the end of the gesture and said the proper
fix — the component dropping its permutation by the identity of what it is handed rather
than by the mode closing — risked silently double-applying a drag. It does the opposite:
`working` is now keyed on the order of the labels it permutes, so a list swapped under a
live permutation replaces both in one step instead of two. A caller that hands the committed
order straight back is now drawn correctly, which is the case that would have double-applied
before, and the shell's latch is no longer load-bearing for that — it stays because it keeps
two drags of one session describing permutations of the same list.

The test for it hands the bar its own reported order mid-mode. On the code without the fix it
drew «Задания, Сегодня, Календарь» for a drag that asked for «Календарь, Задания, Сегодня» —
the permutation applied twice, which is what the comment in #84 predicted and priced as too
risky to close.

One trap in the test itself is worth carrying: `translationX` here is a `graphicsLayer`, and
`positionInRoot` — which every bounds assertion goes through — counts that layer in. Read six
frames after the finger lifts, a tab that had not moved at all sorts into the place the drag
had merely carried it, and the assertion passes against the very defect it was written for.
The springs are given 120 frames now.

### The configuration nobody could find in one place

Two questions came out of a screenshot of the Vercel variables, and the answer to the first
was «yes, in `docs/deploy.md`», which is only two thirds of an answer. **`server/.env.example`
— the file every set of instructions says to copy — was missing three of the eleven**:
`WEBHOOK_SECRET`, `CRON_SECRET` and `BOT_USERNAME`. Two of those three are ones a deployment
refuses to start without, so the cost of each was a deploy to find out. It was also missing
`TRUSTED_PROXY_HOPS` and `WEBHOOK_PATH`, which are real knobs nothing outside `config.py`
mentioned. It now carries all fifteen settings the code reads, each with what empty means,
and says in prose why the sixteenth — `VERCEL` — is deliberately not a line in it.

Nothing could have caught that. **A missing variable is not a missing field:** every setting
has a default, which is the whole reason the refusal-to-start check exists, so the server
runs perfectly well against an example file half a year behind. `tests/test_env_example.py`
is the guard — four tests, pinning the file to `Settings` in both directions, pinning the
prose about `VERCEL`, and pinning that every secret a workflow reads is named in
`docs/build.md`. Each was watched going red: the first against the file as it was this
morning, the last against a ninth secret added to a workflow.

Two documents grew rather than one, because the configuration lives in three places and no
page said so. `docs/build.md` opens with **«From a clone to a working pair»** — four steps,
each one saying how much of `.env` it needs, from «the API alone, no Telegram account at
all» to the school search — and then **«The other place variables live»**, a table of the
eight secrets GitHub Actions holds with what reads each and what happens without it. The
three facts worth more than that table: `ci.yml` reads no secret at all, which is why a
fork's pull request runs the whole gate; `CRON_SECRET` is one value in two places and
**nothing checks that they match**, so a mistype is a `403` on a schedule with both halves
looking configured; and `DIARY_SECRET` is deliberately *not* an Actions secret, because
nothing there imports the server's code. `docs/README.md` gained the row that sends a reader
to the right one of the three.

### Gates, measured on this branch

`./gradlew test` **968** (was 964) and both assembles. The four new Android tests are
`ToolbarDragTest`: what a drag reports, where the row is drawn afterwards, what a second drag
reports, and what happens when the list is swapped under a live permutation. On the server,
`ruff` clean, `python -m mypy` clean across 84 modules, `pytest -q -n auto` **1634** (was
1630) — the four are `test_env_example.py`. Database at `0014`.

### What nobody has verified in this batch

**Nothing of the configuration work is proved against a real deployment.** The example file
and the two document sections are checked against `config.py` and against the workflows by
tests, which is the half that can be checked; that the eleven on Vercel are the eleven that
should be there, and that `CRON_SECRET` matches what the external cron sends, is the half
nothing here can see.

**Still nothing on a phone.** The drag now reports the right slot in a JVM test with
Robolectric's densities and the clock held by hand; whether half a slot is the right
threshold under a real thumb, and whether the wobble is plausible, are the same two
questions #84 left open and neither has been asked of a device. The APK for #84 was built
against the code that did not work, so it is worth nobody's time — the first useful install
is the one built after this merges.

## What the batch before added: the home screen's tabs, arranged by the person using them

Merged as PR #84 (`1b32623`), in the milestone `v0.7.0 — Оптимизация`, three commits —
`bf80a9d` the two halves, `14f5374` the shell wiring, `05e0c47` the close-out. **Read the
batch above before trusting anything here**: the drag it describes did not report what it
computed, and the section that follows was written believing it did. Asked for
in one sentence: «сделай так, чтобы при зажатии кнопки вкладки на главной, можно было
переставить, включался режим перестановки и кнопки потрясывало как иконки на ios».
Long-press a tab on the home screen; it and its neighbours wobble; any of them can be dragged
somewhere else; the order is the reader's from then on and it is remembered. **Nothing
outside `android/` was touched**, which is why CI's server job is skipped rather than green.

### The risky half was not the gesture

**Everything downstream stopped holding a position and started holding a tab.** The pager's
index used to mean one destination for the life of an install; it now means whichever tab is
in that slot today, and every place that had quietly relied on the old meaning had to be
found. The scroll-offset holders are keyed by tab rather than by index — an index-keyed one
hands an arriving screen the fade depth of the one that left. The pager carries a key per
tab, so each keeps its own saved scroll instead of inheriting whatever had been filed under
«page 1». And the default tab is latched as a **tab** rather than as an index, which after a
reorder would have sent predictive-back home to a screen nobody chose.

The shell's four back handlers became one rule in one function (`navigation/ShellBack.kt`),
which is what makes «a back press leaves the arranging mode» a thing a test can ask at all;
without it the press would have been taken by the predictive gesture and left the app.

The bar is handed a **latched** copy of the order for the life of the mode. It was thought
load-bearing — that feeding the committed order back mid-gesture would apply the drag a
second time — and #85 made that false: the component now drops its permutation when the list
it permutes changes. The latch stays for the other reason, which is that both drags of one
session then describe permutations of the same list.

### Two deliberate departures from iOS, each a decision rather than a shortfall

- **The long press does not flow into the drag.** One gesture would mean a tap detector and
  a long-press-drag detector on one node, and which of them sees an event turns on which
  claims the press — behaviour that cannot be settled by reading, and that nothing in this
  module can exercise, there being no instrumentation here.
- **A tap inside the mode closes it** rather than navigating. There is no wallpaper under a
  floating bar to tap instead.

### Three things the tests found and the code did not

- **`IconButton` cannot carry a long press.** Material's has no `onLongClick`, and a
  detector added to the modifier handed to it never fires, because it applies its own
  `clickable` *after* that modifier and the press is claimed before anything passed in can
  see it. It was written with an `IconButton` first, the long press simply never arrived, and
  a test said so. The tab is a `Surface` with one `combinedClickable` now.
- **The drag threshold was asymmetric by a pixel.** `roundToInt` breaks a tie towards
  positive infinity, so exactly half a slot rightwards rounded to one slot and exactly half a
  slot leftwards to none. `dropIndex` rounds away from zero.
- **The lesson of #83's floor test decided the shape of this one.** That replacement test
  kept its own copy of the arithmetic and stayed green against the very mutation it was
  written for, so the drag's arithmetic is a file of its own here —
  `component/ToolbarReorder.kt`, pure, pixel-facing, knowing nothing about a pointer — and
  the tests call the production expression rather than a second copy of it.

### The jiggle runs only when it is allowed to

It runs **only while the mode is open** and **only when the reader has animation on**. The
first is not a nicety: an infinite animation means Compose's clock is never idle, so every
test that composed the bar would hang rather than fail — the trap this project has now paid
for twice. The second is that somebody who turned animation off said that about their phone,
not about this bar. Each icon is out of phase with its neighbours, because a row rotating in
lockstep reads as the bar itself flexing rather than as several things each loose in its own
right.

### Also, and deliberately

- **The settings default-tab picker lists the tabs in the reader's own order.** It is a
  picture of the bar it is about, and two orders on one screen is a mapping exercise to
  answer one question.
- **A stored order repairs itself rather than being trusted.** It is a list of member names,
  and every way it can be wrong has an answer: an unknown name is dropped, a member the
  string does not mention is appended in declaration order, a duplicate collapses, whitespace
  is ignored, and nothing stored at all is the declared order. The appending is the clause
  that matters — the day a fourth tab is added, every installed phone holds a three-name
  string, and the new tab has to appear rather than the bar quietly losing it.
- **`SELF_STUDY` keeping its lessons, and the other non-decisions from #83, still stand** —
  the lookahead row, `DayKindName`'s four kinds against `/bundle`'s six, the missing rule
  against a composable reading `BuildConfig`, and `CONTRIBUTING.md`'s `python -m pytest`.
  None of them was touched here and none of them has moved.

### Gates, measured on this branch

`./gradlew test` **964** (was 929) and both assembles — and see #85, which found that four
of those tests covered every part of the gesture except the one that was broken. The
thirty-five new tests are 10 on
the drag arithmetic, 5 on the reorder mode's contract, 8 on the stored order's repair, 11 on
the shell's index arithmetic and its back rule, and one pinning the default order — the bar
somebody who has never opened the setting sees, which is also what every screen gets while
the preferences file is still being read. The server half was not touched at all and
its gates stand at #83: `ruff` clean, `pytest -q -n auto` **1630**, `python -m mypy` clean
across 84 modules. The database stays at `0014`.

The count is corrected in all three places it lives — this file's cheat-sheet, the README's
«Honest status» table and `docs/architecture.md`.

### What nobody has verified in this batch

**Nothing here has been seen on a phone.** Whether the wobble is plausible, whether half a
slot is the right threshold under a real thumb, and whether the two-step gesture reads as
deliberate are all unmeasured — and none of the three is a question a JVM test can be asked.
**The drag is driven from no test at all**: Robolectric reports its own densities, so a
synthetic swipe of «half a slot» would measure the environment rather than the gesture, which
is exactly why `ToolbarReorderTest` asks the arithmetic directly, in pixels, with no
composition in it. — That paragraph is the one #85 came out of. The reason is still true and
the conclusion was wrong: a drag does not have to be «half a slot» to be worth driving, and
the one that goes clean off the end of the bar answers the same under any density.

~~**One frame at the end of the gesture can draw the pre-drag order.**~~ Closed by #85, and
by exactly the fix this paragraph priced as too risky: the component now keys its permutation
to the order it permutes, which replaces both in one step. The risk named here — silently
double-applying a drag — is the thing the key *prevents*, and there is a test that showed the
old code doing it.

There is a second window of a frame or two, and it is inherent rather than a defect: the new
order goes out through the preferences and comes back later, so between the drag ending and
the preferences answering the pager's index still names the old order. A `LaunchedEffect` on
the arrived order closes it by putting the pager back — without an animation, which here
would be a page visibly sliding to a place it never left.

## And before that: an audit of nine areas, and the twenty-four defects it found

Merged as PR #83 (`3a4a924`), in the milestone `v0.7.0 — Оптимизация`, eight commits.
Eleven read-only passes first — the nine areas of `.claude/skills/audit/SKILL.md` plus
strings, documentation and a security sweep — and then the fixes. **Every one of the
twenty-four was re-verified by hand here before it was fixed, and every one is closed by
a test that was watched going red** on the code without the fix. Nothing in it is a model
change, so there is no revision and the database stays at `0014`.

### Three a user would have hit

**A substitution could be written onto a date that draws nothing.** The write check asked
`school_year_bounds` and the resolver asked the class's own terms, its holidays and the gaps
between them, so three kinds of date passed the check and resolved empty: past the date the
class's own «🗓 Четверти» ends on, inside the holidays between two terms, and on a public
holiday. The bot answered «Готово», the audit log recorded it, every subscriber with
`notify_changes` was told, and the row appeared on no phone, in no widget, in no calendar
feed and in no digest. **The second copy of the rule *was* the defect**, so the fix is not a
third: `off_reason_for` is module-level now and the resolver and the write check both ask
it, and the refusal names which of the three it is, because the way out differs — move a
date in «🗓 Четверти», or put an event on the day instead.

**«🌿 Отгул» was a label with no behaviour.** It printed the word and then listed all six
lessons under it, everywhere. `DAY_OFF` clears the day exactly as `HOLIDAY` does now — the
same early return, so the kind, the note, the events and the homework stay and only the
lessons go. Three of the auditors found this independently.

**`/find` with a long query answered nothing at all.** The needle was escaped and never cut
and the «ничего не нашлось» branch had no budget, so about four thousand characters made a
message Telegram refuses whole — and `cmd_find` is a `Message` handler, with no callback to
apologise on. With hits it was worse in a quieter way: `clamp` cuts from the end and the
oversized heading is line 0, so a search that found fifteen assignments rendered as «… и ещё
17 строк» and showed none of them. The realistic way in is the obvious one — pasting an
assignment back into `/find` to locate it. The school-search prompt had the same shape.

### The widget, from three photographs

**The ladder measures in dp and its type sizes are in sp**, which at the system's largest
font are about twice apart. The box still measured its full size, so the largest rung was
still chosen, and the widget drew eight timeline rows, a week strip, two homework blocks and
the next school day into the room for about half of that: «ПЕРЕ…» for the state word, chips
over a third of the surface, the last rows off the bottom edge. `of()` divides by the font
scale now — **the height, and only the height**, because height is what larger type spends
and spends in proportion, while the ladder uses width for structure. Dividing the width as
well was written first and the tests rejected it: a four-cell widget at the largest font
fell past the narrow column onto a rung with no timeline at all, so a reader who asked for
bigger type lost the rest of their school day.

**The trailing detail starved the subject to zero width.** A `LinearLayout` measures its
unweighted children first and hands the remainder to the weighted ones, so a room number or
a teacher's name took what it wanted and the subject, which carries the weight, got what was
left. One row drew «10:50 Надежда Петро.» with no lesson on it. Two weights split the
remainder now, with the detail end-aligned in its own share.

**The week strip's chips had no gaps, and the code said they did.** `padding` before
`background` is margin in Compose and nothing of the sort in Glance: `applyModifiers` folds
every padding in a modifier chain into one `setViewPadding` on the view the background lands
on and throws the order away, so the 1 dp meant to separate the seven days was drawn inside
their own colour and they read as one grey bar. The gap is an outer box. A `Spacer` between
them is the Compose answer and the wrong one here — seven chips and six spacers is thirteen
children of a container that keeps ten, so Saturday and Sunday would have gone missing in
silence.

Two smaller ones from the same pass: `ellipsize` collapses whitespace before it counts,
because a Glance `Text` at one line hard-clips at the first newline and an event title typed
on two lines in Telegram reached the home screen cut with no «…» to show for it; and the
launcher's placeholder layout rounded at 20 dp against a live surface of 24, a visible step
on a cold start its own comment says can take most of a minute.

### Three of this project's own guards did not hold what they claimed

This is the half worth carrying forward, and one of the three was written by the batch
below.

- **`test_test_imports.py` matched one of two spellings.** It refused `from tests.x import
  …` and not the bare `from x import …`; six live test modules used the bare one and the
  guard stayed green. They pass today only because pytest's default import mode puts
  `tests/` on `sys.path` — under the mode pytest now recommends, three of them die at
  collection with the exact error the guard exists to prevent. The shared fakes have moved
  into `conftest.py`, which is where the guard's own docstring said they belonged.
- **`DeviceClockTest` listed module paths and filtered them by `isDirectory`**, so a
  renamed or moved module drops out of the scan in silence while the test stays green on the
  rest. Its own KDoc records that `:core:designsystem` was left out by accident once, that
  it is the module where the last clock-shaped defect landed, and that
  `ResourceTranslationTest` had the same hole for the same module — and the recurrence was
  unguarded by the very `filter` that would do the dropping. It discovers modules now.
- **`NarrowLabelBudgetTest` allowed two characters more than the column holds**, with no
  derivation, and `+ 2` was exactly the current data: «Homework today» is fourteen against a
  budget of twelve, on the ceiling with nothing to spare, under a comment saying the title
  should be *shorter* than the column. Glance cannot ellipsize, which is that file's whole
  premise. The English string is what moved — a test tightened onto a string that does not
  fit is a test reporting the defect it was written to prevent.
- **`test_the_entry_point_exists_where_vercel_json_says_it_does` never read `vercel.json`.**
  It checked a hardcoded path, so the file going missing was caught and the two drifting
  apart was not, which would silently drop `maxDuration: 30` under a name promising
  otherwise.
- **And my own floor test from #82 was wrong twice over.** The 6 dp floor is unreachable
  from any rung, so walking the ladder cannot tell the floored expression from the unfloored
  one — and the first replacement kept its own copy of the arithmetic and stayed green
  against the very mutation it was written for. `innerCornerFor` exists so a test can call
  the production expression with a padding the enum does not have.

**Plus the guard that did not exist.** `MarqueeText` runs `Int.MAX_VALUE` iterations, so
Compose's clock is never idle and a test that composes an overflowing line **hangs rather
than fails**, taking the whole Gradle run with it. Twenty-two of twenty-five Compose test
classes compose a component that can draw one, and the rule was held by a KDoc. They pass
today only because Robolectric lays text out without fonts at about a pixel a glyph, so
nothing overflows; the day a label grows, CI stops for forty-five minutes and says nothing.
`MarqueeClockTest` walks every file that calls `createComposeRule`, and each of the thirteen
that neither holds the clock nor could overflow says in its own words why not — per file,
because an exemption in bulk is a KDoc again.

### The rest of the server half, and the sync layer's three false promises

Four more on the server. **One superscript digit could take down the whole «Дневник»
screen**: `mapper.number()` did a bare `int()` on a string it had only checked with
`isdigit()`, and a `ValueError` is not a `PetersburgError`, so it walked past the guard that
exists to drop one unreadable row and the phone got a bare 500 while the bot's button spun
for ever. **The schools registry could not say its own shape had moved** — an unreadable
suggestion was logged at `debug` against a logger at `info`, so a DaData restructure looks
exactly like a school that is genuinely not in ЕГРЮЛ. And two comments in applied revisions
were wrong about the library rather than about this project: `sa.Enum(native_enum=False)`
emits no CHECK on SQLAlchemy 2.0, so the lower-case value lists in `0003` and `0008` are
inert and could never have rejected the upper-case names the ORM writes. **No DDL changed.**

In `:core:data`, three of the four findings are a written claim that stopped being true
rather than a wrong screen — nothing was broken for a user today and a reader of the code
would have been told the wrong thing four times. **A bundle `ETag` outlived the class it
described** (`forget` had one caller, eviction, so leaving a class dropped its rows and kept
its tags for the life of the install), fixed structurally: `SessionRepositoryImpl` no longer
holds the DAO, it takes a narrow `TimetableCache` implemented by the repository that owns
the tag store, so joining, leaving, signing out and the worker's sweep all go through the
one object that can drop rows and tags together. **`syncedAtEpochMillis`'s KDoc named it as
the eviction rule** while eviction sorts by distance from the current year — two documents
in one repository giving opposite rules for one decision. And **`deleteLookaheadOf` was the
one delete in the DAO leaning on `PRAGMA foreign_keys`**, against a file whose `clear` says
in so many words that the wipe must not, with the in-memory fake *more* thorough than the
real query so no unit test could see it; a source-reading test now parses every `DELETE FROM
school_day` out of the DAO and demands the matching child statements.

### The calendar, and the deployment that could not create its own schema

Four findings in `:app`. **«День» → «Список» blamed a filter nobody had set**: on a year this
phone has not fetched it said «Ничего не подходит», with no chip selected, and said the same
thing while the year was still arriving — the exact distinction `synced_window` exists for,
and the other three surfaces of that tab already made it. **The list scrolled something
nothing reported**, so switching modes left the status-bar blur wearing the ribbon's stale
value over a list at its top. **The period arrows announced «неделя» in four of the five
modes** — the header text was right and only the content descriptions were left behind, so
TalkBack said «Следующая неделя» over a button that steps a day, or a month;
`ScheduleView.stepOf(dayMode)` is one answer now, and the test pins the moved date and the
spoken unit *separately*, because a test that only asked whether they agree would stay green
for ever once they share a function. And **«О приложении» drew the schema and not the
expectation**, so «база отстала» and «база впереди кода» — opposite mistakes with opposite
fixes, in the type's own words — looked identical. Both chips now; `detail` stays undrawn on
purpose, because it is the server's Russian sentence and that card is read in two languages.

**`docker compose up -d --build` brought up a Postgres with nothing in it.** It is three
commands in `docs/deploy.md`; `app.main` calls `create_all` only for SQLite, the image
carried neither `migrations/` nor `alembic.ini`, and the one in-image alternative,
`python -m scripts.init_db`, refuses a non-local URL by design. What the reader saw was
worse than a failure to start: the container came up, `/api/v1/health` answered green
because it opens no connection, and the first ORM read failed — which for the bot is the
middleware, so every update died at once. The revisions ship in the image now and a one-shot
`migrate` service runs `alembic upgrade head` before the server is allowed to start: a
service rather than a line in the server's command, so a failed migration stops the stack
instead of being buried in the API's log and `docker compose run --rm migrate` is something
a person can do by hand. It takes only `DATABASE_URL`.

One more that cost several thousand untracked files: **`.gitignore` spelled the virtualenv
`.venv/` exactly**, so an audit pass building `.venv_audit` beside it offered the lot for
commit. This repository is public and an environment committed by accident is expensive to
take back out of the history.

### The documents, brought level

Fourteen files, every number re-measured rather than copied. The Android total was 849
against a real 929, `:core:designsystem` 74 against 80, `:widget` 74 against 90, `:app` 305
against 357, `:core:model` «ninety-four tests in eight classes» against 117 in ten, and the
server count was quoted as 1559 in one document and 1610 in two others while it is 1630.
Two documents disagreed with themselves: `docs/build.md` said at the top that no workflow
asks for an artifact retention and thirty lines later that «artifacts live a week» — the
fourth place to quote the wish rather than the setting, in the file already corrected once —
and `architecture.md` gave `:core:model` two different test counts nine lines apart. The
descriptions that had gone false: «День» and «Лента» are one tab, and four documents still
described «Лента» as a separate view, one of them the guide the app itself serves. Two rules
had been written in code comments and nowhere else, and both span three modules, so
`docs/design.md` is where they now live: the concentric-rounding rule with the four places
it deliberately does not apply, and the day's two readings with the arrows stepping a day in
one and a month in the other.

### What was deliberately left alone, and each is a decision rather than an oversight

- **`SELF_STUDY` keeps its lessons.** «Эти уроки, но дома» is a reading nobody has ruled
  out, so `DAY_OFF` was brought into line with `HOLIDAY` and self-study was not — and a test
  records that as a decision, so the next person has to change a test that explains why
  rather than a line that looks like an omission.
- **The lookahead row is neither fixed nor removed.** The server resolves `next_school_day`
  at most 21 days past the last lesson *inside the window asked for*, and since the window
  became a whole school year that lands in June — out of season for every class, so the
  field comes back null on every bundle this app asks for. Making it work means resolving
  from the window's end and about a hundred days of lookahead, paid by every phone on every
  sync, for a row that matters in the last days of May; removing it means a Room version
  bump under `fallbackToDestructiveMigration`, which wipes the cache on every installed
  phone. All five places that described it now say so, and what answers «what is next»
  across a gap is `firstTeachingDayAfter` over the cached year.
- **`DayKindName` accepts four day kinds while `/bundle` can return six**, so a phone cannot
  write back the value the server just sent it. Found, verified and written into
  `docs/api.md` out loud; not fixed, because widening the accepted set is a contract change
  and belongs with whoever decides what a phone may set a day to.
- **Four composables read `BuildConfig` directly and nothing stops a fifth**, which is
  exactly how #81 happened. The guard is a source-reading test and belongs with the rest of
  the meta-tests; this batch added the marquee one and stopped there.
- **`CONTRIBUTING.md` still recommends `python -m pytest -q`**, which `CLAUDE.md` warns
  against by name — the `-m` form puts the current directory on `sys.path` and is the reason
  a `from tests.… import` passed locally and failed at collection on CI. Its numbers were
  corrected in this batch and its command was not, because that line is a contributor-facing
  choice rather than a stale fact.
- Also left: the day sheet ignoring `isFetched`, and a widget day-tap landing on a month
  when the stored mode is «Список».

### Gates, measured on this branch

`ruff check` clean, `python -m mypy` clean across 84 modules, `pytest -q -n auto` **1630
passed** (was 1610), `./gradlew test` **929** (was 896) — `:core:model` 117,
`:core:designsystem` 80, `:core:data` 285, `:widget` 90, `:app` 357 — and both assembles.
CI was green on `3c7a2f5`; the two commits after it are the documents and this close-out.
The database stays at `0014`: **no migration was needed and none was applied.**

### What nobody has verified in this batch

**Nothing of the widget's fixes has been seen on a launcher**, and that is the surface this
batch changed most — the tests reproduce the arithmetic and the budgets, not the rendering,
and the two claims about what Glance does with a modifier chain come from reading its
translator rather than from pixels. **No Compose test was actually made to hang**, so
`MarqueeClockTest` is reasoned from the marquee's iteration count and the call-site list.
**`docker compose up` has never been run** — there is no Docker here — so the compose file
is parsed and its dependency conditions asserted rather than watched. **`/api/v1/warmup` is
unreadable from here**, because the deployments answer a redirect to a Vercel login page.
The diary has still never been opened for real, so the mapper fix is proved against a
fixture rather than against the upstream that would send such a row; and the tag sweep's
prefix arithmetic is written and not run, because `LessonsPreferences` needs a `Context` and
`:core:data` has no Robolectric.

## What the batch before added: the rounding rule, applied everywhere it is actually true

Merged as PR #82 (`c7767c8`), in the milestone `v0.7.0 — Оптимизация`. One sentence of a
request — «"Подложка вкладок — зазор скруглений одинаковый по периметру." — исправь все
подложки по приложению» — and most of the work was deciding where it does *not* apply.

**The rule.** Two nested rounded rectangles look right for exactly one pair of radii: the
inner radius plus the padding equals the outer one. Any other pair leaves the gap wider at
the corner than along the edge, which reads as a wonky corner rather than as a wrong
radius — easy to see, hard to name. #80 applied it to the segmented picker and stopped
there.

**Where it applies is narrower than «все подложки».** It needs two rounded rectangles
nesting *with a gap*. Every shape in `:app` and `:core:designsystem` was read against that
test and exactly one more place in the product qualifies — and it is the one where the rule
matters most, because there the gap is not one number.

### The widget was wrong by a different amount on every phone

`WidgetCard` was a flat `18.dp` and the pill behind the current lesson a flat `12.dp`, both
drawn straight onto a surface of `24.dp`. What separates them is `WidgetSizeClass.paddingDp`,
which runs from 8 dp on the smallest rung of the twelve-rung ladder to 16 dp on the largest.
So the gap was even at **no size at all**, and worst where the widget is biggest: at 16 dp of
padding a concentric block wants 8 dp and it drew 18, more than twice as round as the
surface around it can carry.

`WidgetSizeClass.innerCorner()` derives it per size class now, with a 6 dp floor. The floor
is the interesting half: square is the *honest* answer for a rectangle inset past the curve,
and wrong here, because the rows beside it are rounded and one square corner among them
reads as a rendering fault rather than as a decision. `WidgetSurfaceCorner` moved in beside
it — two numbers that have to agree belong in one place. Glance takes a `Dp` and nothing
else, so this is `concentricCorner`, the arithmetic form, next to `ConcentricShape`, which is
the same rule deferred to draw time when the inner radius is a percentage of a height nobody
has measured yet.

### What was deliberately left alone, and it is most of the survey

Each carries its reason in the file, because the next reader will ask exactly this.

- **The seven weekday chips.** The strip sits in the middle of the layout, so its corners
  are next to other rows rather than in the surface's rounding: no corner nested in a
  corner. A chip is also about as tall as the radius the rule would hand it, which is a
  pill, not a chip.
- **`RoundedCardContainer` and its rows.** The rows are *clipped* by the container rather
  than padded inside it. No gap, no rule — and that flush clip is exactly what makes a group
  read as one slab instead of a pile of cards.
- **The hero card's tile and every `Pill`.** `RoundedCornerShape(percent = 50)` is a circle,
  not a nested rectangle.
- **«О приложении».** It opens and closes with centred text, so nothing it holds has a
  corner in a corner — and its horizontal and vertical paddings differ on purpose, while a
  concentric corner is only defined for one gap.

**Verified, and not.** `./gradlew test` **896 tests**, up from 891, and both assembles.
`WidgetInnerCornerTest` is five, and two were shown red against the old flat 18 dp before
being trusted. One of those two was written `<=` at first and passed against the very
constant it was meant to catch; it asserts a **strict** inequality now, between every
adjacent pair of size classes whose paddings actually differ — and that the ladder really
carries more than one padding is itself a test. **Nothing here has been seen on a launcher**:
the tests reproduce the arithmetic, not the rendering, and `cornerRadius` is a no-op below
API 31 in any case.

## What the batch before added: a test that asserted its own build's configuration

Merged as PR #81 (`28f6ea3`), in the milestone `v0.7.0 — Оптимизация`. One defect, found
the way this kind is always found — by the thing it broke rather than by anything reading
the diff.

**The APK workflow could not build an APK.** The first `apk.yml` run after #80 merged died
at `:app:testDebugUnitTest`, on a test #80 had added: `AboutCardTest > a build that was
told nothing about itself says that rather than nothing`. It read
`BuildProvenance.current()`, which answers with whatever *this* build was told — so it
asserted a property of the build configuration rather than of the card.

It passed everywhere it was run and failed exactly where it mattered. `ci.yml` sets none of
the five `LESSONS_BUILD_*` properties, so `current()` came back empty, the card drew
«Собрано вручную» and the assertion held — on every pull request, including the one that
introduced it. `apk.yml` sets all five, because naming the commit an APK came from is what
they are *for*, so the badge the test demanded was correctly absent.

**The workflow whose entire job is to produce an APK was the only thing that could see it,
and it saw it as a failing string on a settings page.**

The provenance is a parameter now, defaulted to `current()` at the single call site, and
`AboutCard` is `internal` with it. The ordinary fix — and it buys what the old shape could
not: the badges are testable at all. Three tests replace one, including the contradiction
that was previously unreachable (a card claiming both a commit and «собрано вручную»).

**Deliberately left alone, and it is the part worth carrying forward.** Nothing enforces
this shape. Another composable reading `BuildConfig` directly would reintroduce exactly
this, would again be green on every pull request, and would again be red only in the
workflow nobody runs on a pull request. A rule forbidding `BuildConfig` outside a
provenance type would be the real guard; it is not written, and writing it was not worth
widening a one-defect batch. The gap in the gate is structural: **`ci.yml` cannot catch
this class and should not try** — it does not build an APK anybody installs, so the
difference only exists in a workflow run by hand.

**Verified, and not.** `./gradlew test` **891 tests** in *both* environments — with the
five properties exported and without them, because only running both tells them apart —
and both assembles. The red case was reproduced before the fix and shown green after.

## What the batch before added: six things that drifted on a real screen

Merged as PR #80 (`9b8eba7`), in the milestone `v0.7.0 — Оптимизация`. Six reports from one build on a
phone, plus a lie the previous batch's own CI log had been printing all along and nobody
had read.

### The retention was wrong in four places at once

The repository's artifact retention is **one day**. `apk.yml` asked for ninety, `ci.yml` for
a week, `docs/build.md` promised both numbers and `CLAUDE.md` a third. Every run reduced
them and said so — `##[warning]Retention days cannot be greater than the maximum allowed
retention set within the repository. Using 1 instead.` — in a job nobody opens when it is
green, in a sentence that reads like a build problem.

No workflow asks for a number any more: the repository setting is the only thing that
decides, so there is nothing left for a workflow to disagree with, and the summary says
where to raise it. Worth keeping as a shape: **a wish written next to the thing that
overrides it is not a setting**, and three documents had been quoting the wish.

### A marquee that stopped after three passes

Reported as «на некоторых лейблах не двигается, а на некоторых двигается, даже на одном
экране», and the diagnosis that invites is wrong. The line *is* a marquee — it is clipped
mid-glyph with no «…», which is `TextOverflow.Clip`, which this component only sets when it
has decided to scroll. It had simply spent `MarqueeDefaults.Iterations`, three, and parked
itself back at the start. The budget is per composition, so a row just scrolled into view
moves and a row that has been there a while does not.

**The cost of fixing it is a perpetual animation, and that is not free in tests.** Compose's
clock is then never idle, so `waitForIdle` — which every assertion calls into — hangs rather
than fails. It is the same trap `runTest` against `WeekViewModel`'s clock cost a whole
Gradle run for. Three suites now hold the clock and advance it by hand; a new test that
composes an overflowing line and forgets to will hang, and the note is in `MarqueeText` and
in each of them.

### «Календарь» wrapped after «Календар»

The title shared one `Row` with a year chip and three icon buttons under `weight(1f)` —
about eight characters at 411 dp — so the «ь» went to a second line and the subtitle to a
third. Nothing about it looks wrong in the code: `weight(1f)` is the correct way to share a
row, and the row was asked to hold more than it has. Title on its own row now, controls on
theirs.

The second half was movement rather than wrapping: «сегодня» is offered only when it would
do something, and while the *button* was what appeared, both arrows slid 48 dp sideways
every time the reader stepped into or out of the current week. The slot is kept whether or
not the button is in it.

### The picker's tray was rounded by a token rather than by its buttons

24 dp — `LessonsShapeTokens.Group`, the radius of a group of *rows* — around Material's
connected button shapes with 4 dp of padding. Three numbers chosen in three places, so the
gap between the two curves was wider at the corners than along the edges, which reads as a
wonky corner rather than as a wrong radius. `ConcentricShape` computes it: inner radius plus
padding, the one outer radius that keeps the gap even. A `Shape` rather than a computed
`RoundedCornerShape`, because Material's connected corners are a percentage of the button's
own height and the answer is only known once the tray has been measured — which also makes
it a pure function of a size and a density, and therefore testable.

### «День» and «Лента» are one tab

Asked for, and asked about first: the literal reading of the request removed the immersive
ribbon entirely, which is a feature the owner had commissioned in detail two batches
earlier, so it was worth one question. The answer was to merge rather than replace.

They were never two views — both answer «что идёт», one for the day in front of you and one
for the month around it — and four four-letter labels across a 360 dp phone was most of what
the picker's marquee was doing its work for. `DayMode` switches them on the screen itself
and is stored like the ribbon's other three settings. **The two modes cover different
spans on purpose**: the ribbon is one date, because it draws the breaks between lessons; the
list is the month, because «в какой день больше всего» is a question about a stretch. So the
arrows step a day in one and a month in the other, which is what each mode already implies.

### The about card, and where a build came from

It was padded twice — once by the settings list's `contentPadding`, once by itself — so it
came out 32 dp narrower on each side than every group above it, and its two link buttons
broke «Essentials» into «Essent / ials». Full width now, one button per row.

The badges say two things nothing else in the app can. **How the bound server answered**,
including the state that is invisible from everywhere else: API up, database at a different
Alembic revision, which is the window between a merge deploying itself and the migration
being applied by hand — `/health` is green all through it. And **which repository, ref and
commit this APK came from**, with the commit chip opening that exact diff.

That needed five build properties, because **a build keeps no memory of its own checkout**:
an APK cannot work out its repository, branch or commit unless whatever ran the build says
so. `apk.yml` fills them from the runner's own `github.*` rather than from repository
settings, so a build of a fork describes itself honestly. `BuildPropertyReachTest` already
existed for exactly this class of mistake and earned its keep in the same hour: it caught
`LESSONS_BUILD_TIME` being `export`ed inside the run script, where nothing outside the step
can see it.

**Deliberately left alone.** Material's three iterations exist so a screen is not in
perpetual motion, and this batch chose readability over stillness for lines that cannot be
read any other way. That is a trade rather than a fix, and if a list of long titles turns
out to be unpleasant the answer is probably to shorten the titles.

**Verified, and not.** `./gradlew test` **889 tests**, both assembles. The card, the header
and both link buttons are asserted **displayed** rather than merely composed, which is the
lesson of the batch before. The server half was not touched; its gates were last green at
#77 — `ruff` clean, `pytest -q -n auto` 1610, `python -m mypy` clean across 84 modules.
**Nothing here has been seen on a screen**: whether the concentric corner looks concentric,
and whether a marquee that never stops is pleasant, is unmeasured. **The server badge has
never been drawn against a real server** — `ServerStatus` is exercised from a fake and no
test opens a socket.

One note for whoever writes the next Compose test here: **`performScrollTo` drives the
scrollable's animation.** With the clock held for the marquees it moves nothing, and every
node below the fold reports «not displayed» — which is indistinguishable from the element
being absent, and cost two rounds here. Give the test a tall window instead.

## What the batch before added: the three defects the first real build had in it

Merged as PR #79 (`a1f2392`), in the milestone `v0.7.0 — Оптимизация`. Not a feature. #77
shipped a screen
that crashed on opening, and this is the batch that reads the report and closes it — all
three defects are mine, all in `DayRibbonView.kt`, all introduced in #77. **None of them
would have fixed itself**: #78 changed the cache and the calendar and never touched that
view, which is what the report assumed it would.

### A key that was never interpolated

`RibbonEntry.identity()` read `"lesson/${'$'}startsAt/${'$'}{lesson.index}"` — Kotlin's
escape for a *literal* dollar — so every lesson row carried the same constant string, every
event row another, every break row a third. `LazyColumn` throws the moment it measures the
second row of a kind, which is every school day there has ever been. The line was written
through a shell heredoc that escaped the dollars, and nothing ever read the result back.

### The rows were unreadable because the fade was sized for a screen

The ribbon is handed the height left under the header and the picker, and it put a fixed
48 dp `progressiveBlur` fade at each end of it — on a phone held sideways, 96 dp of about
150. Worse, `progressiveBlur` paints a 65 % wash of the surface colour under each fade and
**the shell already does exactly that to the whole page**, so the ribbon stacked a second
one inside the first. The fade is a share of *this* view now (`ribbonEdgeHeight`, 12 %,
capped at 48 dp) and carries no tint of its own. «Ничего не было видно, из-за соотношения»
is precisely the shape of that bug: the shorter the view, the more of it was curtain.

### And the camera distance was multiplied by the density

Which is the trap `SchoolBell.kt` already carries a paragraph about: the unit goes straight
to `RenderNode` and is density-independent, so scaling it put the camera several times
further away than the default and flattened the tilt by a different amount on every phone.
A second use written without reading the first — the one thing `CLAUDE.md` asks for by name.

### What the logs settled

The owner installed the APK of #77 (`versionCode` 24, Room at v4) and sent back a full
Android bugreport — **the first time any of this code has been looked at running on a phone
rather than on a runner**. It is worth knowing what it did and did not contain.

Six fatal exceptions are in it. Three are SwiftKey's; the other three are ours, and all
three are the same `IllegalArgumentException: Key "lesson/$startsAt/${lesson.index}" was
already used` — the platform quoting the defect back with the dollars still in it. Two on
opening the day, and **the third is the rotation**: `WindowManager` logs
`changed={CONFIG_ORIENTATION}, not-handles={}`, so `MainActivity` handled the change
without being recreated, and what rotation did was re-measure at the new height — the same
duplicate key, at the same place. That closes the question #79's body left open: rotation
is not a fourth defect, it is the third occurrence of the first one.

Nothing else of ours is in it. No ANR, no exception out of `:core:data`, no SQLite or network
error, and no crash dialog of our own — «снова предлагало сбросить кэш» is the platform's
prompt after a crash, not a screen this app has. The `SQLiteOpenHelper: DB version upgrading
from 3 to 4` line is the cache being dropped and refilled, which is what
`fallbackToDestructiveMigration(dropAllTables = true)` is there for.

**One thing in it is unexplained and is written down rather than guessed at.** Eighteen
times over seven minutes the app logged `AdrenoVK-0: Shader compilation failed for
shaderType: 4` followed by `Pipeline create failed`, on the render thread, spread across
screens rather than clustered on the ribbon — and **no other app on that device logs it**.
At Android's `I` level, with no shader source and no reason attached, and with nothing the
owner reported that maps to it, there is no fix to write from here; it is a real signal and
it is unclosed. Whoever looks next should start by asking whether the AGSL sheen is the
source at all, since a failure in `RuntimeShader` would normally throw in-process instead.

### The test that was missing, and the two screens nobody had drawn

`DayRibbonLayoutTest` composes the ribbon for real, inside the `Column` with a `weight(1f)`
that `RibbonPage` puts it in, at a portrait height, at a landscape one, and at one shorter
than the fades themselves — and asserts the rows are **displayed**, not merely that nothing
threw. It fails on the first run against the shipped code, which is the only reason to
believe it.

That distinction is the lesson of this batch. The day ribbon shipped with three test suites,
all passing, and **not one of them ever drew it**: `DayRibbonTest` covers its arithmetic,
`RibbonFocusTest` where the focus button lands, `RibbonDepthLevelTest` which devices get the
shader. A screen that is built and shows nothing passes every test that only asks whether it
was built. So the other two screens of that batch are drawn here too, before somebody else
has to find them — the **year picker** and the ribbon's **settings sheet**. Both turn out to
be fine, which is worth writing down rather than assuming.

**Deliberately left alone.** The 12 % share is a judgement and not a measurement: it keeps
both fades under a quarter of the view at every height, which is the rule that was missing,
but nobody has looked at whether 48 dp is still the right maximum on a tall screen.

**Verified, and not.** `./gradlew test` **863 tests**, both assembles; two of the three
fixes proved red first — restoring the constant key fails `DayRibbonLayoutTest`, restoring
the fixed 48 dp fade fails two of `RibbonEdgeHeightTest`. **The camera distance has no
test**, and that is not an oversight to close later: what it changes is how deep the tilt
looks, `cameraDistance` is written straight onto a `RenderNode`, and nothing on this side
can read it back. It is held by the comment in both places that set it, which is a weaker
guard than a test and is the honest description of it. The server half was not touched and its gates were
last green at #77: `ruff` clean, `pytest -q -n auto` 1610, `python -m mypy` clean across 84
modules. **What the fixes look like is still unseen** — the log proves the crash was what
this batch says it was, and proves nothing about the tilt, the blur or the shader. The next
APK is also the first to carry a Room schema of 5, so its first run on that phone drops the
cache and re-syncs a year.

One note for whoever writes the next Robolectric test against a screen in a `weight(1f)`:
compose it **inside the box the real page gives it**, not at `fillMaxSize()`. Every defect
in this batch is a measurement, and a test that hands the view the whole window reproduces
none of them.

## What the batch before added: a cache that holds more than one school year

Merged as PR #78 (`559b306`), in the milestone `v0.7.0 — Оптимизация`. One item, and it is
the one #77 wrote down as a decision the owner had to make: **scrolling the calendar by
years**. They
chose the honest option — a sync windowed on demand — over binding a picker to the year
already synced, which would have scrolled to a year with no days in it.

### The invariant that had to go

The cache held exactly one window per class, and `replaceAll` wiped that class's rows on
every sync. So scrolling into another school year could not work at all: arriving would
have destroyed the year being left, and coming back would have destroyed the one just
fetched. Every date outside the one window read «Нет данных» — on screen the same thing as
a week with no lessons in it.

A window is a school year now, named by the year it opens in, and `replaceWindow` replaces
one of them. `synced_window` is a table rather than something counted off the days present,
because **a year fetched and genuinely empty has to be tellable from one never fetched** —
a class made in March has no rows before it either way, and counting would leave the
calendar on a spinner that never stops.

**The server needed nothing.** `/api/v1/bundle` has always taken an arbitrary `start` and
up to 280 days, and a school year is 274. The whole batch is Android.

### What fell out rather than being added

The Monday anchor is gone with the whole-class wipe that was its only reason, and its
summer bug with it: applied in July it reached back far enough to ask for some 320 days,
past what the server accepts, and the window came back silently clipped in April.
`refresh` lost its `days` — a parameter nothing could honour, threaded through
WorkManager's input data to be ignored. And the `ETag` store keeps a tag per window,
bounded by the cache's own cap rather than a second rule.

### Three defects the tests found and the code did not

1. **Eviction by fetch time was not a rule.** It is not «least recently used» — a year
   revisited and unchanged answers `304`, which touches the class row rather than the
   window's — and it ties, so four years fetched inside one millisecond left the order to
   the query, which returns the newest year first, so the year just asked for was thrown
   away. It goes by distance from the year holding today now, which is clock-independent.
2. **A year asked for while another was in flight was dropped and never retried**, because
   the period had not changed since. It works because the collector *awaits* each fetch:
   one coroutine, so a request in flight parks the collector, and a `StateFlow` conflates,
   so what it resumes on is where the reader ended up. Launching each fetch instead is the
   obvious-looking change, and it is what the test now fails on.
3. **An «already in flight» guard that could never fire**, for the same reason — removed
   rather than left as a claim about the code that stops being true silently. That is the
   second unreachable guard this session found; the first was in the day ribbon.

### On screen

A «2026/27» chip in the header opens a picker of five school years, each marked «загружен»
or «не загружен». Nothing has to be pressed: the calendar fetches the year it is scrolled
into, whether it was stepped to, tapped to, picked or opened from the widget — one
collector watching the period actually drawn, both ends of it, because a week can straddle
31 May. And a day now says which kind of empty it is: «нет уроков», «загружаю год» and
«год не загружен» were one sentence before.

**Deliberately left alone.** Three years per class, which is a number rather than a
measurement: the question a calendar is asked reaches about one year either side of the
one it is in. Nobody has watched what four or five costs on a phone, and the constant is
one line (`MAX_YEARS`).

**Verified, and not.** `./gradlew test` **849 tests**, both assembles, and every guard
proved red first — the old whole-class wipe fails two, letting any year write the lookahead
fails a third, dropping the lookahead exclusion fails a fourth. The server half was not
touched and its gates were last green at #77: `ruff` clean, `pytest -q -n auto` 1610,
`python -m mypy` clean across 84 modules. **Nothing has been seen on a screen** — not the
chip, not the picker, not what a school year takes to arrive over a school's wifi, and not
what three years of rows cost a `LazyColumn` that re-reads them on every write.

One note for whoever writes the next test against `WeekViewModel`: **do not use `runTest`.**
It shares its scheduler with `Dispatchers.Main` when Main is a test dispatcher and then
drains every pending delay by advancing virtual time, which against this view model never
finishes — its clock is `while (true) { emit(now); delay(30s) }`. It hung a whole Gradle
run once.

## What the batch before added: the school's own dates, the calendar, and a day you can scroll

Merged as PR #77 (`ddfd305`), in the milestone `v0.7.0 — Оптимизация`, eighteen commits. Three parts: a
defect reported from a real class, the calendar the owner asked for on top of it, and the
day screen that calendar leads to.

### The dates an admin typed decided a term's name and nothing else

«2 полугодие» was given an end of 28 May 2027 in «🗓 Четверти». The phone, scrolled to May
2027, still drew a full day of lessons on the 29th, the 30th and the 31st — after a manual
refresh, and after leaving the class and re-joining it with a fresh code. Neither could have
helped: **the server was sending exactly what it meant to.** `_resolve_day` asked
`school_year_bounds`, which is `SCHOOL_YEAR_END_MONTH` — 31 May, and always will be.

It was mis-diagnosed twice here before it was found, and the way it was found is worth
keeping: the transport was proved correct end to end (the bot's write, the `ETag`, the
phone's `replaceAll`, the flow) and the app turned out to have **no screen that draws a term's
dates at all**. Only the owner's answer — «судя по трём точкам, прокрутив календарь до мая
2027» — said what was actually being looked at. The two round-trip tests written during the
wrong diagnosis are kept as regression guards and labelled as guards rather than as the fix.

The horizon now comes from the class's own `Term` rows, and the gaps **between** terms are
out of season by the same rule — which is how the autumn holidays are described by moving
two dates rather than by marking nine days.

### The calendar

`services/holidays.py` holds fourteen statutory non-working days and twenty-five
observances, apart because they behave differently: a statutory day stops the lessons,
«День учителя» is a full Wednesday with a badge. **The yearly transfers are deliberately
absent** — they are set by decree each December, and a wrong non-working day removes a real
day of teaching while looking exactly like a correct one.

Every day carries `off_reason` (`out_of_year`, `between_terms`, `public_holiday`, or
nothing) **beside** `kind` rather than inside it, so an older client draws what it drew
before. The month grid gives each reason its own accent, joins consecutive days of one
reason into a single band, and writes «Летние каникулы» across a month with no teaching in
it. A range can be marked self-study, remote or a day off, not only as holidays. The
calendar filters and the order are in both shells — the chips and «по загруженности» in the
app, the same narrowing in the bot's list of marked days — and the month can be read as a
list, which is the one view an order can apply to at all.

### «Календарь → День» is a ribbon now

The hour ruler is **gone**, not kept beside it. It drew the day by position, so a forty-minute
break was forty minutes of blank screen: nothing to read, nothing to press, two clocks to
subtract. The day is flattened into a `Ribbon` in `:core:model` — lessons, events, and the
gaps as rows of their own — and every row says when it runs, how long for, and where the
clock is inside it. The widget's `remainingTimeline` is that ribbon filtered now rather than
a second copy of the merge and its tie-break, which nothing had ever tested.

The view owns the page's height instead of adding to its length, which is what the magnetism
and the tilt both need: a list can only snap, and a card can only lean away from the middle
of the screen, if the list *is* the viewport. Three settings are the reader's, stored rather
than remembered — which way the progress runs, whether the scroll settles on a whole row,
whether the cards have depth — and they live in a sheet on the screen itself because all
three show what they do the moment they are pressed.

The depth is a ladder of three: AGSL lights the running row where its clock has got to on
Android 13 and above, everything from `minSdk` 26 up to Android 12 keeps the gradient and
the perspective tilt, and off is off at every version. `ribbonDepthLevel` is a function of
the API level rather than an `if` at the call site, so all ten versions this app installs on
are checked by a test instead of whichever one the runner emulates.

### What CI caught that the local gate could not

`CLAUDE.md` documented the server gate as `python -m pytest`; **CI runs the bare `pytest`.**
The `-m` form puts the current directory on `sys.path` and the bare one does not, so
`from tests.test_api import _token` passed here and failed at *collection* on CI. Fixed in
three layers: the import is gone, a test now refuses any test module importing another, and
the documented command is the one CI runs.

**Deliberately left alone.** Scrolling the calendar **by years** is not in this batch and is
not a refusal — it is blocked on a decision only the owner can make. The phone's cache holds
**one school year** by construction: `SchoolYear.boundsAt(today)` picks the window,
`TimetableDao.replaceAll` wipes the class's rows on every sync, and the server caps a bundle
at `MAX_BUNDLE_DAYS = 280`. So either the year picker is bound to the synced year (cheap,
and very nearly useless — it would scroll to a year with no days in it), or the sync becomes
windowed on demand, which breaks the one-window-per-class invariant and touches `replaceAll`,
the Room schema and the `ETag` signature. The second is a batch of its own and the wrong
thing to start without being asked.

**Verified, and not.** Both halves of the gates are green: `ruff` clean, `pytest -q -n auto`
**1610 passed**, `python -m mypy` clean across 84 modules, `./gradlew test` **830 tests**,
both assembles. Every fix was proved red first by mutating the implementation. **Nothing in
the calendar or the day screen has been seen on a screen** — not the four accents beside one
another, not the summer's tint across sixty cells, not the tilt, and not the shader, whose
cost on a mid-range phone is unmeasured. The new day kinds have not been pressed in a real
Telegram. The Vercel preview is behind SSO, so nothing could be checked against a running
server either.

## What the batch before added: an audit of the whole project, and a typeface that can draw it

Merged as PR #76 (`01f7a30`), in the milestone `v0.7.0 — Оптимизация`. Twelve agents swept the
nine areas of `.claude/skills/audit/SKILL.md` plus documentation, strings and access,
read-only; every finding below was then re-verified by hand here and closed by a test proved
red without its fix. What was found is larger than what is fixed, and the rest is listed at
the end rather than quietly dropped.

### The app shipped a typeface that cannot draw Russian

**Google Sans Flex has no Cyrillic. Not a dropped subset — none.** Its coverage metadata on
Google Fonts lists latin, latin-ext, vietnamese, math, symbols and five scripts nobody here
writes, and zero code points in U+0400–U+04FF; `&subset=cyrillic` returns an empty answer.
This app's product language is Russian. So every Russian word was drawn by the device's
fallback face while the digits and Latin beside it came from the bundled file — two
typefaces in one row, at different x-heights — and «системный шрифт» was close to a no-op
for the only language on the screen. It had been that way since the design system was taken
from Essentials, which is an English app and had no way to notice. Nothing failed and
nothing was logged.

**The app now bundles both faces and chains them by coverage.** Google Sans Flex draws
Latin and digits, Onest (193 056 bytes, 162 Cyrillic code points) draws Cyrillic, and
`FallbackTypeface.kt` puts them in one `Typeface.CustomFallbackBuilder` — Latin, then
Cyrillic, then the system — handed to Compose through `AndroidFont`, one chain per weight.
That construction is the only one that chooses by coverage: a Compose `FontFamily` picks by
weight and style, and so does a font-family XML. **`CustomFallbackBuilder` is API 29 and
this app's floor is 26**, so Android 8.0 and 9.0 are set in Onest alone — correct, and
merely less like itself.

Google Sans Flex is committed frozen from six axes to `wght` alone, 3.81 MB to 0.26 MB; the
command that produced it is in `docs/build.md`. Both files now carry one axis and the app
varies it, so **the build-time instancer from the batch before is gone**: there is nothing
left to freeze, and `./gradlew` needs no Python again. The guard stayed where the fix was —
`FontAxisTest` fails if the pair cannot draw the Russian alphabet, if either file carries an
axis `Type.kt` never varies, or if a bundled file is named by nothing, and each was proved
red by breaking it.

`GoogleSansFlexRounded` went too. It had three callers asking it for SemiBold and Bold, and
it was registered at one weight, so Compose synthesised what they asked for rather than the
font drawing it — and neither file now has a rounded axis to offer instead.

### Two rules that existed in one shell and not the other

**«🔔 Звонки» in the editor silenced lessons and told nobody.** It wrote the bell rows by
hand instead of going through `structure.write_bell_periods`, which is the half that answers
«which lessons stop ringing». A five-row paste took lessons 6 and 7 off every phone, out of
the widget, the calendar feed and the digests, under «✅ Звонки сохранены: 5 уроков» and not
a word more — while the *same* paste through «⚙️ Класс» warned properly. Two of the twelve
agents found this independently. It now goes through the service, the warning sentence lives
once in `render.silenced_lessons` so the two editors cannot drift again, and the handler's
private copy of `BELL_LINE` is gone in favour of the shared grammar.

**A substitution could be written on a day the resolver never draws.** `_resolve_day`
returns before the override loop out of the school year and on a day marked «выходной»;
`api/edit.py` had refused both since it was written, and the bot had neither check. It was
believed safe because its lesson picker offers nothing on such a day — true of the picker,
not of the flow, because the bot's calendar bounds the year 1 September to 1 August under
the same function name as `schedule.school_year_bounds`, which means something else. So June
is two taps away, and the row was stored, logged and pushed to every subscriber. The rule
and its three sentences now live in `services/timetable_edit.why_no_lesson_can_be_drawn` and
both shells call it.

Also: «✅ Звонки сохранены: 1 уроков» and «Расписание создано: 1 уроков» now count in Russian.

### Gates

`ruff check` clean, `python -m mypy` clean across 83 modules, `python -m pytest -q -n auto`
**1565 passed** (was 1559). `./gradlew test assembleDebug assembleRelease` green: **770 tests
across 106 classes**. The release APK is **3 852 053 bytes** — 80 KB more than the 3 771 298
it started the day at, which is the second typeface bought with the alphabet. No model changed, so no migration: the database stays at `0013`.

### Found and not fixed — the list is the deliverable

None of these is closed; all are verified enough to act on.

- **Cleartext HTTP is permitted for every host** (`network_security_config.xml`), and the
  comment justifying it says «No credentials, no personal data». That stopped being true
  when the app grew its own diary sign-in: `DiaryApi.login` posts a dnevnik2 password
  through the same OkHttp client at whatever address the reader typed. Nothing checks the
  scheme.
- **`POST /api/v1/diary/login` counts only a 401 against its limiter.** A 200 of HTML from
  the upstream becomes a 502 and costs nothing, which `api/diary_web.py` already decided the
  other way at length for the same exception type.
- **419 of `:app`'s 779 strings can never be corrected**: the translation pull request writes
  to `values/strings.xml` only, and `:app` splits its resources across eight files.
- **Twelve callback handlers have no fallback**, so a press on a card whose FSM state is gone
  answers nothing and the button spins — reachable through the command breakout.
- **«Мои задачи» draws up to forty rows over ten buttons**; the tail cannot be ticked or
  deleted.
- **`DATABASE_URL` set to blank or with a leading space** walks past `deployment_problems()`.
- Four rotation defects in `:app` (correction editor, diary correction sheet), the widget's
  narrow-column labels, `docs/widget.md`'s size ladder disagreeing with `docs/design.md`,
  stale counts in `docs/architecture.md` and sections 1, 5 and 7 of `HANDOVER.md`, `docs/app/`
  missing from the CI path filter, and a dozen string findings — three names for the app,
  two Russian names for `VIEWER`, a nominative weekday where the sentence needs accusative.

### Where the seam actually falls

Traced after the pull request was opened, against both files' `cmap` rather than
guessed. The chain resolves per character, and the base wins every code point it
covers — **464 of them are in both files**, so on API 29+ Onest never draws Latin,
digits or punctuation even though it can.

| | drawn by |
| --- | --- |
| `Algebra`, `08:30–09:15`, `«»`, `—`, `…`, `·` | Google Sans Flex |
| `Алгебра`, `ё`, and **`№`** | Onest |
| `каб. 214` | `каб` Onest, `. 214` Google Sans Flex |
| `9А` | `9` Google Sans Flex, `А` Onest |
| emoji | the system, third in the chain |

`№` is the one worth knowing: Google Sans Flex does not cover it, so «Урок №3»
breaks between the `№` and the `3` rather than between the word and the number.
That and «каб. 214» are the two most frequent mixed strings in the app, and they
are where to look first for a visible seam.

### What nobody has verified

Onest has not been drawn on a device: what is checked is that it declares the axis the app
varies, covers the Russian alphabet, carries its own OFL notice, and renders under
Robolectric. The twelve agents' reports are in this session's transcript, not in the
repository.

## What the batch before added: the typeface is compressed by the build

Four commits in `dev`, merged as PR #75 (`01a69fc`), in the milestone `v0.7.0 — Оптимизация`
(number 8), which the owner created for this batch because none of the seven fitted. Its
number was not handed over and nothing here lists a milestone, so it was assigned as 8 — the
next after the seven — and then **read back off the pull request** rather than assumed, which
is the only check available and is what the `github-pr` skill means by reading a number back.

Its title is Russian where the other seven are English, which is the one place the project's
own rule — Russian on the screen, English in everything written about the project — is not
kept today. It is the owner's milestone and theirs to rename; nothing here touched it.

**The instanced font was committed, and that was the arrangement that could not survive an
update.** The batch below took the file from 3.81 MB to 0.29 MB with `fonttools` and
committed the result. It works exactly until somebody updates the typeface, because the
obvious way to update a font is to download it again — and the download is the six-axis
file, so two megabytes come back into the APK with nothing failing. `FontAxisTest` would
have caught it; the point is that it should not have to.

So the font is a **source** now. `core/designsystem/fonts/google_sans_flex.ttf` is the file
as it was downloaded, and `instance<Variant>Font` writes the compressed copy into the
variant's generated resources on every build. What is in the repository is the thing you
would download.

**The compression is a setting, which is what was actually asked for.**
`-Plessons.font.axes` takes a list of axes to keep, or `all`. Measured on one tree, three
builds:

| `lessons.font.axes` | the font | release APK | needs |
| --- | --- | --- | --- |
| `wght,ROND` — the default | 0.29 MB | 3.60 MB | Python 3.10+ with `fonttools` |
| `wght` | 0.27 MB | 3.58 MB | the same |
| `all` | 3.81 MB | 5.71 MB | nothing |

`wght` is not the default although it is smaller: it bakes `ROND` in at 100 and the code
goes on asking for an axis that is gone, which Android answers by drawing the default and
logging nothing. Fifteen kilobytes is not worth that. `all` is the escape hatch for a
machine with no Python, and it is a correct build — the file that ships is the file that was
downloaded, to the byte.

**The cost is that Gradle now needs Python.** Without `fonttools` every Android task stops,
with a message naming `-Plessons.font.axes=all` rather than a stack trace out of a missing
module — proved by pointing the task at interpreters that do not exist. Both Android
workflows install `fonttools==4.65.0`, pinned because that is the one the sizes above were
measured with.

**Two things AGP 9 decides for you here.** `sourceSets["main"].res.srcDir(provider)` is
refused outright — a static directory carries no task dependency, so the font would be
merged before it was written — and the supported way, `addGeneratedSourceDirectory`, is
per variant and chooses the output path itself. Hence one task per variant (the second is a
build-cache hit) and the tests being handed the path rather than guessing it.

**`FontAxisTest` was rewritten around the setting**, and every guard was proved red on its
own side: an axis the app asks for that the shipped font neither declares nor freezes; an
axis the shipped font carries that the build was not told to keep (reproduced by building
`all` and running the tests at the default); a `fontAxisPins` value that disagrees with
`Type.kt`; and the file not actually shrinking. `instance.py` refuses a pin for an axis the
font does not declare, because that is the one hole a test cannot see — the tag would still
be in the build file's map and the test would pass while nothing had been frozen.

**The licence claim was wrong and is now right.** `Type.kt`, `docs/design.md` and the OFL
notice inside the APK all said the file is not modified here. It is: freezing an axis
rewrites the outlines. The OFL permits it outright, and its rename requirement applies only
to a Reserved Font Name, which this typeface declares none of; the `name` table is left
alone, so the copyright and the licence entry in the shipped file are the downloaded file's
own and `FontLicenceTest` still reads them out of what ships.

### Gates

`./gradlew test assembleDebug assembleRelease` green: **770 tests across 106 classes** (was
768 across 106). The server was not touched, so its gates were not re-run — `ruff`, `mypy`
and the 1559 tests were last green on the batch below. No model changed, so no migration:
the database stays at `0013`.

### What nobody has verified

Nothing in this batch has been drawn on a device; what is checked is that the shipped font
declares what the code asks for, that it is smaller than the source, and that it renders
under Robolectric like any other resource. The `all` setting is exercised here by hand and
**not in CI** — CI builds the default, because a CI run exists to build what ships.

The Android workflows' `pip install fonttools==4.65.0` **has** now run on a GitHub runner,
which was the one thing the local gates could not answer: CI was green on `b6f0869` and
again on `3126597`, and neither job could have built at the default setting without the
instancer.

What it costs, read off the job log rather than off the job totals: **4.2 s** for the pip
install, and 0.1 s for `setup-python`, because 3.12 is already on the runner image. The two
`instance<Variant>Font` tasks span 2.4 s inside a two-and-a-half-minute Gradle build, beside
everything else it is doing. The three Android jobs came in at 4 min 14 s without any of
this, 5 min 43 s with it and 3 min 09 s with it again — that spread is Gradle's cache being
cold or warm, and nothing about this step can be read off it.

## What the batch before added: a signed build, two megabytes off it, and the documents

Three commits in `dev`, merged as PR #74 (`9920a9a`), in the milestone `v0.6.0`. This batch
is different from the ones below it: most of it came out of the owner configuring the
release keystore and the two optional secrets **for the first time**, which turned up what
the documents did not say and what the workflow did not tell you.

### The APK is signed now, and the first one cost three attempts

All four keystore secrets and both optional ones are set, and run #21 produced a release APK
signed with the owner's own key — the first this repository has ever made. What it cost is
the useful part. The first attempt died at «Decode keystore» with `base64: invalid input`,
which names neither the secret nor this project; the value had lost its last two characters
to a selection in a phone terminal that stopped one gesture early. PR #73 replaced that
message: it reports the value's length **modulo four**, because base64 always comes in
groups of four and the remainder is the whole diagnosis, and `keytool` now opens the rebuilt
file before the build starts rather than letting a wrong password surface eight minutes
later inside Gradle.

**The next install is an uninstall.** The build on the owner's phone is debug-signed; this
one is not, and Android compares certificates before versions. It takes the classes, the
device token, the diary session and the corrections with it. It is the last time.

### Two megabytes, and not one of them was a dependency

The release APK was **5 989 554 bytes** and is **3 771 086** — `res/fU.ttf` was 2296 KB of
it, 40% of everything shipped and more than all the code.

Nothing about dependencies was the problem, and the batch is worth reading for that as much
as for the saving. The debug APK is 27 MB against the release's 5.7, so R8 already removes
about eighty per cent; `material-icons-extended` declares thousands of icons, 112 are used,
and the rest were gone already. Compose with Material3 is a couple of megabytes of dex on
its own and no pruning reaches it.

The font was all of it, for a reason that is not about character coverage. It ships with six
variation axes, and a variable font pays for an axis in `gvar` — outline deltas per axis per
glyph — which was **3411 KB of a 3811 KB file** while the outlines themselves were 31 KB.
The app touches two: it varies `wght` and sets `ROND` to 100. The four that never move are
frozen now; all 657 glyphs are kept and the file is 0.29 MB. `ROND` stays a real axis rather
than being baked in, which costs 0.02 MB and keeps the code's request meaning something.

`FontAxisTest` holds both directions, each proved red on its own side: an axis the code asks
for and the font does not declare (Android ignores it silently and draws the default), and an
axis the font carries that nothing asks for — which is the saving coming back through the
obvious way to update a typeface. The `name` table is untouched, so `FontLicenceTest` passes
and the OFL travels with the file.

### The documents were read end to end, and sixteen things were wrong

Not stale — wrong. `docs/widget.md` said alarms go through `setWindow`, which was removed
because Doze held it, and that `SCHEDULE_EXACT_ALARM` is not requested, while the manifest
declares it and `USE_EXACT_ALARM`. `docs/api.md` described refusals `PUT /overrides` no
longer makes, gave `POST /diary/login` no throttle although it finally has one that works,
named `reminders.yml` as the cron's caller against what `deploy.md` and `CLAUDE.md` say, and
put the FSM sweep at a day where `STALE_AFTER` is two. `docs/bot.md`'s `/find` was wrong
twice. `docs/design.md` gained the section the `MarqueeText` crash deserved. The index,
`docs/README.md`, was accurate end to end and was left alone.

`docs/build.md` gained what the first configuration turned up: the OAuth App registration as
a table over the form's own fields, and **«Expire user access tokens» must be unticked** —
`AccessTokenDto` has no `refresh_token` field anywhere in `:core:data`, so with that box
ticked the token dies after eight hours, `/user` answers 401, the app forgets it, and the
reader is back at «Войти через GitHub» every day with nothing logged.

### Gates

`ruff check` clean, `python -m mypy` clean across 83 modules, `python -m pytest -q -n auto`
**1559 passed**. `./gradlew test assembleDebug assembleRelease` green: **768 tests across 106
classes** (was 765 across 105). No model changed, so no migration: the database stays at
`0013`.

### What nobody has verified

The instanced font has not been drawn on a device — what is checked is that it declares what
the code asks for and renders under Robolectric like any other resource. Nothing in the
GitHub sign-in has run against live GitHub either; the secrets are set and the button is in
the build, and the first press will be the owner's.

## What the batch before added: the two loose ends

One commit in `dev`, merged as PR #72 (`cb20b45`), in the milestone `v0.6.0`. Both were named
by the batch below as found-and-not-taken, and both are now taken.

**A command the bot does not have answers.** Telegram stays silent on one, and for a bot with
a single screen that is fine — but once a command started breaking out of a half-finished
form, silence became misleading: «/wek», a typo for «/week», dropped what somebody was
filling in, said so, and then nothing happened. It says «🤔 Не знаю такой команды. Наберите
/help, чтобы увидеть список.»

The handler is a router included **last** in `build_router()`, because it matches any command
at all and so everything that answers one has to be asked first. That contract is invisible,
so a test walks the whole `COMMANDS` list — the one BotFather shows — and fails if any of
them reaches the catch-all, turning a comment that had stood over that list since it was
written into something checked. Proved red both ways: unregistering the router fails the two
unknown-command tests, and moving it to the front fails all twenty-four menu commands.
Private chats only, because in a group Telegram hands «/start@otherbot» to every bot that can
see it.

**«Отладка» keeps the report being read when the phone is turned.** It is the screen where a
rotation costs most — the report is open while its important line is being copied into a
message to whoever can fix it — and a rotation dropped the reader back to five
identical-looking timestamps. The name is saved rather than the file, and the file is looked
up in the list again, the same shape as the calendar's lesson sheet.

**One thing a test here does not prove, and says so in its own words.** The second case, a
report whose file has gone, does not discriminate between looking the name up in the list and
building a `File` from it blind: the body is read with `runCatching`, so a deleted file is an
empty string either way and the test passes against both. That was checked by running the
second implementation, not assumed. The lookup is still right for a reason no test here
reaches — the name comes out of a bundle another build wrote, and the lookup can only ever
yield a file this app listed.

### Gates

`ruff check` clean, `python -m mypy` clean across 83 modules, `python -m pytest -q -n auto`
**1559 passed** (was 1533). `./gradlew test assembleDebug assembleRelease` green: **765 tests
across 105 classes** (was 763 across 104). No model changed, so no migration: the database
stays at `0013`. `docs/bot.md` gained the unknown-command rule beside the refusal it already
described, and the test counts moved in all four places.

### What is left

Nothing here has run on a device or against a live Telegram, as with everything above it.
**What only the owner can do** is unchanged and still outstanding: register an OAuth App with
**Enable Device Flow** ticked, put its client id in the repository secret
`LESSONS_GITHUB_CLIENT_ID` and an address in `LESSONS_CONTACT_EMAIL`. Until then «Войти через
GitHub» is in no build and the APK run summary says «off».

## What the batch before added: the four things the sweep would not decide

Three commits in `dev`, merged as PR #71 (`0cdd7f1`), in the milestone `v0.6.0`. The batch
below found these four and deliberately left every one of them, because each is a decision
rather than a correction. The owner took all four; what follows is what each decision *was*,
because the code is the easy half.

**A command wins over a half-finished form.** `/week` typed at «Теперь пришлите текст
задания:» was committed as an assignment whose text was «/week», audited, and pushed to every
subscriber — and which commands escaped was an accident of which router was included first.
The decision could have gone the other way (refuse the command, keep the form); it did not,
because somebody who types a command mid-form wants to be somewhere else. So the state is
dropped, the bot says «✖️ Форма отменена: вы отправили команду.» and the command runs as
though the form had never been open.

The mechanism matters more than the behaviour. It is **one outer middleware on the message
observer**, not a check in each step: the state has to be *cleared*, which no filter can do —
a filter would let the command run and leave the form sitting there to eat the next plain
message — and clearing `raw_state` with it means no state-filtered handler can match a
command, whoever writes the twenty-sixth step. The rule-holder test is parametrised over every
`State` discovered in the two state modules, so a new form step is a new case with nothing to
remember. Unregistering the middleware fails 45 of its 48 tests and reproduces the production
defect exactly; the three that stay green are the three that must be green both ways.

**`request_approve` has one home.** Forty lines carried twice, in `api/manage.py` and
`bot/handlers/manage.py`. `services/access.py` holds them; both shells find the request, call
it, translate the refusal into a 403 or a Russian alert, commit and notify. The API keeps its
extra freedom to name a different role in the body, which `can_grant` still gates inside the
service. An anti-drift test watches both shells call it.

**A class that moves from 9 to 10 stops being called «9А».** Moving `grade` or `letter`
recomposes the name — **unless the same request also sets `name`**, because an admin who names
the class has said what they want. The audit line is written only when the name actually
changed. The bot has no grade editor, so there is no twin to keep in step today; if «⚙️ Класс»
ever grows one, the rule belongs in `services/terms.py` rather than in the endpoint.

**The calendar's two sheets survive a rotation.** `Lesson` cannot be saved — it comes from
`:core:model`, which is pure JVM and must stay that way — so what is saved is what the sheet
is *about*: the date and the lesson's number, which name one lesson, because the server
resolves a date into at most one lesson per number and nothing between there and the screen
adds a row. The lesson is looked up in the week on every composition, and one that is no
longer there opens no sheet. That lookup closed a second defect the rotation only made
visible: the sheet held the object it was handed, so withdrawing a substitution while its
sheet was open left the room, the teacher and the homework of a lesson that had stopped
existing on screen, with no rotation needed.

### Gates

`ruff check` clean, `python -m mypy` clean across 82 modules, `python -m pytest -q -n auto`
**1533 passed** (was 1474). `./gradlew test assembleDebug assembleRelease` green: **763 tests
across 104 classes** (was 760 across 103). No model changed, so no migration: the database
stays at `0013`. `docs/bot.md` gained the command rule beside its FSM paragraph, and the test
counts moved in all four places that carry them — `CLAUDE.md`'s was two batches stale.

### What is left, and what nobody has verified

Nothing here has run on a device or against a live Telegram. Two loose ends were found and
not taken: «/notacommand» now gets the «Форма отменена» line and then silence, because this
bot has no unknown-command handler — a separate card if it is wanted; and «Отладка» holds the
crash report it is reading in a plain `remember`, so a rotation drops the reader back to the
list. That one is a file name and saves cheaply.

**What only the owner can do** is unchanged from the batch below and still outstanding:
register an OAuth App with **Enable Device Flow** ticked and put its client id in the
repository secret `LESSONS_GITHUB_CLIENT_ID`, and an address in `LESSONS_CONTACT_EMAIL`.
Until then «Войти через GitHub» is in no build, and the APK run summary says «off».

## What the batch before added: the crash, the button that was never built, and twelve defects

Seven commits in `dev`, merged as PR #70 (`7bde4f7`), in the milestone `v0.6.0`. Three parts:
the crash the batch below could not explain, a feature that was missing from every APK ever
built, and a five-agent sweep of the whole tree.

### The crash after the link, which was a line of layout

It closes the report the batch below could not answer — «приложение вылетает через несколько
секунд после привязки Telegram», and then «предлагает очистить кэш» — and **it was not the
link.**

The bug report the owner sent from the phone carries the fatal exception, on the main
thread, once at 14:36 and then in a loop for seventy seconds:

```
java.lang.IllegalStateException: Asking for intrinsic measurements of SubcomposeLayout
layouts is not supported. This includes components that are built on top of
SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc.
```

The stack is R8-obfuscated and names neither a file of ours nor a caller of one. What it did
not have to name: **the app contained exactly one `SubcomposeLayout`**, the
`BoxWithConstraints` inside `MarqueeText`, and that component is drawn at two dozen call
sites — every group row, every lesson row, every section header, the toolbar, the pickers.
A `SubcomposeLayout` cannot answer «how tall would you be at this width», and nothing in this
repository spells `IntrinsicSize`, which is exactly why it looked safe: Material spells it
inside its own rows, so the question arrives at a call site that never mentions it. **Which
Material component asked was not identified and did not need to be** — the component that
could not answer now can, wherever it is placed.

It came in with #62 and has been in every build since, including the one the owner is
running. The link had nothing to do with it beyond redrawing the screen.

The fix is the width without the subcomposition: `Modifier.onSizeChanged`, outermost of the
three modifiers so that it reports the window rather than the string the marquee scrolls
through it. The price is one frame — until the line has been measured once its width is
`Constraints.Infinity`, nothing can overflow it, and a line that will scroll is drawn still,
which is what the first frame of a marquee looks like anyway.

Three things about the tests are worth carrying forward:

* **The reproduction is one line.** `Row(Modifier.height(IntrinsicSize.Min))` is the
  question, and it throws that exact exception on the old component.
* **Three of the component's own tests were named for a line that scrolls and never reached
  one.** Robolectric lays text out with no fonts — every glyph costs about a pixel — so
  «По этому предмету ничего не задано» measures 35 px and sits inside a 120 dp box with room
  to spare. They use a string twenty times as long now. One of them, «stays inside its box»,
  was also reading a number that says nothing: a scrolling line's text node really *is* as
  wide as the string. What holds is that the row is not pushed apart, so what the test looks
  at is a neighbour placed after it.
* **`NoSubcomposedLeafTest` holds the rule rather than review.** It reads
  `:core:designsystem`'s source and fails on a `BoxWithConstraints`, a `SubcomposeLayout`, a
  `TabRow` or a lazy list, with the same `//`-above opt-out `NoEllipsisedLineTest` uses.
  `:app` and `:widget` are outside it for a reason and not for convenience: a lazy list on a
  screen is the root of its own layout and nothing above it asks it to predict a size — seven
  screens hold one on those terms. The rule is for a component written to be placed inside a
  layout it does not own.

Each of the three guards was proven red first — the intrinsic query against the old
component, the scrolling test with the width feed cut, and the source rule with the word put
back into a component.

### «Войти через GitHub» has never been in an APK

The row is shown only when the client id is non-empty, `app/build.gradle.kts` reads it from
`LESSONS_GITHUB_CLIENT_ID`, and **`apk.yml` passed that property on no day of its life**. So
every build the workflow ever made had it blank: the row hidden, and with it the only way to
file a bug report from inside the app and the only way to send a correction as a pull
request. `LESSONS_CONTACT_EMAIL` was the same story one button along, which is «Отправить
письмом». Nothing failed and nothing warned — an unset property is an empty string, and
downstream that is a feature switched off.

Hiding the row stays: a row that opens a sheet saying «не настроено» is a row about the build
rather than about the reader, and that is written down in `docs/design.md`. What it costs is
that the whole weight then rests on the build actually passing the property, so the run
summary reports each one as on or off. `BuildPropertyReachTest` reads the build script and
the workflow together and fails on a property that is read and never assigned; its first
version passed on the name appearing in a comment, and was caught by breaking the wire on
purpose. Both files are declared inputs of the test task — without that, editing the workflow
left the task `UP-TO-DATE` and the check unrun.

### Twelve defects, from five agents, each closed with a test proven red

On the server: **the diary sign-in throttle did not exist and a wrong password answered
500** — `JoinAttempt.client_key` is `VARCHAR(64)`, a SHA-256 digest fills it exactly, and the
diary's key was that digest with «diary:» in front, so the insert raised out of the `except`
that was re-raising the 401; SQLite ignores a `VARCHAR` width, which is why the test named
after that limit passed all along. **A substitution could be stripped of the subject that
made it visible** — the guard ran only on create, and the row is reachable in two writes.
In the bot: a typed year one digit too long left the handler through `OverflowError`; «²»
passes `isdigit()` and `int()` refuses it, in two callback handlers as well as the date
parser; a lesson edit whose slot had gone was audited as though it had happened; the canteen
could be marked on a break the bells no longer ring.

On the phone: **the widget's loading layout drew its message white on near-white for Android
8 to 12** — `DeviceDefault` below API 29 is the dark variant and the surface comes from
`values/`, so the layout drew exactly the blank rectangle it exists to prevent. **The guide
froze in one language for ever once refreshed in the other** — one manifest version for two
files, recorded under language-less keys. **One dropped request ended a GitHub sign-in that
GitHub had already granted.** **The edge wash was drawn on every phone below Android 13 while
the only switch that names it said it was off and could not be pressed** — the blur is gated
on API 33, the gradient tint is not, and the row gated the whole switch on shaders. **Turning
the phone re-opened a pull request already opened** — a `LaunchedEffect` key survives a
recomposition, not a configuration change.

**Reported and deliberately not fixed**, because each is a decision rather than a correction:
a command typed into an open bot form is saved as the answer, so «/week» at «пришлите текст
задания» becomes homework called «/week» and goes to every subscriber, and which commands
escape is an accident of router order; `request_approve` is forty duplicated lines across the
API and the bot; `PATCH /manage/class` can move a class from 9 to 10 without its name ceasing
to say «9А»; `WeekScreen`'s two sheets close on a rotation, and `Lesson` cannot be made
parcelable without breaking `:core:model`'s purity.

### Gates

`ruff check` clean, `python -m mypy` clean across 81 modules, `python -m pytest -q -n auto`
**1474 passed** (was 1465). `./gradlew test assembleDebug assembleRelease` green: **760 tests
across 103 classes** (was 738 across 96). No model changed, so no migration: the database
stays at `0013`.

**What only the owner can do.** Register an OAuth App — Settings → Developer settings → OAuth
Apps → New OAuth App, with **Enable Device Flow** ticked — and put its client id in the
repository secret `LESSONS_GITHUB_CLIENT_ID`, and an address in `LESSONS_CONTACT_EMAIL`.
There is no client secret to register. Until then the run summary says «off», which is the
honest answer rather than a silent one. And install a build carrying all of this and link a
phone again: none of it has run on a device, and the uninstall-first caveat below still
applies to a debug-signed APK.

## What the batch before added: a crash report that its own phone can read

One commit in `dev`, merged as PR #69 (`cbb81e8`), in the milestone `v0.6.0`. It is the answer
to a question that could not be answered: **«приложение вылетает через несколько секунд после
привязки Telegram» — and there was no way to get the stack trace off the phone.**

The switch that records crash reports has always been on «О приложении», where everybody can
reach it. The two ways to *read* one were the administrator's — the bug button beside the
toolbar's pill and the management page's own row. So anybody who is not an administrator
could turn the feature on, crash, and then have nothing: the file is in the app's external
files directory, which Android 11 stopped file managers from opening, and no screen they
could reach would show it. On a Samsung, with no computer, that is a dead end.

The row is now directly under the switch that writes the reports — the same row the
management page had, moved to `ui/debug/DebugRow.kt` and shared rather than copied, with its
strings losing the `admin_` prefix along with the gate. Two tests: one composes the row,
presses it and asserts the sheet opens; the other reads `SettingsScreen.kt` and fails if the
«О приложении» group stops calling it or starts gating it on the role, because a composition
test cannot ask whether a row is on the page everybody has. Proven red against the code
without the fix.

**The crash itself was not fixed by this batch — the one above does that**, and it was none
of the things ruled out here. What was ruled out, by reading and
by one throwaway Robolectric reproduction: the account section's composition survives the
link landing under it (`Ready(unlinked)` → `Loading` → `Ready(linked, ADMIN)` →
`isRefreshing` both ways); the exact-alarm path catches its `SecurityException` and asks
`canScheduleExactAlarms()` first; nothing polls `/me`; and linking triggers no sync at all —
`syncNow` has two callers, `SessionEffects` and the widget. So the sync whose state updates
in the report is the periodic one, landing near the link by coincidence rather than because
of it. The next step needs the stack trace this batch makes reachable.

`./gradlew test assembleDebug assembleRelease` green: **738 tests across 96 classes**, up
from 736 across 95.

**What only the owner can do.** Install a build carrying this row — which on the current
debug-signed APK means uninstalling first, and that takes the device's classes, token, diary
session and corrections with it. And the reports stay off until the switch is on, by the
earlier deliberate decision about what may land on disk: this batch changes who can read what
is written, not when it is written.

---

## What the batch before added: the guide is fetched, and a debug-signed APK explained

Four commits in `dev`, merged as PR #67 (`0957628`), in the milestone `v0.6.0`. Two
unrelated things that arrived in one batch because the first was a question about the
second's build.

**Installing 0.6.0 over an older build failed, and the repository was wrong about why.**
«Приложение не установлено», after offering to update, with the version raised. The cause is
that **the debug keystore is generated on the machine that builds and thrown away with it**:
the alias and both passwords are constants, the key pair is not, a runner is a fresh machine
every run, and the Gradle cache covers `~/.gradle` rather than `~/.android`. So every APK run
signs with a certificate that has never existed before, and Android compares the certificate
before it looks at any version. Measured rather than reasoned — the APK from run 15 carries
`CN=Android Debug` with `validFrom` two minutes into that run's own build step.

Two statements in this repository said otherwise. `docs/build.md` said the debug key "is the
same for everybody"; `apk.yml` said twice it is "the same certificate on every machine on
Earth, so anybody could then build an update Android would accept". **Nobody can** — the key
is gone, which is the real cost, because that includes whoever published it. The second real
cost is authorship: `CN=Android Debug` is what every debug build says. The gate that refuses
to publish an unsigned release is unchanged; only its reason is. `docs/build.md` now has the
section a reader meets this in, including that the only cures are an uninstall — which takes
the device's classes, token, diary session and corrections with it — or the four secrets.

**`apk.yml` also discarded any `versionCode` it was given**, overriding it with the run
number and offering no input for it. There is a `version_code` input now; blank still means
the run number, and it is validated before anything else runs — empty, `0`, `-3`, `1.2`,
`abc`, `"12 34"` and a command substitution are all refused rather than evaluated.

**The in-app guide stopped being 103 string resources.** It is two markdown files in
`docs/app/` — `guide.ru.md`, the source, `guide.en.md`, its translation — plus a manifest
naming the documentation's version and the app version it describes. The app fetches them
from `raw.githubusercontent.com`, stores them in its own files, and falls back to the copy in
its assets; `docs/app/` **is** `:core:data`'s asset folder rather than a copy of it, so the
bytes in the APK are the bytes in the repository. Verified by listing the assets of both
built APKs.

The format is a deliberately small subset — `##` a page with its metadata comment, `-` a
list, `1.` with a bold lead a step, `>` an aside, and `**bold**`, `` `code` ``, `[text](url)`
inside a line. **The parser never throws**: an HTML error page, a JSON body or a truncated
file parses to no pages, and the repository keeps what it already had rather than replacing a
working guide with an empty screen.

**Every page now states which documentation it is** — version, date, and the app version it
was written for — and adds a second line only when there is something to say about the copy:
no network, an answer that was not a guide, or the copy the app shipped with.

**The sections stopped being screens.** They are peers, so they are a `HorizontalPager`
swiped like the three home tabs, and the toolbar scrolls it rather than pushing a screen.
Back therefore has one meaning here, which is what the arrow beside the pill does: leave the
documentation. `DocsHistory`, the page enum and the depth-per-section that existed to animate
pushes between peers are gone. Pull to refresh uses `LessonsPullToRefreshBox`, the same
expressive loader the two other refreshing screens use, and it shows while the automatic
check runs as the guide opens.

**One defect found by re-reading the diff rather than by a test.** `storedOrBundled`
preferred a fetched copy over the bundled one unconditionally, so a phone that fetched
version 3 a year ago and then installed an APK carrying version 5 would have been shown the
**older** guide — offline, for as long as the network stayed down, which is exactly the case
the fallback exists for. The rule is a named function of two numbers now, `preferStoredCopy`,
and it is tested; proven red against the code without the fix.

**What it gives up, and it is a real cost.** The guide's text is no longer a resource, so
correction mode cannot touch it and `ResourceTranslationTest` no longer guards it. A wrong
sentence in the documentation is now a pull request against `docs/app/` — the same place the
app reads it from. `DocsGuideParityTest` took over what could be kept: both languages parse to
the same pages, in the same order, with the same ids, from the same blocks, with no list of
one point, no step numbered out of sequence and no paragraph written twice. It reads the
shipped files rather than a fixture.

`./gradlew test assembleDebug assembleRelease` green: **736 tests across 95 classes**, up
from 725 across 93. The README, `docs/architecture.md` and this file's cheat-sheet carry that
number; `architecture.md` gained the section describing the pipeline and `design.md`'s line
about the documentation's longest page is corrected.

**What nothing has verified.** Not one line of the fetch has run against GitHub — the parser,
the parity of the two files and the choice between two stored copies are tested, the network
path is written and never executed, exactly like the translation flow in #64. Nothing has
been pressed on a device: the pager, the loader, the banner and the arrow are laid out by
code and seen by nobody. The bundled assets are proven only by the APK's contents, because
`:core:data`'s tests have no `Context`. And the new `version_code` input has never been run.

**The chain of close-outs stops by rule now, and merging no longer waits for a sentence.**
Every batch ends in a close-out, whose own merge is then a thing no close-out describes —
and writing one for that needs another, for ever. The rule: a close-out rides inside its
batch's own pull request while that pull request is open, it names itself as the only thing
open, and **the SHA of its own merge is written by the next batch** rather than by a pull
request about it. Separately, the owner asked for a green pull request of this session's own
work to be merged without being asked each time; that is recorded in the `github-pr` skill
as their standing instruction, with the five things to check first and the cases it does not
cover — an unsettled migration, somebody else's pull request, and «I want to look at this
one».

**And the hook added in #65 was wrong, in the one case the rule prefers.** It fired after
#67 merged, saying the close-out was missing — while `HANDOVER.md` had described that batch
since `6caca07`, inside the pull request, which is exactly what the rule asks for. A
close-out written that way is landed **by** the merge commit, so it is always older than it,
and a hook comparing only timestamps calls it missing every time the rule is followed
properly. It now asks first whether the merge's own diff touched `HANDOVER.md`; the
timestamp is the fallback for a close-out committed after a merge instead. Tested in all
three directions in a throwaway repository — carried by the merge, not carried, committed
afterwards — and silent on this tree, where it had just spoken.

---

## What the batch before added: a correction goes out as a pull request

Three commits in `dev`, merged as PR #64 (`e4361a0`), in the milestone `v0.6.0`. Before them,
PR #63 (`ec0d976`) carried the previous batch's close-out in this file and nothing else, and
went into `main` on the owner's instruction.

**Correction mode used to end in a fragment somebody else had to paste.** It produced a
`<string>` element, and that was the whole delivery: the reader copied it, or shared it, and
the work reached the project only if a second person carried it. The session sheet now also
offers to open a pull request, and it is opened **from the account the reader signed in
with**, not from the project's.

**The sign-in row moved to where it is needed.** It sat in the group about GitHub under
«О приложении»; it now sits directly above the correction-mode switch, which is where
somebody looking for it will be. Signing out stays in the old group beside the bug report
the account is otherwise for — two rows on one page showing the same account state is one
row too many. **Signing in is not required to make corrections:** the mode, the editor and
the session are local and work offline, so only the button that *sends* them goes dark
without an account. The anonymous update check was left alone for the same reason — it needs
no token, and a sign-in wall there would break something that works.

**Putting a corrected string back is its own file, with its own test.** `StringsDocument`
replaces one element's body and leaves every other byte of `strings.xml` where it was. Seven
tests hold the parts that would go wrong quietly: `name="settings_title"` must not match
`settings_titles_plural`, a `<string-array>` of that name is a different resource, an
attribute written before `name` must not hide the element, a `>` inside a value must not cut
the body short, and a key the file does not declare is refused rather than appended.

**What was taken from Essentials, and what was not.** Taken: where the row sits, the shape
of the flow, the two states of the account row. Not taken, because each is a defect rather
than a decision — their submit button is enabled while signed out and bounces the press to a
prompt; they clear the session on a *posted comment*, which is not a delivered correction, so
if the workflow behind it fails the reader's work is gone and nothing says so; their
`triggerWorkflowDispatch` passes the user's OAuth token as a workflow input, where it is
visible in the Actions UI and kept in the run record; and their translation feature carries
hard-coded English literals beside `stringResource` calls, which `ResourceTranslationTest`
would refuse here.

**The transport is different on purpose.** Essentials' public path is a comment on a
hard-coded discussion thread, turned into a pull request by a workflow holding
`contents: write`; the contributor survives only as the commit author. That needs a
discussion, a workflow and a write permission this project does not want — and it does not
do what was asked, because the pull request is not the reader's. A fork and a pull request
are, and the `public_repo` scope the sign-in already requests covers both, so nobody has to
re-authorise.

**Two defects in this batch's own code, found by re-reading it rather than by a failure.**
A repository merely *named* `lessons` was taken for the fork — the check asked for
`/repos/{login}/lessons` and read any 200 as "the fork is there", so a reader who already
owned an unrelated repository of that name would have had a branch cut in it and a commit
written to it, over a corrected string; it now reads the body and requires a fork whose
parent is this project. And the submit ran on `rememberCoroutineScope()`, which dies with the
composition, while the comment above it claimed the view model owned it and it survived
dismissal — closing the sheet cancelled the work. The launch moved to `viewModelScope`, which
fixed the comment's honesty as well as the behaviour. A third was caught before it shipped:
acknowledging the outcome inside the `LaunchedEffect` that opens the browser would have
cleared the message in the same frame it appeared.

**Two things in that code that are easy to get wrong.** The branch is cut from the
**upstream** commit, not from the fork's own head: a fork made once and never synced is
behind by everything merged since, and would offer all of it back as reverts. And the
**owner of a repository cannot fork it** — GitHub answers 422 — so their branch goes straight
to the upstream repository, which is the case the first person to try this will hit.

**Three places said 718 tests across 92 classes; the suite is 725 across 93.** This file's
cheat-sheet, the README's «Honest status» table and `docs/architecture.md` are corrected.
`docs/architecture.md` was wrong in a second way that the total had hidden: its per-module
breakdown still summed to 709, because the previous batch moved the total and not the five
numbers under it. They now read `:core:model` 94, `:core:data` 234, `:core:designsystem` 54,
`:widget` 68, `:app` 275 — counted from the test XML of a real run, and they add up.

**What nothing has verified, and it is the whole point of the batch.** Not one line of the
fork, the branch, the commit or the pull request has executed against GitHub. There is no
test for it and no way to write one here — it needs an account, a token and a real
repository. The two defects above were found by reading, and the same reading cannot prove
there is not a third. **The first press should be the owner's, not a reader's.** Nothing has
been pressed on a device either: the row, the dark button, the spinner and the message after
it are laid out by code and seen by nobody.

**Updating this file is now a written rule rather than a request (PR #65).** It had to be
asked for twice — once after #62 and once after #64 — and each time a batch had been called
done while the document a new session starts from still described the batch before it. The trigger is
the merge, and it is written in `CLAUDE.md`, in `AGENTS.md`, in the `handover` skill (which
also lists what goes stale mechanically, because reconstructing that list by hand is most of
the work) and in `github-pr`'s new «After it merges» section. `/where-are-we` now compares
the document's claimed state against the commits and says when it is behind. And a second
hook, `.claude/hooks/handover-behind.sh`, says one sentence on `Stop` when a merge commit is
newer than the last commit touching this file — which is true only in the window after a
merge and before the close-out, and stops being true the moment the file is committed.

**The hook has since fired for real, and it was right.** It was proved in a throwaway
repository before it was committed, and the pull request that carried it said in as many
words that nothing had seen it fire in a session. #65 merged, `dev` was fast-forwarded, and
it spoke — about #65 itself, which this file did not yet describe. That is what the sentences
above and the paragraph at the top of this file are. **The regress ends the same way #63
ended it:** the close-out describes its own pull request while that pull request is open, so
the file is already true when it merges. A close-out does not get a close-out of its own.

**Deliberately left alone.** Milestone 6's description on GitHub still reads «PRs #60–#62»
though it now holds #63 and #64 as well — no tool here edits a milestone, so that is the
owner's line to change. The update check stays anonymous: it asks GitHub for the latest
release, needs no token, and putting it behind the sign-in would take a working feature away
from everybody who never signs in.

---

## And before that: nothing on a screen is cut off

Five commits in `dev`, merged as PR #62 (`f13d60e`), in the milestone `v0.6.0`. Three pieces,
and the second and third are consequences of the first rather than separate work.

**A line that does not fit now scrolls instead of ending in «…».** «По этому предмету ничего
не задано» was drawn as «По этому предмету ничего н…» in a sheet with a screenful of room
under it. The app already had the better answer in one place — the segmented picker's labels
scroll and fade at both ends, because on a picker the whole word *is* the button — and that
behaviour is `MarqueeText` in `:core:designsystem` now, on 21 call sites. It measures the
string against the width the box actually has before deciding, because the layout cannot be
asked: `basicMarquee` hands the text unbounded width, so the node never reports overflow and
`onTextLayout` answers `false` for ever. A label that fits is left exactly as it was.

**The nine blocks that cannot scroll stopped being capped instead.** A `maxLines = 2` block
has no single line to move sideways, and stopping there would have left the ellipsis
standing — only the shape of the answer had to change. Every one of the nine sits inside
something that scrolls, so the cap is simply gone: a sheet heading, a screen header and its
subtitle, the supporting line of both row shapes, `RowText`'s subtitle, a lesson's hand-typed
note, the hero card's detail. The row grows and nothing is lost. The one with least excuse
was `TimetableSheet`, which echoes the lines the parser refused so the typo in them can be
found and was cutting them at two. `TimelineBlock` on the week ruler went the other way: its
height *is* the lesson's duration, floored at 30 dp, so it is the one block in the app that
genuinely cannot grow, and its title marquees.

**Then the test found a silent clip nobody was looking for.** A bare `maxLines = 1` with no
`overflow` does not ellipsize — it clips, with nothing to show that anything was cut, which
is the same refusal with the warning removed. The hero card's countdown row had one: the row
wraps its content and shares no weight, so at a large font scale the number takes the width
and «до конца» loses its end in silence. That label marquees with a weight now. The countdown
beside it deliberately does not — it is rebuilt every tick, so a marquee would be handed a
new string each second and restart from the left for ever.

`NoEllipsisedLineTest` holds all of it, and it reads **every** module rather than the one it
lives in — the same correction `ResourceTranslationTest` once needed, for the same reason. It
refuses any `TextOverflow.Ellipsis` and any bare `maxLines = 1`, with one opt-out: a `//`
line saying why, which six places carry. Proven red twice, and the second time against real
code rather than a planted fault — the comment explaining one cap sat above the `Text(`
instead of above the cap itself.

**Three documents said 709 Android tests across 90 classes; the suite is 718 across 92.**
The README's «Honest status» table, this file's command cheat-sheet and
`docs/architecture.md` are corrected. A fourth mention is deliberately left standing: this
file records the gates «on the whole tree at `d330d68`, the last commit before the merge»,
and at that commit there really were 709 across 90. Rewriting it to today's number would
turn a true record of a named commit into a false one.

**Every pull request now carries a milestone, and the rule is written down.** Sixty-two had
gone in without one, and they have one only because somebody went back and did it by hand.
There were no issues in this repository then — #128 opened the first — so the milestones
were the only grouping its history had. Seven existed and they are **retrospective**: the
boundaries were read off the history rather than declared, and nothing here has ever been
tagged or released, so `versionName` is still the `0.1.0` default.

*The milestone table that stood here, with the paragraphs about it, moved to
`HANDOVER.md`, «The milestones», on 27 September 2026: every pull request still adds to it.*


From here the rule is in `CLAUDE.md` and in the `audit`, `github-pr` and `release` skills:
a found defect becomes an issue before it becomes a fix, the pull request ties itself to it
with `Closes #NN`, and a release explains every change with both numbers beside it.

**What that rule had to record is what a session cannot do.** Nothing here creates a
milestone or even lists one — no tool, no `gh` CLI, and `issue_write` accepts only a number
that already exists. So when none fits, ask the owner with the title and the description
already written, rather than inventing a version or leaving the pull request bare. Two traps
are written down beside it: a milestone's number can be read back by assigning it and
searching `milestone:"<title>"`, whose result embeds the milestone object; and GitHub's
search index lags the write by up to a minute, so `is:pr no:milestone` reported two bare
pull requests that already carried one. The procedure is in the `github-pr` skill, with a
pointing line each in `CLAUDE.md` and `AGENTS.md`.

**Deliberately left alone.** `:widget` is outside the no-ellipsis rule and cannot be brought
in: Glance has no `TextOverflow` at all, and no marquee either, because RemoteViews has no
frame loop and a widget cannot animate anything. `WidgetStrings.ellipsize` writes the «…»
into the string by hand because the platform leaves no other answer, and the test says so
where it excludes the module rather than letting a vacuous pass look like coverage.
`.github/copilot-instructions.md` did not get the milestone rule: it is short on purpose
because it is read on every request, and every line in it is about what not to suggest
inside code.

---

## Earlier still, on top of the audit

Twenty-five commits after `13348d5`, in five pieces. The first two finished the audit batch;
the last three are things that batch left behind, and one of them was found by re-reading
the session's own work rather than the project's.

**A re-check of the whole batch, and then the remainder of it.** The server half: both bells
writes now answer the caller with `silenced_lessons`, because shrinking a schedule leaves
every lesson past its new last rung stored and drawn nowhere and only the bot was saying so;
a substitution on «1 сентября» is no longer refused as a summer date (`school_year_bounds`
files both June and the first days of a September whose 1st falls at a weekend before
`year_start` — the next four are 2029, 2030, 2035 and 2040 — and one sentence covered both);
`render_import_preview` stopped writing its cap
twice; and `MESSAGE_LIMIT`'s comment now names the one direction in which a raw character
count reads *lower* than Telegram's, which is emoji outside the BMP. The Android half reads
that new field and says «2 урока перестали звонить» under «Сохранено». `docs/bot.md` gained
the budget rules, which were true in six renderers and written down nowhere, and `docs/api.md`
documents the field.

**Three Android gaps closed.** A phone that signed out and rejoined in the same process got
one refresh and then nothing until the next cold start — `schedulePeriodic`'s only caller
watches the interval, and a re-join moves no interval, so the re-arm moved into
`SessionEffects`. The `304` path stopped re-reading the whole cached year to re-derive an
alarm it almost always finds already armed, and asks `FLAG_NO_CREATE` instead; what that
gives up is written where the decision is. And the alarm chain, the change fingerprint and
both of the widget's reads — the redraw and the tick scheduler that arms it, which is the most
frequent read there is — now take a fortnight rather than a year, through `snapshotAroundToday`,
the bounded read that
`docs/` said could not be written, because `schoolDayAfter` has to reach September from July;
it is resolved in SQL beyond the bound and handed over as `nextSchoolDay`. Separately,
`PeriodsForm` keeps its six bell times through a rotation, and `StabilityPromiseTest` is no
longer one regex for `var`.

**Dependency injection with dishka** (`server/app/di.py`). A session was made in three
places — a FastAPI dependency, `SessionLocal()` in the bot's middleware, and `session_scope`
in `scripts/seed_demo` — each with its own view of whether the caller or the maker commits.
`session_scope` is the one still standing, because a script is not a request and has no scope
to take a session from. It is
now one container: `Settings` and the session factory at app scope, one `AsyncSession` per
HTTP request or Telegram update. All sixty-four endpoints ask with
`session: FromDishka[AsyncSession]` and `db.get_session` is gone; the bot's
`ContextMiddleware` opens the update's scope itself and takes the session from the same
provider, and still commits there. Dishka rather than FastAPI's `Depends`, which is
already a DI system, for one reason: `Depends` cannot serve an aiogram handler. Three things
worth knowing before adding to it are written in the module: it must not import
`dishka.integrations.aiogram` (that puts aiogram on every cold-start path), the container is
built with `STRICT_VALIDATION` so a duplicate provider is an error rather than silent
shadowing, and `app/api/routing.py` exists because dishka's compiled wrapper carries its own
globals, so under postponed annotations FastAPI took an endpoint's `-> Response` for a
response model.

**An adversarial re-pass over the container work itself**, which found seven things — most
of them latent, one of them behaviour, and several of them defects in what the session had
just written rather than in the project.

* `write_bell_periods` answered «перестали звонить уроков: N» with a *state* — which rows
  these bells do not cover — while the field it fills is documented as an *event*. Nothing
  deletes an orphaned row, so the same write repeated said it again, and so did nudging one
  bell by five minutes. It asks `lessons_silenced_by` now, which is what the other way of
  losing lessons already asked.
* `close_container()` forgets the container, but `setup_dishka` had put a *reference* on
  `app.state` at import and a reference does not update itself — so a second lifespan in one
  process, which `tests/test_startup.py` is, served every request from a container that had
  shut its app scope. The lifespan re-reads `container()` on the way in now.
* A closed dishka container goes on answering, and asking it for an app-scoped object
  **builds a new one** in a scope whose exit stack has already run — so nothing will ever
  close it. With an app-scoped HTTP client that is a leaked socket per ask. Invisible today
  because nothing app-scoped here owns a resource, which is exactly why it is pinned now.
* `setup_dishka` registers one middleware on every observer, each opening a scope on the
  *root* container — so a message got two **sibling** scopes, not nested ones, and anything
  resolving a session at update level would have had its own that nothing commits. A comment
  claimed the opposite and claimed it had been verified; the verification had tested
  something else. `ContextMiddleware` opens the one scope itself now, from `container()` read
  per update — which also stops the dispatcher `api/telegram.py` caches for the life of the
  process serving webhooks from a container closed at shutdown.
* Three documentation defects: `session_scope` named as the cron tick's, the September
  comment missing 2030, and three documents still describing the `setup_dishka` arrangement
  after it had been replaced.

The pass also confirmed four things that would otherwise have stayed assumptions: one session
per request across every `@inject`ed dependency including the sync `_service`; the
`MissingGreenlet` branch in `_touch_last_seen` still answering 200 after a failed commit; all
68 routes carrying real response models with `app.openapi()` generating clean; and
`/api/v1/health` still opening zero connections under the new ASGI middleware.

**One defect found by the clock.** «📒 Неделя» in the diary took its Monday from
`today - today.weekday()`, so on a Sunday it showed the six days that had just ended. It
surfaced as a test that had been wrong since it was written and went red for the first time
after midnight Moscow time on a Sunday.

That batch is two pieces. The first took two things from
[GMS Flags Reborn](https://github.com/polodarb/GMS-Flags-Reborn) (Apache 2.0, © polodarb) —
the expressive loader and the transformation between first-run steps — and then, on a second
pass over that repository, the two practices this project was actually missing: lazy-list
content types where a list holds mixed shapes (`DocsScreen` alone), and a Compose stability
configuration. The stability one was measured rather than guessed: the compiler's own report
said 36 of 94 classes in `:app` were unstable, almost always for one `LocalDate`, and
`compose-stability.conf` takes that to 29 with every screen state that holds a date now
stable. What is deliberately **not** promised is written at length in that file. Their module
layout, Koin and MVI were deliberately not taken, and their Gradle configuration and CI are
behind this project's rather than ahead — the detail is in `docs/design.md`.

The second piece is **the nine-area audit protocol run a second time**, by area, each finding
re-verified by hand before it was fixed and each closed by a test proven red without the fix:
**23 defects**, and then a ninth area — the integrity of the test suite itself — found eight
places where CI was green about things it does not check, `api/index.py` among them: nothing
in the repository read the file Vercel routes every request to, so renaming the symbol left
both gates green and every request a 500. Tests: 1391 → 1450 on the server, 605 → 668 on
Android. Three of the seven
batches reported tests that passed on the broken code when first written and rewrote them
rather than shipping them, and **a fourth found a pre-existing test asserting a defect as
correct behaviour** — `test_the_star_moves_when_another_schedule_is_made_the_default` built a
bell schedule with no rows and asserted the star moved onto it. The fixture was given rows;
the fix was not relaxed. That is the **third** time this project has found a test holding a
defect in place.

The ones that would actually have been felt, one line each:

* **nobody could sign in to the diary** — `login` read the session cookie with
  `response.cookies.get`, which raises `CookieConflict` on the two-cookie answer, and that is
  not an `httpx.HTTPError`, so it escaped as a 500 and spent the sign-in ticket every time;
  `_session_cookie` was written for exactly that failure and sat one line away;
* eight bot renderers could still send a message Telegram refuses whole — «🗓 Неделя»
  measured at 4648 characters, «👥 Доступ» at 4623, and that is the only screen a class on
  «по приглашению» can reopen its door from;
* two screens echoed back text the database had truncated, so the confirmation claimed a
  subject or a title that was not saved;
* substitutions announced to the whole class and drawn nowhere, from two independent causes —
  a replacement with no subject over an empty number, and the summer rule reaching one screen
  further than anybody had checked;
* re-pointing a class at a shorter bell schedule took every later lesson off every weekday
  with nothing anywhere naming them, and from the bot an **empty** schedule could still be
  made the class default, which blanks the phone, the widget, the calendar feed and the
  digest at once *and* disables `can_ring`;
* below API 33 the app recreated itself on every cold start for anyone who had chosen a
  language, and the recreation ate home-screen widget day-taps;
* the alert chain cancelled itself across any break longer than the planner's eight-day
  horizon, with only a cold start to revive it;
* the widget's «Дальше» column listed the lesson an assembly on screen had replaced.

**What only the owner can do.** Three decisions were deliberately left rather than taken, two
of them in `HANDOVER.md`'s section 7 — the widget's tick cadence, and whether the diary
credential should
carry a bound — and the third named in the merged pull request: whether the four API
announcements that interpolate a person's text should carry `shorten`, which is a decision
about what a notification ought to say rather than a defect. Beyond those, an APK on a real
phone is the only thing that can settle the list below, and only the owner has one.

Gates on the whole tree at `d330d68`, the last commit before the merge: `ruff` clean,
`python -m mypy` clean across all 81 modules, `pytest -q -n auto` 1465 passed;
`./gradlew test assembleDebug assembleRelease` successful with 709 Android tests across 90
classes and 0 failures. CI was green on that head and on the four before it.

**What nothing has verified**, and it is now on `main` rather than proposed:

* **None of the Android work has run on a real phone.** The `304` path and the widget's
  bounded read are claims about battery that only a device can confirm; what the first gives
  up is written where the decision is — it trusts a `PendingIntent`'s existence as proof an
  alarm stands, so a vendor battery manager that drops one and keeps the other is not healed
  there. `BellRowsRotationTest` uses `StateRestorationTester`, which re-composes rather than
  killing the process, so it proves the saver round-trips and not that the bundle survives a
  real low-memory kill. «2 урока перестали звонить» has never been drawn.
* **`BoundedSnapshotParityTest` reproduces the bound rather than driving the real
  repository.** `CachedWindow` and the in-memory DAO are `internal` to `:core:data` and
  Kotlin `internal` does not cross a Gradle module, so driving them from `:widget` would mean
  adding `testFixtures` to another module's surface for one test. It is reproduced locally
  the way `WidgetSizeClassTest` reproduces the launcher's rule; `CachedWindowTest` owns the
  other half — that the repository implements that bound against the real DAO.
* **The dishka wiring has now run on Vercel** — see the warmup read after #61, which is one
  request and not a measurement. The 26 ms it adds to a cold start is still measured on a
  development machine rather than there, and that the webhook path still defers aiogram is
  read off the imports rather than timed there.
* **The bot has not been driven end to end since the container moved under it.** Every
  handler is covered by tests that call it directly with a session; nothing in the suite
  feeds a real update through `build_dispatcher()`, so `ContextMiddleware` opening its own
  scope is proven by unit tests and by reading, not by an update arriving from Telegram.

Before this batch, after PRs #47, #48, #49, #50 and #51 were merged. The
last of them is the agent configuration in `.claude/` and the whole written layer of the
project moved into English (see "Everything written about the project is English", in
«Moved out of section 6» below). It landed as `85064cd`, and `main` and `dev` are level. The
database is at
head `0013` and `EXPECTED_REVISION` did not move, so that merge needed no migration. The
production deployment it triggered is `READY` on `85064cd`, and `/api/v1/warmup` was read
after it: `{"status":"ok","api_version":1,"schema":"0013"}`. That endpoint opens a
connection, so it answers for the database too, not only for the code.

After that batch, two small ones: #55 and #56 corrected this file's own header — it said
PR #51 was open minutes after it had been merged — and a sweep over every document
re-measured the numbers they quote. What that sweep found is in «Moved out of section 6»,
below.

Two batches earlier: publishing the repository and everything that followed from it (the
history reviewed for secrets, `pytest` in CI spread across cores, artifacts living a
week), a deployment that refuses to start rather than quietly taking a local default, and
the Google Sans Flex licence — it is OFL 1.1 rather than MIT, as the comment and the
documentation claimed: the licence text now travels inside the APK, stands as the eighth
row under «Лицензии», and `FontLicenceTest` reads the typeface's own `name` table so that
what is claimed and what lies beside it cannot drift apart.

**PR #50 is merged**, five commits; it needed no migration — the model did not change and the
head stayed `0013`. The first two commits are the translation-correction mode across all of
the app's text (see "The correction mode knows about all the text" in `HANDOVER.md`'s
section 6 and the new
section of `docs/design.md`). The other three are **an audit of the whole project by nine
subagents, split by area**: the API, the bot, `services` + `schedule` + `models`, the
providers + config + migrations, `:core:model` + `:core:data`, the design system + the
widget, `:app`, the correction mode itself, and separately the build, CI, the scripts and
the integrity of the test suite.

Thirty-one findings, every one verified by hand before it was fixed; each closed by a test
that fails on the code without it. Tests: 1362 → 1391 on the server, 578 → 605 on Android.
The most serious, one sentence each:

* five of the bot's renderers and the evening digest went past Telegram's 4096 characters —
  the message is refused whole, and `/today` (a plain `answer`) replied with nothing;
* an empty bell schedule could be made a class's default: `/bundle` handed back zero
  lessons, `/now` said «выходной» on a Monday, and the timetable lay untouched throughout;
* renaming a subject onto a name that exists only in the homework failed with a 500 and lost
  the rename entirely;
* shortening the bells silently took every lesson above the new ceiling off the timetable;
* a `401` on `/bundle` never reached `onTokenRejected` — a `Response<T>` in Retrofit does not
  throw — and a revoked device kept a class and a year of somebody else's data;
* a `304` against an empty cache answered "success" for ever: the app stayed empty;
* a duplicated session cookie dropped the whole diary into a 500 on every call;
* `POST /diary/login` was an unlimited password oracle against somebody else's service;
* a release tag could publish an APK signed with the debug key — the gate checked one secret
  of four;
* `seed_demo` wrote to wherever `DATABASE_URL` pointed, saying nothing about it.

**Three tests asserted the defect as correct behaviour** and were replaced. The full list of
findings and what was done with each is in the bodies of commits `5ec62a6`, `afba3c5`,
`b8d8deb` and `3997b29`.

What is still open:

1. **The external cron is not set up.** Until it is, the digests go out whenever GitHub
   deigns to run the schedule — measured at 6.7 times a day instead of 288. The bot's promise
   that they arrive "within about five minutes" is untrue until then. What exactly to set up
   is in `docs/deploy.md`, "The clock".
2. **The production Neon endpoint's host and the project id stayed in the history.** They are
   out of the working tree, but the repository is public and that does not change the
   history. The owner changed the role's password and updated `DATABASE_URL` in Vercel, so
   the address in the history is no longer enough on its own. **The variable is set for
   Production only:** Preview fails with `ModuleNotFoundError: No module named 'aiosqlite'` —
   which is the refusal at the door, just from before it learned to name itself. Either set
   it for Preview too, or do not look at preview deployments.

If you are an agent: `CLAUDE.md` first (the project's rules), then this file (what is already
done and what is left), and the agent configuration is in `.claude/` (see "The
agent configuration lives in `.claude/`", in «Moved out of section 6» below). Treat
everything below as verified fact as of the
date above, but **re-check the branches and CI before your first action** — they live their
own lives, and this file goes stale the moment it stops being updated.

---

## 1. In one paragraph

**There are exactly two branches, `main` and `dev`,** and after PR #43 they met. Everything
that had piled up in `dev` is now in `main`: the former working branch, five dependabot
branches — cryptography, asyncpg, AGP, the androidx group and the Gradle wrapper — and eight
substantive commits on top. The six original branches are deleted and their pull requests
(#35, #36, #38, #39, #41, #42) are closed with the status **Closed rather than Merged**:
GitHub counts a pull request as merged only when its commits reached its own base, and the
base for all six was `main`. The code was not lost: it arrived through #43.

On top of that, ten substantive commits landed in `dev`:

* `8ec2e31` — a phone holds several classes at once and switches between them;
* `569bab8` — six defects that four audits found in `8ec2e31`. The first is serious: a `401`
  on one class threw the device out of **all** of them;
* `ce02348` — corrections laid over the diary, with an undo, and revision `0009`;
* `c6ba66c` — fifteen findings from two audits of `ce02348`;
* `59c7a77` — the class's join mode, the personal connect codes, revisions `0010` and `0011`,
  and seven findings from one more audit;
* `98c8018` — the database brought up to `0011` through the Neon connector, **before** the
  merge;
* `70b9dcb` — a `429` on the code screen says how long to wait rather than "HTTP 429";
* `ab488ad` — twenty-one findings from three audits: Android, the bot and the documentation;
* `8aa4ecd` — three of the app's screens are pressed in the build (Robolectric in `:app`);
* `bf74233` — «🗓 Четверти» crashed in production on every press; fixed;
* `a58d2be` — the "does the code reach for an attribute that does not exist" check across the
  whole server; `rows_affected`; thirteen tests on the flows in `content.py`;
* `33deca3` — the rest of the bot's cards are drawn in tests, and eight of them turned out to
  be broken;
* `a9be1c4` — every drawn row has a button, the alert is cut at Telegram's ceiling, a dead
  renderer is deleted;
* `6a1dded` — a forged press gets a refusal rather than an endless spinner;
* `f3839c8` — a date that is not in the calendar is rejected rather than crashing the handler;
* `c2038e4` — an event's kind and a lesson's number are checked where they are picked;
* `1d84d89` — a far-away date answers 422 rather than 500, and `PATCH /tasks` does not put
  NULL into a NOT NULL;
* `ae8e3b8` — the countdown and the quarter speak the phone's language; the translation guard
  is extended from one module to all four;
* `8cba40b` — seven findings in the adapters and the plumbing: the diary no longer loses a
  lesson's time or an only child;
* `94ea9b5` — a bell schedule is read by its numbers rather than by its row count; four
  findings in the shared rules;
* `4f5471d` — the template stopped expanding all summer; a substitution and a pasted day
  check the bell; one assignment per subject per day; revisions `0012` and `0013`;
* `3a592c9` — the diary sign-in page stopped blaming the password; `httpx` pinned; the
  turnstile, a token made of spaces, a rolled-back transaction in `current_revision`;
* `69bf4ba` — one link, one sign-in; `/bundle` does not fail after losing the race to seed
  the terms; the subjects screen does not throw away its own link.

The fourth pass (four subagents over four non-overlapping zones, every finding re-checked
here by reverting the fix rather than taken on trust):

* `ea3afc8` — "N skipped, no bell" counts rows rather than numbers;
* `24b4841` — the diary notices a changed response shape instead of an empty week;
* `7712dc7` — `scripts.init_db` stamps `alembic_version`; `requirements.txt` is kept level
  with `pyproject.toml` by tests rather than by attentiveness;
* `8bec2ff` — the selected class survived the sweeping of abandoned dialogues;
* `0c99993` — revoked access takes the class's subscriptions with it;
* `8995fa6` — the role in the menu, the time of the first digest, the length of the homework
  digest;
* `38e8aec` — a day cannot be hung on a bell schedule with no rows;
* `bf2338d` — signing into the diary with no `DIARY_SECRET` answers 503 rather than 500;
* `591b3a4` — «Выйти» from the diary leaves no second live session behind;
* `7c99652` — every notification has its own press target; the widget does not hide the room
  for the sake of a teacher who is not there;
* `cc3935e` — deleting a lesson does not shift its neighbour onto a number with no bell; the
  "collect from the timetable" counter stopped counting other classes' rows as its own.

The fifth pass — what the fourth named but did not do:

* `a47d58c` — on a failed read the widget does not push you to "enter a class code"; the one
  unverifiable minute setting is brought into a range;
* `1676915` — the webhook checks the secret before parsing the body, and the sign-in form's
  body ceiling is measured on the way rather than after everything is already in memory;
* `a0fe48b` — one calendar link per class (a conditional `UPDATE` and a read back), and the
  digest assembled inside a savepoint, so that one failing class does not take the whole tick
  down on Postgres;
* `060f385` — cancelling a lesson that is not in that day is rejected: it used to go into the
  log and out to every subscriber, and be drawn nowhere.

The sixth pass — both of the owner's decisions taken and done:

* `f0ba014` — a date outside the school year reads as `DayOff(HOLIDAY)` rather than "no
  data": in summer the widget says «Каникулы» and shows the homework for 1 September instead
  of asking to be pulled down for something that was never coming. A date **inside** the year
  with an empty cache stayed `NoData` — there, pulling down is exactly what helps;
* `5b10815` — the client sends `If-None-Match`. The tag sits in DataStore under the request's
  signature (class, `start`, `days`), so 1 September and a change of class simply stop
  matching and the next sync asks for the whole window. A `304` does not write to Room and
  does **not** wake the widget, but it does move "updated N ago": that line is about the
  check rather than about the data.

**Section 3.1 was closed entirely when this was written.** One requested item has been
added since and is open: scrolling the calendar by years, which is a decision rather than
work — see «Moved out of section 7», below, where it is made.

The block below is **the state on the day this section was written**, kept because the
migration order it records is the thing worth reading twice. It is not today's: the
branches, the open pull request and the two test counts have all moved since, and the
paragraph at the very top of `HANDOVER.md` is the one that is kept current.

```
As of PR #51 — not current; see the top of HANDOVER.md
Merged:  PR #43, PR #44, PR #45 (six passes, 38 commits, merge 26ad184),
         then PR #47, #48, #49 and #50 — main at 22399e9
Open:    PR #51 (dev → main) — the agent configuration, and this translation
Branches: main and dev; dev runs from 22399e9, that is, from the merge of #50
Gates:   ruff clean, mypy clean, 1391 server tests, 605 Android, both assembles
Database: production at 0013, which is the head. 0010–0012 were applied through
         the Neon connector BEFORE the merge, 0013 (a UNIQUE) AFTER, as its
         shape requires. No separate database action is outstanding
```

**A merge to `main` is a deploy.** Vercel builds `main` by itself. The order was mixed this
time, and deliberately so: `0010`–`0012` went into the database in advance, so the window in
which the code knows a column the database does not have never opened for a second, while
`0013` — a constraint that the **old** code breaks against — went on immediately after the
merge. Between them `services/homework.py` behaved exactly as production did before it. One
request checks that it all lines up:

```bash
curl -s https://<project>.vercel.app/api/v1/warmup   # {"status":"ok","schema":"0013"}
```

A `"degraded"` here would mean the deploy had not arrived; before `0013` was applied, the
same request honestly called the database behind, because `EXPECTED_REVISION` was already
`0013`. The head is `0017` today — see the top of `HANDOVER.md` — and the same request
reads it the other way round while a revision waits for its merge: the database is *ahead* of the
code, and `/warmup` says so in as many words, «База впереди кода…».

**The five dependabot pull requests can now be closed without regret** — their bumps arrived
in `main` together with `dev`. If it managed to recreate them before the merge, they will
turn empty by themselves.

*«How to continue», the last part of this section, stayed in `HANDOVER.md`, at the end of
section 8.*

---

## 2. What has been done

Bottom up. The details of each are in its commit body and in the description of PR #43; this
is only so that you do not have to go looking.

| Commit | What it did |
| --- | --- |
| `b7c82d1` | The bottom fade starts where Essentials' does (130 dp) |
| `aacf886` | Three defects found by comparing against Essentials: `CrashReporter`, `AppLocale`, `derivedStateOf` |
| `478861e` | The timetable's horizon is a school year, not a month from Monday |
| `cf01b96` | A class by its number and letter; quarters and half-years; revision `0008` |
| `d2d8d23` | `CLAUDE.md`: migrations are applied through the Neon connector |
| `9b7b907` | The schools registry behind `providers/dadata/`, searchable in the bot and the app |
| `af20180` | A `401` on a class token drops the session and the cache |
| `fc9989f` | The subject dictionary and the timetable are one list |
| `92518c5` | Twelve defects from two audits of fresh code |
| `bd4ce41` | Week parity, the calendar's UIDs, the two alarm chains |
| `ef6e530` | One tick per digest; a shortened day with no bells is refused |
| `c35ebd3` | CI: `setup-android` pinned to `v4.0.1` + `packages: platform-tools` |
| `236b259` | Quoting in the timetable export; a lesson with no bell is not written |
| `e5cc939` | `pyproject.toml` level with `requirements.txt` after the pip bumps |
| `bfa1689` | What compose-bom 2026.09.00 did to the intercepting layer |
| `e55ea2f` | This file, on `dev` rather than on one working branch |
| `a1bbeb5` | This file, brought to the facts: six branches closed, one live pull request |
| `8ec2e31` | Several classes on one phone, and switching between them |
| `569bab8` | Six defects from the audit of `8ec2e31`; a `401` drops one class, not all |
| `ce02348` | Corrections over the diary, with an undo; revision `0009` |
| `c6ba66c` | Fifteen findings from two audits of `ce02348` |
| `59c7a77` | The class's join mode and the personal codes; revisions `0010` and `0011` |
| `98c8018` | The database brought up to `0011` |
| `70b9dcb` | The `429` on the code screen, in minutes rather than "HTTP 429 Too Many Requests" |
| `8aa4ecd` | Three of the app's screens are pressed in the build: Robolectric in `:app` |
| `bf74233` | «🗓 Четверти» crashed in production on every press; the rendering is covered |
| `a58d2be` | The "attribute that does not exist" check across the whole server; `rows_affected` |
| `33deca3` | The bot's cards drawn in tests; eight turned out to be broken |
| `a9be1c4` | Every row of a list is reachable by a button; the alert is cut at 200 |
| `6a1dded` | A forged press gets a refusal; the order of memberships is fixed |
| `f3839c8` | A day offset out of callback data does not overflow the date |
| `c2038e4` | An event's kind and a lesson's number are checked where they are picked |
| `1d84d89` | 422 instead of 500 on a far-away date; NULL into a NOT NULL refused |
| `ae8e3b8` | The countdown and the quarter localised; the translation guard across all modules |
| `8cba40b` | Seven findings in the providers, the config, the FSM and the database URL parsing |
| `94ea9b5` | Bells by number; a slot does not double; a quarter on the diary's clock |
| `4f5471d` | A summer with no lessons; the bell under a substitution and a paste; revisions `0012`/`0013` |
| `3a592c9` | The diary sign-in does not blame the password; `httpx` with an upper bound |
| `69bf4ba` | Two races closed with a conditional UPDATE and a savepoint |
| `ea3afc8` | The import counts dropped rows rather than their numbers |
| `24b4841` | The diary notices a changed response shape instead of answering with an empty week |
| `7712dc7` | The revision stamp after `init_db`; the `requirements.txt` mirror under test |
| `8bec2ff` | The selected class is not swept up along with the dialogues |
| `0c99993` | Revoked access takes the class's subscriptions with it |
| `8995fa6` | The role in the menu, the time of the first digest, the length of the homework digest |
| `38e8aec` | A day is not hung on a bell schedule with no rows |
| `bf2338d` | Signing into the diary with no key is a 503, not a 500 |
| `591b3a4` | «Выйти» from the diary leaves no second session |
| `7c99652` | Each notification has its own press target; the room in the widget |
| `cc3935e` | Deleting a lesson does not shift its neighbour onto a number with no bell |

**There were thirteen audits on this branch.** Four of the early work (sixteen findings),
four of `8ec2e31` (six), two of `ce02348` (fifteen) and one of `59c7a77` (seven); three
covering Android, the bot and the documentation (`ab488ad`), and the last two, which drew the
bot's cards and found nine defects (`bf74233`, `33deca3`). The heaviest of the lot: week
parity was computed from the ISO week number, which does not alternate in a 53-week year — so
from January 2027 the whole denominator of the **current** school year slid by a week,
simultaneously in the API, the widget, the digests and the calendar.

**Migrations:** the last revision written is `0017`, and production is at `0017`.
`0007`–`0012` were applied **before** their merge through the Neon connector, `0013` after it
(it adds a `UNIQUE`, and a constraint migrates in the opposite direction from a column), and
`0014` before it again. `0015`, `0016` and `0017`, all written on #140, went on before #140's
merge, in one transaction. `0017` rewrites a key, which on a database holding rows goes on
after the merge; production held none. «Schema» in #140's batch section, above, has
what the database said. What each earlier revision did is in `CLAUDE.md` and in «Moved out of
section 7», item 1, below.

---

## 3. What has NOT been done

### 3.1. The features that were requested — all of them are done

**No requested work is left untaken.** The one item that was open here — scrolling the
calendar by years — was a decision rather than work, the owner made it on 21 September
2026 (the windowed sync, not the picker bound to the synced year), and it is done. The
section is kept struck through rather than deleted: it shows what exactly was asked for
and what it turned out to be.

**One request has come in since, and it is on #140.** On 25 September the owner asked for a
way in through the family's own school's diary, with the password never reaching our server
(#141). It is built — the first run, the diary-only home, the legal line, the catalog and the
directory — and closes when #140 merges; what nobody has verified about it is in
`HANDOVER.md`'s section 5.

~~1. **A pupil choosing their own class.**~~ Done in `8ec2e31`. The phone keeps a list of
   memberships, shows one of them and switches instantly; the cache is split by class, so
   switching works with no network too. What exactly is unverified is in `HANDOVER.md`'s
   section 5.
~~2. **Corrections over dnevnik2's data, with a reset.**~~ Done in `ce02348`. Pressing a
   lesson or an assignment opens a window where the fields can be rewritten; under each it
   says what the diary actually holds. Nothing goes upstream, marks and the turnstile cannot
   be corrected, and the bot does not show corrections (`HANDOVER.md`'s
   section 6).
~~3. **Two modes on invitation, and a reversible switch between them.**~~ The statement was
   clarified with the owner: this is the **class's join mode**. Done — `join_mode` on a
   class, `open` or `invite`; in `invite` the class code lets nobody in and a phone joins
   with a personal one-time code from the bot. The switch is reversible and disconnects not
   one already-connected phone. The details are in `HANDOVER.md`'s section 6,
   "Who lets a phone in".

### 3.2. What does not exist at all (long-standing gaps, not regressions)

The same as the "What does not exist at all" section of `README.md`:

- Attachments to homework: the `attachment_url` field is in the schema, there is no upload.
- A link between a class and a registry record: only the school's name is stored, so a rename
  in the company register passes the class unnoticed.
- The widget stays on the system font: Glance passes `fontFamily` as the name of a system
  family rather than as a resource.

And two that #140 left out on purpose, which are issues rather than lines in `README.md`'s
list:

- A phone that reads only its diary gets nothing from it in the widget, «Сегодня»,
  «Календарь» or the alerts (#142).
- A diary session opened on the phone is invisible to the bot (#143).

### 3.3. The typeface's licence — closed, and not the way this said

**`google_sans_flex.ttf` is under SIL Open Font License 1.1**, Copyright 2015 Google LLC. The
typeface declares that itself, in its `name` table, records 13 and 14. This section and the
comment in `theme/Type.kt` said "MIT, from Essentials" and concluded that the typeface was
non-free and had to be removed before publication; neither held up once the file was finally
opened and read.

`FontLicenceTest` in `:core:designsystem` holds this: it parses the `name` table of every
font in the tree and requires a notice under `assets/licenses/` with the same copyright and
the same licence, and that it be the text rather than a link. The link between the file and
the notice used to rest on nothing — move one and the build would stay green.

There is nothing to remove. What was done is what the licence actually requires: the OFL text
is placed next to the font in `assets/licenses/` — so it travels inside the APK, as "a copy
of the licence accompanies a copy of the font" — the licence is named in the app on the
«Лицензии» sheet, and neither the comment nor `docs/design.md` asserts something untrue any
more. No Reserved Font Name is declared, the file is not modified, and the "Google Sans"
trademark stays a trademark: bundling is allowed, naming a product after it is not.

---

## 4. Open defects: none that #140 does not fix, and one fix that waits for a phone

**The defects open as this is written are the ones #140 fixes.** #136–#138 and #145–#160 are
all fixed on its branch and meant to close with its merge — the table is in #140's batch
section, above. The exception is **#156**: crash reports are now excluded
from every backup path in the rule files and a test reads both, but whether a phone's backup
really leaves them out takes a phone and `bmgr`, so the issue stays open, `needs:device`.
Everything below is the record from before the tracker, and it still holds.

All sixteen findings of the first four audits are closed, as are all six findings of the four
audits of `8ec2e31` (`569bab8`), the fifteen of `ce02348` (`c6ba66c`), the seven of `59c7a77`
and every finding of the last three audits — Android, the bot and the documentation. And five
of the six defects `docs/design.md` carried under "known and not yet fixed". The sixth — the
screenshot on the main thread — turned out not to be a defect but a platform limitation
(`View.draw` is obliged to run on the UI thread) and was rewritten into "Limitations".

**Do not file these again as bugs.** If a new session's audit names something from the list
below again, check the code first for whether it is already closed:

- week parity from the ISO number → now counted from the start of the school year;
- positional UIDs in the calendar → now a row's identifier;
- `setWindow` in the widget's alarms → now `setAndAllowWhileIdle`;
- `SchoolAlerts.fire` with unprotected publishing → every publication in a `runCatching`;
- `mark_sent` after the selection → now `claim`, a conditional `UPDATE`;
- `MAX_INDEX = 20` as a day's ceiling → now a ceiling from the class's bell count;
- the timetable export without escaping commas → quoting, plus the last field taking the
  remainder;
- `LARGE` hid the homework → the `LARGE_TALL` threshold lowered from 400 to 300 dp;
- `OverlayLayerTest` "failing" on the intercepting layer → **not a defect**: the test was
  rewritten for compose-bom 2026.09.00, which changed Compose's behaviour. It was red exactly
  once, at the merge; see `HANDOVER.md`'s section 6.

The six multi-class findings closed in `569bab8` — do not file those again either:

- `onTokenRejected` called `signOut` → now `leaveActive`, and a `401` on one class drops only
  that one;
- the membership list was decoded as a whole → now per entry, so one broken row does not take
  the rest with it;
- `syncNow` with `KEEP` swallowed the sync after a switch → the switch now uses
  `APPEND_OR_REPLACE`;
- leaving a class that was **not** on screen cleared the timetable fingerprint → now only
  when the active class actually changed;
- a notification from the previous class stayed in the shade → switching removes it;
- an in-flight sync resurrected rows of a class that had been left → `retainOnly` sweeps them
  at the start of every sync.

The findings of the last three audits are closed too, and these are the ones easiest to find
a second time:

- an enum's `server_default` written through `.value` → now `.name`; the column holds `OPEN`,
  and three tests check it (`HANDOVER.md`'s section 6);
- `burn` assigned an attribute → now a conditional `UPDATE`, and `/join` burns the code
  before it issues a token;
- the mode button was a toggle → it now carries the mode it wants;
- joining with a personal code was not written to the log → `device.link` is now written in
  `/join`;
- revoking a member did not kill their unissued codes → now `drop_for`;
- `session.refresh` after a swallowed rollback stood outside the `try` and could replace a
  `401` with `X-Diary-Reauth` → now `_refresh_quietly`, and the same in `api/deps.py`;
- `mint` deleted spent codes along with live ones → now live ones only;
- `_is_iso_date` accepted `20260915` and `2026-W38-1` → now `YYYY-MM-DD` only;
- the `429` on the code screen was drawn as "HTTP 429 Too Many Requests" → now a Russian
  sentence with the number of minutes from `Retry-After`;
- `join_error_generic` became unreachable and an English sentence went out in its place →
  `JoinError.of` reads the classified refusal rather than the raw one;
- a row with no `target` was pressable and led to a `422` → now `correctable`;
- the correction window could stay over the sign-in form → `applyFailure` closes it together
  with any request for a password;
- four comments asserted things the code does not do → rewritten to the facts.

And nine came not from an audit but from the bot's cards finally being **drawn in a test**.
The first came from production: the owner pressed «🗓 Четверти» and got an error dialog.

- `_terms_card` printed `term.days`, and `Term` has no such attribute: `days` belonged to
  `TermView` — "a flattened copy of a term for a renderer with no session" — which **no code
  path ever created**. The line was written against a type that never reaches it, and the
  only way to find out was to press the button. `days` moved onto the model, the dead twin
  was deleted, and the rendering is covered by tests.

The other eight are from `33deca3`, and two of them took the whole screen:

- **the diary escaped nothing** that the external service sent: the subject, the room, the
  teacher, the topic, the assignment's text. Telegram refuses **the whole message** on one
  angle bracket, so «реши § 4 при a<b» left a parent with no timetable at all;
- **the editor did not escape a subject's name**, while the paste grammar accepts «Алгебра
  <7>» whole — one bracket, and the editor does not draw the day it is editing;
- a slot's card showed its own tags to a viewer: `answerCallbackQuery` has no parse mode →
  `editor_render.as_alert`;
- `plural` prints the number itself, and three places printed it again («перемена · 10 10
  минут»). One of the three **had a test**, and it passed: «10 минут» is a substring of
  «10 10 минут»;
- the import preview put the line about the bells under its own footer, so a paste of nothing
  but bells read as "not one day recognised" above a button that was about to replace those
  bells;
- the import's result counted what was parsed rather than what was written, and contradicted
  itself on adjacent lines;
- `render_bells` silently lost the tail of the list past `LIST_MAX`;
- `_next_day_line` indexed an empty list;
- three list pages out of four drew more rows than there were buttons beneath them: forty
  subjects over thirty ✏️, twenty bell schedules over ten, twenty phones over fifteen. The
  tail was visible, unreachable and unexplained; «Особые дни» agreed with itself by accident —
  both sides said 20. Each page now has one number for both
  (`manage_render.SUBJECTS_MAX`, `BELLS_MAX`, `DEVICES_MAX`, `LIST_MAX`), and
  `test_no_list_page_draws_a_row_the_keyboard_cannot_reach` checks it: it asks the keyboard,
  by row id, which of the drawn rows it carries;
- the alert from a lesson's card measured 284 characters on a doubled lesson —
  `answerCallbackQuery` returns 400 past 200, that is, an endless spinner;
- `diary_render.student_line` was called by nobody: a dead renderer of the same shape as the
  one that crashed «🗓 Четверти». Deleted.

**The second pass over defects** (four agents over non-overlapping areas plus a slice of my
own; every finding has a test that fails with a real error if the fix is removed):

- **two role-picking screens caught one press.** The invite-by-number handler stood on
  `RolePick.filter()` — on *any* role press while its state was live. An admin who had
  started "invite by number" and then pressed a role on an older «Новая роль» card created a
  **phone invitation** and got a success message about a number rather than about a person;
- three bare conversions from callback data in `access.py` (`int(target)`, `int(value)`,
  `Role(role)`) — the one file of the bot the check that closed this in `manage.py` never
  reached. A bare `int()` does not refuse a press, it **escapes the handler**:
  `callback.answer()` is never called and the button spins until Telegram gives up;
- `timedelta(days=…)` from callback data in three paging screens (day, week, diary) — an
  `OverflowError` rather than a far-away day;
- an event's kind and a lesson's number in `content.py` were stored raw and turned into an
  `EventKind` / an `int` three questions later — exactly what the comment a line above in the
  same file warns about;
- the order of memberships was undefined while three places read it as meaningful, including
  **the order of the «🔀 Сменить класс» buttons**;
- `GET /homework?from=9999-12-31` answered 500 (the window arithmetic ran before the bounds
  check); the same in the diary's `_range`; `PATCH /tasks` with `{"title": null}` put NULL
  into a NOT NULL column;
- the diary lost **a lesson's time** when the upstream answers in ISO, and **a whole child**
  when the first `educations` entry is unreadable; a failed sign-in was reported to the phone
  as "the session expired", so the person retyped their password endlessly;
- «МБОУ "СОШ № 197"» was drawn as «МБОУ "Сош № 197"»; a typo in `TIMEZONE` crashed `/start`;
  `state.clear()` wrote an empty string to the database (113 such places in the bot);
  `describe()` leaked the tail of a password containing an `@`;
- on the phone: the countdown — the largest digits on the home screen — was Russian under an
  English caption, the calendar's heading read «October 2026 · 1 четверть», and a `401` in
  the diary **crashed the app** if the write to disk failed.
- **the lesson ceiling was counted from the number of bells rather than from their numbers.**
  The paste grammar allows a gap, and a class with bells at 1, 2, 4 got both errors at once:
  «4. Химия» was rejected with the words "there is no such bell" — about a bell from the same
  paste — while the editor would have written a third lesson the class does not ring;
- **a timetable slot could get a second row shadowing the first.** `uq_timetable_cell` does
  not forbid "every week" and "numerator" on one lesson, both pass the parity filter, and
  `_load` selects with no `ORDER BY` — the database decided what the phone would draw, and
  the answer could differ between two reads;
- **a task's reminder was claimed by an attribute rather than by the database.** The digests
  obey the rule in the module's docstring, the tasks did not, and two overlapping ticks sent
  «⏰ Напоминание» twice;
- the diary's "current quarter" was read on the server's clock rather than the diary's: on
  the evening of a quarter's first day the subjects screen arrived empty.

**Not a finding but an honest caveat.** The order of memberships has no test that fails
before the fix: the tests run on SQLite, which returns insertion order both with and without
an `ORDER BY`. The test left there is a guard, not a reproduction.

**The third pass — what the owner named, item by item** (`4f5471d`, `3a592c9`):

- **the template expanded in June, July and August.** `SCHOOL_YEAR_END_MONTH` is 5 and the
  comment beside it says the template must not repeat from June — and `_resolve_day` never
  read that constant. A summer weekday arrived full on the phone, in the widget, in the
  calendar feed and in the morning digest, whose **own** rule about staying silent on an
  empty day could never fire: the day was not empty;
- **a substitution could be written onto a number with no bell** — it went into the log and
  into a «🔁 Замена … урок №8» notification, and was drawn by nobody. The check is now in both
  shells and **against that day's bells** (`rung_indexes_on`), because a shortened day rings
  shorter than an ordinary one;
- **the bot's single-day paste went round `apply_timetable`** — the one entrance into the
  template without all of its checking. Eight lessons into a class that rings seven gave
  "lessons saved — 8" and a list of eight;
- **two people saving one assignment at the same time got two.** Both shells promised "one
  assignment per subject per day" in their own docstrings; it is now one
  `services/homework.py`;
- **the diary sign-in page blamed the password for any of somebody else's errors** — a person
  retyped a correct password until they gave up;
- `httpx` had no upper bound while depending on a deprecated capability; the turnstile read
  an unrecognised direction as "exit"; a token made of spaces looked like an exhausted quota;
  `current_revision` left the Postgres transaction aborted.

- **two read-then-write races.** `diary_link.claim` read the ticket, checked it in Python and
  then assigned `used_at`: two simultaneous sign-ins got two diary sessions for one account.
  And `GET /api/v1/bundle` seeds the terms for a new class — while every phone in the class
  polls it on one timer, so "both found the year unseeded" is the ordinary case, and on
  Postgres the second got an `IntegrityError`, that is, **a 500 on a read**;
- `GET /api/v1/manage/subjects` linked lessons to the dictionary and **committed only if it
  had created something**: for a class with a full dictionary and unlinked lessons the
  UPDATEs ran and were thrown away on every read. It was only cured by `/bundle` committing
  unconditionally.

**Where I disagreed with an agent.** It proposed handing the sign-in ticket back on an
"incomprehensible answer" from the diary too. We cannot tell a captcha from a wrong password:
a Yii form answers a wrong password with the same "200 with some HTML". Handing the ticket
back on such an answer would make the link an unlimited oracle for guessing a password from
our address — precisely what spending the ticket in advance is for. The hand-back is narrowed
to "the diary did not answer at all"; the message stopped blaming the password in both cases,
and that was the defect.

**The three the first real build found** (#79) are closed too, and are worth knowing about
because none of them is the kind an audit finds by reading: a `LazyColumn` key that was
never interpolated, a fixed-height fade inside a view whose height is whatever is left, and
`cameraDistance` multiplied by the density. All three are measurements. All three passed
every test that asked whether the screen was *built*, and all three fail the one that asks
whether its rows are **displayed**. If an agent proposes any of them again, check
`DayRibbonView.kt` first.

**And the six from the build after it** (#80), which are the same family one step wider —
every one is a layout or a default that nothing in the code reads as wrong:

- a marquee left on `MarqueeDefaults.Iterations`, so a title stops scrolling after three
  passes and sits clipped — per composition, so two rows of one list disagree;
- a screen title sharing a `Row` with four controls under `weight(1f)`, which is the
  correct way to share a row and the wrong amount of room;
- a button that appears and disappears without its slot being kept, so everything beside it
  moves 48 dp between two presses;
- a container radius picked as a token rather than derived from what is inside it;
- an item that pads itself inside a list that already pads every item;
- `retention-days:` asking for more than the repository allows, which is silently reduced.

The last one is not an Android defect and is listed with them on purpose: it is the same
shape. **A number written next to the thing that overrides it is a wish, not a setting**,
and three documents had been quoting the wish for months.

**And one from #81, which is the family's sharpest member**: a test that asserted how its
own build was configured. `AboutCardTest` read `BuildProvenance.current()` and asserted the
badge that a build told nothing about itself draws — so it passed under `ci.yml`, which
sets no build properties, and failed under `apk.yml`, which sets them all. Green on every
pull request; red only in the workflow whose job is to produce an APK. **A test that reads
a global is a test of the environment**, and the environment a test runs in is not the one
the code ships in.

---

## Moved out of section 5 on 27 September 2026

Two bullets of `HANDOVER.md`'s «What nobody has verified» that stopped being true: the frame
after a drag, which #180 and #85 closed, and the warmup request, which was read against
production on 26 September 2026.

- **There was a window of a frame or two after the drag, and it was written here as
  inherent. It was not (#180):** between the drag ending and the preferences answering, the
  pager's index still names the old order, and the bar read its selection from that index —
  so the selected circle hopped for a frame. It reads the tab being kept on now. The
  other one — a frame of the pre-drag order at the moment the mode closes — was written down
  here as deliberate and is closed by #85.
- **`/api/v1/warmup` was read on 26 September 2026** through the Vercel connector, which
  carries the owner's access — `"schema":"0017"`; see the opening. What follows was true
  until then. The deployments are behind Vercel's Deployment
  Protection and answer a redirect to a login page, so no `curl` from here can settle
  whether the schema — `0017` once #140 has deployed — and the code that needs it
  met. It needs the owner's browser or a bypass
  token; it has been outstanding since #61 and it was in section 7 for that reason —
  «Moved out of section 7», below, since it was read.

## Moved out of section 6 on 27 September 2026

What `HANDOVER.md`'s «What you need to know so as not to break things» carried until then
and no longer needs: a paragraph about an APK artifact that later builds replaced; eleven
subsections retelling, in older words, rules `CLAUDE.md` carries; one describing `.claude/`,
which `.claude/README.md` describes; and two narrating batches that are done. Where one of
them disagrees with `CLAUDE.md` — the school year ends when the class's own terms say so,
not on a date, and a lesson's ceiling is the set of bell numbers, not their count —
`CLAUDE.md` is the later word.

The APK's "Run workflow" takes `main` by default, and after the merge that is finally the
right branch. The last build sitting in the artifacts —
[run 34948610365](https://github.com/lumenpearson/lessons/actions/runs/34948610365), the
`lessons-apk` artifact — was made from the former working branch, that is, **without** AGP
9.4.0, Gradle 9.7.1, the new compose-bom and everything described in this file. Build it
again: that combination has gone through on the runner many times, but nobody has held an
APK with it in their hands.

### Everything that came from outside is escaped before it is sent

The bot sends HTML, and on one angle bracket Telegram refuses **the whole message** rather
than spoiling a line. So an unescaped string does not produce a broken layout, it produces
**a blank screen and not one error anybody will see**.

What comes from outside is: everything from the Petersburg diary (subject, room, teacher,
topic, homework), everything typed into the bot and pasted into the paste grammar (a subject
really can be called «Алгебра <7>»), and everything from the schools registry. `render.py`
always did this; `diary_render.py` and `editor_render.py` never did, and both shipped that
way.

Two traps of the same kind next door. `plural(n, …)` **already contains the number**, so
`f"{n} {plural(n, …)}"` prints «10 10 минут» — it was in three places, and one had a test
that passed because «10 минут» is a substring. And `answerCallbackQuery` has **no parse
mode**: a card assembled for a message shows its own tags in an alert, which is what
`editor_render.as_alert` is for — it also cuts at 200 characters, because past that Telegram
answers 400 and the press answers with nothing at all.

### Callback data is whatever the client sent, and this is not caution for its own sake

A client is free to send any string as callback data. The difference between `int(x)` and
"check and refuse" is not tidiness: a bare `int()` **escapes the handler**, which means
`callback.answer()` is never called and the button spins until Telegram gives up. `manage.py`
and `tasks.py` have `_int_or_none` for this, `calendar.py` and `content.py` have
`_date_or_none`, `access.py` now has `_int_or_none` and `_role_or_none`, and `content.py` also
has `_kind_or_none` and `_index_or_none`. The rule is one: **check where the value is
picked**, not where it is finally read — otherwise it travels through three questions and
fails in front of somebody who has already typed a time and a title.

The same goes for arithmetic: `shift_days` / `shift_weeks` in `keyboards.py` build the date
and let `date` say whether it is one. `timedelta(days=999999999)` is an `OverflowError`, not
a far-away day.

### Two screens can catch one press

Both flows send a `RolePick` — inviting by number and changing a member's role — and the only
thing that tells them apart is that the first leaves `target` empty. While the invite's
filter was simply `RolePick.filter()`, it took both, because it stood higher in the file. If
you add a second screen on an existing payload, **separate the filters by a field** rather
than by registration order; `test_the_two_role_pickers_never_match_the_same_press` holds
this.

### The translation is guarded in every module that ships strings

`ResourceTranslationTest` used to read `:app` and nothing else, while there are strings in
`:core:data`, `:core:designsystem` and `:widget` too — including the countdown on the home
screen. It now finds every module with a `values/strings.xml` by itself, names the module in
every error, and a separate test holds the list itself, so that the walk cannot narrow
silently. A `<plurals>`' arguments are counted **per form**: Russian has four and English
two, and over the concatenation they can never agree (it never showed in `:app`, because
everything there is `%1$d` rather than `%d`).

Russian text hard-coded into Kotlin is not caught by this at all — those words are in neither
folder. Check it this way: `grep -rnP '"[^"]*[\x{0400}-\x{04FF}]'` over `src/main`. Today
what is left is only `@Preview`, the maintainer-facing report bodies, and the timezone list,
where that decision is recorded in the file itself.

### A constraint migrates in the opposite direction from a column

The rule "migration before the merge" is about code that knows a column the database does
not. For this chain it is right everywhere but one case: **a `UNIQUE` and a `NOT NULL` break
the old code, not the new.** Before `services/homework.py` reaches `main`, the losing side of
a race does an ordinary INSERT and gets an `IntegrityError` nobody catches — that is, a 500
where today there is a duplicate. So `0013` is applied **after** the merge, and that is
written in the revision itself; `services/homework.py` is deliberately correct without the
constraint too, so that the window between the merge and the application behaves as things do
today.

`0012` is the safe shape (eight timestamps that already hold no NULLs) and was applied the
usual way, before the merge. **The database was read before both**, and that paid off: unlike
`0011`, `0012` turned out not to be a no-op — all eight columns in production really were
nullable.

**The database's state right now:** Neon's head is `0013`, and it agrees with
`EXPECTED_REVISION`. The revision was applied as one transaction through the connector right
after PR #45 was merged, with the stamp last inside it; `homework` was empty, so its
deduplication deleted no rows, and `uq_homework_per_subject_per_day` now stands as exactly
what the model builds.

### The school year ends, and the template with it

`SCHOOL_YEAR_END_MONTH` is 5, and the comment beside it explains why the template must not
repeat from June: it "would show lessons nobody is going to". Only `school_year_bounds` read
that constant. `_resolve_day` now asks it too. A day marked by hand keeps its kind and its
note; events and homework are kept either way — it is the lessons that are out of season, not
the day.

The rule is about a **date** rather than about the quarters. A school that really does teach
in June enters those days as events.

### A lesson's ceiling is a set of numbers, not a count of them

The resolver takes a lesson's time from the bell row **with the same number** (`schedule.py`,
`period = bells.get(entry.index)`). So the question "may lesson 4 be written" is "is there a
bell 4", not "how many bells are there in total". The paste grammar allows a gap
(`parse_bells_block` refuses only on `index < 1` and on duplicates), so for a class with bells
at 1, 2, 4 a count is wrong in both directions at once. `timetable_edit.rung_indexes` answers
the right question, `can_ring` asks it, and `rings` stayed a counter because it is printed as
"there are N lessons in the bell schedule".

Every entrance is closed: a substitution (`api/edit.py`, `bot/handlers/content.py`) and the
single-day paste check the bell, the day paste goes through `apply_timetable`, deleting a
lesson closes the gap in the numbering **only** if every lesson it moves lands on a number
that rings (otherwise a class with bells at 1, 2, 4 lost its fourth lesson by shifting it
onto the third), and a «⏱ Сокращённый день» cannot be hung on a bell schedule with no rows —
neither from the API nor from the bot: such a day draws nothing at all.

**And count rows, not numbers.** `apply_timetable` returns a `TimetableImport` with (day,
number) pairs: «⚠️ Не добавлены уроки № …» names a number once — that is one thing to fix —
while "N skipped, no bell" and `rejected` in the API count the rows that were dropped,
because one number under two days (or under «чёт»/«нечёт» in one day) is two lessons.

### A list's length and its keyboard's length are one number, not two

`manage_render` declares `SUBJECTS_MAX`, `BELLS_MAX`, `DEVICES_MAX` and `LIST_MAX` (special
days), and `manage_keyboards` builds its rows **from those same ones**. While there were two
numbers, three pages of four drew rows nothing could reach, and «… и ещё N» said nothing about
them, because it counted from its own number. Do not "bring them to one value for tidiness":
the numbers differ on purpose — a bell schedule's row carries three buttons and twelve lines
of times, a subject's one of each. The rule is one: what is drawn is what can be pressed, and
`test_no_list_page_draws_a_row_the_keyboard_cannot_reach` holds it.

The pages **do not paginate** — none of them. Past the cap a row is only a number in
«… и ещё N»; for a class with forty subjects the last ten are unreachable from the bot
entirely. Raising the caps is a wall of buttons; the real fix is pagination, and nobody has
written it.

### `python -m mypy` answers one question, and that is enough

Not "type everything" but "does the code reach for an attribute the type does not have". That
is exactly what crashed «🗓 Четверти», and the check reproduces it word for word if the
property is put back. It is configured in `pyproject.toml`, where **every other code is
switched off by name, with a count and a reason** — a check whose output cannot be read is a
check nobody runs.

It is currently clean across all 78 modules. The one thing that stood between the project and
cleanliness was `Result.rowcount`: `AsyncSession.execute` is typed as returning a
`Result[Any]`, which has no such field, while DML returns a `CursorResult`, which does.
Eleven places wrote `result.rowcount or 0` and meant one thing; that is now
`db.rows_affected`, and the cast lives in one place.

**It is not in CI.** `CLAUDE.md` asks that the workflows not be edited casually, and adding a
job is the owner's decision, which nobody asked for. Run it by hand before pushing server
code.

### A renderer is written against the type it will be handed

«🗓 Четверти» crashed in production on every press, because the card read `term.days`, while
`days` belonged to `TermView` — a dataclass nobody ever constructed. Two types for one entity
is a way to write a renderer against the one that never reaches it; there is no compiler
here, and an `AttributeError` is visible only from the button.

The moral is not "add type hints" but something more specific: **if a model's "flattened copy
for the renderer" sits beside it, check that somebody creates it.** And remember where the
tests' boundary runs: `tests/test_terms.py` opens with the words "the rules, not the
rendering", and that is an honest split right up to the day nobody checks the rendering.
The terms card is now drawn by a test (`test_the_terms_card_draws`), and it asserts the
numbers rather than only that the call returned: a card with «0 дн.» is as wrong as one that
crashed.

### The ceiling on lessons in a day

Not `MAX_INDEX` but the class's bell count. A lesson with a number that has no row in the
bell schedule cannot be placed by the resolver and used to be dropped silently. On import the
ceiling is computed from what the class will ring **after** the import — a paste with its own
`== Звонки ==` block legitimately brings a ninth bell and a ninth lesson in one message.

---

### The agent configuration lives in `.claude/`

There was none at all — no settings, no agents, no skills. There is now, and it is arranged
so as not to retell `CLAUDE.md` but to describe the shape: who owns what, which checks are
real, and which commands are never run from a session.

```
.claude/settings.json   permissions, two hooks, the marketplace this project knows about
.claude/agents/         eighteen agents by area
.claude/skills/         nine procedures
.claude/commands/       /where-are-we and /pre-push
.claude/hooks/          the one hook too long to live inline
.claude/README.md       what is here and what is deliberately absent
AGENTS.md               a pointer for agents that read something other than `CLAUDE.md`
.github/copilot-instructions.md   a short file: it is read on every request
```

Eighteen agents rather than a hundred, because each file exists for a trap that has already
sprung in that area, and carries the fact that would have prevented it. An agent that retells
`CLAUDE.md` would not survive the same review that lets no comment through that retells the
line below it, and a stub agent is worse than no agent: it answers confidently from nothing.
The nine-way split in `skills/audit/SKILL.md` is the one that found thirty-one findings in a
pass; the other nine are areas that have since grown traps of their own.

Three things in `settings.json` worth knowing:

* **`deny` compares the start of the command string.** `DATABASE_URL=… .venv/bin/alembic
  upgrade head` walks past the `alembic upgrade *` rule. Those are guard rails, not a fence;
  the reason not to run it by hand is in `skills/migration/SKILL.md`.
* **There are two hooks and both only print.** On a write to any module's
  `values/strings*.xml`, the first mentions the twin in `values-en/`. The second,
  `hooks/handover-behind.sh`, runs on `Stop` and speaks only when a merge commit on `HEAD`
  **neither carried the close-out nor predates it** — a state that exists only after a pull
  request has merged and `dev` has been fast-forwarded onto it, which is exactly when the
  close-out is the work that is left. The first half of that condition is the correction:
  a close-out written inside its own pull request, which is what the rule asks for while
  that pull request is open, is landed *by* the merge and is therefore always older than
  it. Comparing timestamps alone called that missing, and did so the first time the rule
  was followed properly — on #67. A committed hook runs on the machine of everybody
  who cloned the repository, which is why both are this small and why neither can fail:
  each exits quietly on anything unexpected.
* **`extraKnownMarketplaces` registers `anthropics/skills`**, but no plugin is enabled:
  enabling one is a decision for everybody who clones the repository, not for the session
  that added the file.

**There is deliberately no `.mcp.json`.** The Neon and Vercel connections need credentials,
and secrets do not enter this repository. The Neon project is the one **named `lessons`**
(the account has two), and that is all that can safely be written down.

### Everything written about the project is English

The product speaks Russian; everything written *about* the project is English. User-facing
strings stay where they were — `values/` is Russian and is the source, `values-en/` is the
translation, and the reader picks the language in the app — and every string the bot sends is
untouched. What moved: `README.md`, all of `docs/`, this file, the community documents, the
issue and pull request templates, and every comment and docstring under `server/` and
`android/`.

Where any of those quotes a button, a menu path or an error the reader will see, it quotes it
in Russian, in guillemets, because that is what is on the screen. «🔔 Звонки» is a quotation,
not prose.

Two things about the edges of that rule:

* **The pull requests were rewritten on GitHub**, titles, descriptions and the eight
  Russian comments under #16, #22, #34, #35 and #47. Those are GitHub objects, not repository
  content: nothing in git moved, and no hash changed. The bots' comments are not ours and were
  left alone.
*The bullet that followed, about the commit history, stayed in `HANDOVER.md`'s section 6,
«Two things left in Russian on purpose».*


The rule itself is written into `CLAUDE.md`, `AGENTS.md`, `.github/copilot-instructions.md`
and the `.claude/` agents and skills that touch strings or releases. Two of them had been
missed and told the next session to write **this file** in Russian — the `handover` skill
and the `handover-keeper` agent. Both now say English, and quote the README's "Written,
never run" instead of its Russian ancestor.

### What the documents claimed, and what was actually true

A number is the part of a document that rots first, so every one of them was re-measured on
19 September 2026 rather than copied forward:

| Measured | Now |
| --- | --- |
| server tests | 1391, over 38 files |
| Android tests | 605, over 73 classes — `:core:model` 89, `:core:data` 186, `:core:designsystem` 45, `:widget` 45, `:app` 240 |
| modules under `mypy` | 79 |
| commits | 258 |
| schema head | `0013` |

What was wrong and is now right:

* `CLAUDE.md` said 1362 tests and 178 commits.
* `docs/architecture.md` gave `schedule.py` fifteen tests (it has twenty-two) and
  `:core:model` fourteen (it has eighty-nine), listed eleven of the thirty-eight server
  suites as though that were all of them, and ended with "the Android UI and the Glance
  widget have no automated coverage yet" — which stopped being true when three screens went
  under Robolectric and the size ladder got a test that walks real sizes.
* `CONTRIBUTING.md` said the same thing about screens and the widget.
* `docs/build.md` quoted 1340 tests without saying that was the count at the time of that
  measurement, so it read as the current one.

Everything else was checked and left alone: `README.md`'s "Honest status", `docs/README.md`,
the `0013` head wherever it is named, the twelve rungs, and the eight documents plus an
index. The sweep changed no code and ran no gate — there was nothing to run.

*The paragraph that followed, about five test names, stayed in `HANDOVER.md`'s section 6,
«Two things left in Russian on purpose».*


## Moved out of section 7 on 27 September 2026

What `HANDOVER.md`'s «Left to the owner» asked for and got, or recorded as already decided:
the warmup request, answered on 26 September 2026 together with the bot's `/start`, which
closed #119; the report from #79; the calendar's year scroll, decided and built in #78; the
milestones' tidy-up; items 1, 1a and 1b of its numbered list; item 5, the correction
mode's walk, which #186 made on an emulator and which closed #115; and, at the end, the
stash it asked the owner to drop, which was gone by the afternoon.

**Open `/api/v1/warmup` in a browser — it is the one thing that settles whether the schema
and the code that needs it actually met**, and it is outstanding since #61. It cannot be
closed from a session here at any effort: the deployments are behind Vercel's Deployment
Protection and answer a redirect to a login page, so this needs the owner's own browser or a
bypass token. The answer wanted once #140 has merged and deployed is
`{"status":"ok","api_version":1,"schema":"0017"}`; a
`"degraded"` naming two revisions is the honest report of a migration and a deploy that have
not met, and which way round it is, is in the `detail`.

**One of these stopped being theoretical in #79, and it is the most useful thing that has
happened to this project.** The owner installed an APK, used it, and sent back both the
symptom and the full Android bugreport. That found three defects in a screen with three
passing test suites over it, and settled in one line a question the branch could only
speculate about — whether the crash on rotation was a fourth defect. It was not.
**Every batch that changes a screen is worth an APK and five minutes of the owner's
thumb**, and the bugreport is worth more than the description, because the description
cannot contain `not-handles={}`.

**The calendar year-scroll was a decision and it has been made.** The owner chose (b), the
windowed sync, on 21 September 2026, over (a), a picker bound to the year already synced —
which would have scrolled to a year with no days in it. It is done, in #78. What is left of
it for the owner is one number: the cache keeps three school years per class, which is a
guess rather than a measurement, and nobody has watched what four costs on a real phone.

**The milestones were the newest of these, and that one is done.** Milestones 1 to 6 and 8
cover versions that are finished, and the owner has closed all seven. Three stay open on
purpose: number 9, `v0.8.0 — On-device checks, 89-region e-diary survey`, whose device work
is still to do; number 10, `v0.9.0 — NetSchool e-diary, onboarding via the school's
diary`, which #140 is on; and number 7, `Dependencies — dependabot bumps`, which takes every
future bump. The ten titles, and what each was called before the owner renamed them on
25 September, are in the table under «The milestones» in `HANDOVER.md`. The
reason a new one has to be asked for stands for next time: no tool in a session here changes
a milestone's state or creates one — `issue_write` only assigns an existing one by number —
and there is no `gh` CLI.

~~1. **Decide the fate of PR #43.**~~ Merged. The order was kept: `0010` (the join mode and
   the personal-codes table) and `0011` (two timestamps in `diary_overrides` brought to `NOT
   NULL`) were applied through the Neon connector **before** the merge. Neither destroyed
   anything: `0010` added a column with a default preserving the current behaviour, plus an
   empty table; `0011` changed nothing at all on this database — the columns were already
   `NOT NULL`, because the DDL for `0009` came from the model rather than from the revision's
   text. Verified afterwards: head `0011`, the single class reads `OPEN`, `device_invites`
   matches the model column for column, three indexes.
~~1a. **Apply `0013` after PR #45 is merged.**~~ Applied: head `0013`, the constraint in
   place, zero rows deleted (`homework` had none).
1b. **Open `/api/v1/warmup` and make sure the deploy arrived** — once #140 has merged and
   deployed that is `{"status":"ok","schema":"0017"}` — and then send the bot `/start`: the
   very first message goes through the middleware that reads a class, and that is the fastest
   check that the schema and the code agree. That is all that is left of item 1; it needs a
   live service, and since the deployments sit behind Deployment Protection it needs a browser
   or a bypass token rather than a `curl` from a session.
5. **Switch on «Настройки → Перевод → Режим исправления» and walk the screens.** What is
   being checked is what a JVM test cannot see: that the outline appears around labels rather
   than around subject names; that a long press on a settings row opens the editor rather
   than toggling the row (the gesture is read on `PointerEventPass.Initial` precisely for
   this); that pressing a sentence with a number in it — «12,4 МБ» under updates — shows the
   pattern `%1$s МБ` in the editor rather than the sum; and that inside the editor itself a
   long press does nothing.

*Later the same day the stash was gone — `git stash list` empty, no `refs/stash` in the
repository — so the request to drop it moved here too. Who dropped it is not recorded.*

**Drop the `Teleport auto-stash` when convenient** (`stash@{0}`, over `c26eace`). It holds
what the IDE generated rather than work — #187's section, «…the first instrumented tests…»,
lists it — and
nothing in a session here drops a stash it did not make.

## Moved out of section 5 on 2 October 2026

#241's session ran both on two API 37 emulators, so the bullet below became the one that
says what was seen there and what still was not. As it stood until then:

- **#201's Keystore seal and #202's https-only release have never run on a device.** The
  key is made and used through `AndroidKeystoreKeys`, which `SealedTokensTest` replaces
  with a key held in memory under the same `AesGcmTokenCipher`; the migration that seals
  an older install's plain-text tokens is tested that way too, and nobody has upgraded a
  phone that held one. Which network configuration a
  build carries was read out of both packaged APKs with aapt2, and how the platform then
  applies it is its documentation's word. The release APK has not been pointed at a
  real server.

#257's session saw the developer mode's door on an emulator, so the bullet below became the
one that says what lies past it. As it stood until then:

- **The developer mode (#237) has run nowhere but CI and has not been compiled anywhere
  else.** The gate, the network and activity records and their tests ran on the JVM here;
  everything that needs Android — the page, the reveal, the Keystore round trip, the
  connectivity, notification, alarm and widget checks, the grid, the large text, the
  stretched strings — has been seen by nobody. The GitHub permission call has not met a real
  account, and an APK built without `LESSONS_GITHUB_CLIENT_ID` cannot open the mode at all.
  It is also the first tool for most of this section: its checks run from the phone's own
  network, and its records name the leg a sign-in is stuck on.

## Moved out of section 7 on 2 October 2026

Done by the owner. On 2 October the release APK built on the owner's machine and the one the
APK workflow built from `4d792df` (run 37014696840, `versionCode` 39) were both signed
`CN=lumenpearson`, certificate SHA-256 `d72c75b0…`, read back with `apksigner`. As it stood
until then:

**Give the release keystore its passwords, on your machine and nowhere else.** The keystore
handed over during #186 is PKCS12 and came without them, so nothing was signed
with it. A local release build reads `lessons.keystore.file`, `lessons.keystore.password`,
`lessons.key.alias` and `lessons.key.password` from `~/.gradle/gradle.properties` (or the
`LESSONS_KEYSTORE_*` and `LESSONS_KEY_*` variables); `docs/build.md` has the shape. Not in a
chat, not in the repository. And before that key replaces the one CI signs with: an APK
signed by a different key does not install over the one already on a phone — #117 showed the
refusal on the emulator.

## Moved out of section 5 on 5 October 2026

#300 ran `buf breaking` against a base with a contract, locally, so the bullet below stopped
being true and section 5 carries a narrower one. As it stood until then:

- **`buf breaking` has never compared anything.** The pull request that adds the contract
  skips it with a notice, because `main` had no contract. The first pull request that
  touches `proto/` is its first run.

Later the same day production reached the Petersburg diary through the owner's Russian proxy
(«Outside the pull request, the same day», in the section on #342, in `HANDOVER.md` or, once
it has moved, here), so the bullet below lost its last sentences and `HANDOVER.md`'s section
5 carries a narrower one. As it stood until then:

- **Nobody knows whether a diary accepts a session opened on a phone when our server replays
  it.** The phone signs in from the family's own address, and `POST /api/v1/diary/session`
  then reads with that session from Frankfurt. A diary that ties a session to its address, or
  refuses foreign ones, answers that read with a refusal, and the server turns it into a
  `409`, meaning the diary refused the session from our address — by design, with no automatic
  retry. If that is what the first live session gets, the phone-registered path does not work
  for that diary and only the password routes remain. Whether «Сетевой город»'s four bootstrap
  calls fit inside Vercel's 30-second ceiling is unmeasured too. **For Петербург it is worse
  than a refusal, and it was measured on 2 October 2026 (#235):** the city's network does not
  answer Frankfurt at all, so the read never gets as far as judging the session. The server's
  connect timeout turns it into a `503` «upstream» in about six seconds — which the phone
  words as «Дневник не отвечает» — for every family, every time, until the diary traffic
  leaves from a Russian address. «Сетевой город»'s regions were not asked from Frankfurt.

Production answered Connect on 5 October, `200` in JSON and in binary, after #342's merge and
the owner's promote, so the bullet below left `HANDOVER.md`'s section 5. As it stood until then:

- **Vercel's proxy in front of Connect has been asked nothing.** The v2 contract (#297)
  writes `/api/rpc/lessons.v2.<Service>/<Method>` down, #342 serves four methods there, and
  no deployment has been asked one over Connect: a preview was asked over REST only (above).
  Whether Vercel passes a Connect request and its streaming body through is sub-project 3's
  first question, and native gRPC is off the Vercel target for a reason `docs/api.md` states.

## Moved out of section 7 on 5 October 2026

Done by the owner, in the working session of 5 October: every question of the four designs
answered with its recommendation, and #330 decided as option 3. The answers are on each
pull request and in each design's status line; the designs merged as #301 (`36b30e1`),
#306 (`5847a00`), #307 (`f7658f1`) and #308 (`fb96fa3`), and #330 is built by #333. As it
stood until then:

**Approve or change the design of serving v2 (#301), and answer its five questions.** The
draft, `docs/specs/2026-10-05-server-v2-design.md`, ends with them: the stages; a complete
host or a sidecar; where the host runs; what a missing `X-Lessons-Client` means; and browsers
and CORS. Its stage 3a plan, `docs/specs/2026-10-05-server-v2-3a-plan.md`, executes after that,
and nothing that serves v2 merges before.

**Approve or change the designs of sub-projects 4, 5 and 6, and answer their questions.** Each
gives its recommendation beside every question, and none is built before its answers.
- **#306**, `docs/specs/2026-10-05-android-decomposition-design.md`, asks three: where the
  Gradle workers cap goes; whether `SettingsViewModel` splits into collaborators or into
  view models; three pull requests or one per file.
- **#307**, `docs/specs/2026-10-05-android-transports-design.md`, asks four: whether a release
  built at 5a goes onto the family's phones, or 5b's is the first; whether a debug build may
  switch transports at run time; how to know every family phone has the new APK before v1 goes; whether the app falls
  back to v1 on a bare `503` or `404`. Its stage 5a also waits for sub-project 3's stage 3a
  to be deployed.
- **#308**, `docs/specs/2026-10-05-build-console-design.md`, asks six: whether CI runs the
  console's own tests; the Vercel CLI for previews; how the console learns whether signing is
  configured without opening the file that holds the passwords; a heavy job beside a running
  emulator; LF endings for `server/app/contract/`; whether the Environment tab may read
  `server/.env` for names only.

**Decide whether a manual `apk.yml` run signs with the real key (#330).** Today, once the
secrets are set, every run does. **Actions → APK → Run workflow** pointed at any branch puts
an APK of that branch into the public `lessons-apk` artifact, and a family's phone accepts it
as an update, because it carries the same certificate. Only the Release waits for a tag. The
issue gives three options. *Recommended: sign a manual run with the real key only from
`main`*, which keeps building an update of what `main` holds and closes a real-key build of a
branch nobody merged. The change to `apk.yml` goes through the `build-ci` agent.

Later the same day, three more. The RUVDS VPS was rented and its proxy set up, the owner
put `DIARY_PROXY_URL` into Vercel for Production, Preview and Development, and production
reached the Petersburg diary through it («Outside the pull request, the same day», in the
section on #342, in `HANDOVER.md` or, once it has moved, here). That settled both paragraphs
about #235. And stage 3a, the programme's next step, was built as #342, so `HANDOVER.md`'s
section 7 points at stage 3b instead. As they stood until then:

**A Russian egress for #235: a proxy, not a move.** Telegram is blocked from Russian data
centres since March 2026 (OONI; providers say so themselves), so the whole server cannot
move to Russia without a proxy abroad for the bot. The research on #235 recommends keeping
Vercel and sending only the diary's calls through a small Russian VPS used as an HTTPS
`CONNECT` proxy — RUVDS «Старт», 149 ₽ a month on 5 October — which never sees the
credential. **The owner chose this on 5 October, with RUVDS as the provider.** Buying the
VPS, setting its proxy up and putting its address into Vercel as `DIARY_PROXY_URL` are the
owner's; the server's half is #335 (#334), and one request through it to the diary is the
test.

**Next for the programme: stage 3a of sub-project 3, from its plan.** The owner approved all
four designs on 5 October, and they are on `main`: 3a
(`docs/specs/2026-10-05-server-v2-3a-plan.md`) is where v2 is first served, and sub-project
4's pull request A can run beside it, one heavy job at a time. The questions in
`HANDOVER.md`'s section 5 about Vercel's proxy and the second host (its section 7) are 3c's
inputs.

**Decide #235: where the Petersburg diary's traffic leaves from.** The city's network does not
answer the server in Frankfurt (`HANDOVER.md`'s section 5), so no family can use Петербург's
diary through this project until the server's diary requests leave from a Russian address.
The smallest fix is a password-protected HTTP proxy on a small Russian VPS and an optional
`DIARY_PROXY_URL` that only the diary clients use; the code is a session's work once a host
exists, and the host is the owner's to rent. Moving the whole server to Russian hosting would
also settle the 152-ФЗ question in `HANDOVER.md`'s section 7. The issue has the three options.

Answered later the same day, and so moved out in #350's close-out. Preview now has its own
variables (#118), the diary asked for a code by SMS or MAX on the real Petersburg account
(#343), and the owner connected the external cron. As they stood until then:

**Decide what the Preview environment is for, because today it is a red herring.** All
eleven of the project's variables on Vercel are scoped to **Production only**, so every
preview deployment — one per push to `dev`, which is one per pull request — dies while
importing `app.db` and answers `500` to every request. The build is green, Vercel comments
«Ready» on the pull request, and the link leads to a function that refused to start. That
refusal is `DeploymentNotConfigured` doing precisely its job: nothing is touched, no
connection is opened, no webhook is registered, and no GitHub check turns red. It cost an
export of the runtime logs to establish, which is why `docs/deploy.md` now says it in the
variables section. Two honest ways out, and **copying Production's values across is not one
of them** — that points every branch at the real database and hands a throwaway deployment
the real bot token, and Telegram gives its updates to whoever registered the webhook last.
Either give Preview its own set (a Neon branch, a second BotFather bot, its own secrets) or
turn Preview deployments off in the project's Git settings; nothing here is a web page, so
there is nothing for a preview to show. Only the owner can do either — this session can read
which keys exist per environment but must not create them.
**On 5 October 2026 this changed, and it is not known how.** The preview of #342 started and
answered `/api/v1/warmup`, so Preview now has the mandatory variables. The owner added
`DIARY_PROXY_URL` to Preview that day, but which `DATABASE_URL` and `BOT_TOKEN` Preview holds is
not known here. If they are Production's, every pull request's preview reads and writes the real
database. The code never registers the Telegram webhook itself — that is done by hand — so a
preview cannot take the bot's updates, but `RUN_BOT` must stay `false` there. Check in Vercel
which values Preview has, and decide this paragraph's question with that in view.

**Try the Petersburg account you supplied on the diary's own site, then change its
password.** On 5 October the diary answered `401` to it from an emulator, through the Russian
line and directly, and it answers a made-up account with the same 772 bytes, so only the site
can say whether the login is right («Outside the pull request, the same day», in the section
on #342). Turn the VPN off first, because the site is fenced to Russia. The password was
typed into a chat, so change it afterwards.

**The keep-alive is only as alive as the cron (#120).** «Сетевой город» sessions are held
open from `GET /api/v1/cron/tick`, so they lapse if the external cron does not tick;
`.github/workflows/reminders.yml` is the fallback, not the clock, exactly as for the digests.

## Moved out of section 5 on 6 October 2026

#359 merged and production was read («After #359's merge», in the section on #363, in
`HANDOVER.md` or, once it has moved, here): the four checks ran against production and read
`ok`, «📊 Проект»'s catalogue queries answered on Postgres, and Vercel's system variables
reached the function. So the bullet below lost three of its items, and `HANDOVER.md`'s
section 5 carries a narrower one. As it stood until then:

- **The monitoring of #359 has been seen only by its tests** until the read after its merge:
  - the four checks against production, and a real alert in the owner's chat;
  - the claim on an alert, and «📊 Проект»'s catalogue queries, on Postgres: every test ran on
    SQLite;
  - two ticks at once, which are tested in sequence only;
  - Vercel's system variables reaching the function, without which the `deploy` check stays
    ❔ and says so;
  - an event reaching Sentry, and whether the SDK sends it before a frozen instance is reaped.

Later the same evening a check failed for real, the owner got its alerts and recoveries,
and a transaction reached Sentry («After #363's merge», in the section on #366, in
`HANDOVER.md` or, once it has moved, here). So the bullet below lost two more items, and
`HANDOVER.md`'s section 5 carries a narrower one. As it stood until then:

- **The monitoring of #359 has been seen working in production, and never failing.** Its four
  checks read `ok` on the first tick, and «📊 Проект» drew on the owner's screen («After #359's
  merge», in the section on #363). Still unseen:
  - a real alert in the owner's chat, which needs a check to fail;
  - the claim on an alert on Postgres, and two ticks at once, which are tested in sequence
    only;
  - an event reaching Sentry, and whether the SDK sends it before a frozen instance is reaped.

## Moved out of section 7 on 6 October 2026

Done by the owner on 6 October, for the monitoring of #359: `SENTRY_DSN` set in Vercel for
Production, and the optional `GITHUB_READ_TOKEN` for Production, Preview and Development, both
read back by the session as keys only. Section 7 had not asked for either in a paragraph of
its own; the section on #350, here now, said the DSN had gone to the owner. And stage 3b of
sub-project 3 got its plan and its first two stages, 3b-1 (#350) and 3b-2 (#356), so
`HANDOVER.md`'s section 7 points at 3b-3 instead. As it stood until then:

**Next for the programme: stage 3b of sub-project 3, once #342 is in.** Stage 3a is #342.
After its merge, production is read as its plan's Task 11 Step 10 says
(`docs/specs/2026-10-05-server-v2-3a-plan.md`), and what it shows goes into the next
close-out; a `503` saying «v2 is not available on this deployment» there is a defect, filed as
an issue before anything else. 3b — the other 71 unary methods, the per-provider diary
registry and the Telegram notices as effects — has no plan yet, and sub-project 4's pull
request A can still run beside it, one heavy job at a time. The questions in `HANDOVER.md`'s section 5 about
Vercel's proxy and the second host (its section 7) are 3c's inputs.

## Moved out of section 7 on 8 October 2026

Stage 3b-3 was built (#372), so `HANDOVER.md`'s section 7 points at 3b-4 instead; and the
owner decided #365 on 6 October: the diary proxy moves to Timeweb Cloud, which waits for
the new server's address. As the two paragraphs stood until then:

**Next for the programme: stage 3b-3 of sub-project 3, from the 3b plan.** Stages 3a (#342),
3b-1 (#350) and 3b-2 (#356) are merged, and v2 serves twenty-eight methods.
`docs/specs/2026-10-05-server-v2-3b-plan.md` summarises 3b-3 to 3b-8. 3b-3 covers the notices
as effects, the access requests and the school directory, and it reuses `telegram_send`, which
#359 writes. Sub-project 4's pull request A can still run beside it, one heavy job at a time.
The questions in `HANDOVER.md`'s section 5 about Vercel's proxy and the second host (its
section 7) are 3c's inputs.

**Decide #365: the diary proxy is unreachable from Vercel for minutes at a time.** On its first
evening the self-check found four failing ticks in an hour, and Squid never saw them. The
options are in the issue: watch a day by the alerts, ask RUVDS whether inbound connections
from AWS Frankfurt are filtered, or move the proxy to another host. A retry in code does not
span a window of minutes.

## Moved out of section 7 on 9 October 2026

Stage 3b-4 was built (#376), so `HANDOVER.md`'s section 7 points at 3b-5, after #373; and the
owner rented the second host #365 asked for, a Selectel VDS rather than Timeweb Cloud, which
could not reach the diary and was deleted, so the paragraph asking for it was replaced by one
that keeps RUVDS until the phone reads the diary itself. As the two paragraphs stood until
then:

**Next for the programme: stage 3b-4 of sub-project 3, from the 3b plan.** Stages 3a (#342),
3b-1 (#350), 3b-2 (#356) and 3b-3 (#372) are merged, and v2 serves thirty-three methods.
`docs/specs/2026-10-05-server-v2-3b-plan.md` summarises 3b-4 to 3b-8. 3b-4 covers the phone's
own — unlinking, the link code, the calendar feed, the tasks and the homework ticks — and its
summary asks the controller first whether the services that commit inside themselves stop
doing so («The commits inside services»). Sub-project 4's pull request A can still run beside
it, one heavy job at a time.

**Rent the diary proxy's new host, and send the session its address (#365).** The owner
decided on 6 October that the proxy moves from RUVDS, whose network drops inbound connections
for minutes at a time, to Timeweb Cloud in St Petersburg: Ubuntu 24.04, the smallest plan,
with the proxy's public SSH key. With the address, a session sets the server up as the old
one was (`docs/history.md`, the section on #334), the owner pastes the new `DIARY_PROXY_URL`
into Vercel for Production, Preview and Development, the session redeploys and watches the
self-check, and the RUVDS server is cancelled after a day without a failing tick.

## Moved out of section 5 on 9 October 2026

#379 fixed #373, and tests now prove the three commits below: each closes the session
without that commit and finds no write. As the item stood until then:

  - **three of 3b-4's commits, on SQLite** (#373): v1's `/me`, v1's
    `POST /homework/{id}/done` and the bot's tick handler commit what a savepoint wrote as
    the transaction's first write, which SQLite commits on release, so their tests would
    stay green without the commit;

## Moved out of section 7 on 9 October 2026, after 3b-5

Stage 3b-5 was built (#380), so `HANDOVER.md`'s section 7 points at 3b-6. As the
paragraph stood until then:

**Next for the programme: stage 3b-5 of sub-project 3, from the 3b plan.** Stages
3a (#342), 3b-1 (#350), 3b-2 (#356), 3b-3 (#372) and 3b-4 (#376) are merged, and v2 serves
forty-four methods. `docs/specs/2026-10-05-server-v2-3b-plan.md` summarises 3b-5 to 3b-8.
#373 is fixed by #379, as 3b-5's `CreateHomework` needs, since it writes through
`homework.upsert`'s savepoint. 3b-5's task list is written. 3b-5 covers homework and events, and the first notices
to the class as effects; the controller decided its two open questions. By the owner's order of 8 October, sub-project 3 is finished first, 3c included, and
everything recorded as unverified is checked on the development machine before sub-project 4
starts.

## Moved out of section 7 on 9 October 2026, after 3b-6

Stage 3b-6 was built (#385), so `HANDOVER.md`'s section 7 points at 3b-7 instead; and the
owner's cleanup of the development machine's disk on 9 October answered the running concern
about space on C:, which this file had carried since 27 September. As the two paragraphs stood
until then:

**Next for the programme: stage 3b-6 of sub-project 3, from the 3b plan.** Stages 3a (#342),
3b-1 (#350), 3b-2 (#356), 3b-3 (#372), 3b-4 (#376) and 3b-5 (#380) are merged, and v2 serves
fifty-four methods. `docs/specs/2026-10-05-server-v2-3b-plan.md` summarises 3b-6 to 3b-8. 3b-6
covers days and substitutions, the last of v1's `edit.py`, over what 3b-5 built: the class
notice as an effect, `rpc/dates.py` and the `notices` fixtures. Its two open questions are the
controller's before its task list is written. By the owner's order of 8 October, sub-project 3
is finished first, 3c included, and everything recorded as unverified is checked on the
development machine before sub-project 4 starts.

**Keep some space on C:.** It had about 1.3 GB left early on 27 September, and 14 GB when #187
began, the same night; its builds and one emulator boot left 12 GB, and #189's left 9.4 GB,
so each batch with a device in it costs two or three. The emulator refused to
start once below 2 GB, and the AVD's Quick Boot image alone is 8.5 GB. The worktrees under
`.claude/worktrees/` each carry their own Gradle build directories. On 2 October it had
4.5 GB at the start of #241's session and fell to 3.0 GB by #245, and #245 gave it room:
8 GB moved to `F:\MovedFromC` or deleted as a rebuildable cache, listed in #245's section,
for 11.3 GB free. Both AVDs live on F: (`Pixel_10_Pro_XL` 12 GB, `Release_Check` 5 GB).
`F:\MovedFromC` is yours to keep, put back or delete.

On 9 October, with C: short of space again, the owner moved more of it to
`F:\MovedFromC\…` behind junctions — Gradle's caches and wrapper, `.m2`, `.cargo`, `.rustup`,
the Android SDK, VS Code's data, CapCut, ms-playwright and pnpm-cache — for 32.1 GB free, up
from 8.3 GB. The Claude desktop app is an MSIX package, and a process it starts cannot follow a
junction under `AppData` to another volume (error 649), although the owner's own programs
follow it fine, so a Gradle build started from a Claude session needs `ANDROID_HOME` set to
`F:\MovedFromC\Users\lumen\AppData\Local\Android\Sdk`, and `sdk.dir` in a worktree's
`android/local.properties` likewise; this matters for the device check before sub-project 4.
Junctions under the profile root, such as `~\.gradle\caches`, resolve inside Claude too.

## Moved out of section 7 on 10 October 2026, after 3b-7

Stage 3b-7 was built (#392), so `HANDOVER.md`'s section 7 points at 3b-8 instead. As the
paragraph stood until then:

**Next for the programme: stage 3b-7 of sub-project 3, from the 3b plan.** Stages 3a (#342),
3b-1 (#350), 3b-2 (#356), 3b-3 (#372), 3b-4 (#376), 3b-5 (#380) and 3b-6 (#385) are merged,
and v2 serves sixty-one methods. `docs/specs/2026-10-05-server-v2-3b-plan.md` summarises 3b-7
and 3b-8. 3b-7 is the diary's registry as a table, its sessions and its reads, ten methods;
its two open questions are the controller's before its task list is written, and its windows
need their own, since `clock.window` is the homework's. By the owner's order of 8 October,
sub-project 3 is finished first, 3c included, and everything recorded as unverified is checked
on the development machine before sub-project 4 starts. By the owner's order of 9 October,
3b-7 starts once #388 has merged, and the work goes on autonomously until 11:00 Moscow on 10
October 2026.

## Moved out of section 7 on 10 October 2026, after 3c

Stage 3c was built (#396) and sub-project 3 is complete, so `HANDOVER.md`'s section 7 points
at sub-project 3's live-verification gate, then sub-project 4, instead. As the paragraph stood
until then:

**Next for the programme: stage 3c of sub-project 3.** Stages 3a (#342), 3b-1 (#350), 3b-2
(#356), 3b-3 (#372), 3b-4 (#376), 3b-5 (#380), 3b-6 (#385), 3b-7 (#392) and 3b-8 (#394) are
merged, and v2 serves every unary method of the contract, seventy-five, beside
`WatchClass`'s refusal. 3c is the host target and `WatchClass`'s streaming beta (the
design's decision 13), and its task list is not written yet. `STAGES` in
`test_rpc_errors.py` is empty: a stage that brings an `ErrorReason` names itself there
first. By the owner's order of 8 October, sub-project 3 is finished first, 3c included, and
everything recorded as unverified is checked on the development machine before sub-project 4
starts.

## Moved out of section 7 on 10 October 2026, after 3c's narrowing of a deny rule

The owner narrowed the third line, so `HANDOVER.md`'s section 7 names two rather than three.
As the paragraph stood until then:

**Three lines in `.claude/settings.json`, which a session may not edit itself** (#314, #318):
- **Under `deny`**, `Read(~/.gradle/gradle.properties)`. It stops the file tools from opening
  the passwords' file. It would not stop a shell `cat`, which the instructions alone hold.
- **Under `allow`**, `Bash(pytest *)` and `Bash(pytest)`. The list holds only `python -m
  pytest`, so the bare command CI runs, and every gate document now gives, asks for
  permission each time.
- **`Read(./server/.env.*)` under `deny`** also catches `server/.env.example`, which holds no
  secret and documents every setting. Narrow it, or accept it.

On 5 October a `/permissions` run removed twenty allow rules from the file, and the owner
restored it with `git checkout`; none of the three lines is in it yet.

## Moved out of section 7 on 11 October 2026, after the geometry pass

Sub-project 3's live-verification gate began on the night of 10–11 October, and #410 decided
where the host lives (Selectel or RUVDS), so `HANDOVER.md`'s section 7 points at #411's pull
request, the rest of the gate, #406 and #407, then sub-project 4, and no longer asks where the
second host lives. As the two paragraphs stood until then:

**Next for the programme: sub-project 3's live tests, then sub-project 4.** Stages 3a (#342),
3b-1 to 3b-8 and 3c (#396) are merged, and the server-v2 design is delivered: v2 serves every
unary method beside v1 on Vercel, and the host target serves native gRPC and `WatchClass`.
By the owner's order of 8 October, everything recorded as unverified in sub-project 3 is
checked on the development machine before sub-project 4 starts; where the host runs is
decided when a phone needs it (the design's question 3).

**Decide where milestone 11's second host lives, when it is needed.** The design
(`docs/specs/2026-10-03-one-contract-design.md`, section 2) adds a long-running target beside
Vercel for native gRPC and the streaming beta, packaged as a `Dockerfile` for Cloud Run,
Fly.io or a VPS, and deliberately leaves the place open. 3c (#396) built and proved the image
once, by hand, on this machine, under PostgreSQL, over native gRPC; it is not deployed
anywhere, and is not needed until a phone needs it (the design's question 3), which is
sub-project 5's. #235 no longer waits on it: its egress is a RUVDS VPS since 5 October.

## Moved out of section 5 on 11 October 2026, after the live-verification gate

Sub-project 3's live-verification gate ran on the night of 10–11 October 2026, on the
development machine, against a throwaway PostgreSQL 18 (#411; the section on it, in
`HANDOVER.md` or, once it has moved, here). It checked what the bullets below said nobody had,
so each left `HANDOVER.md`'s section 5 or was narrowed there.

The whole suite ran on PostgreSQL 18, 3233 passed and 7 skipped. The approval and the refusal
of an access request, and an event's notice to the class, reached the owner's chat through the
test bot from a local server. And `x-vercel-forwarded-for`, sent by hand to a local server with
`VERCEL=1`, was counted into one bucket per address across v1 and v2. So four items of the
bullet on v2 left it, two of them for narrower ones. As they stood until then:

  - **the seventy-five methods of 3b-1 to 3b-8 against Postgres**: every v2 test ran on SQLite,
    the journal's keyset, the import's bulk delete and insert, the bells' bulk delete, the
    class's cascade, the directory's allowance, the link code's and the tick's savepoints,
    the homework's unique pair and its savepoints, the day's mark's and the substitutions'
    savepoints, the diary limiters' counting under both versions among them, a batch of
    corrections, whose rows stay locked until its one commit, and `put_override`'s savepoint;
  - **v2's notices to the class through Telegram itself**: the tests hand `telegram_send` a
    bot that records what it was asked to send;
  - **a notice of `ApproveAccessRequest` or `DeclineAccessRequest` through a real bot**:
    every v2 test hands `telegram_send` a fake;
  - **`x-vercel-forwarded-for` reaching a v2 call's bucket**: held by unit tests of
    `caller_bucket`, never through Vercel's proxy;

A schema alert and its recovery reached the owner's chat through the test bot from a local
server on PostgreSQL, eight concurrent claims on an alert had one winner, and two concurrent
ticks sent one digest, so the bullet below lost its first item. As it stood until then:

- **The monitoring of #359 has been seen working in production, and failing for real.** Its
  four checks read `ok` on the first tick, «📊 Проект» drew on the owner's screen, and the
  proxy's failures that evening were told to the owner with their recoveries («After #363's
  merge», in the section on #366). Still unseen:
  - two ticks at once, which are tested in sequence only;
  - an error event reaching Sentry. A transaction has, sent by the SDK's background transport
    from a Vercel function.

The same two ticks, run at once against a local class on PostgreSQL, sent exactly one evening
digest, so the bullet below lost its middle clause. As it stood until then:

- **Not one server-side fix has been run against a live class.** `claim` is verified by
  claiming twice on one date, but nobody has run two ticks at once; the export's round trip
  is verified by computing both sides, which is all it claims.

Twenty-five concurrent sessions raced on PostgreSQL for a cap of ten and took exactly ten, and
two raced for the last unit and got `[True, False]`, so the bullet below lost its last sentence.
As it stood until then:

- **DaData's side of the school directory is assumed.** Whether its company rows carry
  `region_kladr_id` is unknown — the directory falls back to the region's name for exactly
  that reason — and so are the subject codes of the four regions admitted in 2022 (90, 93,
  94, 95), every DaData spelling in the catalog's overlay, and whether DaData's day turns at
  Moscow midnight, which is when `usage_counters` starts a new one. Two requests racing for
  the last unit of the day were checked on SQLite only.

The server's own client asked four live regional servers for their schools, with no account,
and found #412, so the bullet below became one about everything but the school search. As it
stood until then:

- **The «Сетевой город» provider has never met a live server.** #140 wrote the client, the
  mapper, the keep-alive and the school search from open-source clients and hand-written test
  payloads; no ИРТех server answers a cloud session, so none was called. Every upstream shape
  — the salted-MD5 sign-in, `/webapi/context`, the weekly diary, the school search — is what a
  client sends, not what a server was seen to accept. The refresh-token grant (LoginType 9)
  and the Госуслуги refusal path (`SignInUnsupported`) are the least exercised of all. The
  first live sign-in on it is the owner's, #121's caveat a second time.

Production's runtime logs were read at 20:50 UTC on 10 October for two cold starts, which reads
#275's fix without measuring it, so the bullet below became a narrower one. As it stood until
then:

- **The cold-start fix (#275) has not been read on Vercel.** The 736 aiogram modules were
  measured in a fresh interpreter on Windows under Vercel's settings, and
  `tests/test_cold_start.py` holds the answer there; no deployment of this branch has been
  asked how long its first request takes.

`docker compose up` came up from `3b4aba4`: `migrate` ran `alembic upgrade head` inside the
image to `0019`, and the server answered its health and its warmup on port 8000, so the bullet
below became one that says how far. As it stood until then:

- **`docker compose up` has never been run.** There was no Docker where #83 was written, and
  the Docker Desktop on the owner's machine since 3c built and ran the host's image, not this
  stack. So what #83 proves about the new `migrate` service is that the compose file parses
  and that its dependency conditions are what they claim — `service_completed_successfully`
  before the API starts. Nobody has watched the stack come up, nobody has seen
  `alembic upgrade head` run inside the image, and nobody has confirmed that the revisions
  the Dockerfile now copies are the ones it needs. #190, #191 and #195 changed the file and
  the image again — a password the stack refuses to start without, every setting passed
  through, a non-root user — and are read by `test_compose.py` and `test_dockerfile.py`,
  not by a container.

#346 and #345, both merged on 6 October, changed `requirements.in` and `requirements.txt`
together, and #346's `# via` annotations moved as only `uv pip compile` moves them, so the
bullet below left section 5. As it stood until then:

- **Dependabot's `uv` entry (#192) has not opened a pull request yet**, so the way a bump
  regenerates the lock is read from dependabot-core rather than seen. The lock itself was
  installed on Linux and Python 3.12 by #214's CI, which ran the suite on it, and Vercel
  built #214's preview from it; the local runs were all Windows and Python 3.13.

The debug APK of `7ce4677`'s code was walked on an API 37 emulator, in light and dark, and #415
and #417 were seen there after it, so the bullet below became one that leaves a phone. As it
stood until then:

- **No screen of the geometry pass (#404) has been seen on a device.** Robolectric holds its
  sizes and a source scan its corners; `docs/design.md`, «What nobody has looked at on a
  device», lists the screens. The likeliest to look different from what was meant:
  - every group is 4 dp rounder;
  - one-line rows are a little taller;
  - chip rows are looser;
  - the weekday tiles are 4 dp apart and stretched: five draw about 70 dp wide at 411 dp, and
    the strip spreads out one frame after it appears;
  - the small «День» FAB is a circle;
  - «Календарь»'s cells are 12 dp.

  The FABs' shared radius and the four fields at 28 dp have no test, being Material defaults
  inside a component. Section 7 has the owner's look at them.

## Moved out of section 7 on 11 October 2026, after the live-verification gate

The gate ran and its results were written in #411's close-out, the emulator walked the geometry
pass, and #415 and #417 followed it, so `HANDOVER.md`'s section 7 points at #406, #407 and
sub-project 4, asks for a look on a phone rather than on the emulator, and no longer announces
the gate. As the three paragraphs stood until then:

**Look at the geometry pass (#404) on the emulator or a phone, in light and dark**:
«Сегодня», «Календарь» (week, month and agenda), «Задания», the diary, «Оформление», «Значок
приложения», «О приложении» and the first run. Section 5 has what is likeliest to look wrong.
If the stretched weekday tiles or the round small FAB read wrong, each goes back in one place:
`WeekdayTileGap` and the fit check in `CalendarGrids.kt`, and the FAB's `shape` in
`DayRibbonView.kt`.

**Next for the programme: #411's pull request, the rest of the live gate, then #406 and #407,
then sub-project 4.** Sub-project 3 is complete (#396): v2 serves every unary method beside v1
on Vercel, and the host target serves native gRPC and `WatchClass`. By the owner's order of 8
October, everything recorded as unverified in sub-project 3 is checked on the development
machine before sub-project 4 starts. In order:
1. #411's pull request, from `checks/postgres-suite`: the server suite on PostgreSQL, and the
   live gate's results.
2. The rest of the gate: the emulator's items, `docker compose up`, and what only the owner can
   do — the real diary, DaData and Sentry.
3. #406, every diary through the proxy, and #407, the host's recipe on a Russian VPS; then
   sub-project 4.

**The live-verification gate began on the night of 10–11 October.** The whole server suite ran
on a local PostgreSQL 18, the migration chain was checked there, the row locks and races were
checked, and real notices went through the test bot. Its results go into #411's close-out,
which is also where section 5's bullets saying every test ran on SQLite get their answer.

## Moved out of section 5 on 11 October 2026, after #423, #424 and #425

#422 merged and production was read, so `HANDOVER.md`'s section 5 says production has no
«Сетевой город» region in use rather than that nobody knows. As the bullet stood until then,
under «#406's routes have been seen only as far as a school search»:

  - **Which regions production has in use is unknown, possibly none.** The first tick after the
    merge is the probe's first live run; with no class bound and no family signed in it draws no
    region row at all, which is not a sign that the checks are broken.

## Moved out of section 7 on 11 October 2026, after #423, #424 and #425

The owner answered section 7's questions on 11 October, #422 merged, production was read, and
#423, #424 and #425 settled three more, so `HANDOVER.md`'s section 7 records the answers
instead: Android Studio was restarted; the two `pytest` allow lines were added and the `deny`
was not; rotating the signing passwords is not important; #144 has no default server; the
event-kind rule was the session's call (#423); «CI» is the required check (#424); the privacy
policy is at edition 4 (#425); «📊 Проект» read back #406's deployment; and sub-project 4 comes
before #407. As the paragraphs stood until then:

**Decide whether to change the release signing passwords.** On 5 October 2026 an agent of the
session that wrote #311 read `~/.gradle/gradle.properties` and printed a signing password into
that session's transcript. It is in no file, issue, commit or pull request. `keytool` changes a
keystore's passwords without changing its key, so a phone that installed the APK still accepts
the next one; the new values then go into that file and into the Actions secrets —
`KEYSTORE_BASE64` as well, because the keystore file changes with its password.

**Two lines in `.claude/settings.json`, which a session may not edit itself** (#314, #318):
- **Under `deny`**, `Read(~/.gradle/gradle.properties)`. It stops the file tools from opening
  the passwords' file. It would not stop a shell `cat`, which the instructions alone hold.
- **Under `allow`**, `Bash(pytest *)` and `Bash(pytest)`. The list holds only `python -m
  pytest`, so the bare command CI runs, and every gate document now gives, asks for
  permission each time.

On 5 October a `/permissions` run removed twenty allow rules from the file, and the owner
restored it with `git checkout`; neither line is in it yet. A third line, narrowing
`Read(./server/.env.*)` under `deny` so it no longer caught `server/.env.example`, was the
owner's own edit during 3c, committed as `261450e` on `server-v2/3c` on 10 October 2026.

**Restart Android Studio once, when it is free.** Three changes wait for it, because the IDE
rewrites those files on exit: `server/.venv` as the Python SDK, the root module as a Python
one (which quiets «Unsupported Modules Detected»), and the third-party «Python Portable»
plugin disabled, since it fails to load on every start. Everything else in the IDE's set-up
is already in place (see «…the first walk of the app on a device», the section on #186, in
`docs/history.md` now).

**Next for the programme: #407, then sub-project 4.** Sub-project 3 is complete (#396):
v2 serves every unary method beside v1 on Vercel, and the host target serves native gRPC and
`WatchClass`. Its live-verification gate, the owner's condition of 8 October, ran on the night
of 10–11 October as far as a session can take it, and its results are in «What the session
before it added». #406, the diaries through the proxy by region, is this pull request
(«What the last session added»). In order:
1. #407, the host's recipe on a Russian VPS.
2. Sub-project 4.

**#406 needs nothing set.** `DIARY_EGRESS` is best left unset in Production and Preview alike:
unset, with `DIARY_PROXY_URL` as it is, Petersburg and the twelve regions go through RUVDS and
the rest direct. After the merge, look at «🩺 Состояние» once: a line per «Сетевой город» region
in use, or none if no class is bound to one and no family is signed in to one. A region that
reads 🔴 says on its second line what to do; one that leaves use while failing simply
disappears, which is not a recovery (`docs/deploy.md`, «Monitoring»).

**The privacy policy's edition was raised to 3** by this pull request, because it now names the
intermediary server at RUVDS in «Третьи стороны». `docs/legal/legal.json` says it takes effect
on 2026-10-11, the day the merge is expected; if the merge lands on another day, that date is
changed to the merge's before it. The point says the proxy may log the diary's address and the
time, which is true while RUVDS's `squid.conf` keeps `access_log` on (line 27, read at 09:06
UTC on 11 October); switching it off makes the clause «и может записать их в свой журнал»,
and its English twin, worth taking out with another edition.

**Decide whether «Host (pyvoy)» and «Host (hypercorn)» become required checks.** Both ran
green for the first time on #396 (CI's «Host» job), under a matrix of the two servers;
nothing here can mark a check required on a branch's protection rule — only the owner can.

**Decide whether changing an event's kind should recompute whether it covers the lesson.**
Today an `UpdateEvent` that turns a trip into a canteen break keeps the trip's «covers the
lesson», unless the update masks that field and leaves it unset; an event created as a canteen
break would not cover it. That is the 3b-5 list's Ruling 79, and the final review asked
whether it is what a class wants. Nothing needs doing if it is.

**Decide #144: whether a fresh install gets a default server.** The diary path needs our
server to register the session, and today a fresh install asks for its address where it is
first needed, because no address is compiled in and none is promised any more (#154). A
default is a build property and a decision about who that server serves; it is the owner's.

**Have the terms of use and the privacy policy read before anybody relies on them.** They
describe what the code does and claim compliance with nothing: whether a GitHub account named
as operator satisfies 152-ФЗ, the transfer to hosting in Frankfurt, the age line and parental
consent are questions for a lawyer, and since edition 3 so is the intermediary server at RUVDS
that the diaries' requests pass through. Each passage about this deployment sits under a
`FORK:` comment. `docs/legal/legal.json` is edition 3 with this pull request; every change to
what the texts say raises it, as the `release` skill says.

## Moved out of section 5 on 11 October 2026, after sub-project 4's pull request A

#428 merged and the ruleset that requires «CI» was created, and #430 made the legal texts
edition 5, so `HANDOVER.md`'s section 5 says the ruleset exists and that neither edition has
been opened in the app. As the two bullets stood until then, under «#423, #424 and #425 have
been seen only by their tests»:

  - **The «CI» job has not met a skipped «Host».** #428's run, 38148509706, was green and
    printed `gates: success success success success success`, but every gate ran there; the
    case the job exists for rests on the test's run of its script under Git Bash, and the
    ruleset that requires it does not exist until the merge.
  - **Edition 4 of the privacy policy has not been opened in the app**, and what it says leaves
    for Sentry is checked against `app/observability.py`, not against an event Sentry received.

## Moved out of section 7 on 11 October 2026, after sub-project 4's pull request A

#428 and #430 merged, the ruleset that requires «CI» was created, the owner ordered the 152-ФЗ
work before sub-project 4's B and C, and #435 was decided, so `HANDOVER.md`'s section 7 puts
this pull request, #435's design, #407, #431–#437 and then B and C in that order, says the
texts are at edition 5 and that edition answers the owner's question about the proxy sentence,
and names the ruleset. As the four paragraphs stood until then:

**Next for the programme: sub-project 4, then #407.** Sub-project 3 is complete (#396), its
live-verification gate ran on the night of 10–11 October, and #406 (#422) and #428 («What
the last session added») followed it. Sub-project 4, the Android decomposition, is in
progress on `android/decomposition-a`, pull request A of three, with no pull request yet, per
`docs/specs/2026-10-05-android-decomposition-design.md`; #407, the host's recipe on a Russian
VPS, comes after it.

**The privacy policy is at edition 4 with #428** (#425), which names Sentry beside the
intermediary server at RUVDS that edition 3 added (#422). `docs/legal/legal.json` says it takes
effect on 2026-10-11; if the merge lands on another day, that date is changed to the merge's
before it. **Edition 5 is a draft, #430**: your brief for a lawyer, written on 11 October 2026
and kept outside the repository, became a rewrite of both texts by another session, opened at
14:53 UTC on milestone 12, which closes #429 (what 152-ФЗ asks an operator to publish, the
eighty-nine regions' diary systems, and when the proxy is used). Your question after #422,
whether «если из страны, где работает сервер, дневник не отвечает» should be reworded, is being
answered there. The order is #428 first, then #430 rebased onto edition 4, keeping the Sentry
point. The RUVDS point says the proxy may log the diary's address and the time, which is true
while RUVDS's `squid.conf` keeps `access_log` on (line 27, read at 09:06 UTC on 11 October);
switching it off makes the clause «и может записать их в свой журнал», and its English twin,
worth taking out with another edition.

**«CI» becomes the one required check on `main`** (#424, #428), in place of
«Host (pyvoy)» and «Host (hypercorn)» by name, which would have left every pull request that
changes only `android/` waiting for ever: a skipped matrix is reported under its unexpanded
name (`docs/build.md`, «The check `main` requires»). The job needs every gate and passes only
when each succeeded or was skipped. The ruleset that requires it, with the repository admin
role able to bypass, is created by the session once #428 merges.

**Have the terms of use and the privacy policy read before anybody relies on them.** They
describe what the code does and claim compliance with nothing: whether a GitHub account named
as operator satisfies 152-ФЗ, the transfer to hosting in Frankfurt, the age line and parental
consent are questions for a lawyer, and since edition 3 so is the intermediary server at RUVDS
that the diaries' requests pass through, and since edition 4 Sentry, whose data is kept in
Germany. Each passage about this deployment sits under a `FORK:` comment.
`docs/legal/legal.json` is edition 4 with #428 (#425), and draft #430 (#429), written from
your brief for a lawyer, makes it 5; every change to what the texts say raises it, as the
`release` skill says.

## Moved out of section 5 on 16 October 2026, after #451, #452 and #472

«CI» has met a skipped «Host» on GitHub's runners since #428 merged, in both directions:
dependabot's Android-only #449 and #450 ran on 13 October with «Server (API + bot)», «Host»
and «Contract (Buf)» skipped and «CI» passed (runs 38484096532 and 38484136922), and on #446 a
failed «Server (API + bot)» failed «CI» (run 38483411159). Those three were read through
`gh pr checks` on 16 October; on 17 October GitHub no longer listed them, nor any run created
from 2 to 15 October, so none of the three can be opened any more. So `HANDOVER.md`'s section 5
no longer says the job has not met that case. As the sub-bullet stood until then, under «#423,
#424 and #425 have been seen only by their tests», where «this pull request» was sub-project
4's pull request A, #451:

  - **The «CI» job has not met a skipped «Host».** #428's run, 38148509706, was green and
    printed `gates: success success success success success`, but every gate ran there; the
    case the job exists for rests on the test's run of its script under Git Bash. This pull
    request does not meet it either: it changes documents the server job reads, so «Host»
    runs. The ruleset that requires «CI», 24883111, exists since #428's merge.

The audit behind #473 found that runs, emulator walks, the live gate of 10–11 October and the
merges since had checked or overtaken part of what the bullets below said, so each was narrowed
or corrected in place in `HANDOVER.md`'s section 5 on 16 October. As they stood until then, in
the order they stood in; a section number, «above» or «below» in them is `HANDOVER.md`'s, and
the one sub-bullet, «on production, only after #342's promote», stood under «v2 as #342, …
serve it has been asked little outside the test client»:

- **The launcher icon of #388 has run on no device and no emulator.** Every claim about it is a
  JVM test's, and the launcher that draws it is another app. Unseen:
  - any real launcher: how Pixel Launcher, One UI and MIUI place, re-index and clip the icon
    when the alias changes;
  - themed (monochrome) icons on Android 13 and later;
  - the edge-to-edge styles under a launcher mask smaller than the standard circle;
  - whether the app stays open, and stays in Recents, after «Применить» disables the alias it
    was started through;
  - whether «Значок приложения» stutters when it opens on a low-end phone, since its 64 tiles
    inflate vector drawables on the main thread;
  - whether the 112 dp preview is sharp, now that each drawn icon has its own drawable state;
  - the home-screen shortcut lost on an update from a build where `MainActivity` was the
    launcher entry. That one is expected, and only development installs meet it, because
    nothing has been released.

  Section 7 has the owner's pass on two emulators that starts on it.
- **The new CI filter (#295) has been seen on a GitHub runner twice**: in #305's own CI, and in
  #311's, whose first commit (`66c7ba1`) touched only `CLAUDE.md`, `.claude/` and
  `docs/build.md` and started the server job with the Android and contract jobs skipped. Nobody
  has seen a commit confined to `proto/` start it on its own. Its guard, `test_ci_paths.py`, sees only the first part of a path, so a new file
  under a root already listed (`.github/dependabot.yml`, say) is caught only by adding it to
  the guard's written list.
  - **on production, only after #342's promote**: on 5 October `/api/v1/warmup` reported
    `status` `ok`, schema `0017` and `"v2": true`; REST `/api/v2/diary/capabilities` answered
    `200` with `private, no-store`; Connect answered `200` in JSON and in binary; native gRPC
    got `415`; and `/api/v2/me` without a token answered `401 DEVICE_TOKEN_INVALID`. The nine
    methods of 3b-1 were asked once after #350's merge, without a token: REST
    `/class/auditEntries`, `/class/devices` and `/class/subjects` answered `401`
    `DEVICE_TOKEN_INVALID`, and Connect `SubjectService/ListSubjects` answered `401`
    `unauthenticated`. The fifteen of 3b-2 were asked once after #356's merge, without a
    token: REST `/class`, `/class/bellSchedules`, `/class/timetable` and `/class/terms`
    answered `401` `DEVICE_TOKEN_INVALID`, and Connect `BellService/ListBellSchedules`
    answered `401` `unauthenticated`. The five of 3b-3 were asked once after #372's merge,
    without a token: REST `/class/accessRequests` and `/schools` answered `401`
    `DEVICE_TOKEN_INVALID`, `/schoolRegions` with a query too short to be counted `400`
    `VALIDATION_FAILED`, and Connect `AccessRequestService/ListAccessRequests` `401`
    `unauthenticated`. The eleven of 3b-4 were asked once after #376's merge, without a
    token: REST `/me/tasks`, `/me/calendarFeed`, `/me/linkCodes` and
    `/me/homeworkTicks/1` answered `401` `DEVICE_TOKEN_INVALID`, and Connect
    `MeService/ListTasks` `401` `unauthenticated`. The ten of 3b-5 were asked once after
    #380's merge, without a token: REST `/class/homework` (`GET`), `/class/events` (`GET`),
    `POST /class/homework` and `DELETE /class/events/1` answered `401` `DEVICE_TOKEN_INVALID`,
    and Connect `HomeworkService/ListHomework` and `EventService/ListEvents` answered `401`
    `unauthenticated`. The seven of 3b-6 were asked once after #385's merge, without a token:
    REST `GET` and `PATCH ?allowMissing=true` on `/class/days/2026-09-14`, `GET` and `POST
    /class/substitutions`, and `DELETE /class/substitutions/1` answered `401`
    `DEVICE_TOKEN_INVALID`, and Connect `SubstitutionService/ListSubstitutions` `401`
    `unauthenticated`; the ten of 3b-7 are asked after #392's merge, once, without a token;
    the four of 3b-8 are asked after #394's merge, once, without a token;
- **Buf's unauthenticated rate limit has not been met.** CI's «Contract (Buf)» job fetches two
  remote plugins without a token; one run, 37230983817, was not throttled. If it ever is,
  either step can be the one that fails (the buf-action step fetches `googleapis` from the
  Schema Registry before generate runs, and says nothing of what to do), and the remedy is the
  same `BUF_TOKEN` (section 7).
- **`buf breaking` has refused a change only locally.**
  - Locally, it compared a scratch copy of the contract with `main` at `45f0680` over 25
    mutations (#300, which found #298).
  - In CI it has compared once, on #300 (run 37239214776), and found nothing breaking, as
    there was none. No CI run has yet refused a breaking change.
  - Buf reads no options (#299), so a binding, a credential or a role changed in `proto/` is
    caught by the resource map in `test_contract.py` and by nothing in Buf.
- **The developer mode (#237) past its door has been seen by nobody.** #257's session saw
  the reveal on an API 37 emulator, along with the toast, the section in the settings, the
  signed-out page and hiding it again; that walk is what found #255 and #256. Everything
  behind the GitHub sign-in is still unseen: the Keystore round trip, the connectivity,
  notification, alarm and widget checks, the grid, the large text, the stretched strings.
  The GitHub permission call has not met a real account. An APK built without
  `LESSONS_GITHUB_CLIENT_ID` cannot get past the door, and every build here so far is one.
  The mode is also the first tool for most of this section: its checks run from the phone's
  own network, and its records name the leg a sign-in is stuck on.
- **Not one route in `docs/diaries/` has been seen answering.** #134's 1916 routes
  were read from client code and two official apps, and cross-checked against each other.
  No diary host answers a cloud session, so none was ever called. A route marked *current*
  means that a client active in 2025 or 2026 sends it, not that a server accepts it today.
  ТОР «Моя школа» rests on one app build, 5.0.0.454, and its first-wave list rests on one
  official post. The first live session on any platform will correct its page. Whoever has
  it should edit the page by hand, because the generator is not in the repository — and,
  where the edit touches `docs/diaries/regions.md`, regenerate the region catalog with
  `scripts/region_catalog.py`, which a test insists on.
- **The «Сетевой город» provider has met live servers only through its school search.** #140
  wrote the client, the mapper, the keep-alive and the school search from open-source clients
  and hand-written test payloads. On 10 October the server's own client,
  `NetSchoolClient.schools_search`, asked four regional servers for «школа» with no account and
  got their schools back (Амурская 33, Ленинградская 199, Коми 98, Алтайский край 77), which
  found #412, above; Primorye's did not answer from the development machine. Every other
  upstream shape — the salted-MD5 sign-in, `/webapi/context`, the weekly diary — is what a
  client sends, not what a server was seen to accept. The refresh-token grant (LoginType 9) and
  the Госуслуги refusal path (`SignInUnsupported`) are the least exercised of all. The sign-in
  needs an account, which the gate did not have, so the first live sign-in on it is still the
  owner's, #121's caveat a second time.
- **The terms of use and the privacy policy have never been read by a lawyer.** They
  describe what the code does and claim compliance with nothing: whether naming a GitHub
  account as operator satisfies 152-ФЗ, the transfer to hosting in Frankfurt, the age line
  and parental consent are open. No gate a session runs can answer them. The owner wrote a
  brief for a lawyer on 11 October, kept outside the repository, and another session wrote
  edition 5 of both texts from it: draft #430, which closes #429 and is to be rebased onto
  edition 4 (#425) once #428 merges. A session wrote it, not a lawyer.
- **The tab arranging has been seen on an emulator only, and it is a gesture.** #84 is a
  long press, a wobble and a drag; #85 is the drag actually reporting where it landed. What
  the 39 tests prove is arithmetic and contracts: where a drag of so many pixels lands, that
  the gesture reports the slot it computed, that a move is a permutation, that the stored
  order repairs itself, that the shell's one back rule leaves the mode before it leaves the
  app. #186 saw it work on an emulator (#114), and made it one gesture (#181). What nobody
  has felt: whether the wobble is plausible, whether half a slot is the right threshold
  under a real thumb, whether a hold that picks the tab up at once is too eager for someone
  who only meant to look, and whether the haptic lands where the mode opens. **The APK built for #84 predates the fix and does not
  rearrange anything**; the first install worth an evening is one built after #186, as
  section 7 says, because #181 made the gesture one touch.
- **The drag is driven from a test now, and how far it goes is the whole reason it can be.**
  #84 left it undriven on the ground that Robolectric reports its own densities, so a
  synthetic swipe of «half a slot» measures the environment. True, and it hid a defect for a
  batch: a drag of ten thousand pixels parks at the end under any density, which is what
  `ToolbarDragTest` does and what caught it. Anything *between* two slots is still not asked
  of a composition, and `ToolbarReorderTest` asks it in pixels instead.
- **The server badge has been drawn against a real server once, on an emulator** — «Сервер:
  база и код разошлись» from a local `create_all` database, correctly — and not yet from a
  phone on a school's wifi. `ServerStatus` has four
  states and a test for each, all of them from a fake; nothing in the suite opens a socket.
  What that leaves unchecked is the shape of a real answer — whether `/api/v1/warmup` from
  a phone on a school's wifi resolves into `Ok`, `Degraded` or `Unreachable` as intended,
  and how long it takes to say so. It is also the first thing in this app that makes a
  network request from the settings page, so it is the first that can make that page wait.
- **No Compose test was actually made to hang**, so `MarqueeClockTest` — the guard #83 added
  for the trap that costs a whole Gradle run — is reasoned from `MarqueeText`'s
  `Int.MAX_VALUE` iteration count and from the list of files that call `createComposeRule`.
  It is the honest status of a meta-test: what it proves is that thirteen files say in their
  own words why they cannot overflow, not that the fourteenth would have hung.
- **There is one `androidTest` in the project, and it is about one gesture.** Until #187
  there was none, because until #186 no session had an emulator: the cloud containers have no
  `/dev/kvm`. `ToolbarOnDeviceTest` (#110) drags the tab bar's arranging gesture at a
  device's own density, on demand and never in CI; every other screen is still asked on the
  JVM only.
  **But "nobody has pressed it" is untrue for a good deal of the app by now.** Robolectric
  runs Compose's test harness on the JVM (`:core:designsystem` already lived this way), and
  `:app` has twelve files that compose a real screen and press it: the class group, the
  join-mode switch, the code screen's refusals, the bell rows, the schedule sheet, the term
  label, the onboarding reveal, the debug report, the translation session, the edge fade and
  the Telegram card's failure — 43 tests between them. It started at three screens and 21
  tests, which is what this paragraph said for several batches after it had stopped being
  true. Those are real presses on real strings rather than stubs: the locale is pinned to
  `ru-rRU`, or Robolectric takes `values-en/` and the test checks the translation instead of
  the source.
  What this does **not** prove: how it looks. Not the layout, not the dark theme, not the
  animations, not dynamic colours, and not the widget — about which what is proved is exactly
  that the size ladder is monotonic over real sizes.
- **Every card in the bot is now drawn**, and that found eight defects in one pass
  (section 4, in `docs/history.md` now). The hole that is left is exactly where it was: the
  tests assert what is
  written on a card rather than how it looks in a client. A live Telegram has shown these
  cards once, in #186's walk — `/start`, «📱 Подключить телефон» and the class «11А» driven
  from the owner's chat — which recorded what the bot did and not how a card looked.
  **Nobody draws the widget.** Glance has `glance-appwidget-testing` at the same version as
  the Glance in this project (`1.3.0-alpha02`) — the twelve rungs of the size ladder could be
  rendered and compared with no device. Not done, and the live gate of 10–11 October did not
  reach the widget either.
- **The build-chain bumps have been looked at only as far as #186's walk goes.** AGP
  9.3.1 → 9.4.0 → 9.4.1, Gradle 9.5.0 → 9.7.1 and compose-bom 2026.06.01 → 2026.09.00 are
  proved by every test passing and both assembles building — locally and on the runner.
  The same goes for the two Python floors raised the same way, sqlalchemy 2.0.54 and
  pydantic 2.13.5: the suite passes on them and nobody read either changelog. The
  compose-bom is **the app's entire rendering**, and one of its effects already surfaced by
  itself (`OverlayLayerTest`, section 6). Both builds #186 walked on an emulator —
  `bd7c816`'s release and its own branch's debug — are on all three, and the one defect it
  filed that names any of them is #185, AGP 9.4's warnings about `srcDirs`: a build
  message, not a screen. Nobody has set a screen beside one from a build before them, so
  what the compose-bom changed where there is no test, nobody knows. On a phone, that is
  the first reason on the list to open the APK.
- **#62, the batch that stopped text being cut off, has been seen moving only in the reports
  #80 answered**: on a phone, a line that scrolled beside one that had spent its three passes
  and parked, which #80 made endless. Robolectric composes the marquee but advances no
  animation and reads no frame, so what is proven is that a line which fits is laid out
  exactly as before, that a line which does not stays inside its box rather than pushing
  the row apart, and that the whole string is present either way. Whether it reads well
  scrolling needs the APK. The same for the other direction: nobody has seen what an uncapped block does with a long string. **A five-line
  lesson note now makes a five-line row**, and whether an uncapped heading pushes a sheet's
  first control too far down is a question only a screen can answer.
- **The fade widths are chosen, not measured.** 8 dp at each end, narrower on a segment
  because a segment is narrow; nobody has looked at them beside the Essentials original they
  came from.
- **The guide has never been fetched.** The parser, the two languages' parity and the choice
  between a stored and a bundled copy are tested; the four steps between the app and
  `raw.githubusercontent.com` are written and have never run. Nor has the bundled fallback
  been read at runtime — the assets are proven only by listing the built APK, because
  `:core:data`'s tests have no `Context`. The pager, the loader on the guide, the banner
  naming its version and the arrow that leaves it have been looked at by nobody: one of
  #186's screenshots caught the guide open, where the owner had left it on the shared
  emulator, and what it showed — or whether it had come from GitHub or from the APK — was
  not recorded.

## Moved out of section 7 on 16 October 2026, after #451, #452 and #472

The owner chose the launcher icons on 10 October and #403 (`00fb20e`) shipped the choice, so
the paragraph left `HANDOVER.md`'s section 7, which shrinks when the owner does one of its
items. The one thing in it still open, the reconcile nobody has watched on a device, went into
the walk of the launcher icon that stays there. As the paragraph stood until then:

**The launcher icons were chosen (#388): done on 10 October 2026.** The owner kept «Классика» and
«AMOLED», eight palettes each, and the other six styles were taken out: forty-eight catalog lines,
aliases and 192 resources. `android/logo/export_android.py` now writes only the kept styles. A
phone that had chosen a removed icon is moved back to «Классика · Мята» by the reconcile on the
update. That has not yet been seen on a device.

#451 merged, #435's issue was read for the owner's second position, and #461 found that both
secrets `apk.yml` reads have been registered since 21 September 2026. So `HANDOVER.md`'s
section 7 drops #451's merge from the order, says what #435 leaves to an operator, and asks for
an APK with the developer mode to be opened rather than given a client id. As the three
paragraphs stood until then, where «this pull request» was sub-project 4's pull request A, #451:

**Next for the programme: this pull request, then the 152-ФЗ work, then sub-project 4's B and
C.** Sub-project 3 is complete (#396), its live-verification gate ran on the night of 10–11
October, and #406 (#422), #428 and #430 followed it. Sub-project 4, the Android decomposition
per `docs/specs/2026-10-05-android-decomposition-design.md`, has begun with this pull request,
A of three («What the last session added»). By your order of 11 October, the work that lets
any deployment meet 152-ФЗ without changing the code, epic #438 on milestone 12, comes between
A and the rest. In order:
1. This pull request's merge.
2. #435's design, option C, as `docs/specs/2026-10-11-data-in-russia-design.md` with your
   choices and the open questions for a lawyer, and its plan; then #407's recipe for it — the
   host target on RUVDS with PostgreSQL on the same VPS, and the bot's Telegram calls through
   an SSH tunnel to a machine abroad. #407 is open on milestone 11, with nothing written for it
   yet.
3. #431–#434 and #436–#437: the consent, the retention terms, the invited phones, the diary
   sign-in on the diary's own side, the legal texts as a template, and the guide for whoever
   deploys.
4. Sub-project 4's pull request B — `ManagementViewModel`, and `SettingsViewModel` after its
   characterization test — and C — `OnboardingScreen`, `FloatingToolbar` and `HomeShell`'s
   rules.

**#435 is decided: option C**, recorded on the issue on 11 October. The core runs on a Russian
VPS, RUVDS, with PostgreSQL on the same VPS, and the bot's calls to Telegram go out through an
SSH tunnel to a machine abroad, which sees only encrypted bytes; option B is C with that egress
setting left empty. On RUVDS the egress is required: the same day, the VPS resolved
`api.telegram.org` but could not open a TCP connection to it — three HTTPS attempts each timed
out after 15 s — while it reaches Petersburg's diary in about 0.2 s.

**Give the APK a GitHub client id, or the developer mode stays shut.** The mode (#237) opens
through «Войти через GitHub», which a build without `LESSONS_GITHUB_CLIENT_ID` hides
(`docs/build.md`). Then, on a phone: seven taps on the version, sign in as an account with
push to this repository, and run the checks once from a phone's own network — the first
answer to whether Petersburg's host answers a Russian mobile network at all.

## Moved out of section 7 on 17 October 2026, after #457 closed

Private vulnerability reporting was switched on by the owner's word on 17 October 2026: the
repository answers `{"enabled":true}`, and #457 is closed. So the paragraph left `HANDOVER.md`'s
section 7, where the close-out of 16 October had put it. As it stood until then:

**Switch on private vulnerability reporting (#457).** SECURITY.md, CODE_OF_CONDUCT.md and the
issue chooser send a private report to a security-advisory form, and that form is switched off
for everybody outside the repository: read at 20:46 UTC on 16 October 2026, the repository
answered `{"enabled":false}`. Switch it on in Settings → Advanced Security → Private
vulnerability reporting, or with
`gh api -X PUT repos/lumenpearson/lessons/private-vulnerability-reporting`, and read it back as
`{"enabled":true}`. Until then, the only private route in SECURITY.md, CODE_OF_CONDUCT.md and
the chooser is closed to everybody outside the repository.

## Moved out of section 7 on 17 October 2026, after #539, #609, #610 and #622

#609 merged on 17 October 2026 and closed #476, the first half of the paragraph below, so
`HANDOVER.md`'s section 7 keeps #445's wording as the owner's and asks the owner, in a paragraph
of its own, to confirm the one deviation #609 made. As the paragraph stood until then, where
«the order above» is section 7's «Next for the programme»:

**#445's wording is yours before it is built.** You asked for it on 11 October, after #444 turned
out to be Android's battery saver switching the edge blur off as designed. On 17 October it was
rewritten as a feature built on #476 («A feature, not a fix»):
- #476, the defect underneath, makes the four heavy effects in «Настройки → Взаимодействие →
  Эффекты» — «Размытие под шторкой», «Волна», «Размытие при прокрутке» and «Круговая смена
  темы» — follow battery saver, and each row show what is drawn;
- #445 then gives power saving a category of its own, proposed as «Энергосбережение», with
  «Следовать режиму энергосбережения», on by default, «Экономный режим всегда», off by default,
  and each effect's state.

Both are on milestone 12, and the order above places neither. The wording on #445 is a proposal
for you to adjust.

## Moved out of section 5 on 8 November 2026, after the PostgreSQL regression run

The full server suite at the runtime shipped by #675 ran on isolated local PostgreSQL 16:
3379 passed, seven skipped, 551 warnings in 359.60 seconds. The skips were the six
live-host tests and the SQLite-only busy-timeout test. The full stale-write module,
including #655's staged races, also passed separately: 34 passed in 12.33 seconds.
These claims in HANDOVER.md's section 5 are now historical, preserved as written:

  - **#655's race ran on SQLite only**: the `StaleDataError` it catches was raised by SQLite's
    `UPDATE` matching nothing, never by PostgreSQL's.
  - **FastAPI 0.143.0, SQLAlchemy 2.1.4 and asyncpg 0.32.0 have not met PostgreSQL**: CI and
    the local run are SQLite, and #411's PostgreSQL run was not repeated.


## Agent guidance before the #648 compaction

This is the guide at `9690443bf60e151b6c02137cb3d29db064b8ad38`. It preserves
the incidents and explanations that led to the active rules in [CLAUDE.md](../CLAUDE.md).
Its commands, counts, line references and deployment state belong to that snapshot.

### CLAUDE.md

Guidance for Claude Code when working in this repository.

#### Project overview

"Дневник" (`lessons`) is a school diary for Russian schools: an Android app with a
resizable home-screen widget, a FastAPI read API, and a Telegram bot that **is** the admin
panel. One class is edited from the bot or from a linked phone, and the same rules apply to
both. **The product speaks Russian; everything written about the project is English.**
User-facing strings live in `values/` (Russian, the source) and `values-en/` (the
translation), and the reader chooses the language in the app. The documentation, the code,
the identifiers, the comments, the commit messages and the pull request descriptions are
English, so that anybody can read them — and where any of those quotes a button, a menu path
or an error the user will see, it quotes it in Russian, in guillemets, because that is what
is on the screen.

Three deliverables in one repository:

```
android/     Kotlin / Compose / Glance, six Gradle modules; logo/ beside them holds
             the logo's generators, which write the launcher icons into
             app/src/main/res (its README says how)
server/      FastAPI + aiogram in one process, one database, Alembic migrations
tools/console/ Python 3.12 / Textual developer console; its own uv lock and environment,
             independent of the server package and Android runtime
api/         thin Vercel entry point that re-exports server/app/main.py
Dockerfile   the host target's image (server/app/host.py), built from the root:
             the whole app over HTTP/2, chosen instead of Vercel; server/Dockerfile
             is docker-compose.yml's
proto/       the v2 contract (package lessons.v2), checked and generated by Buf from
             buf.yaml and buf.gen.yaml at the root; its Python is committed under
             server/app/contract/, and app/rpc and app/rest serve it beside v1
docs/        eleven documents plus an index (docs/README.md), all English; ten are current,
             and history.md is the record of every batch HANDOVER.md has handed on;
             docs/diaries/ holds the per-platform reference pages of diaries.md;
             docs/specs/ holds designs agreed with the owner before they are built,
             and each sub-project's implementation plan beside its design;
             docs/app/ (the in-app guide) and docs/legal/ (the terms and the privacy
             policy) are product text the APK bundles, Russian source and English twin
```

There is no npm, no Node and no web frontend — with **one** deliberate exception:
`server/app/api/diary_web.py` serves a single server-rendered sign-in form at `/diary/signin`,
because a password typed into a Telegram chat is in the chat history, on Telegram's servers
and in that phone's backup, and deleting the message undoes none of it. No JavaScript, no
cookie, no build step. Do not grow it into a second admin surface: anything the bot can
express belongs in the bot.

`requirements.txt` at the root exists only because Vercel's Python builder does not read
`pyproject.toml` from a subdirectory. It is a lock (#192) — every package the function can
import, at one exact version, for CPython 3.12 on Linux — compiled by `uv pip compile` from
`requirements.in`, which must stay level with `pyproject.toml`. The lock's header is the
command; never edit a pin by hand. CI installs the lock too, so the tests run on what deploys.
`server/requirements-host.txt` is the host target's lock: its server and nothing else,
compiled from `requirements-host.in` against `requirements.txt` by the command in its
header, for every platform, so the two cannot disagree (`test_host_image.py`); the root
`Dockerfile` and CI's «Host» job install both, and Vercel neither sees nor imports it.

- Serialize pyvoy receive delivery and keep ASGI Future completions valid across cancellation; observe abandoned sends and stop only idle WatchClass on disconnect (`test_host.py`, #728).

#### Commands

Python 3.11+ (`.python-version` says 3.12, CI runs 3.12), JDK 21, Android SDK with
compileSdk 37. Gradle comes from the wrapper — `./gradlew` works on a fresh clone.

Server, from `server/`:

- `python3 -m venv .venv && .venv/bin/pip install -r ../requirements.txt -e ".[dev]"` — setup,
  CI's own install (#192), in each working tree's own `server/`, a `git worktree` included:
  the install is editable, so a borrowed venv tests the tree it was made in, and
  `conftest.py` refuses to start when it would (#312)
- **`ruff check app tests scripts migrations`** — exactly what CI lints; `ruff check .` from
  `server/` covers the same tree
- **`pytest -q -n auto`** — 3916 tests, six of them skipped unless a
  host is running (`-m host`, CI's «Host» job), plus eleven PostgreSQL-only lock
  checks skipped on SQLite, and **the exact command
  CI runs**. Not `python -m pytest`, which is what this line used to say: the `-m`
  form puts the current directory on `sys.path` and the bare one does not, so a
  `from tests.test_api import …` in a test file passes locally and fails at
  *collection* on CI with «No module named 'tests'» about a directory that is plainly
  there. That shipped once. `tests/test_test_imports.py` now refuses a test module
  that imports another one at all — a shared fixture belongs in `conftest.py`, which
  pytest loads by path rather than by import
- **`python -m mypy`** — one question, of all 242 modules, in seconds: does anything reach
  for an attribute its type does not have? Configured in `pyproject.toml`, where every
  other error code is switched off by name with its count and its reason. A CI step since
  27 September 2026, right after ruff, because the owner asked for it through that day's
  audit (#210) — and still worth running before you push: seconds here, minutes there
- **`python scripts/check_test_counts.py server --junit work/pytest.xml`** — compare the
  completed suite's default JUnit report with the measured facts in `docs/counts.json`
- `python -m pytest -q tests/test_schedule.py -k parity` — one file, one test
- `python -m uvicorn app.main:app --reload` — run it; add `--host 0.0.0.0` for a phone to
  reach it
- `python -m app.host` — the host target: the same app over HTTP/2 under pyvoy, with native
  gRPC and, with `LESSONS_STREAMING=true`, `WatchClass`; `--server hypercorn` is the
  fallback. Needs `pip install -r requirements-host.txt` beside the dev install. Without
  `LESSONS_TARGET`, which only the root `Dockerfile` sets, it runs on the local defaults
- `LESSONS_HOST_URL=http://127.0.0.1:8000 LESSONS_HOST_DATABASE_URL=sqlite+aiosqlite:///…
  pytest -q -p no:xdist -m host` — the tests of a running host (`tests/test_host_live.py`,
  with grpcio from `.[host-check]`), which every other run skips; CI's «Host» job runs them
- `python -m scripts.seed_demo` — demo class, join code `DEMO24`
- `DATABASE_URL='postgresql+asyncpg://…' .venv/bin/alembic upgrade head` — schema; never
  from inside a request

Contract, from the repository root, with Buf 1.73.0 fetched by hand (`docs/build.md`, «The
v2 contract and Buf»; the binary never enters the repository):

- `buf lint`: the STANDARD rules, as CI's «Contract» job runs them
- `buf generate`: rewrites `server/app/contract/` and
  `android/core/data/src/main/contract/java/` from `proto/` and the locked google.rpc input.
  Commit both generated trees with their inputs; CI regenerates and diffs both
- `python -m pytest -q tests/test_contract.py` (from `server/`): what Buf cannot check.
  Every method's REST binding, credential, least role and idempotency, against the resource
  map of `docs/specs/2026-10-04-contract-v2-design.md`. Buf reads no options, so an edit to
  that map **is** a breaking change (#299). Beside it, `test_contract_json.py` holds the
  documented JSON against the runtime and `test_contract_mirror.py` holds the messages level
  with the v1 schemas they mirror

Android, from `android/`:

- **`./gradlew test`** — all JVM unit tests across the six modules
- `./gradlew :core:model:test --tests '*ScheduleEngineTest*'` — one module, one class
- **`./gradlew assembleDebug`** and **`./gradlew assembleRelease`** — CI builds both on every
  push, because R8 and resource shrinking are where "worked in debug" stops being true
- **`./gradlew detekt`** — static analysis of the Kotlin in all six modules (#210), without
  type resolution; fails on any finding the module's `detekt-baseline.xml` does not hold.
  Fix a new finding, or `@Suppress` it in place with the reason — the baseline is the past
- **`python ../server/scripts/check_test_counts.py android --root .`** — compare the completed
  JVM reports with the measured module totals, counting variant copies once
- `./gradlew detektBaseline` — rewrites all five baselines from the code as it stands; use
  it for reviewed moves/removals and refresh sibling budgets in the same pull request.
  `docs/build.md`, "detekt", has the rest
- `./gradlew lint` runs the AGP Android lint; CI does not, so do not report it as a gate
- `./gradlew :core:designsystem:connectedDebugAndroidTest` — the one instrumented source set
  (#110), on a running emulator or a connected phone. Not a CI gate: CI has no device, and a
  gate that cannot run is worse than none

The app is set in **two** bundled faces, both under
`core/designsystem/src/main/res/font/` and both carrying one axis, `wght`:
`google_sans_flex.ttf` draws Latin and digits, `onest.ttf` draws Cyrillic, and
`FallbackTypeface.kt` chains them with `Typeface.CustomFallbackBuilder` because neither a
Compose `FontFamily` nor a font-family XML chooses by coverage. API 26–28 cannot express a
custom chain and get Onest alone. Google Sans Flex has **no Cyrillic at all**, which is why
the second file exists: while it was alone, every Russian word came from the device's
fallback beside digits from the bundle. `FontAxisTest` holds all three halves — the pair
draws Russian, neither carries an axis nothing varies, and no file is bundled unnamed.

- **Match late authentication refusals to the address and bearer actually sent, and compare before removal inside the persistence boundary** (`ManageMembershipTest`, `DiaryTokenOwnershipTest`, #747/#753).

- **Keep current agent paths and test names resolvable** (`test_instruction_references.py`, #661); Server runs for every changed path because this guard inventories the whole tree.
- **Baseline rewrites keep or lower their sibling budget, refreshing accepted IDs in the same reviewed PR** (`DetektBaselineBudgetTest`, #635); both manual and current IDs consume it.

- **Keep primary gate declarations level with CI and allowed command prefixes** (`test_gate_lists.py`, #659).

The local console starts with `uv run --project tools/console lessons-console`.
From `tools/console/`, its independent gates are `uv run --locked ruff check lessons_console tests`
and `uv run --locked pytest -q`; fake processes and a headless pilot require no SDK.
See [its README](../tools/console/README.md) for preparation, cancellation and scope.

- Serialize Host startup with queued/running preparation or generation, and guard the post-queue/prelaunch boundary too (`test_console_6c.py`, #784).
- Revalidate the Host session and generation after an asynchronous listener probe so Stop cannot leave a marker check eligible to start (`test_host_check_race.py`, #787).

CI (`.github/workflows/ci.yml`) is: ruff, mypy, pytest (`-n auto`), `./gradlew test`, both
assembles, and `./gradlew detekt` after them; and, when `proto/`, `buf.*` or
`server/app/contract/` changed, the «Contract» job: `buf lint`, `buf breaking` against the base,
and the check that the committed generated code is what `buf generate` writes; and,
whenever the server job runs, «Host», under pyvoy and under hypercorn: `python -m app.host`
started on SQLite, asked over native gRPC by `tests/test_host_live.py`; the path-filtered
«Console» job runs its lint and fake-process tests on Linux and Windows; and last, «CI», which
needs every job before it, runs whatever they ended as, and passes only when each one
succeeded or was skipped. It is the one check `master` requires, through the repository
ruleset that requires it, which the repository admin role can bypass (#424). The gates are
not required by their own names because «Host» is a matrix: a job its `if:` skips is reported
once, under the unexpanded `Host (${{ matrix.server }})`, so naming a skipped matrix leg
as required would leave «Expected» forever. Server and Host currently run on every changed
path; the aggregate also covers future conditional jobs (`docs/build.md`, «The check
`master` requires»). Nothing else. `apk.yml` builds an installable APK on demand or on a `v*` tag;
`reminders.yml` is a fallback clock, not the clock (see below). The workflows work — do
not edit them casually. The repository is public, so standard runners cost nothing; what
the workflows still carry from the months it was private is in `docs/build.md`, "Actions
minutes", and it is worth reading before undoing any of it — `-n auto` is there because a
full run was twenty-one billed minutes, and a short artifact retention because a full
artifact store reported a passing build as red. **Retention is no longer asked for in any
workflow**: this repository's own setting is lower than anything they requested, so every
`retention-days:` was silently reduced under a warning while three documents went on
quoting the number that had been asked for.

#### Architecture

Read `docs/architecture.md` before any cross-cutting change; it is current and it explains
the decisions, not just the layout.

**Two shells write, over one set of services.** The bot is the admin panel, and a linked
phone runs the same class through the API: the edit routes (`/api/v1/homework`, `/overrides`,
`/events`, `/days` — homework, substitutions, events, special days, editor and above; there
is no `/api/v1/edit` prefix) and `/api/v1/manage` (subjects, bells, the timetable,
devices, access requests, terms, the class itself — admin, and owner to delete it). Both
take the **device token** and ask `linking.effective_role` for the linked account's role on
every request, so an unlinked phone changes nothing of the class's. The rest of what the
API writes is personal (`public.py`: the linked account's own tasks and ticked-off
homework, whatever its role, and a phone unlinking itself; `/join` mints the device token)
and a family's diary (`/api/v1/diary`, with the **diary token**). That is the API. Of its
writes, the app itself makes only `/join`, `/me/unlink`, `/manage` and the diary's today, so
homework, substitutions, events, special days, personal tasks and ticked-off homework come
from the bot or another client of the API (#324, #331). `docs/architecture.md` has
the table.
Telegram already solved identity, so there is still no admin web panel, no session cookies
and no password reset — a phone has no rights of its own, only its account's — and the cost
is still real: anything the bot cannot express does not exist. `server/app/services/` holds
the rules both shells call — two thin shells over one implementation, because two
implementations of "rename a subject" disagree within a month — and **nothing under
`services/` may import `app.bot`**, directly or through another `app/` module: a rule that
lives in the bot is a rule the phone does not get, and a service that pulls aiogram in puts
it on the API's cold start. The role ladder lives in `services/roles.py` (`bot/roles.py`
re-exports it) and the wording both shells print in `app/wording.py`;
`tests/test_service_layering.py` holds the rule.

Server modules:

- `models.py` — the whole SQLAlchemy 2.0 domain in one file
- `schedule.py` — template + overrides → concrete days. No FastAPI, no aiogram imports, and
  it must stay that way: that is why its tests run in seconds
- `di.py` — the dishka container both shells draw from: `Settings` and the session
  factory at app scope, one `AsyncSession` per HTTP request or Telegram update. An
  endpoint asks with `session: FromDishka[AsyncSession]`; the bot's `ContextMiddleware`
  opens the update's scope itself — **not** `setup_dishka`, which registers one middleware
  on every observer and so opened two *sibling* scopes per message, either of which could
  hand out a second session nothing commits — and it reads `container()` per update rather
  than capturing one, because `api/telegram.py` caches the dispatcher for the life of the
  process. It still commits there, because for a handler that is the finish line — but
  only for one whose reply cannot lose its write. A handler that writes through a service
  and then replies commits right after the write instead: the middleware's own commit runs
  only once the handler returns, and rolls back when it raises, and a reply Telegram
  refuses — an edit that changes nothing, a message already deleted — raises. It is
  built with
  `STRICT_VALIDATION`, so a second provider for a type is an error rather than a silent
  shadowing. Do **not** import `dishka.integrations.aiogram` from it — that pulls aiogram
  onto the cold-start path of every request, which is the thing `main.py` and
  `api/telegram.py` already go out of their way to defer
- `services/` — the rules, as async functions over a session, and nothing may import
  `app.bot`. A write leaves the commit to its caller, which commits it together with its
  audit line, and a v2 handler cannot commit at all (`invoke` does). What still commits
  inside itself does so either because its write has to stand whatever the caller does next
  — a counted attempt, a spent unit, a phone's last call, a dead diary credential, a tick's
  claim; `rpc/call.py` names those a v2 call meets — or because only the bot or the tick
  calls it, as `linking.link_device` and `calendar.rotate_calendar_token`; v2 calls none of
  those until its commit moves out, as 3b-4 moved the tasks', the ticks', the link code's and
  the feed secret's, as 3b-7 moved a diary session's opening and closing, and as 3b-8 moved
  the diary corrections'.
  `services/manage/` is running a class, one module per screen named like the shells'
  (`subjects`, `bells`, `devices`, `classes`, `requests`, `journal`, `terms`, `timetable`,
  `special_days`, `search`): each does the check, the write and the audit line with its
  Russian wording, and a refusal is an exception carrying facts, never a sentence, so each
  shell keeps its own words — «Предмет … уже есть» in a chat, a `409` on the wire. The rules
  v2 shares with v1 live here too: `join.py` (the join flow, refusing with facts),
  `window.py` (the year's window and its tag), `clock.py` (the class's clock, the date
  bounds, a list's `window`, and `wall`, a stored stamp on the class's clock),
  `manage/classes.py`'s
  `member_names` and `update` (the card's patch, the name recomposed), `manage/subjects.py`'s
  `dictionary_of` (the read that adopts nothing) and `update` (the rename-then-details
  patch), `manage/bells.py`'s `update` (the rename, the rows, then the default),
  `manage/timetable.py`'s `import_paste` (the parse, the conflicts, and a preview that writes
  nothing), `manage/requests.py`'s `approve` (the role sent or the one asked for, through
  `access.approve_request`, whose `GrantRefused` says `why`), `directory.py`'s
  `school_regions` (the anonymous directory's order of checks, one bucket for both
  versions), `tasks.py`'s `create_task`, `update_task` and `set_homework_done` (a task's
  homework of this class only, its reminder on the class's clock, a patch with `done`, a
  tick set rather than toggled), `homework.py`'s `homework_of`, `due_between`, `put`,
  `create`, `update` and `delete` (one assignment per subject per day, its line and its
  notice), `events.py` (what an event stands in for when nobody says, its line and its
  notice), `manage/special_days.py`'s `put_day` (the one write of a day's mark, which v1,
  v2 and the bot make, its line and its notice through `set_day` and `update_day`),
  `substitutions.py` (the three questions a substitution is asked, as facts, its line and
  its notice), `diary.py`'s `register` (a phone's session kept and counted on both diary
  limiters, refusing with facts), `target`, `sealed_form`, `window` (a diary read's days,
  from the diary's own today) and `DiaryService`'s `student`, `child` and reads of one pupil,
  `diary_corrections.py`'s `listed`, `correct`, `reset` and `clear` (what a child with no scope
  may do, every correction checked before any is written, nothing committed, over
  `diary_overrides.check_correction`),
  `linking.py`'s `link_code_for`, `deep_link` and `unlink_self`, `calendar.py`'s
  `feed_url`, and `audit.py`'s `older_than` (a page keyed on its last line); the limiters
  are `security.py`'s, one instance each, and the sentences both versions answer with (the
  join's four, the diary's «disabled», its sessions' three, its unknown pupil and its
  corrections' four, and the
  subjects', the devices', the bells', the
  import's, the zone's, the access requests', the directory's, the tasks', the ticks', the
  homework's, the events', the days' and the substitutions' refusals, and the notices to the
  class) are
  `app/wording.py`'s.
  `gone.py` is what a row another writer deleted between a write's read and its commit
  means to every shell (#384): «not found», never a server error and never a reason to make
  the row again; its `committed` is the bot's commit, which rolls back and answers `False`
  on a `StaleDataError` rather than raising out of the handler.
  A class update flushes before its audit entry, including a journalled same-value write (#662).
  Parent references lock before children; schedule deletion locks exclusively, rechecks references, then cascades (`test_stale_writes.py`, #677/#678).
  The tick runs `health.py`'s self-check after the digests and the sweeps and before the
  diary keep-alive: four fixed checks and one per «Сетевой город» region in use, each by its
  route, what each said last in `health_checks`, and the owner's alerts on a change; the
  owner's «📊 Проект» reads `project_stats.py`, which writes nothing.
- `api/` — `public.py` (the phone's reads and its own writes), `edit.py` (the day-to-day
  writes), `manage/` (running the class, one module per resource over
  `services/manage/`, with `_common.py` holding `Actor` and the one role dependency per
  level), `diary.py`, `cron.py`,
  `telegram.py` (webhook), `deps.py` (device-token auth), `routing.py` (the route class
  every router here is built with: dishka's wrapper carries its own globals, so under
  `from __future__ import annotations` FastAPI could not resolve an endpoint's
  `-> Response` and took the name for a response model — a 204 route made that an
  `AssertionError` at import, and every route without an explicit `response_model=` would
  have had a schema built from a string; it also rolls back a write whose row another writer
  deleted mid-write and answers the `404` its own `GONE` names for that path, #384)
- `bot/` — aiogram routers, roles, keyboards, renderers. «⚙️ Класс» is `handlers/manage/`,
  one module per screen, each with a router of its own included in one written-down order
  by the package's `__init__`. `handlers/start/` and `handlers/content/` are packages the
  same way, and `manage_render/` and `manage_keyboards/` mirror the screens; each feature
  outside «⚙️ Класс» has its own `*_render.py` and `*_keyboard.py` beside
  `render.py` (which re-exports `app/wording.py`) and `keyboards.py`.
  Every handler there says what it needs with
  `@needs(Role.X)` (`handlers/manage/_common.py`) under its `@router…` line — one decorator
  instead of seventy-two copies of the check, and a decorator rather than a filter or a
  middleware flag because the check has to travel with the function: a failed filter hands
  the update on instead of refusing it, and the tests that press every step as a
  наблюдатель call the handlers directly. A refusal is an alert for a press, a sentence for
  a command, and a dropped form with no answer for a step (`step=True`).
  The weekly template has **two** editors and both are wanted: `handlers/timetable.py` pastes a whole weekday (fastest way
  to enter a term), `handlers/editor.py` changes one lesson with buttons. They share one
  grammar (`services/timetable_io.py`) and one set of mutations
  (`services/timetable_edit.py`) — the editor's ‹ › pager and «⏱ Перемены» switch live in
  the callback payload, never in FSM state
- `providers/` — the two foreign services, each behind `client.py` / `mapper.py` /
  `models.py`. `petersburg/` is the electronic diary: nothing above `models.py` knows the
  words `p_educations[]` or `X-JWT-Token`. `dadata/` is the school directory, a search over
  the ЕГРЮЛ company register, because no downloadable register of Russian schools exists;
  without `DADATA_TOKEN`
  it refuses at the door and the bot asks for the name to be typed, exactly as the diary
  refuses without `DIARY_SECRET`. The diaries are one table, `providers/diary/registry.py`'s
  `TABLE`, a row per provider, which every question about a provider key reads — the binding,
  the features, the corrections' scope, the keep-alive, the route through the proxy or
  direct — and a session whose key no row answers is read by nobody
- `contract/` — the Python `buf generate` writes from `proto/lessons/v2/` (and googleapis'
  `google/api` and `google/rpc`). Never edited by hand, since every regeneration deletes and
  rewrites it. Skipped by ruff and mypy, and on the API's cold path on purpose since v2 is
  served: `tests/test_contract.py` holds that in a fresh interpreter
- `rpc/` — v2's handlers, one module per proto service, over `services/`, and what every
  method shares: `methods.py` (each method's facts, read from the descriptors), `gate.py`
  (client version, then the bearer, the link and the role), `call.py` (`invoke`: the gate,
  one dishka scope, the handler, the one commit, then the effects; and `stream`, which serves
  `WatchClass` with the gate in a scope of its own for every check and no session held
  between; and `GONE`, which answers a row deleted mid-write `RESOURCE_NOT_FOUND`, #384),
  `caching.py` (`NEVER_STORED`, the one table of answers no cache may keep, which the REST
  transcoder and the Connect adapters both read, so a Connect answer says
  `private, no-store` exactly where its REST twin does, #357, #652), `errors.py` (the one error
  table), `masks.py` (one reading of an `update_mask`, AIP-134), `dates.py` (a list's window,
  a written date's bound, and the date a day is named by, read as v1 reads them) and
  `handlers.py` (which methods are served, and `STREAMS`). A handler never commits and never
  checks a credential; `rpc_app()` mounts the seventeen Connect apps at `/api/rpc`, refusing
  native gRPC over HTTP/1.1 with `415`. May import `services/`, `models`, `schedule`,
  `wording`, `security`, `schemas`, `config`, `crypto`, `di`, `api/deps.py`, the diary
  registry and the diary's error family (`providers/diary/errors`, which the table words),
  the school directory's provider (`providers/dadata`, whose refusals the error table maps),
  `telegram_send` and the contract — never `app.bot`
  or a v1 router, `api/directory.py` among them; `tests/test_service_layering.py` walks it
- `rest/` — the transcoder: one Starlette route per unary method from its `google.api.http`
  rule, under `/api/v2`, calling the same `invoke`; `errors.py` writes Google's error body.
  `main.mount_v2` mounts both and answers `503` under their prefixes if v2 will not import
- `telegram_send.py` — a bot built for one job and closed after it (`build_bot`, `close_bot`,
  `send`, and `notify_class` for a class's subscribers), for the code that is not the bot:
  the tick, v1's notices, v2's (an effect run after the commit) and the self-check's alerts.
  aiogram is imported inside its functions and
  never at the top, so it costs a cold
  start nothing; `app.bot.bot` imports `build_bot` back from it, and
  `tests/test_service_layering.py` holds that it reaches neither the bot nor a shell
- `observability.py` — Sentry's start and its scrubbing hooks, imported only where
  `SENTRY_DSN` is set (`app.main` and the bot's error handler ask first). Every event is
  rebuilt from a list of what may leave: an exception's type and stack, the route template,
  the release and the environment; never a body, a header, a query, a message or a local
  (152-ФЗ), which `tests/test_observability.py` proves on an event built from a real request
- `watch.py` — the class-changed bus `WatchClass` streams from: before each flush it collects
  the class of every row written to a window table, a bell period through its schedule;
  `touch` says the same for a bulk statement; the outermost commit publishes, a savepoint's
  release never does, a rollback forgets. Attached by `app.main` only where streaming is on
  (`Settings.streaming_enabled`, never on Vercel); neutral, so services import it
- `host.py` — the host target, `python -m app.host`: the app under pyvoy (or hypercorn) over
  HTTP/2, native gRPC answered at the root too, pyvoy's Envoy told to take the client from
  the connection. It reads the settings before any server starts and never sets
  `LESSONS_TARGET`; nothing on the API's path imports it, pyvoy or hypercorn

Android modules (`android/settings.gradle.kts`):

```
:core:model          pure JVM — domain types, ScheduleEngine, AlertPlanner
:core:designsystem   theme, typography, Compose components
:core:data           Room, domain remotes, REST/Connect, repositories, sync, notifications
:widget              Glance home-screen widget
:app                 screens, navigation, ViewModels
```

Room is the single source of truth; the network only fills it. `:core:data` must **not**
depend on `:widget` — the timetable repository's `onDataChanged` tells the widget it has new
data, after the background sync and an in-app refresh alike, by broadcasting
`com.lumenpearson.lessons.action.DATA_SYNCED`, precisely so the dependency does not have to
be circular.

There are **two** Room databases: `lessons.db`, the class cache, and `diary.db`, the
family's own diary, which nothing writes but `DiaryRepositoryImpl`'s successful reads, under
a generation guard that drops a read landing after a sign-out. A phone is in one of three
shell modes — `CLASS`, `DIARY` (a diary and no class, whose home is the diary) or `NONE` (the
first run) — and the periodic class sync is armed in `CLASS` only (#152):
`LessonsApplication` collects `shellMode.syncArming` rather than scheduling on every settings
emission.

**A window is one school year, and a class holds several of them.** `synced_window` says
which years this phone has fetched, `replaceWindow` replaces one and leaves the rest, and
`syncedYears` is what the screens read to tell «нет уроков» from «ещё не загружено». The
table exists because those two cannot be told apart by counting rows — a class made in
March has none before it either way. Three years are kept per class; what goes is the one
furthest from the year holding today, never that year, and its `ETag` goes with its rows.
Only the sync of the current year writes the lookahead row, and the ranged deletes spare
it — but **nothing writes it today**, and the claim that used to stand here is what sent an
audit looking. The server resolves `next_school_day` at most 21 days past the last lesson
*inside the window that was asked for*, and a window running to the school year's end
leaves only June, which is out of season for every class — `services/terms.py` refuses a
term past 31 May, so there is no class it could be in season for. What answers «what is
next» across a gap is `TimetableDao.firstTeachingDayAfter` over the cached year, which is
now a whole year rather than a fortnight; the row's residue is the last days of May.
`docs/architecture.md` says what a server change would have to be, and why it was not made.

There is no Hilt. `Graph` is a small hand-written container a test can swap wholesale.
The application implements GraphOwner and supplies the required transport/version/streaming
configuration to the same container even when a worker or notification initializes first.
Schedule, Join, Me, management, directory and diary expose domain-valued v2 remotes;
strict DTOs/generated lite messages stay below repositories, with v1 retained for
compatibility fixtures. The shared server client signs at send time, and each call
retains its own refusal status or original no-answer exception.

- Only DEVICE_TOKEN_INVALID revokes v2 membership; bare401/CLIENT_TOO_OLD retain cache and tags (`V2MembershipLifecycleTest`, `V2SyncRepositoryTest`).
- Run the complete JVM gate without the release AndroidTest target property; apply `lessons.nativeCheck=true` only to native APK packaging (`test_ci_required.py`, #737).
- Parse apksigner certificate identities across numbered and scheme-labelled output, excluding source stamps and refusing distinct signer identities (`test_ci_required.py`, #740).
- Schedule applies and revocations validate the sent server/token under the membership gate; completed exit/replacement wins (`V2InFlightMembershipTest`, `ScheduleObservationTest`).
- Capture the displayed server/class/bearer before queuing management or unlink actions; generation alone cannot hold the IO-dispatch gap (`ManagementInitiatingOwnerTest`, `DeviceLinkInitiatingOwnerTest`, #758, #761).
- Bind role caches and active Account refreshes to server/class/bearer, treating legacy unowned roles as unknown (`CachedRoleOwnerTest`, `SettingsViewModelTest`, #760).
- Diary cache commits need sent credentials and generation under the local identity gate; complete owned logout cleanup after credential commit (`DiaryAccountTransitionTest`, #762, #763).
- DIARY_CREDENTIALS_REJECTED refuses an already-open session, not its password (`DiarySignInRemainingFailureTest`, `DiarySignInTest`, #759).

#### Conventions already true in this codebase

- **Comments explain why, not what.** Read almost any file here: the comment above a
  decision says what would break without it. A comment that restates the line below it does
  not survive review.
- **Russian in user-facing strings, English in everything written about them.** Both halves
  are load bearing. `values/` is Russian and is the source; `values-en/` is the translation;
  documentation, comments, commit messages and pull request descriptions are English. A
  quotation of product text keeps its Russian and goes in guillemets — «⏱ Сокращённые
  уроки», «Алгебра», «9А» — so a reader can tell a quotation from prose.
- **Every Russian string has an English twin.** `app/src/test/.../ResourceTranslationTest.kt`
  reads both folders out of the source tree and fails on a name missing from `values-en/`,
  on a name only in English, on mismatched format arguments, and on an English `<plurals>`
  that is not exactly `one` + `other`. Android resolves names one by one, so a missing
  translation is not a missing screen — it is one Russian line in the middle of an English
  one, with nothing logged.
- **No commit without lint and tests green.** `ruff check` and `pytest -q` for the server,
  `./gradlew test` for Android; touch both halves and run both.
- **Versions are copied from a project that builds, never guessed.** The header of
  `android/gradle/libs.versions.toml` names where each one came from. The first CI run of
  this project failed on four invented versions that exist in no repository.
- **Commit messages are English sentences that say what the change makes the project do** —
  "Let the class be run from the phone, by the same rules as from the bot". No Conventional
  Commits prefix (none of the 288 commits has one), and the body explains the reasoning and
  names what is left uncovered. No attribution trailer: commits up to 6 October 2026 mostly
  carry a `Co-Authored-By: Claude …` line, none since does, and a new commit adds none
  (`AI_USAGE_POLICY.md`, «Attribution in commits»).
- **Every pull request carries a milestone**, set when it is opened, and so does every
  issue. A remote session can neither create a milestone nor list one, and a local one with
  `gh` could, but creating one is the owner's decision either way — when none of the
  thirteen fits, ask the owner and hand over the title and description already written,
  rather than inventing a version or leaving the pull request bare. The `github-pr` skill
  has the numbers, the one tool that sets them, and the two ways this was got wrong first.
  **Four version milestones are open:** the ninth, `v0.8.0 — On-device checks, 89-region e-diary
  survey`, holds #109–#117 and what #186's walk on an emulator found, the first work that
  needs an emulator or a phone; the tenth, `v0.9.0 — NetSchool e-diary, onboarding via the
  school's diary`, holds PR #140 and its issues, and the external audit of 27 September
  (#190–#213); the eleventh, `v0.10.0 — One contract: REST v2, Connect and native gRPC,
  build console`, holds the programme of `docs/specs/2026-10-03-one-contract-design.md`
  (epic #273), and is the one being worked on; the twelfth, `v1.0.0 — A build somebody
  else can install`, holds epic #127 and the open steps it names. Beside them stand two
  buckets that are deliberately not versions: the seventh, `Dependencies — dependabot
  bumps`, and the thirteenth, `Backlog — not scheduled`, for known gaps and decisions no
  release is waiting for. The first ten were renamed on 25 September 2026, so a title quoted
  from before then finds nothing when searched.
- **A defect that is found gets an issue, always, and before it gets a fix.** The rule is
  new and it is not optional: the moment an audit, a review, a CI failure or a reader finds
  something wrong, it becomes an issue of its own — title saying what is broken rather than
  what to do about it, body carrying the failure scenario, `type:bug`, the `area:` it lives
  in, a `status:`, and the milestone the fix will land in. **Then** the fix. A defect fixed
  inside a batch and described only in a commit body is invisible the day somebody asks
  «has this happened before», and eight bug sweeps' worth of that had to be back-filled by
  hand in #128 to make this repository answerable at all.
  - **The issue and the pull request are tied together**, and the tie goes in the pull
    request: `Closes #NN` (or `Fixes #NN`) in its body. GitHub then links them both ways and
    closes the issue when the pull request merges, so neither side can be left behind. One
    pull request may close several; say each on its own line.
  - **Labels are created by using them** — `issue_write` with `method="create"` makes a
    label that does not exist yet. It does **not** when `parent_issue_number` is passed:
    that path validates the labels first and fails on an unknown one. Create the issue
    plainly, then link it.
  - **The Project board is project 6, «lessons», and it holds every issue and pull
    request.** A remote session cannot reach it — Projects v2 is GraphQL-only and that
    toolset is REST — so there a session controls the labels and never reports an issue as
    «added to the project» on the strength of having labelled it. A local session has `gh`
    with the `project` scope, and there putting the item on the board and setting its
    Priority, Size, Estimate and dates is part of filing it: no rule on the board sets those.
    Its «Auto-add to project» has filtered on `is:issue,pr`, closed items included, since 4
    October, but #294's item, which it did add, showed in neither the board's views nor its
    item list until it was deleted and added again, so read the board back after filing. The rule for every field is the project's README; the `github-pr` skill, «The
    board», has the commands.
- **There are issues now, and until #85 there were none.** Forty-two were opened in one go
  to give the history and the backlog a shape the milestones alone could not: twenty-three
  closed, describing what was built and what each bug sweep found, and nineteen open, which
  were then the whole of what was left. Read the open ones before planning a batch — several say
  what was *deliberately* left and why, so that a later session does not re-discover a
  decision as if it were an oversight. The labels are `type:` (feature, bug, chore,
  research, decision, epic), `area:` (android, widget, server, bot, db, ci, docs, design,
  data), `status:` (now, next, someday, done) and `needs:` (device, owner). The board
  is the owner's (project 6, above); these labels are what its saved views filter on, and
  its fields are what a local session keeps filled.
- **A release explains itself, fix by fix.** When a version is tagged, the notes name every
  change in it with **its issue and its pull request** — «what was wrong, what it does now,
  #NN / #MM» — rather than a list of commit subjects. The milestone is what says which
  changes belong to the release, so it is set before the tag rather than after, and the tag
  is the version the milestone is named for. The `release` skill has the order and what the
  notes may not claim. Nothing in this repository has ever been tagged or released, so the
  first one sets the pattern for every one after it.
- **Say what is not covered.** The README has an "Honest status" section and it is honest on
  purpose. "Written, never run" is a legitimate status; a claim that something was
  verified when it was not is not.
- **A new kind of test, a new CI check or a new shape of the build starts from
  `docs/engineering.md`.** It reads this project against the engineering practice Airbnb has
  published under one standard — a practice is taken only where it beats what is already
  here — and says where this project is already ahead, what is left under epic #626, and
  what was dropped and why. A proposal that brings back a dropped one says why its reason no
  longer holds.
- **A trap that a test or a lint rule holds is one line here, naming what holds it.** Only a
  trap nothing holds gets its paragraph, and the pull request that fixes a defect says «what
  holds it» — a test, a rule, or «nothing can, because …» (the template). #648 is the cut of
  this file to that rule.
- **Test at the cheapest layer that can hold the question.** `:core:model` before a view
  model, a view model before a screen, a screen at a state built by hand before an
  interaction, and never a Compose test for arithmetic. The `android-tests` agent has the
  Android half, `server-tests` the server's.
- **A server change is read against the APKs already installed.** A merge to `master` deploys
  itself and an installed app updates when its owner says so: nothing is removed or renamed
  in what `/api/v1` answers, no new required field appears in what it is sent, and a v2 change
  passes `buf breaking` or says why the break is safe. The pull request template asks it.

#### What will bite you

- **Current suite totals agree with `docs/counts.json`, regenerated only from complete successful reports** (`test_counts.py` and both CI post-run checks, #660).

- **PostgreSQL test clusters need Unicode case conversion** (`test_search_folds_case_for_cyrillic_too`); the `C` locale does not satisfy it.

- **The server has no clock.** On Vercel nothing runs between requests, so there is no
  scheduler, no background task and no `asyncio` loop that survives a response. The morning
  and evening digests are driven from outside by whoever calls `GET /api/v1/cron/tick`
  with `X-Cron-Secret`. The endpoint marks a digest sent **before** sending it, and works
  from "what is due and not yet sent today" rather than "did the last tick fire" — so a
  tick that dies halfway does not send twice and a tick ten minutes late still sends.
  Anything you are tempted to schedule in-process belongs in that tick instead.
  The tick runs the self-check (`services/health.py`) after the digests and the sweeps and
  before the diary keep-alive, which writes to `OWNER_IDS` when a check changes; when the
  whole server is down, only the external cron's own failure email can say so
  (`docs/deploy.md`, «The external cron»).
  **The caller is an external cron service, not GitHub.** `.github/workflows/reminders.yml`
  asked for a tick every five minutes and delivered 6.7 a day over five days of
  measurement, in gaps of two to six and a half hours — GitHub runs schedules on a
  best-effort basis and that is what the effort came to on a private repository. It still
  asks for five minutes, because public runners cost nothing and the throttling may well
  differ, but until that has been measured again it is the fallback: the promise the bot
  makes («в течение примерно пяти минут») is kept by the external cron in
  `docs/deploy.md`.
- **A deployment refuses to start rather than keep a local default.** `get_settings()`
  raises `DeploymentNotConfigured` when `VERCEL` is set, or `LESSONS_TARGET` (the host
  image's marker, `host` and nothing else), and any of `DATABASE_URL`,
  `BOT_TOKEN`, `WEBHOOK_SECRET` or `RUN_BOT` is missing or unusable, or `OWNER_IDS` or
  `TIMEZONE` is set to a value that cannot be used — an `OWNER_IDS` with no readable id, a
  `TIMEZONE` that is not a zone. An empty `OWNER_IDS` is left alone on purpose
  (`test_an_empty_owner_ids_is_left_alone`) and an unset `TIMEZONE` takes `Europe/Moscow`.
  It lists every problem at once, because finding the next costs another deploy — with one
  exception: `WEBHOOK_SECRET` is asked about only once `BOT_TOKEN` is set, since without a
  token there is no webhook to protect (#331). This is
  not tidiness: `DATABASE_URL` set for one Vercel environment and not the other left the
  SQLite default standing, and the only thing anybody saw was
  `ModuleNotFoundError: No module named 'aiosqlite'` out of SQLAlchemy's sqlite dialect —
  a message naming neither the setting, nor the environment it was missing from, nor this
  project. The check hangs on `VERCEL` and `LESSONS_TARGET` because each is a deployment's
  statement about itself, and a `LESSONS_TARGET` that names no target is refused; guessing
  "this looks like production" anywhere else would one day refuse to start on somebody's
  laptop. **Do not add an optional setting to that list.** `DIARY_SECRET`, `DADATA_TOKEN`,
  `PUBLIC_BASE_URL`, `BOT_USERNAME` and `CRON_SECRET` are empty by design and each already
  refuses in view of whoever it concerns; `SENTRY_DSN` (nothing reaches Sentry) and
  `GITHUB_READ_TOKEN` (the `deploy` check asks GitHub anonymously instead) are two more,
  neither ever a reason to refuse to start. All are logged as switched off at startup
  (`Settings.disabled_features`), which is a different decision from making them mandatory.
  `DIARY_PROXY_URL` (#334) is optional too, and empty is not a switch but a route: no diary
  goes through a proxy, which is right inside Russia. Only an unusable value is announced,
  and never quoted, because it can carry the proxy's password. `DIARY_EGRESS` (#406) beside
  it is optional as well, and best left unset: unset, or `proxy`, means the proxy where the
  URL is usable — for Petersburg and the twelve «Сетевой город» regions marked `via_proxy` in
  `regions.py`, every other region direct — and direct otherwise; `direct` sends nothing
  through it; `relay` is read as `direct` until the relay exists (#408). Only what does not
  take effect as written is announced, never a value. `providers/diary/registry.route` is the
  one place that answers which way a server is reached.
  `MIN_CLIENT_VERSION` is optional as well — empty means no minimum, and a request without
  `X-Lessons-Client` is never refused — and it is not a feature switched off, so it is in
  neither list. `LESSONS_STREAMING` is optional too — off unless `true`, and never on
  Vercel whatever it says. What Vercel says about the running deployment — `VERCEL_ENV`,
  `VERCEL_GIT_COMMIT_SHA`, `VERCEL_GIT_REPO_OWNER`, `VERCEL_GIT_REPO_SLUG` and
  `VERCEL_REGION` — is no setting at all: `config.deployment()` reads it from the environment
  alone, never from `.env`, and off Vercel it is empty.
- **A bulk statement on a window table must touch the bus.** `WatchClass` hears a class
  change through the session (`app/watch.py`), and an `update`, `delete` or `insert`
  executed directly never passes through the unit of work. Whoever writes one on a table a
  schedule window is read from calls `watch.touch(session, class_id)` in the same function,
  or a phone watching the class never learns of the change; `tests/test_watch.py` walks all
  of `app/` for them, the bot included, and names the function that forgot.
- **The widget's size ladder has twelve rungs, and the count is the point.**
  `WidgetSizeClass` (in `:widget`) declares twelve breakpoints because the launcher and
  Glance both pick the **nearest** breakpoint by squared distance, not the largest that
  fits. With five rungs, a 4-cell-wide widget taller than about 471 dp landed on the narrow
  110×300 column and drew half a screen of one column. Do not remove an intermediate rung to
  tidy the enum; `WidgetSizeClassTest` reproduces the launcher's rule and will say so.
- **A phone gets into a class two ways, and one of them is not read-only.** The
  class code (eight characters) buys an anonymous, read-only token. A personal
  code from the bot's «📱 Подключить телефон» (ten characters, fifteen minutes,
  one phone) buys a token already linked to the account that minted it, so it
  writes with that account's role — checked per request, never cached. Both go
  into the same `code` field of the same `POST /api/v1/join`; they cannot
  collide because the lengths differ, and the class code is looked up first.
  `SchoolClass.join_mode` decides whether the class code opens anything at all;
  switching it revokes no device, in either direction, and three screens promise
  that out loud. A `403` from `/join` means the class takes invites only — it is
  deliberately *not* counted against the throttle, because that caller had a
  real code.
- **There are two independent bearer tokens.** The device token from `POST /api/v1/join`
  (`api/deps.py:current_device`) and the diary session token from
  `POST /api/v1/diary/session` — a session the phone opened with the diary itself — or the
  older `POST /api/v1/diary/login` (`api/diary.py:current_diary`). A phone can be joined to a class
  without a diary account and signed in to a diary without a class; neither implies the
  other, and one token meaning both would have to be re-minted whenever either half changed.
  They go in the same `Authorization: Bearer` header on different endpoint families — check
  which one an endpoint depends on before moving it.
- Petersburg sessions stay in request-local Cookie headers; named httpx/HTTP 422 deprecations fail pytest (`test_a_call_carries_its_own_session_in_the_request`, `filterwarnings`, #391).
- **The diary needs `DIARY_SECRET` or it does not run.** The upstream session — Petersburg's
  token or «Сетевой город»'s bearer and cookies, however it arrived — is
  the one stored credential that cannot be a hash (it is replayed upstream on every call),
  so it is sealed with Fernet — `app/crypto.py`. No key means the feature refuses at the
  door rather than falling back to plaintext, because a silent fallback is invisible and
  deployments stay in that state for years. Refusing at the door also means touching nothing
  behind it: with no key every seal reads as unreadable, so `services/diary.unusable` expires a
  session only when a configured key cannot open it, and a request with a diary token is
  answered «disabled» before the token is looked at. Until #302, a lost key expired every
  session it was asked about, for good. `tests/conftest.py` sets one; a test that wants the
  feature *off* patches it away.
- **Run the migration BEFORE the merge that needs it.** A merge to `master` deploys itself;
  `alembic upgrade head` is run by hand. Between them is a window where the code knows a
  column the database does not, and that window has already taken production down: the new
  columns on `classes` landed first, nothing failed at startup, and the first ORM read of a
  class did — which for the bot is the middleware, so every update died. Every revision
  after `0001` is additive, so applying it to the *running* code is safe; the other order
  never is. `GET /api/v1/warmup` answers `{"status": "degraded", ...}` when the database is
  behind and names both revisions (`app/db.py:EXPECTED_REVISION`, pinned to the real head by
  `tests/test_schema_version.py`), and `{"status": "degraded", "detail": "База впереди
  кода…"}` in the window the correct order creates. `/api/v1/health` deliberately opens no
  connection, so it cannot tell you this.
- **Apply migrations through the Neon connector, from here.** The owner does not run
  `alembic upgrade head` by hand and this session has no `DATABASE_URL`; the project is the
  one named `lessons` on the Neon MCP server — the account has two, so read the name rather
  than guessing an id, and the id itself stays out of the repository — and `0005` through
  `0019` were all applied that way, and from `0018` on each went to the Neon branch `preview`
  first, when its pull request was pushed, and to production before the merge; every revision
  now goes that way. It is not alembic running — it is the revision's DDL executed as one
  transaction, with `alembic_version` stamped in the same transaction — so three things
  follow. Take the DDL from the model rather than writing it out: `CreateTable(...).compile(
  dialect=postgresql.dialect())` prints exactly what `create_all` would build, which is what
  the revision is supposed to produce. Read the database's state first and stamp it last, so
  a half-applied revision cannot claim to be whole. And say what a revision destroys before
  running it — `0006` deletes every row of `diary_sessions` on purpose, and that is a
  sentence the owner needs *before* the transaction, not after.
##### The Alembic chain through 0019

- **Migrations are Alembic and the head is `0019`, applied before the merge of the monitoring pull request, as `0018` was before stage 3b-1's; `0015` to `0017` were applied on 26 September 2026, before #140's merge.** `0001` is a guarded
  `create_all`, `0002` widens Telegram ids to 64 bits, `0003` adds tasks/reminders/links,
  `0004` adds diary sessions, `0005` adds `bell_schedules.canteen_after_index`, `0006`
  encrypts the diary credential (and **deletes** the existing sessions, on purpose) and adds
  the per-member diary columns, `0007` adds the two class foreign keys `0006` left out,
  `0008` gives a class a number (1–11) and cuts its year into quarters or half-years,
  `0009` adds the corrections a family lays over the diary, `0010` gives a class its join
  mode and adds the personal connect codes, and `0011` tightens two `diary_overrides`
  timestamps `0009` left nullable while the model builds them `NOT NULL` — a no-op on this
  database, because the DDL for `0009` came from the model, and not one on a deployment
  that ran the chain through alembic. `0012` does the same for eight more timestamps in
  seven tables that `0003`, `0004` and `0006` left loose — and on this database it was
  **not** a no-op: all eight really were nullable, and all eight held zero nulls, so it
  tightened them and rewrote nothing. `0013` adds `uq_homework_per_subject_per_day`
  and was **applied after the merge, not before** — see the constraint rule
  below; on this database it deleted nothing, because `homework` held no rows
  and therefore no duplicates. `0014` widens `day_overrides.kind` from
  `VARCHAR(9)` to `VARCHAR(10)`, because `DayKind` gained `SELF_STUDY` and a
  `SAEnum` stores the member **name** — the column is exactly as wide as the
  longest one, so adding a kind is a migration rather than a line. It is the
  ordinary additive shape and went on **before** the merge; it rewrites no row
  and every existing value stays what it was. `0015` adds the second diary
  provider's columns: `diary_sessions.provider` and `region` (which diary and
  which regional server a session is on, so a session can be matched to its
  class's binding and grouped per origin for the keep-alive without unsealing
  the credential), three keep-alive clocks (`kept_alive_at`,
  `keepalive_attempted_at`, `upstream_ok_at`), and on `classes` the binding
  `diary_region`, `diary_school_id` and `diary_school_name`. All eight are
  nullable and additive — the ordinary shape, on **before** the merge — and
  rewrite no row; a NULL `provider` on an existing session means Petersburg, the
  only diary before the column. Its downgrade expires every non-Petersburg
  session before dropping the columns that tell one apart, so reverted code
  cannot replay a credential at the wrong upstream. `0016` creates
  `usage_counters`: one row per counter per Moscow day, which is how the
  anonymous school directory's share of DaData's daily allowance is spent
  without touching the share the bot's create-class search needs — a table of
  its own, because `join_attempts` is pruned to fifteen minutes on every
  recorded attempt and would cut a day's count to a quarter of an hour. It
  creates a table and nothing else — additive, the ordinary shape, rewrites
  and destroys no row — and goes on **before** the merge, together with
  `0015`; its downgrade drops the table and with it nothing but the counts.
  `0017` changes no schema: it files the corrections over the diary under the
  **child** rather than under a login (#165, the owner's decision of 26
  September) — `diary_overrides.login` keeps its name and holds the scope
  `services/diary_corrections.child_scope` builds, `CHILD:petersburg` or `CHILD:netschool:`
  and the regional server's host and no other shape (a child the diary lists
  outside its own numbering gets no corrections at all), upper case so that
  no casefolded login can ever equal one. It **destroys rows**: every legacy
  «Сетевой город» key (a hash whose region is recoverable at best for authors
  still signed in; only where #140's branch ran), and, wherever two logins —
  or a legacy and a per-child row — corrected the same field of the same
  child, all but the newest (`updated_at`, then `id`); the rest of the old
  Petersburg rows are rewritten to `CHILD:petersburg`. Its docstring carries a
  count per destructive step to read before the transaction, and on
  PostgreSQL it locks the table against writes first. On this database, with
  no correction in it on 26 September, that was nothing, and it went on with
  `0015` and `0016` **before** the merge. On a deployment that holds
  corrections it is better applied just **after** the merge — a key rewrite,
  a third shape beside the column and the constraint: before it, whatever the
  old code writes in the window is filed under a login the new code never
  reads; after it, the rewrite folds the old rows into what was typed
  meanwhile, but a reset made in the window comes back, so the window is
  minutes. Its downgrade is a no-op, and a revert is **not** lossless: after
  any window of older code, run its statements again, or
  `alembic downgrade 0016 && alembic upgrade head`.
  `0018` adds `device_tokens.client_version`, the app version each phone last sent
  to v2 (the server-v2 design, decision 15): one nullable integer column, the
  ordinary additive shape, on **before** the merge. Its downgrade drops the column
  and with it nothing but the versions.
  `0019` creates `health_checks`, one row per check of the tick's self-check
  (`services/health.py`): what it said last, since when, and when the owner was last
  told. One new table and nothing else, the ordinary additive shape, on **before** the
  merge; its downgrade drops the table and with it nothing but what the checks remembered.
  Nothing after `0001` may use `create_all`.
  Beware the enum: `SAEnum(SomeStrEnum)` stores the member **name**, so a `server_default`
  written as `.value` is a string the ORM cannot read back — which on `classes` is a
  `LookupError` in the bot's middleware, i.e. every update at once. `0010` nearly shipped
  exactly that. A model change needs
  a revision — a live database will not grow a column on its own, and lifespan `create_all`
  runs only for local SQLite.
- **A constraint migrates in the opposite direction from a column.** The rule
  above — migration first, merge second — is about code that knows a column the
  database does not, and it is right for every additive revision in this chain.
  A `UNIQUE` or a `NOT NULL` is the other way round: it is the **old** code that
  breaks against it, with an `IntegrityError` nobody catches where a moment
  earlier there was a duplicate. `0013` is that shape and says so in its own
  docstring — it went on *after* the merge of PR #45, and `services/homework.py`
  is written to be correct with or without it so the window in between behaved
  exactly like production did before. `0012` is the safe shape (eight timestamps that already
  hold no nulls) and was applied the usual way, before the merge. Read the
  database before either: `0012` turned out to be a real fix rather than the
  no-op `0011` was, because all eight columns really were nullable there.
- **The weekly template stops when the school says it stops, and twice it did
  not.** `SCHOOL_YEAR_END_MONTH` is 5 and `schedule.py`'s comment says June
  onwards must not repeat the template; nothing read it, so every summer weekday
  drew a full day on the phone, in the widget, in the calendar feed and in the
  morning digest — whose own rule about staying silent on an empty day could
  never fire, because the day was never empty. That was the first half, and
  `_resolve_day` started asking `school_year_bounds`.
  The second half is that **the constant is not the school's answer — the terms
  are.** A class whose «🗓 Четверти» said the half-year ended on 28 May still
  drew lessons on the 29th, the 30th and the 31st, because the dates an admin
  typed decided the term's *name* and nothing else, and 31 May is what
  `SCHOOL_YEAR_END_MONTH` will always mean. `_resolve_day` now asks
  `schedule.off_reason_for`, which reads the class's own terms for
  that year and falls back to `school_year_bounds` only when the year has none.
  The gaps **between** terms are out of season by the same rule, which is how
  the autumn holidays get marked by moving two dates rather than nine days: the
  conventional bounds are contiguous, so a class that never touched them is
  unaffected. A day somebody marked by hand keeps its kind and note, and events
  and homework are kept either way: it is the lessons that are out of season,
  not the day.
- **Committed v1 replies are frozen before optional notices; bot construction and close failures cannot undo them** (`test_a_saved_event_survives_notice_lifecycle_failures`, `test_committed_edit_reply_survives_notification_session_expiry`, #377).
- **Notice warnings keep exception types, never exception values or tracebacks: Telegram request URLs can contain credentials** (`test_a_saved_decision_survives_notice_lifecycle_failures`, `test_a_saved_event_survives_notice_lifecycle_failures`, #723).
- **Class administration retains its parent before writes; diary cleanup, phone-code minting and calendar rotation leave commit to the complete caller transaction** (`test_access_member_parent_races.py`, `test_class_settings_parent_races.py`, #702, #703).
- **Device join retains Class before burning an invite or inserting a token; a known valid code losing its Class is forgiven, not counted as a guess** (`test_join_parent_races.py`, #705).
- **Timetable writes retain Class, canteen writes refresh and retain Class then Bell, and bot lesson input guards service execution with audit and commit** (`test_editor_parent_races.py`, #707).
- **Phone linking retains Class and leaves claim/audit/commit to both bot callers before Telegram success** (`test_phone_link_parent_races.py`, #708).
- **Task writes retain Class then recheck and retain linked Homework through commit; deleting Homework still keeps the task with a NULL link** (`test_task_homework_parent_races.py`, #710).
- **New personal tasks retain Class before INSERT, and bot add/commit share the stale boundary** (`test_task_parent_races.py`, #699).
- **Access requests retain Class before submission or the pending row lock; bot request writes and commits share the stale boundary** (`test_access_request_parent_races.py`, `test_access_request_submission_parent.py`, #697, #700).
- **Audited device revoke/unlink retain Class before mutation; already-revoked retries stay read-only** (`test_device_parent_races.py`, #696).
- **Nonempty subject collection and explicit deletion retain Class before DML; empty collection stays read-only** (`test_subject_collection_delete_races.py`, #695).
- **Subject creation retains Class after its name check and before either Subject or audit is staged** (`test_subject_create_parent_races.py`, #692).
- **Subject renames and audited details retain Class before Subject; repeated details still UPDATE their row** (`test_subject_detail_races.py`, #690).
- **Explicit term writes force row-count checks, and bounds retain Class before Term to match cascades** (`test_term_stale_audits.py`, #688).
- **An audited unchanged retry still forces a row-counting UPDATE; v2 silent no-ops skip it** (`test_unchanged_audit_races.py`, #686).
- **Homework creates and upserts retain their Class through commit** (`test_homework_parent_races.py`, #684).
- **Special-day writes retain their Class and selected BellSchedule through commit; only v2's silent unchanged result skips the guard** (`test_stale_writes.py`, #682).
- **A lesson number needs a bell of its own number, everywhere a lesson is
  written.** The resolver takes a lesson's times from the bell row of the same
  number and drops what has none, so a row at a number the day does not ring is
  stored, logged, announced and drawn nowhere. Three ways in had to learn this
  separately: the week import, the button editor, and — later — the substitution
  (`api/edit.py` and `bot/handlers/content/overrides.py` then, and
  `services/substitutions.py`, which v1, v2 and the bot all ask, now) and the bot's single-day
  paste, which used to write the template itself instead of going through
  `services/structure.apply_timetable`. Check with `timetable_edit.can_ring`,
  and for a dated write use `rung_indexes_on`, because a shortened day points
  at a shorter schedule than the class's usual. Two more ways in were closed
  later: **deleting** a lesson closed the gap in the numbering whatever it
  landed on (bells at 1, 2, 4 lost the fourth lesson onto a third slot that
  rings nothing — `remove_lesson` now renumbers only when every moved lesson
  still rings), and a day could be pointed at a bell schedule with **no rows**,
  which draws nothing at all under a card saying «⏱ Сокращённые уроки» —
  `special_days.put_day`, the one write v1, v2 and the bot mark a day through,
  refuses that now. And when you report what was
  dropped, count the **rows**, not the numbers: `apply_timetable` hands back
  (weekday, number) pairs, because one number under two weekdays — or under
  «чёт» and «нечёт» in one day — is two lessons nobody will see.
- **The diary sign-in ticket pays for an attempt, and an unreadable answer is
  one.** `api/diary_web` spends the ticket before the sign-in so that whoever
  holds the URL cannot sit and guess against the upstream from our address. Only
  `UpstreamUnavailable` — a transport failure or a 5xx, where nothing ever
  looked at what was typed — hands it back. A 200 of HTML must not: a login form
  on Yii refuses a password with the same bytes a captcha arrives in, and this
  diary has never been opened for real, so from here the two are
  indistinguishable. The page says «дневник ответил непонятно» instead of
  blaming the password, which is the part that was actually broken.
- **Time is naive local wall time, in the class's zone, not the server's.** A bell rings at
  08:30 whether or not the clocks changed. `SchoolClass.timezone` carries the zone; the
  server decides "today" through `school_class.tz` and the client through
  `Timetable.nowAtSchool()`. `LocalDateTime.now()` and `ZoneId.systemDefault()` on the
  Android side are almost always a bug — that pair was two of the fourteen defects the audit
  confirmed.
- **`Modifier.pointerInput(Unit)` keeps the lambdas it started with, for ever.** The
  element compares equal on its keys alone, so a recomposition never even hands the node the
  newer block, and the coroutine reading the finger goes on calling whatever it closed over
  on the composition that created it. A state read through a delegate survives that; a plain
  `val` computed in the caller's composition does not. The toolbar's reorder drag computed
  its landing slot as such a `val`, so every drop asked where the tab had been *before* the
  finger moved — `moveItem` refused the out-of-range index and the order came back unchanged.
  It looked right the whole way, because the icons slide from a value recomputed every frame;
  only the drop was stale, and the drop is the part that is remembered. Wrap every callback a
  gesture detector will call in `rememberUpdatedState` — `text/Corrections.kt` already did,
  which is what makes it a rule rather than a discovery. Do **not** key the `pointerInput` on
  something that changes instead: that cancels the gesture under the finger. And a test that
  only asks which callback fires, or only asks the arithmetic, will not see it — the question
  is whether the number the gesture computes is the number it reports, and the way to ask it
  without measuring Robolectric's densities is a drag so long it parks at the end under any
  of them (`ToolbarDragTest`).
- **A Compose test that holds the clock must also send the snapshot notification.**
  `MarqueeText` runs `Int.MAX_VALUE` iterations, so Compose's clock is never idle and
  `waitForIdle` — which every assertion calls into — **hangs rather than fails**. The
  answer is `mainClock.autoAdvance = false` and advancing frames by hand, and that buys a
  second trap: a write made from the test thread (`ScrollState.dispatchRawDelta`, or a
  `mutableStateOf` the composition reads) lands in the global snapshot and **nothing sends
  the apply notification**, so neither the recomposer nor `snapshotFlow` ever wakes and the
  value arrives after the last assertion has read it. Advancing frames does not help at any
  count — twenty still read zero. Every `settle()` here calls
  `Snapshot.sendApplyNotifications()` first. `LazyListState.scrollToItem` happens to escape
  it, because `forceRemeasure` runs a measure pass inside a snapshot of its own, which is
  exactly why the ribbon half of one test looked right while the list half did not.
  The third trap in the same family: `performScrollTo` drives the scrollable's animation, so
  with the clock held it moves nothing and every node below the fold reports «not
  displayed», which is indistinguishable from the element being absent. Give the test a tall
  window instead.
- **`compose-stability.conf` is a promise, and a `var` in `:core:model` breaks it.** The file
  tells the Compose compiler that `java.time.*` and the whole domain package are stable,
  because neither is compiled by the Compose plugin and one unknown field makes every class
  holding it unstable — that one field was `LocalDate`, and it condemned `TodayUiState`,
  `WeekDayUi`, `HomeworkUiState` and the diary's day and range along with it. What a false
  promise costs is invisible: nothing fails to build and nothing throws, Compose simply stops
  comparing the value and the screen keeps the old one. `StabilityPromiseTest` reads
  `:core:model`'s own source and fails on the first `var`; if a type there has to become
  mutable, move it out of the module and take the package off that file rather than leaving
  both standing. The file itself says at length what is deliberately *not* promised —
  `kotlin.collections.List` and `:core:data`'s value types — and why each would be a lie.
  Re-measure with `reportsDestination` in a module's `composeCompiler` block and a
  `--rerun-tasks` compile; it is left out of the build on purpose, because it writes reports
  on every build and the question is asked rarely.
- **AGP 9 compiles Kotlin itself.** Applying `org.jetbrains.kotlin.android` in an Android
  module is a hard build failure, not a warning. Pure-JVM modules still use `kotlin.jvm`.
- **The bot runs two ways from one dispatcher.** Long polling inside the API process
  (`app/main.py` lifespan) locally, webhook on serverless, `build_dispatcher()` shared. FSM
  state lives in the database (`app/fsm_storage.py`), not in memory, because each update may
  hit a fresh process. `RUN_BOT=false` starts the API alone — that is what the tests use.

- **On SQLite, a savepoint opens a transaction that keeps its lock until it ends** (#373).
  `app/db.py` begins the transaction a `begin_nested()` assumes, so a refused write is rolled
  back on the test suite's and a developer's SQLite as it is on Postgres. The price is a lock:
  a bot handler that writes through a savepoint commits before it touches conversation state,
  because the FSM storage commits on a connection of its own and would wait out the busy
  timeout behind it. That is thirty seconds of a hung local bot, which no test sees, since the
  handler tests hand the handlers a fake state. Production is Postgres and takes no such lock.

#### Notes

- **A message Telegram will not deliver is a screen that says nothing.** The
  ceiling is 4096 characters after entity parsing, and the whole message is
  refused rather than clipped: the homework digest had no bound and a fortnight
  of three assignments a day came to 5371, so «📝 Домашнее задание» answered «что-то
  пошло не так» and `/homework` — a plain `answer`, with no callback to
  apologise on — answered nothing at all. Every renderer that grows with the
  data carries a budget (`WEEK_TEXT_LIMIT`, `TASK_LINES_MAX`,
  `HOMEWORK_DIGEST_LIMIT`, `render.clamp`) and says «… и ещё N». Cut a
  string **before** escaping it: cutting after can leave «&am», which is a
  refused message of its own.
- **Everything from outside is escaped before it goes into a message.** The bot sends
  HTML, and Telegram refuses the **whole message** on a stray `<` rather than damaging one
  row — so an unescaped string does not produce a broken line, it produces a blank screen
  and no error anybody sees. The strings that come from outside are: anything the
  Petersburg diary sends (subject, room, teacher, topic, homework), anything typed into
  the bot or pasted into the timetable grammar (a subject really can be «Алгебра <7>»),
  and anything out of the schools registry. `render.py`, and the per-screen renderers split
  out of it (`week_render`, `homework_render`, `tasks_render`, `access_render`), always did this;
  `diary_render.py` and `editor_render.py` never did, and both shipped that way.
  Two related traps in the same family: `plural(n, …)` already contains the number, so
  `f"{n} {plural(n, …)}"` prints «10 10 минут» — three callers had it, and one had a test
  that passed because «10 минут» is a substring. And `answerCallbackQuery` takes no parse
  mode, so a card built for a message shows its own tags in an alert; run it through
  `editor_render.as_alert` instead — which also cuts at 200 characters, because past
  that Telegram answers 400 and the press answers nothing at all.
- **A list page and the keyboard under it read the same number.** `manage_render`
  declares `SUBJECTS_MAX`, `BELLS_MAX`, `DEVICES_MAX` and `LIST_MAX` beside each page's
  renderer, and `manage_keyboards` builds that page's rows from the same names. While there were two
  numbers, three pages of four drew rows no button could reach and «… и ещё N» said
  nothing, because it counted from the renderer's number. The values differ on
  purpose — a bell schedule's row carries three buttons and twelve lines of times, a
  subject's one of each — so do not "tidy" them into one constant; the rule is that
  what is drawn is what can be pressed, and
  `test_no_list_page_draws_a_row_the_keyboard_cannot_reach` holds it. Nothing
  paginates, so past the cap a row is only a number.
- **Callback data is whatever the client sent, and a bare conversion on it is not
  a small bug.** `int(callback_data.value)` does not refuse a press it cannot parse
  — it raises out of the handler, so `callback.answer()` is never reached and the
  button keeps its spinner until Telegram gives up. Every handler module carries a
  guard for this: `_int_or_none` in `manage/_common.py`, `tasks.py`, `content/homework.py` and `access.py`,
  `_date_or_none` in `calendar.py` and `content/_common.py`, `_role_or_none` in
  `access.py`, `_kind_or_none` and `_index_or_none` in `content/_common.py`, and
  `shift_days`/`shift_weeks` in `keyboards.py` for the offsets (`timedelta(
  days=999999999)` is an OverflowError, not a far-away day). Check the value
  **where it is picked**, not where it is finally read: a value carried through
  three questions raises in front of somebody who has just typed a time and a
  title, and looks like their answer was the problem.
- **Two screens can match one press.** Both role pickers send a `RolePick`, and the
  only thing telling them apart is that the invite flow leaves `target` empty. While
  the invite handler's filter was a bare `RolePick.filter()` it swallowed both,
  because it is registered first — so a role pressed on an older «Новая роль» card
  created a phone invite and said so in a sentence about the number. Split a shared
  payload on a field, never on registration order;
  `test_the_two_role_pickers_never_match_the_same_press` holds it.
  The pairs that predate the rule — `/start link_…` and `/start`, a shared
  contact and the create-a-class wizard's text steps, the two `TimezonePick`
  handlers — are held in their order by `test_bot_commands.py`, so a router
  split cannot reorder them quietly.
- **`ResourceTranslationTest` covers every module that ships strings**, not just
  `:app` — `:core:data`, `:core:designsystem` and `:widget` have their own
  `values/` and went unguarded for a long time, which is how the countdown on the
  home screen stayed Russian under an English caption. It discovers the modules
  rather than listing them, and counts a `<plurals>`' arguments per form (Russian
  has four forms and English two; over the concatenated text they can never agree).
  What it cannot see is a Russian string written into Kotlin, because that word is
  in neither folder. The check for that, run from `android/`, is
  `LC_ALL=C.UTF-8 grep -rnP --include='*.kt' '^(?!\s*(\*|//|/\*)).*"[^"]*[\x{0400}-\x{04FF}]' */src/main core/*/src/main`.
  Each part is there for a reason (#315):
  - `core/*/src/main` because `*/src/main` alone never reaches the three core modules;
  - the comment guard because KDoc here quotes Russian on purpose and would bury a finding;
  - the locale because Git Bash's `grep -P` refuses to run without it.

  Today it finds only `@Preview` data, maintainer-facing report bodies, the timezone list,
  whose file documents the choice, and `core/data/.../upstream/UpstreamMarkers.kt` — the
  diaries' own words, matched in their answers, which is the one documented exception on the
  diary's side.
- **A renderer is written against the type it is handed, and nothing checks that but you.**
  «🗓 Четверти» crashed on every press in production because the card printed `term.days`
  and `days` lived on a flattened copy of a term that nothing ever constructed. There is
  no compiler here. `python -m mypy` is: it reproduces that exact failure when the property
  is removed, and it is clean today. If you add a «view» dataclass beside a model, check
  that something builds it — an unused twin is how a renderer ends up written against the
  one it will never receive.
- **An enum column stores the member NAME.** `SAEnum(SomeStrEnum)` writes
  `OPEN`, not `open` — check `bot_users.role` in the live database if you doubt
  it. A `server_default` spelled as `.value` therefore lands an unreadable
  string on every existing row, and the first ORM read of one raises
  `LookupError` — which on `classes` is the bot's middleware, i.e. every update
  at once. `0010` was written that way and caught before it was applied;
  `tests/test_join_modes.py` now holds all three sides of it.
- **The developer mode's gate is not a lock** (#237). Seven taps on the version reveal
  «Для разработчиков», and a GitHub account with push to this repository opens it, but an
  APK can be patched past any check on the phone. So nothing behind it may unlock what the
  server would refuse or show a secret. Its network record keeps a list of what it may keep
  (`NetworkRedaction`): a header, a body or a query value added later stays out unless
  somebody adds it to that list on purpose. Its request console reaches our server and the
  catalog's diaries only — `planConsole` judges the resolved URL, and the console's own client
  follows no redirect and guards the origin again — and puts a bearer on our server alone,
  read as the request leaves. `docs/architecture.md` has the rest.
- **Work enters dev through one temporary branch; only reviewed dev is promoted to master** (#724). Both persistent branches run Actions; remove a working ref after its dev merge, never its worktree files or unique work.
- **A diary session deleted while changing pupils is signed out, with rollback before any reply** (`test_the_bots_diary_says_a_session_signed_out_meanwhile_is_signed_out`, #725).
- **Another agent may be working in this tree.** Check `git status` before you touch a file
  you did not open, and do not revert someone else's uncommitted work.
- **`HANDOVER.md` at the root says where the work stands** — the branches, what the last
  session finished, what it deliberately left alone and what nothing has verified. It is
  working state, not part of `docs/`, so it is stale the moment it stops being updated:
  re-check the PR and CI before trusting it. It carries the last two batches; every batch
  before them is in `docs/history.md`, newest first, verbatim.
- **A pull request of this session's own work is merged without asking.** The owner asked for
  that on 20 September 2026; it is their standing instruction, recorded in the `github-pr`
  skill with the five things to check first — CI green on the exact head, `mergeable_state`
  clean, the gates run locally before the push, a milestone attached, and no review waiting
  on an answer. The merge pins `expectedHeadSha` to the SHA that was checked, which is what
  makes it safe. A migration whose side of the merge is unsettled, somebody else's pull
  request, and «I want to look at this one» are outside it.
- **Updating it is the last step of every batch, and nobody should have to ask for it.** The
  trigger is the merge: once a pull request is in `master`, that batch is not finished until
  this file describes it. Write the close-out **while that pull request is still open** — it
  is then one pull request rather than two, and the file is true at the moment it merges.
  **A close-out never gets a close-out of its own:** it names itself as the only thing open,
  and the SHA of its own merge is written by the next batch. A pull request whose only
  content is correcting that SHA is the recursion rather than the cure. It has had to be asked for twice, and each time a batch had been
  reported as done while the one document the next session starts from still described the
  batch before. If the batch's own pull request has already merged, the update is its own
  commit and its own pull request — with a milestone, like every other. What drifts every
  time, and is not a judgement call, is listed in the `handover` skill: the opening
  paragraph, the chain of batch sections — the new one on top, and the one that falls off
  the last two moved to the top of `docs/history.md` — the milestone table, the test counts
  in the seven places the skill names, and sections 5 and 7.
- **`.claude/` holds the agent configuration, and it describes the shape rather than
  repeating this file.** `.claude/agents/` has one agent per area that has produced a defect
  here, carrying the fact that would have prevented it; `.claude/skills/` has the procedures
  (`gates`, `audit`, `migration`, `release`, `strings`, `bot-message`, `steward`,
  `github-pr`, `handover`, `large-refactor`); `.claude/commands/` has `/where-are-we` and `/pre-push`;
  `.claude/README.md` says what is deliberately absent — there is no `.mcp.json`, because
  the Neon and Vercel connections need credentials. `AGENTS.md` and
  `.github/copilot-instructions.md` are the same pointer for agents that read those instead.
- **Read a file before editing it; grep every caller before changing a function.** The
  audits in `docs/design.md` exist because a conclusion drawn from call sites was wrong.
- Secrets never enter the repository: `BOT_TOKEN`, `OWNER_IDS`, `WEBHOOK_SECRET`,
  `CRON_SECRET` live in `server/.env` or the host's environment; the release keystore and
  its passwords come from the `LESSONS_KEYSTORE_FILE`, `LESSONS_KEYSTORE_PASSWORD`,
  `LESSONS_KEY_ALIAS` and `LESSONS_KEY_PASSWORD` environment variables (in Actions, from the
  secrets `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`; #309) or from
  `~/.gradle/gradle.properties`. **Never read or print that file**: on 5 October 2026 an agent
  looking in it for a Gradle setting put a signing password into its transcript. Redact them as
  `<redacted>` in issues, logs and reports.
- The documentation index is `docs/README.md`. If a change makes a document wrong, fix it in
  the same batch — `docs/widget.md` and `docs/bot.md` were each rewritten once because they
  had drifted from the code, and that is more expensive than keeping up.
