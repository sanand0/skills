---
name: phone-use
description: Access and use Anand's Android phone from Graphene or Plutonium via Termux SSH or USB ADB. Use for phone automation, alerts, sensors, app interaction, phone data sync, and connectivity or battery troubleshooting.
---

# Connect

- Redmi Note 14 Pro 5G (24090RA29G), Android 16 / Xiaomi HyperOS 3. Unrooted. F-Droid Termux + API, Boot, Widget, Tasker and X11 installed; Fish is the login shell. Python, ffmpeg, rsync and OpenSSH are available.
- From either laptop: `ssh -o BatchMode=yes -o ConnectTimeout=5 termux-phone 'uptime'`. Alias points to the phone's Tailscale IP, port 8022; keys and verified host key already configured. Do not disable host-key checking or enable password authentication.
- On Plutonium use Git's SSH (`& 'C:\Program Files\Git\usr\bin\ssh.exe' -o BatchMode=yes -o ConnectTimeout=5 termux-phone 'uptime'` in PowerShell). Windows OpenSSH can reject the shared SSH config's ACL. Plutonium is useful when Graphene is offline.
- For multiline POSIX scripts use `ssh -T termux-phone bash -s` with stdin, not Fish syntax accidentally. On Windows preserve LF and quoting.
- In the other direction, Haven connects to `sanand@graphene` or `Anand@plutonium`; Graphene's persistent mobile session uses Request PTY, Session manager None, remote command `tmux new-session -A -s mobile`. Termux also has `ssh graphene` and `ssh plutonium` configured.

# If SSH fails

- Check Tailscale first, then SSH. After reboot the first PIN unlock is mandatory; allow ~60 seconds for delayed Termux:Boot delivery. Automatic Tailscale + SSH startup verified 15 Dec 2026.
- Termux, Termux:Boot and Tailscale have background autostart and battery exemptions; lock Termux in Recents (Xiaomi LockScreenClean killed it before). Tailscale is always-on, **not** VPN lockdown. Leave one idle Termux shell open if practical; don't force-stop/Exit the app.
- Listener: `$PREFIX/var/service/tailnet-sshd`, boot hook `~/.termux/boot/start-sshd`. In Termux, use `sv status "$PREFIX/var/service/tailnet-sshd"` and inspect `$PREFIX/var/log/sv/tailnet-sshd/current`. Start with the boot hook; if enabled but stuck, `sv restart "$PREFIX/var/service/tailnet-sshd"`. Never run bare `sshd` (unrestricted bind).
- A live listener once spammed `accept: Invalid argument` and refused connections. The installed supervisor now restarts on 3 consecutive errors; runit backs off 5 seconds and limits logs to ~400 KB. If Android kills all of Termux, runit cannot revive itself.
- Respect intentional disable: Termux:Widget script `~/.shortcuts/tasks/SSH toggle` switches the service on/off persistently, including across reboot (e.g. for flights). Don't silently override it. Widget pinning was not verified.
- USB fallback: Graphene has authorized host ADB; use direct ADB over mobile MCP for repeatable UI actions. Wireless debugging stays off. HyperOS requires **USB debugging (Security settings)** for input/settings writes; APK installs need **Install via USB** and may prompt. Screen on/unlocked for UI; screenshot if UI dump stalls. Production Termux is not debuggable via `run-as`.

# Experiments and attention

- Prefer useful, surprising, reversible experiments over novelty or new infrastructure. Use ephemeral scripts/files; clean up notifications, media, recordings and processes; restore changed settings. No permanent wake lock or polling daemon by default.
- Termux:API permissions granted for camera, microphone, notifications (read/send), location, call, SMS and call log. Verify individual calls: some time out despite permissions; clipboard may require foreground. Access is not permission to send messages/call or collect sensitive data without a relevant request. Keep raw recordings/local private data on-device unless needed.
- Confirmed: vibration, toast/notification, sensor readings (light, proximity, motion, orientation), battery status, TTS, generated tones and microphone loopback. Check `termux-audio-info` first (wired/Bluetooth routing fooled a speaker test). Use `termux-volume` to snapshot the actual stream volume, restore it even on failure. TTS can block unexpectedly; bound API calls.
- Attention tests on 15 Dec: all 3 noticed: ascending two-note chime at media 5/15, spoken "Anand, please check your phone" at 9/15, alternating high/low tones at 12/15. Prefer the least intrusive sufficient alert; at most 3 distinct trials, label and space them. Use `termux-tts-speak -s MUSIC` or temporary ffmpeg WAV + `termux-media-player`; stop/restore/delete afterwards. Don't assume command success means audible.
- For battery questions, report measured drain vs assumptions in minutes of active usage. Termux can read overall battery, not per-app batterystats. Graphene's `~/code/scripts/services/phonesync-usage.sh --battery-report` records sync measurements; standby cost not isolated.

# Existing workflows: reuse, don't rebuild

- Graphene is the master for phone archives and music. `~/code/scripts/{phonesync,phonemusic}` auto-select USB/SSH; `--transport ssh --dry-run` previews. `phonemusic sync` checksums tracks, preserves extra songs unless explicitly deleting; keep full collection sync explicit. The existing three-hour timer inventories shared files, ingests app exports and music events, captures app usage via USB and logs battery; skips unreachable phone.
- For historical questions, use `context.py` / `~/Documents/data/phone-*/` (see anand-laptops skill); check source freshness. USB sees more than Termux. Wireless sync doesn't update or mark missing ADB-only sources. No direct app-private databases, root or wireless-debugging workarounds.
- ReadEra (phone) and Foliate (Graphene): ReadEra needs a fresh app-generated backup in `Documents/PhoneSync/ReadEra`; Foliate stores EPUB CFI in JSON. Match EPUB hashes/text anchors, not page numbers. AntennaPod: database export/automatic export to `Documents/PhoneSync/AntennaPod`. `phonesync --transport ssh --sources readera,antennapod --files none` ingests existing exports; not live app control. Verify export timestamps before claiming positions.
- Use existing Todo PWA for dictation, Feedly app for reading. A generic mobile command palette wasn't compelling; laptop-independent personal-apps on Plutonium and meetcall when Graphene is offline are more promising.

# References

- Canonical setup/recovery: `~/code/scripts/setup/android.md`, `~/code/infra/termux/{README.md,setup-termux.sh}` (Graphene may have newer unpushed changes).
- USB automation and SIM app monitoring: `~/code/infra/usb-debugging/{research.md,app-monitoring/README.md}`; archive format: `~/code/infra/phone-sync/README.md`.
