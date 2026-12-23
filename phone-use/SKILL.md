---
name: phone-use
description: Access and use Anand's Android phone from Graphene or Plutonium via Termux SSH or ADB (USB or Tailscale). Use for phone automation, screen mirroring/sharing (scrcpy), alerts, sensors, app interaction, phone data sync, and connectivity or battery troubleshooting.
---

# Connect

- Redmi Note 14 Pro 5G (24090RA29G), Android 16 / HyperOS 3, unrooted. F-Droid Termux + API, Boot, Widget, Tasker, X11; Fish login shell; Python, ffmpeg, rsync and OpenSSH installed.
- Both laptops: `ssh -o BatchMode=yes -o ConnectTimeout=5 termux-phone 'uptime'` (Tailscale, port 8022, verified host key and public-key authentication). On Plutonium, use Git's SSH: `& 'C:\Program Files\Git\usr\bin\ssh.exe' -o BatchMode=yes -o ConnectTimeout=5 termux-phone 'uptime'` in PowerShell.
- For POSIX scripts, pipe LF-terminated input to `ssh -T termux-phone bash -s` (not Fish). Prefer Plutonium when Graphene is offline.
- ADB: Graphene's key is authorized over USB and Tailscale (`adb connect 100.120.219.30:5555`); prefer direct ADB to mobile MCP. Anand is happy to leave 5555 open; Wireless debugging stays off. See [wireless-adb.md](wireless-adb.md) for screen sharing and reboot recovery. HyperOS needs USB debugging (Security settings) for UI input/settings writes, and Install via USB for APKs. Use an unlocked screen for UI and screenshots if UI dump stalls.
- Phone to laptop: Haven or Termux `ssh graphene` / `ssh plutonium`; Haven's Graphene session uses Request PTY, Session manager None, remote command `tmux new-session -A -s mobile`.
- Connection refused, reboot, intentional SSH toggle or other failures: read [ssh-troubleshooting.md](ssh-troubleshooting.md).

# Capabilities and alerts

- Termux:API: camera, mic, location, calls/SMS/call log and notification permissions granted. Vibration, notifications, sensors, battery, TTS and audio playback/recording verified. Some APIs time out; clipboard may need foreground.
- Audible alerts (media volume): two-note chime 5/15, spoken message 9/15, urgent alternating tones 12/15. Prefer the quietest sufficient alert; max 3 spaced, labeled trials.
- Check audio routing (`termux-audio-info`); use `termux-tts-speak -s MUSIC` or ffmpeg + `termux-media-player`. Bound calls, restore volume, clean up temporary files/processes. Prefer reversible actions; no permanent wake lock or polling.
- Explicit speaker/headset routing works via Termux app_process + AudioTrack, without root/APK. Two MEDIA tracks share one route; mixed ALARM/MEDIA or VOICE_COMMUNICATION/MEDIA can route separately (verified with silent PCM). See [audio-routing.md](audio-routing.md) for results and probe.

# Reuse existing workflows

- `~/code/scripts/setup/android.md`, `~/code/infra/termux/`: device settings, provisioning, SSH setup.
- `~/code/infra/usb-debugging/{research.md,app-monitoring/README.md}`: ADB automation and SIM app monitoring.
- `~/code/scripts/phonesync`, `~/code/infra/phone-sync/README.md`: phone archive (USB sees more than SSH; don't treat unseen data as missing). App-private data requires exports; ReadEra/AntennaPod backups in `Documents/PhoneSync/{ReadEra,AntennaPod}`; check freshness before reporting positions. Foliate on Graphene uses EPUB CFI.
- `~/code/scripts/phonemusic`: explicit checksum-based music sync; preserves extra tracks by default.
- `~/code/scripts/services/phonesync-usage.sh`: existing three-hour sync and battery report (`--battery-report`); Termux cannot read per-app batterystats.
- `~/code/scripts/context.py`, `~/Documents/data/phone-*/`: historical phone context; check freshness. Graphene is the archive/music master.
