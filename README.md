# RemoteX

RemoteX is an Android-based engineering research project investigating television control methods that do not require a shared Wi-Fi network or a phone with a built-in IR blaster.

## Current phase

Phase 1 establishes the native Android application foundation and a clearly labelled prototype remote interface. The controls are UI-only until a compatible communication transport has been researched, implemented, and tested.

## Research targets

- Bluetooth control where a TV or set-top box exposes a compatible remote-control profile or protocol.
- HDMI-CEC through a suitable external hardware bridge (a phone cannot directly transmit CEC over an ordinary USB/HDMI connection).
- Acoustic and optical communication as experimental hypotheses.
- Other practical phone-to-device communication paths.

## Hardware baseline

- Development phone: Samsung Galaxy A07.
- Test setup: Sun Direct set-top box connected by HDMI to an Onida television.
- Network: internet available for development; shared Wi-Fi is not a project requirement.

## Build

The GitHub Actions workflow installs the Android SDK and Gradle, then runs `gradle :app:assembleDebug`.

## Important

The current remote screen is a prototype interface only. It does not yet control the television or set-top box. A transport will only be labelled functional after repeatable tests on identified hardware.