# Data residency choices for a Lessons deployment

The owner recorded the design decision on 11 October 2026. This specification
records the choices available to a deployer and the implementation still needed
to offer them. It describes a Russian hosting option for an operator who chooses
it. The operator identifies its own deployment, selects the providers and
determines its obligations. [Owner's technical decision][owner-c] ·
[Owner's deployment choice][owner-choice] · [Deployment scenarios][scenarios]

## Compare the choices

The **core** is the Lessons API, bot handlers and PostgreSQL. The selected
databases, replicas, backups, log stores and third-party services determine
where personal data goes. Choosing a region for the core answers only part of
that inventory.

| Choice | Core and persistent data | Telegram and the school diaries | Cost and latency |
| --- | --- | --- | --- |
| **Vercel + Neon** | The documented baseline runs Vercel Functions in Frankfurt (`fra1`) and uses Neon PostgreSQL in Frankfurt. | The core uses Telegram's Bot API from Vercel. The foreign core may need the separate Russian diary proxy for Petersburg and the configured NetSchool regions. | Vercel plan, requests, function resources and transfer, plus Neon compute, storage, restore history and transfer. The app-to-core trip goes to Frankfurt. Co-location keeps the normal database trip short, while cold starts and database wake-ups can still add delay. |
| **A · Russian database only** | Vercel stays in Frankfurt and connects to PostgreSQL in a verified Russian region. Request handling and any such logging, caching or tracing remain on the foreign side. **Stopgap.** | Telegram still runs from Vercel. Diary routing is unchanged because the application origin stays abroad. | Keep the Vercel bill and add the Russian database, backups, connectivity and any fixed egress or allowlisting the two providers require. Each application/database round trip crosses Frankfurt–Russia, including connection establishment and sequential queries. A cross-border path failure can make an otherwise healthy database unavailable to the core. |
| **B · Russian core, direct Telegram** | A Russian VPS runs the reviewed Host image and same-VPS PostgreSQL. The database is on the private network. The operator chooses Russian locations for backups and any other required stores. | The bot calls Telegram directly when the chosen network can reach it. The October RUVDS observation rules out assuming this route works there. The Host can call Petersburg directly when that path is verified, and each used NetSchool route needs its own check. | One always-on VPS with CPU, memory, disk, public address and transfer, plus backup storage and operator time. The database path stays on the VPS. Client and diary timings depend on routing, and the Host and database contend for the same resources. One VPS is one failure domain. |
| **C · Russian core, scoped Telegram egress** | Same Russian Host, PostgreSQL and backup placement as B. The foreign endpoint forwards only Bot API traffic. | An SSH tunnel carries outbound Telegram HTTPS to an operator-chosen machine abroad. The incoming Telegram webhook still goes to the Russian Host. The diary uses the same route as B. | B's costs plus an existing or separately rented egress machine, traffic, supervision and monitoring. The extra hop affects Telegram calls. API-to-database traffic stays on the VPS. Loss of the tunnel affects Telegram-dependent operations. |

Use the providers' current metering and quote the chosen configuration,
including network, snapshots and restores. Compare the same synthetic workload
on all candidates. Record warm and cold API p50/p95, pooled database connect
and sequential query timings, Telegram send time and webhook delivery, diary
response times and the tick's total duration. The latency statements in the
table follow the network paths. They are estimates until measured on the
operator's configuration. [Vercel Functions usage][vercel-cost] ·
[Neon plans][neon-cost] · [Selectel prices][selectel-cost] ·
[RUVDS pricing drivers][ruvds-cost] · [Current hosting guide][hosting]

On 11 October 2026 the owner observed three 15-second HTTPS timeouts from the
RUVDS VPS to `api.telegram.org`, despite DNS resolution. Petersburg's diary
responded in about 0.2 seconds from the same VPS. This is a dated observation
from one source network. It supplies the reason for C and a test to repeat on a
future trial. [Owner's measurements][owner-c]

## What the server and console need

### A · Database compatibility

The released URL normalizer supports a CA **file** through `sslrootcert` with
verified TLS modes. Its pooler detection uses the endpoint's hostname. The
owner wants an explicit pooler setting and a CA supplied as PEM configuration
so a deployment can describe any provider endpoint and use verified TLS on a
fileless host. These are implementation follow-ups even if nobody deploys A.
A needs a verified server certificate and hostname, a network access policy
the operator can enforce, pooler compatibility under load and a suitable
direct connection for backup, restore and schema migration. Keep credentials
in the operator's secret store. [Database URL normalization][db-url] ·
[Owner's technical decision][owner-c]

### B and C · Host and Telegram

Use the accepted Selectel/RUVDS recipe for a pinned Host image, private
PostgreSQL, public TLS, webhook and an external tick. B leaves the proposed
Telegram egress setting empty. C needs a future per-bot HTTP session
configuration at the shared bot constructor so webhook replies, cron
reminders, alerts and post-commit notices take the same route. The current
constructor creates a direct Bot API client. The existing `DIARY_PROXY_URL`
and `DIARY_EGRESS` concern diary requests. They cannot select the Telegram
route. [Accepted Host recipe][vps] · [Shared bot constructor][bot] ·
[Diary routing guide][diary]

C's forwarder should accept only the dedicated Host route and the required
Bot API destinations. The Host's configured client keeps HTTPS certificate
and hostname validation through the tunnel. The SSH endpoint can see
connection metadata such as origin, destination and timing. It does not
terminate the HTTPS session, hold the bot token or receive readable Bot API
contents by design. Telegram terminates its own HTTPS and processes the
associated updates and message data. Keep the tunnel local to the Host or its
private network, authenticate both SSH endpoints, and give its service only
the forwarding access it needs. A configured C route should report delivery
failure when the tunnel is down, without switching to direct Telegram or
rerouting database, diary or other API traffic. Record that behavior using a
trial bot before a cutover. [Owner's technical decision][owner-c] ·
[Telegram Bot API][telegram]

### Deploy tab

Today the Console reads credential-free warmup at an explicit HTTPS origin
and compares readiness with the checkout's expected schema. It can prepare
and run an isolated local Host backed by disposable SQLite, and check the
pyvoy and hypercorn backend markers. The warmup and local Host checks establish
different things. [Console Deploy README][console]

The planned Deploy selection should show Vercel + Neon, A as a stopgap,
and the Russian Host with **direct** (B) or **scoped SSH** (C) Telegram.
For each choice, show its required configuration, where the data goes and the
relevant operator-run checks. Vercel should keep its existing reviewed release
path. A should report verified database connectivity, certificate trust and
pooler compatibility. B/C should offer Host/TLS/schema, the intended diary
route, Telegram in both directions and cron readbacks as distinct results.
The operator approves and executes the cutover. Provisioning, secret handling,
database moves, webhook/scheduler changes and regulator submissions remain
outside the current Console. [Console design][console-design] ·
[Owner's deployment choice][owner-choice]

## Move an existing deployment

This is a proposed sequence for an authorized operator. Demonstrate it on
synthetic data with a separate database, bot and cron secret. No production
data, webhook or scheduler was moved for this design.

1. **Prepare.** Confirm target region, backup and restore location, PostgreSQL
   versions and extensions, recovery limits and the reviewed release SHA.
   Rehearse a portable logical backup and restore using a supported PostgreSQL
   major version. Check schema, constraints, per-table counts and sequences
   without exposing row contents. Keep the relevant secret material private.
   Preserve the configured `DIARY_SECRET` if encrypted diary sessions must
   survive the move. Use the production origin already configured in the APK
   where the operator can move it safely, or complete the client-origin
   migration before going live. Review the notification changes before
   operating the new route. [PostgreSQL logical backup][pg] ·
   [Hosting and schema upgrade order][schema]
2. **Stop writes at the old origin.** Arrange a maintenance window. Pause the
   main tick and GitHub fallback, block old API and bot writes, and let in-flight
   writes finish. Preserve pending Telegram updates. Check that the old
   database has no remaining writers before taking and verifying the final
   encrypted backup. Keep the source write fence in effect throughout restore
   and cutover. Make it apply to the old runtime's database access as well as
   the public origin, so legacy aliases, provider URLs, cached clients and
   processes coming back online cannot bypass it. Use separate access for the
   export and read-only verification. A rehearsal backup can be consistent
   and still miss later commits. Keep every transfer and staging
   location in the operator's approved inventory. Preview and trial use
   independent synthetic data.
3. **Restore and check before opening writes.** For A, switch the Vercel
   environment and advance the release using the existing reviewed process.
   For B/C, restore into the private Russian database and start the pinned
   Host behind TLS. Apply any needed Alembic revisions in the documented
   order. With user writes and the target scheduler still closed, check
   schema/readiness, a database read, TLS and intended client transports.
   Reconcile the recovered state including reminder delivery markers, task
   reminder state and audit records. In A the origin, webhook and cron can
   keep their URLs if the origin and secrets are unchanged. Confirm they now
   reach only the chosen database. [VPS recipe and cutover][vps]
4. **Make the new route the sole writer.** Keep target writes closed while
   moving the public origin or automatic provider aliases. Check read-only
   access at the routed origin and verify again that every old runtime, alias,
   bot and tick remains unable to write to the source database. Then open
   target writes, register the webhook with `drop_pending_updates=false` and
   verify it with `getWebhookInfo`. Ensure there is one active Telegram
   consumer, with polling off in webhook mode. Activate one five-minute tick
   with the correct `X-Cron-Secret`, and read back a scheduled response and
   failure alert configuration. A VPS timer or an external scheduling service
   can supply the clock. If retaining the GitHub fallback, leave it paused
   until its target and function are explicitly reverified. Verify that the
   old origin, bot and tick cannot write. [Telegram's webhook methods][telegram] ·
   [External cron and fallback][cron]
5. **Keep a coherent rollback.** Before target writes, the previous compatible
   image and verified old database can be restored to service after taking the
   target offline. After target writes, treat the target as authoritative.
   Rolling back the image against its current data needs schema compatibility.
   Moving the database again needs a new stopped-writer export and approval
   for its destination. Retain or retire old databases, snapshots and keys
   according to the operator's documented recovery and retention decisions.

## Facts for Roskomnadzor notices and counsel

Federal Law No. 152-FZ Article 18(5), as amended by No. 23-FZ, addresses the
listed database operations while collecting Russian citizens' personal data,
including collection on the Internet. It bars using databases outside Russia
for those operations subject to the listed statutory exceptions. Article 22
provides for a processing notice before processing, subject to Article 22(2),
and asks for the actual location of relevant databases and whether
cross-border transfer occurs. Under Article 22(7), report changes to required
details by the 15th of the following month. Roskomnadzor Order No. 180 provides
the initial, change and cessation forms. [152-FZ, Ministry of Labour text][law] ·
[No. 23-FZ, official publication][law23] ·
[Order No. 180, signed text][order180]

Article 12(3) calls for a **separate** notice before starting a cross-border
transfer. Parts 4 and 5 describe the facts and recipient information the
operator needs, including purpose and legal basis, categories, destination
countries and recipient safeguards. The July 2026 amendment, No. 265-FZ,
changed how the current Roskomnadzor country list is used under Article 12.
Have counsel check the applicable list, timing and restrictions for each
confirmed destination and when a changed route needs additional filing.
A notification describes an activity. It does not settle which activities
the operator may lawfully undertake. [152-FZ, Articles 3, 12 and 22][law] ·
[No. 265-FZ, official publication][law265] ·
[152-FZ as amended through July 2026][law-current]

| Choice | Facts the operator should have ready for the notice review |
| --- | --- |
| **Vercel + Neon** | Document the actual German database and application regions and any other replica, backup, log, tracing or support access locations. Identify the foreign processing and each recipient. Ask how Article 18(5) applies to collection on that deployment before using it for those records. |
| **A** | Record the Russian location of the primary database and the actual replica and backup locations. Frankfurt still handles requests and the data returned from the database. Include these foreign processing paths in the Article 12 assessment, along with the bot and optional integrations. A database move alone leaves these flows in place. |
| **B** | Record the Russian core, database and backup locations actually chosen. Assess Telegram as an external service even if the VPS connects directly. Confirm where any monitoring and support receive data. |
| **C** | Record the same Russian core footprint. Add the egress service and its country, what it can observe and retain, and the verified data and recipients at Telegram. Determine with counsel which recipients and territories belong in the Article 12 notice. The SSH relay country is separate from Telegram's actual processing locations. |

Give counsel the application and provider data-flow inventory with the
operator's name, purposes, categories of people and data, actual
recipients and access, locations, retention and safeguards. Include what
Telegram updates and outbound messages carry, such as account and chat
identifiers, class information and user-entered text. Review host and provider
logs, encrypted backups and key custody, migration intermediaries, optional
Sentry and other integrations, and any support access from abroad. Establish
whether TLS transit metadata at the relay is itself personal data in the
operator's circumstances and how to treat Telegram's processing and geography.
For operators such as a public institution, also ask whether any separate
restrictions on use of foreign messaging services apply. Record provider
answers and counsel's decisions for the chosen deployment. [Foreign messenger
law, No. 41-FZ][law41] · [Roskomnadzor list][rkn-messengers]

## Acceptance and follow-ups

This design delivers the operator comparison called for by #435. The accepted
[#407 recipe][issue407] supplies the Host instructions. An operator-owned trial
still needs public TLS, usable APK origins, a native gRPC and applicable stream
check, Telegram webhook and outbound delivery, and a scheduled tick. The scope
of C also calls for the Telegram egress implementation and a trial of its
failure behavior. A's explicit pooler and PEM inputs and the Deploy choice
remain future implementation. A legal review, regulator filings and use of
personal data belong to the chosen operator and need deployment facts.

The remaining [#438 programme][issue438] covers separate processing consent
(#431), retention (#432), hashed/expiring invitations (#433), provider-side
sign-in (#434), operator-filled legal texts (#436), the operator guide (#437)
and approved devices and scoped access (#442). Each has its own acceptance.
The deployment scenario for a phone relay still depends on [#408][issue408].

[owner-c]: https://github.com/lumenpearson/lessons/issues/435#issuecomment-6110862411
[owner-choice]: https://github.com/lumenpearson/lessons/issues/435#issuecomment-6111267677
[scenarios]: 2026-10-10-deployment-scenarios-design.md
[hosting]: ../deploy.md#option-1-vercel--neon
[vps]: ../deploy.md#a-single-host-on-selectel-or-ruvds
[schema]: ../deploy.md#a-migration-goes-before-the-deploy-not-after
[diary]: ../deploy.md#the-electronic-diary
[cron]: ../deploy.md#the-external-cron
[db-url]: ../../server/app/database_url.py
[bot]: ../../server/app/telegram_send.py
[console]: ../../tools/console/README.md
[console-design]: 2026-10-05-build-console-design.md
[issue407]: https://github.com/lumenpearson/lessons/issues/407
[issue408]: https://github.com/lumenpearson/lessons/issues/408
[issue438]: https://github.com/lumenpearson/lessons/issues/438
[vercel-cost]: https://vercel.com/docs/functions/usage-and-pricing
[neon-cost]: https://neon.com/docs/introduction/plans
[selectel-cost]: https://selectel.ru/prices/
[ruvds-cost]: https://ruvds.com/ru/ruvds_price_2026_jul/
[telegram]: https://core.telegram.org/bots/api#setwebhook
[pg]: https://www.postgresql.org/docs/16/app-pgdump.html
[law]: https://mintrud.gov.ru/docs/laws/130
[law23]: https://publication.pravo.gov.ru/document/0001202502280034
[law265]: https://publication.pravo.gov.ru/document/0001202607260024
[law-current]: https://www.tfoms18.ru/media/files/fz_152.pdf
[order180]: https://minjust.consultant.ru/files/33819
[law41]: https://publication.pravo.gov.ru/document/0001202504010010
[rkn-messengers]: https://rkn.gov.ru/docs/Perechen6_informacionnykh_sistem_05052023.pdf
