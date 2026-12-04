# Operating a deployment under 152-FZ

The operator is the person or organisation that determines why and how the
deployment processes personal data. Have a lawyer review the actual data
flows, notices and agreements before accepting accounts. This guide points
to the relevant requirements and documents for an operator's review.
[Federal Law No. 152-FZ, Articles 3 and 6](https://mintrud.gov.ru/docs/laws/130)

## Before inviting a class

1. Record each purpose, its legal basis, the people and information it
   covers, who can see the records, and when the data and backups expire.
   Include Telegram, phone registration, diaries, logs, monitoring, support,
   analytics and any third-party address or school lookup that is enabled.
   Record who acts for a child and when separate consent is required. Use
   those answers to fill your deployed [legal texts](legal/).
   [152-FZ, Articles 5, 6, 9 and 18.1](https://mintrud.gov.ru/docs/laws/130)
2. Before processing starts, file the processing notification with
   Roskomnadzor if Article 22 requires it. Verify any exception against the
   law. Record the submitted version and keep the notification up to date as
   the deployment changes.
   [Processing notification](https://pd.rkn.gov.ru/operators-registry/notification/) ·
   [152-FZ, Article 22](https://mintrud.gov.ru/docs/laws/130)
3. Identify the recipients and countries involved in any cross-border
   transfer, including logs, support and backups. If the deployment makes
   such a transfer, Article 12 requires a separate prior notification.
   Review the recipient information, applicable waiting periods and any
   regulator restrictions before starting the transfer.
   [Cross-border notification](https://pd.rkn.gov.ru/cross-border-transmission/form/) ·
   [152-FZ, Article 12](https://mintrud.gov.ru/docs/laws/130)

## Provider agreements

For a provider handling data on your instructions, check whether the
agreement meets Article 6(3). Identify permitted purposes and operations,
the data covered, confidentiality and security duties, incident reporting
and how the provider demonstrates compliance. Verify that the terms apply
to your account, service and plan. A privacy policy explains a provider's
handling and can inform that review. Obtain applicable contractual terms
from the provider when its public terms leave a question unanswered.
[152-FZ, Article 6](https://mintrud.gov.ru/docs/laws/130)

| Service, when enabled | Terms to review |
| --- | --- |
| Vercel, API and its request logs | [Terms](https://vercel.com/legal/terms) and [Data Processing Addendum](https://vercel.com/legal/dpa) |
| Neon, PostgreSQL and backups | [Platform terms](https://neon.com/platform-terms) and [published DPA](https://neon.com/pdf/DPA.pdf) |
| Sentry, error monitoring | [Data Processing Addendum](https://sentry.io/legal/dpa/) and [Trust Center](https://sentry.io/trust/) |
| RUVDS, VPS or diary proxy | [Public offer](https://ruvds.com/ru-rub/contract) and [personal data policy](https://ruvds.com/ru-rub/personal_data) |
| DaData, school or address lookup | [Offer and documents](https://dadata.ru/docs/) and [privacy policy](https://dadata.ru/privacy/) |
| Telegram, bot delivery and account links | [Bot developer terms](https://telegram.org/tos/bot-developers) and [privacy policy](https://telegram.org/privacy) |

## Location and requests from families

Article 18(5) limits the use of databases outside Russia for specified
operations when collecting Russian citizens' personal data, subject to its
stated exceptions. Map API processing, database writes, backup locations,
observability and third-party transfers together. A VPS or machine
physically located in Russia can keep the core there when the database,
backups and logs are also placed there. Review the remaining external paths
independently.
[152-FZ, Article 18](https://mintrud.gov.ru/docs/laws/130) ·
[Data residency choices](specs/2026-10-11-data-in-russia-design.md)

Publish the operator's name and address plus a contact channel in the
deployment's privacy notice. Provide a private process to verify the
requester's identity and any representative's authority. Record the request,
deadline and outcome, and return data through a channel appropriate to its
sensitivity. Keep identity records out of public issues and support chats.
Cover access, correction, restriction, erasure and withdrawal as applicable.
[152-FZ, Articles 9, 14, 20 and 21](https://mintrud.gov.ru/docs/laws/130)

## Vercel capacity

For a class that relies on the service, plan capacity above Hobby. The tick,
Telegram updates, phone sync and diary checks consume function resources.
Hobby is for personal, non-commercial use and features can pause at their
limits. Review the current plans and measure real traffic before choosing
one. Set a budget alert below your spending ceiling and decide separately
whether to pause production at the ceiling, since a pause stops the API.
[Hobby limits](https://vercel.com/docs/plans/hobby) ·
[Pro plan](https://vercel.com/docs/plans/pro-plan) ·
[Spend Management](https://vercel.com/docs/spend-management)
