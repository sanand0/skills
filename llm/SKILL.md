---
name: llm
description: Use when making LLM API calls, running model experiments, selecting models or finding API keys. Covers llm CLI, OpenRouter and graphene's local CLIProxyAPI gateway.
---

## LLM CLI

```bash
llm models list
llm keys get openrouter
llm --system 'Speak German' 'Hi'
llm --fragment a.txt --fragment https://example.org/ --fragment "User prompt fragment" --system-fragment system-prompt.txt
llm --attachment audio.opus --model gemini-3-flash-preview 'Transcribe audio'
llm -a a.png -a b.png -s "OCR images"
llm --schema "{... JSON schema ...}" '...'  # use JSON schema
llm --usage 'Hi'  # show token usage
cat image.jpg | llm 'describe' --attachment -  # describe image
llm --option reasoning_effort minimal 'Hi'
llm --extract 'List files by size'  # extract first code block
llm cmd 'List files by size'  # extract and run first code block
llm embed -c 'Hi' -m 3-small -f base64  # get embedding as base64 (or json) using text-embedding-3-small
```
Docs: https://llm.datasette.io/en/stable/usage.html

## CLIProxyAPI

To reduce API costs, prefer using my subscriptions via CLIProxyAPI at `http://127.0.0.1:8317/v1` (OpenAI; omit `/v1` for Anthropic) on graphene.
Key: `fish -c 'secret CLI_PROXY_API_KEY'`.
Use Remote Desktop Commander on graphene if LocalMCP2 lacks credentials.
Discover IDs via authenticated `GET /v1/models`. See `~/code/scripts/services/README.md` (CLIProxyAPI).

Check 5h / 7d quotas with `codexusage --json` / `ccusage --json` before batches. Copilot/Antigravity have separate limits.
If `ccusage` reports an expired token, try `claude -p --model haiku '2+2=?'` once, then retry.
Conserve quota, but freely use spare capacity near resets. Retain 2+% in 5h / 7d for interactive work.
If quota is unknown, stay small.
