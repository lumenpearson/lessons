# Diary relay for deployment scenarios 3 and 4

Issue #408, part of Android transports in #273. This plan follows the
[deployment scenarios design](2026-10-10-deployment-scenarios-design.md).
Implement one provider end to end before extending the provider table. Keep
the deployment's direct or proxy mode for ordinary users. An authenticated
opt-in for approved phone sessions gates the first relay read separately
from anonymous capabilities and `DIARY_EGRESS`.

## Establish pupil ownership before enabling relay

Today `services/diary.py::adopt` verifies a handed-over session by reading the
provider. The provider's roster controls which pupils that session can read.
The login string, the class device token and an app-supplied pupil list do not
prove that relationship. `DiarySession.upstream_token` is required and the
server reads it for direct access and keep-alive.

A relay registration needs its own credential-free identity proof. Prefer an
existing trusted pupil binding verified by the provider, with an explicit
link from the authenticated family account to the new relay session. For a
first sign-in on a relay-only deployment, establish what independently
verifiable roster evidence the provider supplies before adding registration.
Leave a provider or first-sign-in path unavailable until it has this proof.
Do not reuse a class role as diary authority. Once issued, the diary token
binds the provider, region and admitted pupil scope for every read. Include
school identity only when the provider's evidence establishes it.

### Bounded first cohort

The Petersburg adapter treats the session cookie as an opaque credential and
loads the related-child roster over the authenticated connection. The current
client consumes no provider-signed roster that a relay server could independently
check. The login text is only a display value. A bearer cookie cannot serve as a
separate assertion because the relay must keep that credential on the phone.

Start with a same-deployment transition from a working direct or proxy setup.
While that path still works, let the authenticated family opt in and use an
ordinary upstream roster read to verify and freeze the exact pupil scopes.
For Petersburg persist the identity namespace, stable pupil identity and
education ID from that roster. Include a group only if the read requires it
and the roster supplied it. Refuse fallback identities and ambiguous
education or pupil mappings in the first cohort. The Android registration's
school ID and the submitted answer cannot choose the pupil or its supplemental
records.

Prepare a short-lived single-use enrollment against the originating phone
session. Return a prepared relay token while direct access still works and
store only its hash on the server. Activate only after the phone has secured
that token and can open its own provider session. The current Android sign-in
keeps its provider session in memory only. A signed-in phone may need to
authenticate again locally during enrollment. Confirm a fresh handset
session and any provider cookie rotation before retiring the old grant.
One transaction activates the prepared token and retires the originating
direct grant. If the response is lost, the same prepared token can read
back the completed activation. It cannot activate a second enrollment.
Deployments without a reachable direct/proxy verifier or supported provider proof
must keep fresh enrollment unavailable. Browser login or a posted roster on its
own supplies no provenance the server can check.

Keep the current direct/proxy session model for installed clients. Add
separate relay state and admitted scopes through an additive migration.
Expire grants and cached answers using the existing diary lifecycle as the
starting point. Every relay read and write requires an unexpired verified
roster and a live relay grant, including when cleanup is delayed. An upload
cannot renew that limit or change the admitted roster. After expiry,
reverify through an independent provider-authorized path or refuse access.
Sign-out must fence in-flight submissions before clearing cached answers.

### Scope the first delivery to the verified phone session

Keep enrollment and relay sessions in additive tables. The existing diary session
continues to serve direct and proxy callers. The first relay enrollment binds a live
phone session to the provider and its verified roster. Its authority lives
in the relay token record after retirement. Existing direct-session lookup
and upstream-connected service construction cannot authorize a relay read.
An expired or already consumed enrollment cannot mint another relay grant.

The initial transition retires access only for the originating direct phone session.
Fence every old-session cookie write with the same live-row and expected
generation check used by activation. Include the rotation path
`DiaryService._remember_token` and existing keep-alive. A provider reply
admitted before activation must not restore the retired upstream credential.
Do not reuse a Telegram session for that transition. Telegram reads need an explicit
authenticated family link to the resulting relay session. The phone's diary token and
a live Telegram confirmation establish that link. A class membership or a display
login offers no independent entitlement to the diary records. Until linking is
implemented, restrict the first relay path to the phone's own API read and keep the
bot capability disabled for relay-only sessions.

Persist normalized snapshots under the relay session, admitted pupil, read kind and
window. Match expiry and session revision at the point of writing, so a response
queued before sign-out cannot repopulate a retired session. Use server-owned
request ordering or a snapshot version check per key so an older in-flight
answer cannot replace a newer one. Record receipt time separately from
upstream freshness. Retain the original snapshot on rejection. Reuse the
correction reader only after resolving the verified pupil scope. Store
normalized contents without raw upstream responses or bearer credentials.

## Deliver one foreground read

1. Start with the Petersburg provider. First inspect redacted raw fixtures
   for one read that identifies its pupil and covers a declared request
   window. Require complete pages and validate the whole body before reusing
   `server/app/providers/petersburg/mapper.py`. A request parameter alone
   cannot prove ownership inside the body. Leave a read unavailable if its
   contract cannot support these checks. An unsigned body is a
   family-session submission with bounded scope. It cannot verify provider
   provenance or grant another account access.

   The current mark, lesson and schedule fixtures cover per-row mapping.
   Their direct client passes the education ID and dates as request
   parameters, requests page one and may interpret missing items as an empty
   result. These fixtures do not establish a complete pupil-scoped upload
   contract. Keep the first relay read disabled until a redacted fixture
   establishes its usable shape and coverage.

   Choose marks as the first candidate. The public client's mark model
   includes an education ID and date on each row, and our provider research
   records a page count on the raw envelope. A controlled fixture must
   confirm the envelope for both populated and empty windows. The server
   owns the requested pupil, date bounds and page order. Reject an
   incomplete page series, a row with a different education ID and a row
   outside the requested dates. An explicit complete empty window is
   eligible once that envelope has been verified.
   [Public mark client](https://github.com/deknowny/dnevnik2-petersburgedu-python-client),
   [Petersburg provider research](../diaries/petersburg.md).
2. Add a token-authenticated v2 submission method with a fixed read kind,
   typed request parameters and a bounded response body. Resolve the
   receiver's pupil scope from the token before accepting the answer. Limit
   the decoded body to 2 MiB and apply the existing per-diary throttling.
   Parse and validate the complete response before the transaction commits.
   Store the minimum normalized data the API and bot need.
3. On Android, select that same fixed read from the approved provider table.
   Use a separate upstream client and origin/path allow-list. The app retains
   the upstream credential for its own HTTPS exchange and sends the bounded
   answer over HTTPS with the Lessons diary token. The Lessons server supplies
   neither a URL nor upstream headers. Use normal system TLS verification on
   both legs. An operator-chosen Lessons host needs certificate rotation
   without an app release, so a fixed server certificate pin is unsuitable.
4. Load the stored answer through a relay service that shares pure mapping
   and correction rules with the existing diary path. Enable the phone's
   read first.
   Enable the bot read only after authenticated linking is verified. Relay
   performs no background refresh or keep-alive. Report availability and freshness
   only when the selected provider and session can complete the flow.

## Verify before expanding the provider table

- Cover a valid token, a mismatched pupil, a malformed or oversized answer,
  a late answer after sign-out and an older answer after a newer accepted
  snapshot. Refused answers preserve the prior snapshot. Verify activation
  after a lost response, roster expiry before the cleanup tick and upstream
  cookie rotation during retirement. Check that direct/proxy and installed
  v1 clients keep their current behaviour.
- Prove the accepted path through the existing mapper and the phone API.
  Check the bot after authenticated family linking works. Verify REST and Connect
  parity, Buf lint and generated-source freshness when the contract changes.
- On the phone, exercise one synthetic HTTPS provider response, the route
  allow-list and cancellation on backgrounding. Test foreground fetching,
  ownership and freshness at the lowest layer that observes each behaviour.
- Update the Russian privacy policy and English translation before enabling
  relay. Explain that the phone holds the upstream credential and the
  configured Lessons server retains the accepted diary answers.
- Only after the first provider passes those gates, add the regional provider
  using its own verified pupil ownership proof. Verify a signed device and
  controlled scenario 3 and 4 deployments before calling #408 delivered.

The independent source review checked the current provider and session
paths. The next step is a redacted fixture with attributable pupil and
window coverage, then the narrowly scoped phone enrollment and read.
Real accounts, provider behaviour and production acceptance remain open.
