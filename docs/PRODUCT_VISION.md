# Nexora Mesh — product vision and verified implementation boundary

## Mission

Build a dependable messenger for everyday nearby communication and teams working through disrupted connectivity. It should feel like a modern messenger while making offline limits, delivery state and privacy controls clear.

Nexora Mesh is experimental. It must not be presented as a dependable emergency communications service until independent security review and real-world field validation are complete.

## Platforms

- **Android:** primary implementation target. The native Compose app contains Bluetooth Classic RFCOMM and an experimental BLE GATT transport.
- **iOS:** a SwiftUI app target, CoreBluetooth transport and matching experimental QR/crypto protocol code exist. QR camera scanning and physical-device interoperability remain incomplete.
- **Web/PWA:** local interface preview only. It cannot provide the Android/iOS Bluetooth message transport and must never imply that a local draft was delivered.
- **Shared protocol:** versioned identity, message and encrypted wire-envelope rules are being aligned across native platforms.

## Discovery, identity and trust

The product distinguishes unknown devices, discovered nearby devices and explicitly trusted contacts.

- Discovery is user-initiated and time-limited.
- A discovered device never becomes a trusted contact automatically.
- Both users exchange QR identity payloads and compare fingerprints before trusting each other.
- A Bluetooth name, MAC address or successful radio connection is not proof of identity.
- No plaintext fallback is allowed when QR trust or the encrypted session handshake fails.

## First milestone: two Android devices offline

The Android implementation currently includes:

- Bluetooth Classic RFCOMM discovery, system pairing, connect and listen flows.
- An experimental BLE GATT path with bounded fragmentation/reassembly.
- QR identity import/export, a device-keystore-protected identity, and a challenge/response handshake.
- Encrypted text frames, a persistent outgoing queue, bounded retries, duplicate suppression and encrypted application delivery acknowledgements.

These are implementation features, not proof of field reliability. A successful Bluetooth connection is not the same as a verified identity or a delivered message. The two-device flow still requires repeatable physical Android testing with Wi-Fi internet and mobile data disabled, across supported Android versions and device vendors.

## Delivery states

The interface must distinguish:

1. **Waiting / queued:** the encrypted message is stored locally but no recipient acknowledgement has arrived.
2. **Sent:** the transport accepted the outgoing frame. This alone does not prove recipient delivery.
3. **Delivered:** a valid, authenticated application-level acknowledgement for the message ID was received.
4. **Read:** only show this after a separate authenticated read receipt is implemented. Do not infer it from delivery.

Current Android delivery acknowledgement is experimental and does not provide exactly-once guarantees. Read receipts are not yet implemented.

## Android ↔ iPhone

The iOS source contains an experimental counterpart to the Android QR and encrypted message flow over CoreBluetooth. Simulator builds and protocol tests do not prove that real Android and iPhone devices can discover, pair, exchange messages, reconnect or behave correctly in the background. Physical interoperability is a release gate.

## Mesh and range extension

A direct radio link is constrained by device hardware, terrain, interference, operating-system policy and battery. Range must never be advertised as unlimited.

1. Prove reliable direct two-device messaging.
2. Prove persistent delivery states and reconnect behavior.
3. Validate explicit opt-in store-and-forward on three physical devices.
4. Add group messaging only after multi-peer identity, routing and delivery semantics are reliable.
5. Measure range and battery impact in repeatable field tests before publishing claims.

Relay devices must only store opaque encrypted envelopes, obey expiry/hop limits, deduplicate safely and respect user opt-in. A relay must not gain access to plaintext message contents.

## Product experience after transport reliability

Chats, media, notifications, contacts, privacy settings and backup should be built on the same stable identity and delivery layer. Voice notes and calls come later, after transport throughput, congestion, interruption and media integrity are measured. Do not market unfinished features as available.

## Current release gates

- Android launch, navigation, scrolling, keyboard/insets and permission flows on real devices.
- Two Android devices exchanging QR-verified encrypted text with internet and mobile data disabled.
- Distinct queued, transport-sent, delivered and (later) read states verified against actual protocol events.
- Android ↔ iPhone physical-device message round trip.
- Three-device relay, TTL expiry, duplicate suppression, reconnect and background/battery tests.
- Independent cryptographic review and documented limitations.
- Web preview clearly marked as local-only and never represented as a working offline messenger.
