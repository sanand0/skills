# SSH troubleshooting

- Phone Tailscale IP: `100.120.219.30`, port 8022, user `u0_a412`. Prefer `termux-phone` alias; retain strict host-key checking and public-key authentication. On Plutonium, Windows OpenSSH may reject shared config ACLs; use Git's SSH.
- Ping Tailscale first. After reboot, first PIN unlock is mandatory; allow ~60 seconds for delayed Termux:Boot delivery. Automatic Tailscale + SSH startup verified 15 Dec 2026.
- Termux, Termux:Boot and Tailscale have background autostart and battery exemptions; lock Termux in Recents (Xiaomi LockScreenClean killed it before). Tailscale is always-on, not VPN lockdown. Leave an idle Termux shell open if practical; don't force-stop/Exit the app.
- Respect intentional disable: `~/.shortcuts/tasks/SSH toggle` (Termux:Widget script) switches SSH on/off persistently, including across reboot. Widget pinning was not verified. Don't silently override it.
- In Termux, check `sv status "$PREFIX/var/service/tailnet-sshd"` and `$PREFIX/var/log/sv/tailnet-sshd/current`. If enabled, run `~/.termux/boot/start-sshd`; if running but stuck, `sv restart "$PREFIX/var/service/tailnet-sshd"`. Never run bare `sshd` (unrestricted bind).
- A live listener once spammed `accept: Invalid argument` and refused connections. Supervisor restarts it on 3 consecutive errors; runit backs off 5 seconds; logs capped at ~400 KB. If Android kills all of Termux, runit cannot revive itself.
- USB fallback on Graphene: `adb devices -l`, `adb shell am get-started-user-state 0`, `adb shell dumpsys vpn_management`; inspect boot/process logs. Production Termux is not debuggable via `run-as`.
- See `~/code/scripts/setup/android.md` for exact HyperOS ADB settings; `~/code/infra/termux/{README.md,setup-termux.sh}` for provisioning. Graphene may have newer unpushed changes.
