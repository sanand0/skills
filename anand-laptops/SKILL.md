---
name: anand-laptops
description: Locate Anand's memory, files and tools on graphene and Plutonium. Use for talk/workshop prep, TDS design, ideas about his work, personalized advice, or before using LocalMCP2 or Remote Desktop Commander.
---

# Machines

- **Use local machine** if already on graphene or Plutonium.
- **Else use LocalMCP2**. Runs on graphene container. `~` = `/home/vscode` = `/home/sanand`. Mounts SOME folders (partly read-only). Missing paths may just be unmounted.
- **Else use Remote Desktop Commander - graphene** (Linux - bash) when LocalMCP2 access is not sufficient and the operation is safe.
- **Else use Remote Desktop Commander - Plutonium** (Windows - PowerShell 5.1) when LocalMCP2 & graphene are offline, e.g. while Anand travels.
  - It has the same `~/...` layout, but its `~/Documents` and `~/r2` may be older.
  - Use `wsl -d Ubuntu` and a checkout inside WSL for Cloudflare deploys or to reproduce graphene's Linux environment.
- Name the sources you couldn't reach. Unreachable is not the same as absent.
- **Paths:**
  - Prefer `"$HOME/..."` over `~` which works on bash AND PowerShell. Desktop Commander's file tools accept `~/...` on both machines.
  - Windows programs can't open Cygwin `/home/...` paths; pass native Windows paths.
- **Sync:**
  - `~/Dropbox` syncs live.
  - `~/code` holds independent git checkouts. Check branch and status; push and fetch.
  - `~/Documents` is copied ~hourly from graphene to `C:\Documents` by `~/code/scripts/services/sync-plutonium.sh` (updates, no deletions).
  - Graphene's agent history is copied to `C:\graphene`; Plutonium's native agent sessions, browser state and `~/r2` remain separate.

# Starting points

- `~/code/skills/README.md`: skill index.
- `~/code/skills/AGENTS.md`: for coding, shell, or filesystem-modification tasks.
- **Personal context:** `~/Documents/data/memory/MEMORY.md`. Start with the current request and conversation. If they supply what you need, answer directly. For a missing past choice or preference, read the memory header and search by subject or tag. For a specific thread, time period, or current state, verify in the original thread or source. Use approved notes with the right scope and date. Check mirror freshness on Plutonium and leave `review.md` for the weekly review.
- **Unclear or cross-source:** `uv run "$HOME/code/scripts/context.py" search '…'`, if `~/Documents/data/context/context.sqlite` exists.
  - Other subcommands: `entity`, `recent`, `open-loops`, `thread`, `style`, `assets`.
  - Hits are candidates, so deep-read the `~/...` locator.
  - `status` shows each source's latest item. The index can be fresh while a source is weeks old.
- **Code, projects:** `~/code/README.md` (repo index; if absent, list `~/code`), then the repo's `README.md` and `AGENTS.md`.
- **Blog, talks, demos, evals, data stories:**
  - `~/code/blog/description.md` (one line per post)
  - `~/code/talks/README.md`
  - `~/code/llmdemos/config.json`
  - `~/code/datastories/config.json`
  - `~/code/llmevals/README.md`
  - `~/code/til/README.md`
- **Notes, people, meetings, tasks:** `~/Dropbox/notes/`, especially `about/<person>.md`, `transcripts/` (date-named), `weekly-tasks.md` and `daily-*.md`.
- **Mail, chat, calendar, Drive:**
  - Live: `gws`. The default account is s.anand@straive.com (`~/.config/gws`).
  - For root.node@gmail.com or anand@study.iitm.ac.in, set `GOOGLE_WORKSPACE_CLI_CONFIG_DIR` to `~/.config/gws-<account>`.
  - History: `~/Documents/data/<account>/` covers mail, chat and calendar. For Drive, use `gws`.
  - Older mail: `~/Documents/Mail/` (its README explains the index).
- **WhatsApp, browsing, LinkedIn:** `~/Documents/data/` for archives; `~/code/scripts/README.md` for current builders/query CLIs.
- **Twitter/X posts:** `uvx --from twitter-cli twitter -c tweet '<URL or ID>' --json`. On Plutonium: `source ~/.twitter-auth` and `export PYTHONUTF8=1` first.
- **ChatGPT and Claude conversations:** `~/Documents/chatgpt/`, `~/Documents/claude/`.
- **Coding-agent sessions:** `agentlog.py codex ls --limit 20` (or `claude` / `copilot`), on each machine, from $HOME/code/scripts/.
  - On Plutonium, use `agentlog.py codex ls --root C:/graphene/.codex --limit 20` for graphene's copied history (similarly `claude` / `.claude` and `copilot` / `.copilot`).
- **Daily activity:** `~/Documents/activities/`.
- **Large files, media:** `~/r2/{files,media,private}/`.
- **Setup, personal CLIs:** `~/code/scripts/README.md`, `~/code/scripts/setup/{linux,windows}.md`, `~/Dropbox/scripts/`.
- **Laptop infra:** ``~/code/infra/` (graphene crashes, disk space, network, etc.)
- **Experiments & research:** `~/code/{research,private-research}/`

# Workflows

- Transcribe meeting recordings on graphene
  - Convert video to speech-quality Opus using the `opus` function in `~/code/scripts/setup.fish`. Save in `~/Documents/calls/` as `YYYY-MM-DD Meeting Title.opus`.
  - Transcribe via `~/code/scripts/call` into `~/Dropbox/notes/transcripts/*.md`. If speaker-labeled captions exist (e.g. embedded subtitles), use `## Meeting transcript context` in `~/code/blog/pages/prompts/fragments.md` to generate speaker context for `call --prompt` - along with attendee names, meeting notes, ...
  - Reuse existing files. Verify completion.
