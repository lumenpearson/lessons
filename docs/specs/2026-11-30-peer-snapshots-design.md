# Peer-assisted class snapshots

The primary can reduce the bandwidth it spends sending the same schedule to
every phone. It publishes a signed statement describing the current snapshot.
Peers serve the snapshot bytes. The primary retains the complete PostgreSQL
database and remains the only writer and scheduler. This records the design
requested in [#441](https://github.com/lumenpearson/lessons/issues/441) and its
future Console presentation in [#443](https://github.com/lumenpearson/lessons/issues/443).

## Read and write paths

1. A class code lets a device request admission. An admin approves the person,
   device and permitted scopes in the bot. An approved reader pins the
   operator's verification key and receives its scope keys wrapped to a
   non-exportable hardware-bound Android Keystore key. A seeder stores and
   serves ciphertext without receiving a key, including a computer joined
   through the Console. The bot reads the primary database directly.
2. The primary encrypts separate immutable blobs per class, scope and epoch.
   Scope keys cover the timetable, substitutions and events, homework,
   teachers' names and administration independently. Padded ciphertext is
   named by its SHA-256 hash. An Ed25519-signed manifest binds the class,
   scope, format, key epoch, monotonic version, publication time and hash.
   The primary serves manifests only to approved readers over mutual TLS.
3. An approved reader verifies the manifest's signature with the pinned
   operator key, checks the class and scope against its membership, and
   rejects lower epochs and versions. It fetches the addressed blob and
   verifies the hash and authenticated encryption before importing into
   Room. An unavailable or invalid peer falls back to the
   primary. An unreachable primary leaves the last verified cache visible
   with a stale indicator. Padding reduces the size information available to
   seeders, and traffic still reveals activity and timing.
4. Revocation advances the key epoch. New blobs are encrypted under that
   epoch, and the remaining members get the new keys for their scopes. A
   reader that sees a new epoch asks the primary for its keys. Old snapshots
   expire under [retention](https://github.com/lumenpearson/lessons/issues/432).
   A departed device can still read copies that it retained before removal.
5. The device sends writes to the primary, which applies the existing locks,
   constraints and transactions. Updates carry the version they were based
   on. An offline write keeps that version and a conflict on reconnect shows
   the current value for the user to resolve. A later relay could forward an
   authenticated envelope readable only by the primary. The primary orders
   versions and epochs and still runs the tick.

The snapshot holds shared schedule data visible to class members. Diary
credentials remain outside the peer path. Personal tasks and family records
stay on the primary or use an envelope for one approved device. Device
approval and hardware key enrolment belong to
[#442](https://github.com/lumenpearson/lessons/issues/442). Approval establishes
which person and device can read a scope. Attestation can add a deployment
check, and a different build can still speak the open protocol.

## Delivery stages

| Stage | Behavior |
| --- | --- |
| 0 | The primary serves signed snapshots on the existing authenticated path. This establishes integrity and allows clients to reuse immutable blobs. |
| 1 | Approved members' devices on the same LAN exchange encrypted blobs after mDNS discovery. Admission, reader and seeder roles, scoped keys and revocation apply from this stage. Serving is limited to Wi-Fi while charging. |
| 2 | A primary-owned tracker lists reachable peers. A relay or mesh VPN carries traffic across networks. The primary remains the seed of last resort. |
| 3 | Evaluate failover only if operating experience warrants it and a shared authority can issue a lease epoch that fences stale writes and manifests. Otherwise the service waits for the single primary to return. |

Define the protobuf messages beside the existing v2 contract. Evaluate MLS
for epoch rotation with separate authorisation per scope. Candidate
authenticated encryption formats are XChaCha20-Poly1305 and AES-256-GCM.
Evaluate libp2p or a WireGuard mesh for discovery and reachability. Decide
school-year or shorter snapshot granularity by measuring churn and size.
Rate limits bound service cost and repeated invalid fetches.

## Console

When the mode ships, put it in the Deploy tab below the regular Vercel and
Neon, VPS and home deployment options under «Экспериментально». Label it
experimental and not recommended for a class that relies on it. Keep
standard hosting selected initially. Explain which stages ship, what becomes
unavailable with the primary offline, and the data and battery costs.
Each peer owner holding a copy participates in the data-handling arrangement.
The operator determines the applicable terms with legal review. Confirm these
risks before enabling the mode. Enable only approved member devices, Wi-Fi
and charging for serving, and leave failover disabled. Offer a return to
single-server hosting that stops seeding and preserves the primary database.

[Deployment scenarios](2026-10-10-deployment-scenarios-design.md) ·
[Admission and scopes](https://github.com/lumenpearson/lessons/issues/441#issuecomment-6111452912) ·
[Conflict handling](https://github.com/lumenpearson/lessons/issues/441#issuecomment-6111493426) ·
[Prior art](https://github.com/lumenpearson/lessons/issues/441#issuecomment-6111524165) ·
[Home deployment](https://github.com/lumenpearson/lessons/issues/439) ·
[Consent](https://github.com/lumenpearson/lessons/issues/431) ·
[Legal templates](https://github.com/lumenpearson/lessons/issues/436)
