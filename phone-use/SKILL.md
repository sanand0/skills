---
name: phone-use
description: Access and use Anand's Android phone from Graphene or Plutonium via Termux SSH or USB ADB. Use for phone automation, alerts, sensors, app interaction, phone data sync, and connectivity or battery troubleshooting.
---

# Connect

- Redmi Note 14 Pro 5G (24090RA29G), Android 16 / HyperOS 3, unrooted. F-Droid Termux + API, Boot, Widget, Tasker, X11; Fish login shell; Python, ffmpeg, rsync and OpenSSH installed.
- Both laptops: `ssh -o BatchMode=yes -o ConnectTimeout=5 termux-phone 'uptime'` (Tailscale, port 8022, verified host key and public-key authentication). On Plutonium, use Git's SSH: `& 'C:\Program Files\Git\usr\bin\ssh.exe' -o BatchMode=yes -o ConnectTimeout=5 termux-phone 'uptime'` in PowerShell.
- For POSIX scripts, pipe LF-terminated input to `ssh -T termux-phone bash -s` (not Fish). Prefer Plutonium when Graphene is offline.
- USB: authorized host ADB on Graphene; prefer direct ADB to mobile MCP. Wireless debugging stays off. HyperOS needs USB debugging (Security settings) for UI input/settings writes, and Install via USB for APKs. Use an unlocked screen for UI and screenshots if UI dump stalls.
- Phone to laptop: Haven or Termux `ssh graphene` / `ssh plutonium`; Haven's Graphene session uses Request PTY, Session manager None, remote command `tmux new-session -A -s mobile`.
- Connection refused, reboot, intentional SSH toggle or other failures: read [ssh-troubleshooting.md](ssh-troubleshooting.md).

# Capabilities and alerts

- Termux:API permissions granted: camera, mic, notification read/send, location, call, SMS and call log. Individual APIs may time out; clipboard may require foreground. Verify availability; only collect sensitive data or communicate when relevant and authorized.
- Verified: vibration, toast, notification, light/proximity/motion/orientation sensors, battery status, TTS, generated tones and microphone loopback.
- All three alerts were audible: gentle two-note chime at media 5/15, spoken "Anand, please check your phone" at 9/15, urgent alternating tones at 12/15. Use the least intrusive sufficient alert; at most 3 distinct, labeled and spaced trials.
- Check `termux-audio-info` for headphone/Bluetooth routing. Use `termux-tts-speak -s MUSIC` (can block) or temporary ffmpeg WAV + `termux-media-player`. Snapshot actual volume with `termux-volume`, restore it and clean up temporary media/recordings/processes even on failure. Bound API calls; success does not prove audibility.
- Prefer reversible actions and ephemeral scripts. No permanent wake lock or polling daemon by default. Keep recordings on-device unless needed. For battery cost, distinguish measurement from estimates; express in equivalent minutes of active phone use.

# Reuse existing workflows

- `~/code/scripts/setup/android.md`, `~/code/infra/termux/`: device settings, provisioning, SSH setup.
- `~/code/infra/usb-debugging/{research.md,app-monitoring/README.md}`: ADB automation and SIM app monitoring.
- `~/code/scripts/phonesync`, `~/code/infra/phone-sync/README.md`: phone archive (USB sees more than SSH; don't treat unseen data as missing). App-private data requires exports; ReadEra/AntennaPod backups in `Documents/PhoneSync/{ReadEra,AntennaPod}`; check freshness before reporting positions. Foliate on Graphene uses EPUB CFI.
- `~/code/scripts/phonemusic`: explicit checksum-based music sync; preserves extra tracks by default.
- `~/code/scripts/services/phonesync-usage.sh`: existing three-hour sync and battery report (`--battery-report`); Termux cannot read per-app batterystats.
- `~/code/scripts/context.py`, `~/Documents/data/phone-*/`: historical phone context; check freshness. Graphene is the archive/music master.
