---
name: anand-laptops
description: Find Anand's own files, notes, past ChatGPT/Claude chats, coding-agent sessions, mail/WhatsApp archives and project data on graphene and Plutonium. Use whenever an answer depends on his past work, people, TDS or setup, and before using LocalMCP2, Plutonium or Remote Desktop Commander.
---

# Machines

- **Pick the machine that owns the state** unless explicit told.
  - Personal archives: graphene. Exception: older mail (`~/Documents/Mail/`) is only on Plutonium.
  - Plutonium's Windows/WSL setup, browser, native agent sessions, uncommitted work: Plutonium.
  - Graphene offline: Plutonium's mirrors (see Sync). Cross-machine questions: both.
- **Connect via** the first that works: @LocalMCP2 > @Plutonium > @Remote Desktop Commander (graphene > Plutonium).
  - @LocalMCP2: graphene, in Docker with only important folders mounted, some read-only.
  - @Plutonium: Windows, in Git Bash, as administrator with full access. It reads graphene's mirrors, but edits there to `~/Documents`, `~/r2` or `~/Music` never reach graphene. `~/Documents/Mail` is Plutonium's own.
- Name the sources you couldn't reach. Unreachable is not the same as absent.
- **Paths:**
  - Prefer `"$HOME/..."` over `~` which works on bash AND PowerShell. Desktop Commander's file tools accept `~/...` on both machines.
  - Windows programs can't open Cygwin `/home/...` paths; pass native Windows paths.
- **Sync:** graphene → Plutonium hourly, update-only (no deletes), via `~/code/scripts/services/sync-plutonium.sh`. Check file dates.
  - `~/Dropbox` syncs live.
  - `~/code`, git push and fetch. Check branch and status.
  - `~/Documents/straive`: one drivegit repo; `drivegit status/add/commit/sync` from anywhere; respect .gitignore and publish only approved results.
  - `~/Documents` (except `Mail/`), `~/r2`, `~/Music` -> `C:\` and linked from `~`
  - Graphene agent history → `C:\graphene\{.codex,.claude,.copilot}`. Plutonium's native agent sessions, browser state and `~/r2` remain separate.
  - TDS data → same paths under `~/code`: `exam/dumps`, `exam/.private`, `tds-network-games/.private`

# Starting points

Search, don't construct filenames: exports rewrite titles (`|`→`_`, `-`→space: `TDS _ Sept 2026`, `TDS 2026 09 GA4`). Search `chatgpt/`, `claude/` and `gemini/`. People can have several WhatsApp archives (incl. `whatsapp-biz/`). If names fail, grep contents before saying "not found".

- `~/code/skills/README.md`: skill index.
- `~/code/skills/AGENTS.md`: for coding, shell, or filesystem-modification tasks.
- **Personal context:** `~/Documents/data/memory/MEMORY.md`. Start with the current request and conversation. If they supply what you need, answer directly. For a missing past choice or preference, read the memory header and search by subject or tag. For a specific thread, time period, or current state, verify in the original thread or source. Use approved notes with the right scope and date. Check mirror freshness on Plutonium and leave `review.md` for the weekly review.
- **Unclear or cross-source:** `uv run "$HOME/code/scripts/context.py" search '…'`, if `~/Documents/data/context/context.sqlite` exists.
  - Other subcommands: `entity`, `recent`, `open-loops`, `thread`, `style`, `assets`. Use `status` to discover sources and `--source` to narrow searches.
  - Hits are candidates, so deep-read the `~/...` locator.
  - `status` shows each source's latest item. The index can be fresh while a source is weeks old.
  - Not indexed: agent replies (only my prompts are, as `weekly`), Drive, most repo contents, browsing. Empty result ≠ absent.
- **Code, projects:** `~/code/README.md` (repo index; if absent, list `~/code`), then the repo's `README.md` and `AGENTS.md`.
- **Blog, talks, demos, evals, data stories:**
  - `~/Dropbox/notes/demos.md`: curated examples of my demos, experiments, stories.
  - `~/code/blog/description.md` (one line per post)
  - `~/code/talks/README.md`
  - `~/code/innovation-team/` (private): what the Innovation Team built and said since Oct 2026. Skim `~/r2/private/innovation-team/llms.txt`, then open `demos/<name>.md` (link, status, limits, who built it) or `meetings/*.yaml`.
  - `~/code/aibuilders/notes/` (private): ideas from the AI Builders calls, with speaker and video time.
  - Straive Solutions catalogue: needs a login, no local copy. See "Source catalogue" in `~/Dropbox/notes/demos.md`.
  - `~/code/llmdemos/config.json`: older public demos, up to Nov 2026.
  - `~/code/datastories/config.json`
  - `~/code/llmevals/README.md`
  - `~/code/til/README.md`
- **Notes, people, meetings, tasks:** `~/Dropbox/notes/`, especially recently updated files:
  `@todo.md`
  `about/<person>.md`
  `transcripts/` (date-named)
  `weekly-tasks.md`
  `daily-*.md`
- **Mail, chat, calendar, Drive:**
  - Live: `gws`. The default account is s.anand@straive.com (`~/.config/gws`).
  - For root.node@gmail.com or anand@study.iitm.ac.in, set `GOOGLE_WORKSPACE_CLI_CONFIG_DIR` to `~/.config/gws-<account>`.
  - History: `~/Documents/data/<account>/` covers mail, chat and calendar. For Drive, use `gws`.
  - Older mail (2004-2025): `~/Documents/Mail/` on Plutonium only (its README explains the index). Personal Gmail from before 2018 is only here, not in live Gmail. Offsite copy: `hetzner:/home/Mail/`.
- **Personal and financial details:** `~/Dropbox/Anand/`
- **ChatGPT, Claude and Gemini conversations:** `~/Documents/chatgpt/`, `~/Documents/claude/`, `~/Documents/gemini/`.
- **WhatsApp, browsing, LinkedIn, phone, extension data:** `~/Documents/data/` for archives (see README.md; phone pictures from before 2026 are in `whatsapp/phone-media/`); `~/code/scripts/README.md` for current builders/query CLIs.
- **Twitter/X posts:** `uvx --from twitter-cli twitter -c tweet '<URL or ID>' --json`. On Plutonium bash: `source ~/.twitter-auth` and `export PYTHONUTF8=1` first.
- **Coding-agent sessions:** `uv run "$HOME/code/scripts/agentlog.py" codex ls --search 'WORD' --since YYYY-MM-DD` (or `claude` / `copilot`); then open one session (`--help`). On Plutonium also search `--root C:/graphene/.codex` (`.claude`, `.copilot`).
- **IITM TDS:** course `~/code/tools-in-data-science-public/`; questions/results `~/code/exam/` (+ `dumps/`); games/submissions `~/code/tds-network-games/` (+ `.private/`); feedback in WhatsApp TDS groups, IITM mail/chat, transcripts, `~/code/discourse-scraper/`.
- **Daily activity:** `~/Documents/activities/`.
- **One week at a glance:** `~/Documents/data/weekly/<Sunday>/`. `ledger.jsonl` has calls, mail and chats; `artifacts.jsonl` has commits, agent prompts and TILs.
- **Large files, media:** `~/r2/{files,media,private}/`.
- **Setup, personal CLIs:** `~/code/scripts/README.md`, `~/code/scripts/setup/{linux,windows}.md`, `~/Dropbox/scripts/`.
- **Laptop infra:** `~/code/infra/` (graphene crashes, disk space, network, etc.)
- **LLM API calls and experiments:** `~/code/skills/llm/SKILL.md`: model discovery, API keys and graphene's CLIProxyAPI gateway.
- **Experiments & research:** `~/code/{research,private-research}/`

# Workflows

- Transcribe meeting recordings on graphene
  - Convert video to speech-quality Opus using the `opus` function in `~/code/scripts/setup.fish`. Save in `~/Documents/calls/` as `YYYY-MM-DD Meeting Title.opus`.
  - Transcribe via `~/code/scripts/call` into `~/Dropbox/notes/transcripts/*.md`. If speaker-labeled captions exist (e.g. embedded subtitles), use `## Meeting transcript context` in `~/code/blog/pages/prompts/fragments.md` to generate speaker context for `call --prompt` - along with attendee names, meeting notes, ...
  - Reuse existing files. Verify completion.
