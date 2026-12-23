# ADB and screen sharing over Tailscale (verified 2026-12-22)

Verified from Graphene, cable unplugged, Wireless debugging off, laptop and phone on different networks (relayed via DERP Singapore). No hotspot or shared Wi-Fi needed.

## Show the phone in a window

```bash
scrcpy --tcpip=100.120.219.30 --no-audio --keep-active --window-title=Phone
```

- Connects by itself if 5555 is listening. Share the **Phone** window in Teams / Meet / Zoom.
- Audio is separate: `~/code/scripts/micfeed phone on` over Bluetooth. Keep `--no-audio`: scrcpy's default audio capture mutes playback on the phone, so it would compete with micfeed.
- `--keep-active` outlasted the phone's 60 s screen timeout. `--stay-awake` only works while plugged in.
- Default quality averaged ~26 fps over the relay; `--video-bit-rate=2M --max-size=1024` was no smoother (11-30 fps). Use it only on poor links.
- Not tested: a live Teams/Meet/Zoom call, micfeed at the same time, mouse/keyboard inside the window.

## After a phone reboot

5555 closes (`persist.adb.tcp.port` is empty). Unlock the phone first, then either:

- USB (verified): `adb -d tcpip 5555`, unplug.
- No cable (untested): Anand turns on Wireless debugging on Wi-Fi and reads its port. `adb connect 100.120.219.30:PORT; adb -s 100.120.219.30:PORT tcpip 5555`, then turn Wireless debugging off. If the key is refused, `adb pair` with the on-screen code first.

Termux/SSH alone cannot reopen it: Termux lacks `WRITE_SECURE_SETTINGS`, and its `settings` command fails. Granting that would let anyone with Termux SSH access enable ADB; ask Anand first.

## Exposure

5555 listens on every phone network, not just Tailscale; authorized keys are still required. Close with `adb -s 100.120.219.30:5555 usb`.
