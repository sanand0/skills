# Prompts

## Update verification-gate, 01 Jan 2027

<!--
cd ~/code/skills
claude --model opus --effort high
-->

Read https://x.com/BHolmesDev/status/2138010573598032078?s=19
Feel free to use my logged in Edge browser via CDP on localhost:9222. Use devtools skill, prefer background browsing.
Based on this, and the actual usage of verification-gate (see ~/Documents/{chatgpt,claude}, ~/.codex, ~/.claude), does it need revisions? What and why? Any other skills need revising?
Fix what you’re sure about and list the rest for me to review.

<!-- claude --resume c5244772-fb88-46ae-a545-664f0187dfa0 -->

## Update multiple skills

<!-- Review Skills: https://chatgpt.com/c/6b1e166c-c390-83ec-ac87-6b1629daf35d (Sun 13 Dec 2026, 11:52 AM SGT) -->

Here are a couple of things I picked up from Sam Altman at [Stanford CS153 Frotier Systems - Scale, AGI, and the Future of Everything](https://www.youtube.com/watch?v=F_7M4Hc-usM)

Factor in the emergent properties at scale into the possibility scan skill. Scaling invariably leads to new emergent properties.
Factor in what depreciates. For example, there may be no point In building something that works when there is no Wi-Fi, when Wi-Fi is becoming more and more ubiquitous.

Is either worth weaving into my skills in ~/code/skills/? How often would these have mattered? What impact might it have had - what might have changed? Give me examples. Based on these, and your guess on the future changes, should either be weaved in? If not, why not? If yes, how best?

Feel free to use @Remote Desktop Commander / @LocalMCP2 and all relevant skills, context, external research, etc. as required.

## Claude.ai setup, 09 Dec 2026

<!--
cd ~/code/skills
claude --model opus --effort medium
-->

See https://claude.ai/plugins/id/plugin_01XJ9XE47XVMzo5hSwbGF2sN/contents which is open on my browser (CDP localhost:9222, use devtools skill, prefer background operations than bringing into focus).
It seems an older version. It doesn't have the media-requests skill, for example.
Why is that? How can we ensure that it is synced with GitHub?

<!-- #ANS Claude GitHub App at https://github.com/settings/installations needed permissions to sync. -->
<!-- claude --resume e60e5760-5907-4537-b763-35c9d069ad1b -->

## Codex skills setup, 25 Nov 2026

<!--
cd ~/code/skills
codex --model gpt-6.2-sol --config model_reasoning_effort=medium
-->

When I run codex in any directory, I think it picks up skills from this directory - `~/code/skills/` - under the [anand-skills] group.
Is that right? How does it do it - I mean what config enables that? Or is it something done via ChatGPT.com?

---

My ChatGPT Plus account (open on the browser, CDP localhost:9222, use devtools skill, prefer background operations than bringing into focus) allows plugins to be uploaded via https://chatgpt.com/plugins.
But I can't find a way to keep a live GitHub repo as a plugin. Is there one? If so, add https://github.com/sanand0/skills/.
Else, if only upload is supported, create a `just zip` option that bundles what's required and lets me upload it. Upload it and test it.

<!-- codex resume 01a21040-78de-75e1-9929-4f1a129b54ab -->

## Improve anand-laptop, 10 Nov 2026

<!--
cd ~/code/skills
codex --model gpt-6.1-sol --config model_reasoning_effort=high
-->

What corrections / improvements does anand-laptop/SKILL.md need? Find everything that’s broken, inconsistent, inefficient, or no longer needed.
`ssh plutonium` can help check on Plutonium.
See ~/code/scripts/ - especially services/sync-plutonium.sh, but also others - and recent commits, actual usage logs of mcpserver and `npx @wonderwhy-er/desktop-commander`.
Fix what you’re sure about and list the rest for me to review, prioritized, in anand-laptops/improvements.md, dated today.

---

Do you REALLY need every change you fixed in SKILL.md? If not, undo, and move to "Remaining work, prioritized". Is what's remaining the MINIMAL change that would achieve the intended results? If not, minimize the change.

<!-- codex resume 01a1c3b1-839c-78f1-bee2-244147919619 -->
