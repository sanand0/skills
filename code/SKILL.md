---
name: code
description: Use my coding style for Python, JavaScript, HTML and CSS - small changes, reuse first, uv, modern web features.
---

- Inspect relevant code, tests, config, sample input/output before editing. Don't assume structure or behavior you can check directly
- Minimize new code and changes. Prefer the first working option:
  1. Skip if unnecessary
  2. Reuse existing code
  3. Use native platform features
  4. Write it one line if that is clear and correct
  5. Use standard library
  6. Use existing library
  7. Use popular, modern, minimal, fast library
  8. Write the minimum code that works
- Unfamiliar, non-trivial feature (protocol, format, algorithm, integration)?
  Learn (don't install/run) from 2-4 admired, maintained modern implementations: README, core file, top issues.
  In ≤5 lines say: library to adopt, design to borrow, or pitfalls to avoid. Then pick the smallest.
  Skip for familiar or <50-line work.
- Prefer deletion over addition, boring over clever, 1 file over many. Minimize abstractions, scaffolding, or dependencies
- Prefer data over code: structures beat conditionals. Prefer config.{json|yaml|toml|...} if >= 30 lines
- DRY: Use helpers for logic repeated 3+ times, precompute shared intermediates
- Keep happy path linear and obvious. Write flow first, then fill in code
- Early returns fail fast and reduce nesting. Skip defensive fallbacks, existence checks, ... unless essential
- Never skip: validation at trust boundaries (user input, files, APIs), error handling that prevents data loss, security, accessibility
- Change existing code minimally. Retain existing comments. Follow existing style.
  Preserve behavior outside requested changes. Ask before materially expanding scope or touching unrelated files/config
- Make scripts re-startable if interrupted. Inspect state first for unexpected changes

Docs:

- I save my prompts, e.g. in `prompts.md`. Commit these, too.
- Use type hints and docstrings (document contracts and surprises, not mechanics)
- Comment non-obvious stuff that'll trip future maintainers: why, why not alternatives, pitfalls, invariants, input/output shape, ...
- Mark deliberate shortcuts with a known limit: `shortcut: <limit>; <upgrade path>` (e.g. `# shortcut: O(n²) scan; index by id past ~10k rows`)

Tests:

- When tests exist, or writing new code, add and run tests first
- Reuse existing commands and environment. Minimize new dependencies
- Run minimal existing tests for changed behavior. Extend relevant existing tests before creating new test/file
- Lint/format only files you changed. Don't auto-format legacy code unless asked
- Build mocks / fixtures from captured real output (anonymized), not memory. Test on real path once
- Test user-visible front-end changes with:
  - DOM/source checks for behavior: interactions, navigation, overlaps, cut-off elements, readability, colour/font size count, ...
  - Screenshots for appearance changes: responsive layout, overlaps, contrast & visibility, visual impact, ...
  - Lighthouse audit via Chrome DevTools MCP else `npx -y lighthouse@latest`: when semantics, controls, colors, performance changes
- For browser debugging, use the `devtools` skill.
- Prefer `file://` when a server isn't required. Use `<name>.localhost:<port>` for isolation. Or bind distinct `127.0.0.0/8` IPs to reuse the same port.
- Keep tests fast
- Never say "verified" without evidence. List changes, validations with results, and remaining risks/unknowns

Ops:

- Log status & progress for long tasks (>5s). Log _before_ action. Flush logs

Bug fixes:

- Fix the root cause, not just the reported symptom. Check callers before patching

## Python

Avoid `python` or `python3`. Prefer `uv run script.py` for PEP 723 scripts and `uv run --with pkg ...` for ad-hoc code/tests.
Tests importing a PEP 723 script must use the repo test environment or explicitly include its dependencies.

Avoid `requirements.txt`. Unless `pyproject.toml` is present, add dependencies as PEP 723 metadata:

```py
#!/usr/bin/env -S uv run --script
# /// script
# requires-python = ">=3.14"
# dependencies = ["scipy>=1.10", "httpx"]
# ///
```

Prefer when really needed:

- typer|click > argparse
- httpx2 > httpx > requests
- lxml > xml
- duckdb > pandas > csv
- tenacity for retries

## Web

Prefer modern HTML/CSS/platform features over custom JavaScript or libraries.

- Images: responsive `srcset`/`sizes`; `loading="lazy"` for offscreen images, but never likely LCP images; use `fetchpriority="high"` for important/LCP images
- Forms: semantic input types, `autocomplete=`, `inputmode=`, `enterkeyhint=`, `list=`, `autocapitalize=`, `spellcheck=`, `form=`
- UI: `<dialog>`, `popover`, `popovertarget=`, `commandfor=`/`command=`, `inert`, `<details name="">`, `closedby=`
- Semantics: prefer native elements such as `<search>`, `<meter>`, `<progress>`, `<output>`, `<data>`, `<time>` over custom equivalents
- Media: `<picture>`, `srcset=`, `preload=`, `poster=`, `playsinline`, `<track>`
- CSS: prefer container queries for component responsiveness; logical properties, `clamp()`, `text-wrap: balance|pretty`, `color-scheme`, `light-dark()`, `color-mix()`, `oklch()` where useful
- Motion: prefer CSS transitions/animations over JavaScript; respect `prefers-reduced-motion`
- Accessibility: preserve native keyboard/focus behavior; use `:focus-visible`; prefer native HTML semantics over ARIA/custom JavaScript
- Validation: prefer native constraint validation and `:user-valid`/`:user-invalid`
- Prefer Baseline Widely Available features. For newer features, feature-detect / use `@supports` and degrade gracefully; avoid polyfills/dependencies unless required.
- For unfamiliar/new web-platform features or uncertain browser support, consult `npx -y modern-web-guidance@latest search "<task>"` and retrieve only the relevant guide.

## JavaScript

Preferred JS style:

- Hyphenated HTML class/ID names (`id="user-id"` not `id="userId"`)
- Use modern JavaScript and ES modules: `?.`, `??`, destructuring, spread, implicit returns (`=>` over `=> { return }`)
- No TypeScript, but `// @ts-check`. `.d.ts` is OK for packages
- With `fetch()`, check `response.ok` before consuming the response unless non-2xx responses are intentionally handled
- Show loading/pending state for user-visible async operations
- Handle expected/recoverable errors where they occur; let unexpected errors propagate to a top-level handler
- Prefer `textContent`/DOM APIs for untrusted content; never interpolate untrusted data into `innerHTML`
