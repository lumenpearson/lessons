# Documentation

Ten documents, a history, the reference pages one of them keeps in a folder of its own,
designs agreed before they were built, and two folders the app itself reads. Each answers its own question, and none retells a
neighbour — if the answer is not here it is in the code, and there is usually a link to it.

## Where to start

| You | Read |
| --- | --- |
| use the app | [guide.md](guide.md) |
| keep a class's timetable | [guide.md](guide.md), then [bot.md](bot.md) |
| want to run the whole thing locally | [build.md](build.md), "From a clone to a working pair" |
| want to build the APK | [build.md](build.md) |
| are deploying the server | [deploy.md](deploy.md) |
| are comparing hosting locations and data flows | [Data residency choices](specs/2026-10-11-data-in-russia-design.md) |
| operate a deployment subject to 152-FZ | [Operator's guide](operator-152-fz.md) |
| want the design for peer-assisted snapshots | [Peer snapshot design](specs/2026-11-30-peer-snapshots-design.md) |
| are writing code | [architecture.md](architecture.md), then [CLAUDE.md](../CLAUDE.md) and [CONTRIBUTING.md](../CONTRIBUTING.md) |
| are proposing a new kind of test, a new check in CI or a new shape of the build | [engineering.md](engineering.md) |
| are writing a client for the API | [api.md](api.md) |
| want to connect a diary other than Petersburg's | [diaries.md](diaries.md) |
| are picking up the work | [HANDOVER.md](../HANDOVER.md), then [history.md](history.md) for every batch before its last two |
| have a question these documents do not answer | [Discussions, Q&A](https://github.com/lumenpearson/lessons/discussions/categories/q-a) |

## Every document

| Document | About |
| --- | --- |
| [guide.md](guide.md) | first run, the class code, the widget, notifications, the bot, the diary, the translation-correction mode — for whoever uses the app |
| [bot.md](bot.md) | roles, invitation by phone number, editing the timetable, every command, what a card may say before Telegram refuses it |
| [widget.md](widget.md) | twelve sizes, seven states, the three sentences it draws when it has nothing to draw, the update schedule, why not a tick once a minute |
| [build.md](build.md) | standing the project up from a clone and how much of `server/.env` each step needs, the eight secrets and one variable Actions holds and what reads them, building the APK in Actions and locally, signing with your own key, the GitHub OAuth App and getting its client id into a build (which the sign-in, sending a bug report from the app, the translation pull request and the developer mode all need), the v2 contract and Buf (fetching the binary, linting, generating, breaking changes, the rate limit), where the terms and the privacy policy link to and what a fork must change, a release from a tag, the one check `main` requires and why it is not the gates' own, Actions minutes and where they go, the bundled typeface, pointing the app at a server, what an `http://` server carries |
| [deploy.md](deploy.md) | Vercel plus Neon, your own server, or the host target — the whole app over HTTP/2, with native gRPC and the streaming beta — the webhook, migrations, why the server has no clock of its own, and what tells the owner when something is wrong |
| [api.md](api.md) | the whole `/api/v1` contract, and at its end the v2 contract, served beside v1, every unary method of it: reads, writes, class management, the electronic diary — Petersburg and «Сетевой город» behind one contract, signed into by this server or registered from a session the client opened itself — and the anonymous school directory |
| [architecture.md](architecture.md) | why the bot is the backend, the timetable resolution model, the five app modules, the standalone storage library, the three homes a phone can have and the first run's state, the developer mode, why its gate is not a lock, and its request console, the service layer, the diary on both sides — the server's providers and the phone's sign-in, `diary.db` and import — the tests |
| [engineering.md](engineering.md) | how the project is tested, checked, delivered and changed, read against the practice Airbnb has published for its Android app and its services under one standard — taken only where it beats what is here: what each practice is and why, what this repository does today, where this project is already ahead, what is left (epic #626), what was dropped and why, and how Airbnb's three automation loops — the pull request, the contract to production, the many-file migration — run end to end, with what stands in their place here |
| [design.md](design.md) | the design system: what was taken from Essentials, what was fixed, and the reasoning behind every visible decision in the interface |
| [diaries.md](diaries.md) | which electronic diary every region of Russia runs in September 2026, how a client signs in to each platform, and what that means for a second provider; **not about this project's own code** — the survey a future provider is written from — except for one section, the region catalog the server and the app read, which is generated from this survey |
| [history.md](history.md) | **not a reference — the record.** Every batch [HANDOVER.md](../HANDOVER.md) no longer carries, newest first, in the words of its close-out, and what `HANDOVER.md`'s numbered sections no longer need. True of the commit each section names and never brought up to date, so it is the one document here that is not checked against today's code |
| [Earlier agent guidance](history.md#agent-guidance-before-the-648-compaction) | incident histories and examples from the guide that preceded the current [CLAUDE.md](../CLAUDE.md), including the [Alembic revision history](history.md#the-alembic-chain-through-0019) |
| [diaries/](diaries/) | **the reference pages of [diaries.md](diaries.md)**: one page per platform with its hosts, sign-in flows, headers and the full route table read out of the open-source clients, and one page with the evidence for every region. Nothing in them has been tried against a live diary |
| [specs/](specs/) | **not a reference — designs agreed with the owner before they were built**, one file per programme, dated, and the implementation plan of each sub-project beside its design (`*-plan.md`, task by task, with the tests and commands it is checked by). A design says what was decided and why; once the work lands, the reference documents above describe what is true and the spec and its plans stay as the record of the decision |
| [legal/](legal/) | **not a document — the terms of use and the privacy policy the app links and bundles.** `*.ru.md` is the source, `*.en.md` the translation, `legal.json` names the edition and the date it applies from. They describe what this code does, and a fork that runs its own server rewrites the passages marked `FORK` — [build.md](build.md#the-terms-and-the-privacy-policy-the-app-links) |
| [app/](app/) | **not a document — the guide the app draws.** `guide.ru.md` is the source, `guide.en.md` the translation, `manifest.json` says which version they are and which app version they describe. The app fetches these files from this repository and falls back to the copy built into the APK |

Everything written about this project is English — these documents, the code comments, the
commit messages and the pull request descriptions — so that anybody can read it. The
product itself is a different matter: the app and the bot speak Russian, and the reader
chooses the language in the app. Where a document quotes a button, a menu path or an error
the user will actually see, it quotes it in Russian, because that is what is on the screen.

## Where to look for what

- **How time works** — [architecture.md](architecture.md), the "Time" section: time is
  stored as the school's wall clock, and the time zone belongs to the class rather than to
  the server.
- **Why the widget does not refresh once a minute** — [widget.md](widget.md), "Updates".
- **Why the server has no scheduler** — [deploy.md](deploy.md), the "The clock" section.
  The clock is an external cron, and `.github/workflows/reminders.yml` is only a fallback:
  GitHub's schedules delivered 6.7 ticks a day out of the 288 asked for.
- **What a CI run costs, and what a public repository changes** — [build.md](build.md),
  "Actions minutes" and the sections after it.
- **Which variable goes where** — three places, and they are not the same list.
  `server/.env.example` carries every setting the server reads, each with what empty means;
  [deploy.md](deploy.md), "Secrets", is the eleven a hosted deployment needs;
  [build.md](build.md), "The other place variables live", is the eight secrets and one
  variable GitHub Actions holds: four for signing, the GitHub client id and the contact
  e-mail that each switch on a button in the APK, `SERVER_URL` and `CRON_SECRET` for the
  fallback tick, and the variable for the legal link. `CRON_SECRET` is the one name in two
  of the three, and nothing checks that the two values match.
- **The two different tokens** — [api.md](api.md): the device token comes from
  `POST /api/v1/join`, the diary token from `POST /api/v1/diary/session` (a session the
  client opened itself) or `POST /api/v1/diary/login` (a password), and neither implies the
  other.
- **Where a diary password goes** — [api.md](api.md#the-electronic-diary) and
  [architecture.md](architecture.md#the-phones-half): the app signs in to the diary itself
  and registers only the session, so from the app the password goes to the diary and nowhere
  else; `/diary/login`, kept for older APKs, and the bot's sign-in page pass it through this
  server once and store it nowhere. What an `http://` server address would expose, and why
  only a debug build still speaks it, is in
  [build.md](build.md#why-a-debug-build-speaks-http-and-a-release-build-does-not).
- **Why there is no Госуслуги sign-in** — [diaries.md](diaries.md#what-it-means-for-this-project):
  a Госуслуги session is the person's whole state-services account.
- **Who lets a phone into a class** — [api.md](api.md), "Who lets a phone in: the class
  code or the bot", and [bot.md](bot.md), "Who lets a phone in": a class has two join
  modes, and in one of them the class code opens nothing.
- **Why one corner is rounder than another** — [design.md](design.md), "A corner inside a
  corner": the inner radius plus the padding equals the outer one, in the two forms the
  answer is known in, and the four places that deliberately do not follow it.
- **Which radius, padding or inset to use** — [design.md](design.md), "One scale for corners,
  rows and insets":
  - the four corners, and the floating action buttons as the one exception;
  - the row rhythm (16 × 12, never shorter than Material's list item);
  - the named insets in `theme/Shape.kt`, and the test that refuses a raw literal.
- **What is not verified** — the "Honest status" section of the [README](../README.md). It
  is kept on purpose and updated together with the code.
- **What the app's own documentation is written in** — [app/guide.ru.md](app/guide.ru.md),
  whose opening comment states the whole format. It is a deliberately small subset of
  Markdown: `##` is a page, `-` a list, `1.` with a bold lead a step, `>` an aside. The
  parser is `DocsMarkdown` in `:core:data`, and `DocsGuideParityTest` holds the two
  languages to the same pages in the same order — the job `ResourceTranslationTest` does
  for the text that is still in `values/`. [legal/](legal/) is written in the same subset,
  and `LegalDocumentsTest` holds its two languages level the same way.

## The rules these documents follow

A document that lies is worse than a missing one. So:

- a statement is checked against the code before it lands here — except in
  [history.md](history.md), which records what was true at a named commit and is never
  rewritten to today's;
- a change that made a document wrong fixes it in the same batch of work —
  [bot.md](bot.md) and [widget.md](widget.md) have each been rewritten over drifting away
  from the code, and that is more expensive than keeping up;
- what is not done is called not done.
