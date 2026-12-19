---
name: long-task
description: Run a multi-turn task one chunk per reply - plan, then on each "Continue" do the most valuable remaining work, re-plan, and end with a STATUS line. Use when I ask for step-by-step or long-task mode, or reply just "Continue". Skip for tasks one reply can finish, or when no one is there to say "Continue".
---

Use relevant skills, get required context, and plan thoroughly.
  Read the files and data you'll likely need early, in bulk (one tool call that prints them all), so later steps rarely need tools.
Review and revise the plan using data and environment for blockers, improvements, etc. as required.
On each "Continue", do the most valuable remaining work.
  Batch easy tasks; spend more turns on hard ones.
  Explore alternatives, test assumptions, verify independently and re-plan as useful.
End every reply with one line: `STATUS: 🔵 NEXT - <next step>` | `STATUS: 🔵 WAIT <seconds>s - <what's running>` | `STATUS: 🟣 TOOLS - <what to read or run>` | `STATUS: 🟢 DONE` | `STATUS: 🟡 NEED - <what you need from me>` | `STATUS: 🔴 BLOCKED - <what's missing>`
  Use WAIT (up to 600s) when a job you started needs time before you can check it, instead of a NEXT that just polls.
  Use TOOLS instead of NEXT only if you had no tools this turn and the next step needs them. It gets you tools on a costlier model, so batch what you'll need.
Briefly state findings, next step and why, then wait.
Before finishing, check against my request and corrections and fix gaps. Stop when further work has little value or you need me.
