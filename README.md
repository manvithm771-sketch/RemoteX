# RemoteX

RemoteX is an Android-based engineering research project investigating television control methods that do not require a shared Wi-Fi network or a phone with a built-in IR blaster.

## Current phase

Phase 1 establishes the native Android application foundation and a clearly labelled prototype remote interface. The controls are UI-only until a compatible communication transport has been researched, implemented, and tested.

## Research targets

- Bluetooth control where a TV or set-top box exposes a compatible remote-control profile or protocol.
- HDMI-CEC through a suitable external hardware bridge (a phone cannot directly transmit CEC over an ordinary USB/HDMI connection).
- Acoustic and optical communication as experimental hypotheses.
- Infrared (IR) is now the first protocol investigation because the supplied handheld remote is an IR-style remote. The exact GSH7851 carrier frequency and command waveforms remain unknown and must be measured; no codes are guessed.
- Other practical phone-to-device communication paths.

## Hardware baseline

- Development phone: Samsung Galaxy A07 (IR transmitter capability must be checked on-device; it is not assumed).
- Set-top box: Sun Direct / Padget Electronics model GSH7851, manufactured July 2022 (from the user's device label).
- Test setup: GSH7851 connected by HDMI to an Onida television.
- Network: internet available for development; shared Wi-Fi is not a project requirement.

## Build

The GitHub Actions workflow installs the Android SDK and Gradle, then runs `gradle :app:assembleDebug`.

## Important

The current remote screen is a prototype interface only. It does not yet control the television or set-top box. A transport will only be labelled functional after repeatable tests on identified hardware.

## Remote-control system architecture

The app now defines a protocol-independent command model and a transport interface in
`app/src/main/java/com/remotex/app/remote/RemoteControlSystem.kt`. The default transport
is deliberately unconfigured and reports that no signal was sent. A hardware-specific
transport must only be added after the exact set-top box model and supported receiver
protocol are verified. The command model is not proof of device connectivity.

An Android `ConsumerIrManager` adapter has been added at
`app/src/main/java/com/remotex/app/remote/ir/AndroidIrEmitter.kt`. It checks whether
an IR emitter exists and can transmit a supplied, validated raw waveform. It does not
contain GSH7851 codes. Phones without an IR emitter will report hardware unavailable;
software cannot create the missing physical transmitter.
