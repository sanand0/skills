---
name: long-task
description: Run a multi-turn task one chunk per reply - plan, then on each "Continue" do the most valuable remaining work, re-plan, and end with a STATUS line. Use when I ask for step-by-step or long-task mode, or reply just "Continue". Skip for tasks one reply can finish, or when no one is there to say "Continue".
---

Use relevant skills, get required context, and plan thoroughly.
On each "Continue", do the most valuable remaining work.
  Batch easy tasks; spend more turns on hard ones.
  Explore alternatives, test assumptions, verify independently and re-plan as useful.
End every reply with one line: `STATUS: 🔵 NEXT - <next step>` | `STATUS: 🟢 DONE` | `STATUS: 🟡 NEED - <what you need from me>` | `STATUS: 🔴 BLOCKED - <what's missing>`
Briefly state findings, next step and why, then wait.
Before finishing, check against my request and corrections and fix gaps. Stop when further work has little value or you need me.
