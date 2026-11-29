# AGENTS.md

For coding agents that read this file rather than `CLAUDE.md`. It is a pointer and a
minimum, not a second copy: **`CLAUDE.md` at the root is the source of truth**, and
`.claude/README.md` describes the agent configuration around it.

## What this repository is

«Дневник» (`lessons`): a school diary for Russian schools. Three deliverables in one tree —
an Android app with a resizable home-screen widget (`android/`, six Gradle modules), a
FastAPI client API with an aiogram bot in the same process (`server/`), and a thin Vercel entry
point (`api/`). Documentation is `docs/`, indexed by `docs/README.md`. There is no npm and no
web frontend.

**Two shells write, over one set of services.** Telegram already solved identity, so there is
no admin web panel: the bot is the admin panel, and a phone linked to a Telegram account writes
through the edit routes (`/api/v1/homework`, `/overrides`, `/events`, `/days`) and
`/api/v1/manage` with that account's role. `server/app/services/`
holds the rules both shells call — two thin shells over one implementation — and nothing under
it may import `app.bot`.

## Language

The product speaks **Russian**: `values/` is the source and `values-en/` the translation,
and a test fails on a name that has no twin. Everything written about the project — these
documents, the code comments, the commit messages and the pull request descriptions — is
**English**. A quotation of something the user sees keeps its Russian and goes in
guillemets.

## The checks that are real

From `server/` (Python 3.12):

```
ruff check app tests scripts migrations
python -m mypy
python -m scripts.check_openapi_v1 --pull-request
pytest -q -n auto
python scripts/check_test_counts.py server --junit work/pytest.xml
```

The `--pull-request` comparison requires GitHub's pull request event JSON. For a
local comparison, use `python -m scripts.check_openapi_v1 --base` with the
snapshot from the target commit.

From `android/` (JDK 21, compileSdk 37, wrapper Gradle; Python 3.12 for the report check):

```
./gradlew test
./gradlew assembleDebug
./gradlew assembleRelease
./gradlew detekt
python ../server/scripts/check_test_counts.py android --root .
```

CI runs ruff, mypy, the v1 OpenAPI comparison on pull requests, pytest `-n auto`, `./gradlew test`, both assembles,
`./gradlew detekt`, the two completed-report count checks above, and the path-filtered «Contract (Buf)» job when `proto/`, `buf.*` or `server/app/contract/` changed
(or the workflow, or an unknown commit range).
`./gradlew lint` is **not** a gate.
`--offline` is needed for Gradle in a sandbox.

The isolated developer console has its own locked Ruff and lightweight tests on Linux and
Windows; commands and scope are in `tools/console/README.md`. Its fake-process suite runs
no Gradle, SDK or device and does not replace either product's checks.

**No commit without lint and tests green.** Touch both halves, run both.

## Five things that will bite you

1. **The server has no clock.** Nothing runs between requests on Vercel; digests are driven
   by an external caller of `GET /api/v1/cron/tick`.
2. **Telegram refuses a message over 4096 characters whole**, rather than clipping it, and
   everything from outside must be HTML-escaped before it goes in.
3. **A model change needs an Alembic revision**, and the direction matters: additive goes on
   before the merge, a `UNIQUE` or `NOT NULL` after, a rewrite of a key after where there are
   rows to rewrite. Head is `0019`.
4. **`LocalDateTime.now()` and `ZoneId.systemDefault()` on the Android side are almost always
   a bug** — time is naive local wall time in the *class's* zone.
5. **Secrets never enter the repository.** Redact as `<redacted>` in issues, logs and
   reports. The repository is public.

## Conventions

- Comments explain **why**, not what. A comment that restates the line below it does not
  survive review.
- Commit messages are English sentences saying what the change makes the project do. No
  Conventional Commits prefix — none of this history has one.
- Every pull request carries a milestone, set when it is opened, and so does every issue. A
  defect gets an issue before it gets a fix, and the pull request says `Closes #NN`. No
  session can create a milestone: when none fits, ask the owner, with the title and
  description written out. See `.claude/skills/github-pr/`.
- Versions are copied from a project that builds, never guessed.
- **Say what is not covered.** "Written, never run" is a legitimate status; a claim
  that something was verified when it was not is not.
- Another agent may be working in this tree — check `git status` before touching a file you
  did not open.
- `HANDOVER.md` says where the work stands, and is stale the moment it stops being updated.
  Read it first; update it last, **inside the batch's own pull request** while it is still
  open. A batch whose pull request has merged is not finished until that file describes it,
  and nobody should have to ask. A close-out never gets a close-out of its own.
- Merge your own green pull request rather than asking: the owner's standing instruction,
  with the five checks and the one refusal in `.claude/skills/github-pr/SKILL.md`.

- Test at the cheapest layer that can hold the question, and read a server change against the
  APKs already installed: nothing removed or renamed in what `/api/v1` answers.
- A new kind of test, a new CI check or a new shape of the build starts from
  `docs/engineering.md` — what was taken from Airbnb's published engineering because it beats
  what is here, where this project is already ahead, and what was dropped and why.
- A fix says what holds it: the test or rule that goes red if the defect returns, or «nothing
  can, because …». A trap that is held is one line in `CLAUDE.md`, not a paragraph.

The rest — architecture, the traps each module has already produced, the migration protocol —
is in `CLAUDE.md`, `docs/architecture.md` and `.claude/skills/`.
