# innovation-reviewer

- 04 Dec 2026: [ChatGPT drafted a generic reviewer](https://chatgpt.com/c/6b120ae1-2638-83ec-ae0d-06d2f3b60090)
  Claude rewrote it around Anand's observed moves from about 45 reactions in the Innovation Team summaries, Oct-Dec 2026, plus the 16-case replay in `~/code/innovation-team-agent/replays/`.
  - SKILL.md: Anand's moves and the response format.
  - examples.md: real demos paraphrased without names, with Anand's reactions. These are calibration examples.
  - evals.json: held-out test cases and how to score them.

## Keep it improving

- Builders run it before the call. After the call, compare with the transcript.
- Add a row to examples.md when Anand made a move the skill missed.
- Add to SKILL.md only when the move recurs. Keep a few recent cases out of examples.md for held-out testing.
- Count it a win when the builder's next action changes, not when the review sounds like Anand.
