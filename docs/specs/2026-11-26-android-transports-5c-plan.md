# Android transports 5c: foreground class changes

Issue: #770; programme: #273. Authority: the approved Android transport design,
its streaming section, and the existing WatchService contract. The owner's
26 November instruction allows independent programme source work while 5b's
signed-device acceptance remains open. Execution is inline, with one final
independent review and one complete final-candidate gate per affected half.

## Delivered boundary and scope

The starting dev tree is `f6865bd86e38568c9d46e76adfaf459fb3cee166`, tree
`77d2561d4cb2345708e19ea74bc0a96c31f59c1c`. The unary gRPC implementation already
exists; this batch does not rewrite its 75 unary methods. The new behavior is
WatchClass in the foreground, feeding the existing schedule refresh path.

Work is isolated in the detached F: checkout. The accepted-source TaskParent
checkout, its 163 pins, APK54 artifacts and failed native evidence stay intact.
Only the console session owns the current working branch; integration is
serialized after its merge. No shared-resource action follows from this plan.

Execution note, 26 November: the initial compile-only RED request was withdrawn
before execution while the shared UI slot remained occupied. The owner's renewed
instruction to prioritize development time governs the order: focused tests were
written first, ordinary source implementation continued without resource use, and
the actual candidate now needs its first targeted run. No observed RED is claimed.

## Interfaces

- An internal ClassWatchRemote exposes `revisions(owner: ClassActionOwner): Flow<String>`.
  The owner includes the initiating server, class and bearer and already masks
  its bearer in diagnostics. Revisions are opaque, including their contents.
- An internal ClassChangeCollector takes that remote and a suspending
  `(ClassActionOwner) -> SyncResult` refresh callback. `collect(owners)` follows one
  coherent nullable-owner flow with latest-owner cancellation.
- A public ClassChanges entry point exposes foreground collection to the app;
  fake graphs and builds without the beta have an explicit no-op implementation.
- The real graph constructs owners from one opened preferences emission,
  rather than combining separately delivered address and token flows.

## Task 1: Own the foreground subscription and its retry policy

Write focused coroutine tests for distinct revisions, repeated heartbeats,
clean completion, a transient failure followed by the same revision, owner
replacement, cancellation during backoff and terminal refusals. Observe the
new API's absent behavior first, then implement the collector. This is a small
contract set, not another migration-wide fixture matrix.

An owner gets one stream at a time. The first revision refreshes; equal
heartbeats do not. Keep the last revision across transient reconnects within
that foreground ownership. A clean end stays ended until a new foreground
session or owner: reopening it would fight another consumer of the same token.

Cancellation propagates immediately. Transport IO and transient RPC failures
use cancellable 1/2/4/8/16/30-second backoff. Unsupported feature, invalid-device,
obsolete-client, authentication/permission and local address/HTTPS failures
stop; this listener never deletes a membership or cache. Existing sync owns
rejection cleanup and its sent-identity checks.

## Task 2: Consume the real gRPC server stream

Use Connect-Kotlin 0.9.0 with a WatchClass method specification and the generated request and response messages:
sendAndClose once, consume responseChannel, receiveClose in cancellation-safe
cleanup. Keep original IO/cancellation exceptions when no response arrived;
decode received structured refusals through the existing error normalizer.

Create the stream client from the shared OkHttp builder. Keep the connection
pool, dispatcher, signing/version interceptors and HTTPS policy. Remove call
and read deadlines for the long-lived receive; ordinary unary deadlines stay
unchanged. Keep connect/write bounds. Bind the initiating owner before URL
rewriting and signing. A permitted local HTTP host selects H2_PRIOR_KNOWLEDGE;
release policy still refuses other cleartext addresses.

Use a small real HTTP/2 MockWebServer exchange to verify request path, device
authorization, version, two response revisions, clean trailers and cancellation.
Assert stream-specific deadlines and shared resources directly. Do not regenerate
the contract or add transport dependencies.

## Task 3: Wire foreground lifecycle and deliver

Wire the selected owner and the app-streaming flag in the real graph. Collect
only while the timetable shell's lifecycle is STARTED; leaving the foreground,
switching account/address/token or leaving the class cancels its stream. Widgets,
workers and Application.onCreate never start it. REST/Connect and the default
streaming=false build retain their present behavior.

Connect revision notifications to the existing timetable refresh and cache
ownership checks. Add one focused lifecycle/binding check, update API/build/
architecture descriptions and current measured counts, and update HANDOVER last
inside the open batch. Run the target checks during development and the complete
Android/server gates once on the final candidate, with a fresh serialized resource
admission; use retained baseline proof for unchanged inputs.

Resolve the single final review, then use working -> dev -> master PRs with
milestone11 and pinned CI. The implementation and minified/live verification are
reported separately. A production TLS gRPC host is not assumed. A later admitted
signed native check must exercise this binding against an actual eligible host.

## Review focus and limits

- A clean stream completion never creates a reconnect loop.
- An old owner's late event cannot launch a successor-owned operation or remove data.
- Cancellation closes the actual stream and its channel without swallowing cancellation.
- The infinite receive cannot inherit the ordinary 30/60-second deadlines.
- A token/address pair comes from one snapshot; no lock spans network IO.

5d still needs real family-phone installation evidence before v1 retirement.
This plan neither removes v1 nor claims 5b native/Home/Project acceptance. The
console and standalone designs progress independently under their own ledgers.

## Focused validation

The local Android development run on 28 November passed all 21 selected cases:
eight collector cases, four HTTP/2 adapter cases, four schedule ownership cases
and five cases using the shared schedule fixture. The application debug Kotlin
compiled and Detekt passed for data and model. Gradle reused the app Detekt
result from the first attempt because its source was unchanged. The first
attempt exposed the generated Kotlin client's source-set boundary, the new
test dependency's offline resolution and seven Detekt findings. The second
attempt used the same API as the unary bindings and the existing JSON
dependency.

This run covers the focused behaviour. The full Android and server gates, CI,
the signed APK/device and the deployed gRPC host remain separate checks.
