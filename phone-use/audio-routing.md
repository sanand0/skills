# Audio routing (verified 2026-12-16)

Redmi Note 14 Pro 5G (24090RA29G), Android 16/API 36, HyperOS OS3.0, no root. Termux SSH via Graphene; no ADB or APK. Wired headphones were in fact a USB headset (AB13X USB Audio, type 22), not Bluetooth. Speaker type 2. Device IDs can change.

## Results

| Playback | Actual speaker | Actual USB headset | Evidence |
| --- | --- | --- | --- |
| Termux TTS MUSIC | No | Yes | Anand heard it |
| Termux TTS ALARM | Yes | Yes | Anand heard it |
| MEDIA 440 Hz explicitly to speaker | 440 Hz | None | AudioTrack route, progressing frames |
| MEDIA 880 Hz explicitly to headset | None | 880 Hz | AudioTrack route, progressing frames |
| Two MEDIA tracks, speaker first | Both | None | Both actual routes speaker |
| Two MEDIA tracks, headset first | None | Both | Both actual routes headset; silent PCM |
| ALARM to speaker + MEDIA to headset | ALARM only | MEDIA only | Both routes distinct; silent PCM |
| VOICE_COMMUNICATION to speaker + MEDIA to headset | Voice only | MEDIA only | Both routes distinct; silent PCM |

For each explicit test, setPreferredDevice() returned true. Actual routing was sampled twice during playback with getRoutedDevices() (API 36); playback heads advanced. Both media tracks followed the first track's selected route in these tests, even though each preference was accepted. Distinct usages worked concurrently at the routing level; acoustic confirmation of the two mixed-usage cases and coexistence with another app (e.g. AntennaPod) remain untested. Bluetooth not tested. Do not claim the TTS ALARM route is speaker-only.

## Reproduce from Graphene

Use [AudioRouteProbe.java](AudioRouteProbe.java), SDK 36 at ~/.local/opt/android-sdk, existing mise Java 21. The probe uses a reflective static device enumeration method (hidden API, may break on other Android versions), public AudioTrack routing methods, and three cases with 3-second tracks per mode. No changes to system volumes, audio mode, or audio focus; no APK, root, or ADB. Default PCM is silent. Add --audible only with Anand's knowledge (max three spaced trials, low amplitude). No argument tests sequential targets and same-usage simultaneous; --strategies tests reverse order and two mixed usages.

```bash
# Run from ~/code/skills/phone-use
sdk=$HOME/.local/opt/android-sdk
tmp=$(mktemp -d)
jar=audio-route-probe-$(date +%s)-$$.jar
mise exec java@temurin-21.0.12+101.0.LTS -- bash -c '
  javac --release 8 -cp "$1/platforms/android-36/android.jar" -d "$2" AudioRouteProbe.java &&
  "$1/build-tools/36.0.0/d8" --lib "$1/platforms/android-36/android.jar" --output "$2/probe.jar" "$2/AudioRouteProbe.class"
' _ "$sdk" "$tmp"
scp "$tmp/probe.jar" "termux-phone:$jar"
ssh -T termux-phone "chmod 444 \$HOME/$jar; timeout 35 env CLASSPATH=\$HOME/$jar /system/bin/app_process /system/bin AudioRouteProbe --strategies; set rc \$status; rm -f \$HOME/$jar; exit \$rc"
rm -rf "$tmp"
```

On this Android version the writable DEX initially aborted (134); chmod 444 made app_process work under the ordinary Termux UID. The first audible probe logged all six route samples but timed out after playback; the consolidated probe explicitly exits after releasing tracks; both modes were rerun with silent PCM and exited 0. On a successful run, expect distinct route type 2 and 22 in the mixed-usage cases and exit 0. A successful preferred-device return alone is not evidence. Android docs: https://developer.android.com/reference/android/media/AudioTrack#getRoutedDevices().
