# BMS-IR Arena for beatoraja

This branch builds the dedicated BMS-IR Arena body for beatoraja 0.8.8
installations.

It uses:

- beatoraja-native judges, gauges, and default TOTAL calculation;
- the BMS-IR Arena protocol-v2 synchronized start barrier;
- the two-to-eight-player matchmaking and live EX graph;
- the Arena client identity `beatoraja`.

The Arena service keeps this body in a separate matchmaking pool from the
existing `endless-dream` body. Different gameplay rules therefore cannot share
a rated match.

## Installation

1. Make a rollback copy of an existing beatoraja 0.8.8 installation.
2. Build or obtain the artifact for the target operating system.
3. Replace the copied installation's `beatoraja.jar` with the
   `BMS-IR-Arena-beatoraja` jar and rename it to `beatoraja.jar`.
4. Configure the normal BMS-IR entry, then enable `BMS-IR Arena` in the IR
   configuration screen.

See [doc/BMSIR_ARENA.md](doc/BMSIR_ARENA.md) for client behavior and release
requirements.

## Building

A JDK 17 distribution with JavaFX is required.

Run tests:

```sh
./gradlew core:test --no-daemon
```

Build a macOS Apple Silicon artifact:

```sh
./gradlew clean core:shadowJar --no-daemon \
  -Dplatform=macos -Darch=aarch64
```

Other supported target examples are `-Dplatform=windows` and
`-Dplatform=linux`. The output is written to `dist/`.

Do not distribute an uncommitted build. Production also requires the exact
reviewed client version and commit hash to be added to both private release
gates before the Arena service accepts it.

## Source heritage

This GPLv3 source is based on the beatoraja 0.8.8-compatible
[LR2oraja Endless Dream](https://github.com/Catizard/lr2oraja-endlessdream)
tree, which is derived from
[beatoraja](https://github.com/exch-bms2/beatoraja). The shared tree is used so
the existing Arena transport, UI, and game-state hooks can be retained. This
branch explicitly selects the embedded beatoraja rule set instead of the
Endless Dream LR2 rule set.
