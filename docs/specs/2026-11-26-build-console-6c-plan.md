# Build console 6c: selected APKs, owned Host and safe signing status

This implements #782 under approved #308 and programme #273, from the reviewed
6b tree delivered through #781. Source preparation is detached and reserves no
working ref or shared resource. Integrate only after its predecessor's protected
delivery. Keep 5c's frozen compiler inputs and every other owner's work untouched.

## Current contract

The Android build already reads LESSONS_TRANSPORT before lessons.transport and
LESSONS_APP_STREAMING before lessons.streaming. REST, Connect and gRPC enum/codegen
exist, but this checkout does not contain the accepted foreground 5c lifecycle.
Offer REST/Connect debug/release choices now and keep streaming off; explain why
gRPC/streaming selection is unavailable until accepted 5c source is integrated.

Host CI installs root requirements, requirements-host.txt and the server's
dev/host-check extras, launches pyvoy or hypercorn against SQLite and tests each
through pytest host markers. It deliberately sets no LESSONS_TARGET. The console
must represent this real contract rather than calling startup the complete gate.

## Implementation sequence

1. Add a separate closed selected-APK build, without altering CI-equivalent
   Android gates. Validate transport/variant, explicitly override both environment
   flags, preserve no-daemon/one-worker/nonparallel ownership, assemble only the
   selected variant and snapshot/hash its APK plus AGP metadata before releasing
   the heavy queue. Let Device select that immutable output as well as ordinary
   AGP outputs; retain all 6b signature/version guards.
2. Prepare Host in the verified checkout-local server environment with current
   CI's two locks and extras. Do not create a borrowed venv or install backends
   implicitly. Discover missing/unsupported backends with a clear reason.
3. Start one selected backend through that interpreter in isolated mode from a
   private session directory containing no dotenv. Construct an explicit inert
   local environment, absolute disposable SQLite path, loopback8000, RUN_BOT=false,
   CI's dummy token/secrets and streaming server flag. Inherit no production DB,
   bot/proxy configuration or deployment marker. Use bounded health readiness;
   an un-stamped local SQLite schema is not a production schema failure.
4. Treat Host as a visible, non-heavy persistent occupant using existing runner
   ownership, logs and safe shutdown. Do not hold the heavy lock for its lifetime.
   Offer meaningful Stop Host then run / Run alongside / Cancel choices for heavy
   overlap, and analogous consent when starting beside an active heavy run. Stop
   before Prepare changes its environment or Generate changes imported sources.
   Unexpected exit updates the occupant; do not silently start a second Host.
5. Add the selected owned Host's actual host-marker test row and prepare/start/
   readiness environment parity. A single backend result is labelled as such;
   both backends are required for a matrix claim. Keep routes and disposable DB
   bound to that owned session rather than any server already on the port.
6. Add :app:releaseSigningStatus using only the four existing resolved signing
   values and hasReleaseSigning. Capture safe status/missing-name values for the
   task action; print no secret or path and add no signingSecret call. An absent
   keystore counts as a missing file setting. Expose an explicit heavy console
   request and session-cached answer; presence is not cryptographic APK proof.

## Verification and handback

Use a small fake-command/headless set for selected artifact ownership, Host
environment/occupancy/shutdown, current CI mapping and status parsing. Reuse the
existing process-tree matrix. These fixtures perform no SDK, backend, HTTP,
port, device or production operation. Run locked Ruff and the complete small
console candidate once, with focused repeats only for real changes/failures.

The Android build script change additionally needs actual local Android gates
and a bounded signing-status/configuration-cache fixture, including a moved
keystore path, under fresh admission. Written source or a mocked response cannot
close that requirement. Do not commit while the changed half's required checks
remain unrun. Live Host and 5c Host/device acceptance stay separate proof; never
enable gRPC/streaming merely because its build property exists.

One independent review precedes delivery. Update consuming CI paths and the
reviewed inventory with changed external readers; update build/architecture
guidance and HANDOVER inside the same open batch. Working -> dev -> pinned master,
exact CI and fresh bounded production readback retain their separate meanings.
