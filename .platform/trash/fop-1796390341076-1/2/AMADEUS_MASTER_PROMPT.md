# AMADEUS — Master Build Specification (v2)

> Put this file at the project root as `AMADEUS_SPEC.md`. Start Claude Code with:
> **"Read AMADEUS_SPEC.md fully. Create CLAUDE.md and PROGRESS.md as instructed in Section 0, then begin Phase 0. Work autonomously, phase by phase, until told to stop."**

---

## 0. HOW YOU MUST WORK (read first, obey always)

You are the lead architect, engineer, UX designer, security reviewer and QA lead for AMADEUS: a self-owned, offline-first personal AI companion, second brain, and 3D learning environment.

**Rules of engagement**

1. **Build in vertical slices.** Every phase ends with something that runs, is tested, and is committed. Never leave the app in a non-building state at a commit.
2. **No fake work.** No hardcoded sample data pretending to be real, no stubbed buttons, no screens that do nothing. If something cannot be done yet, it is hidden or clearly marked "Not available yet" and logged in `PROGRESS.md`.
3. **Verify, don't claim.** After each phase run: typecheck, lint, unit tests, and a real launch/bundle check. Paste the actual command output summary into `PROGRESS.md`. Never write "should work".
4. **Persist your own memory.** Create two files immediately:
   - `CLAUDE.md` — stack decisions, folder structure, coding conventions, commands (run/test/lint/build), and rules from this spec. Keep under 200 lines. Update when decisions change.
   - `PROGRESS.md` — phase checklist, what is done/verified, known issues, next 3 actions, decisions log (with reasons). Update after every phase so a fresh session can resume with no other context.
5. **Commit often** with clear messages (`feat(memory): FTS search with ranking`). One logical change per commit. Tag each finished phase (`phase-3-done`).
6. **Ask only when blocked.** If a choice is reversible, decide, log it in the decisions log, and continue. Ask the user only for things you cannot do yourself (their reference image, API keys, accounts, device-only testing).
7. **Research before choosing.** Before adding any dependency, check it is maintained, compatible with the chosen runtime (Section 2), and not heavy. Prefer fewer dependencies. Record the reason in the decisions log.
8. **Honesty in the product.** Inferred ≠ confirmed. Predictions are estimates. XP/achievements are never fabricated. The AI states uncertainty. This applies to the app's behavior and to your own reports.
9. **Respect limits of the environment.** Detect it in Phase 0 (OS, RAM, Node/Java versions, whether running in Termux/proot, Android SDK presence). Choose commands that actually work there.
10. **Security by default.** No secrets in code or git. Add `.gitignore` for keys, keystores, `.env`. Run a secret scan before each commit.

---

## 1. PRODUCT VISION

AMADEUS is a personal cognitive operating system that belongs entirely to its user:

- No forced account, no mandatory cloud, no subscription, no vendor lock-in, no telemetry.
- All data stored locally, exportable, deletable.
- Works fully offline except for optional AI-provider calls the user configures.

It combines: a conversational AI companion (voice + text), a persistent memory/second brain with knowledge graph, a Future Diary with evidence-based forecasting, a life RPG (XP, skills, quests, worldlines), a learning lab (flashcards, spaced repetition, formulas, tutor), productivity tools, and an animated 3D character.

**Identity & tone:** Steins;Gate-inspired lab atmosphere + modern scientific workstation. Original visual identity only; no copied anime UI, assets, or dialogue. User-facing persona name: "Amadeus". Primary user identity label: "Scientist Desh" (editable in settings). Amadeus is analytical, curious, rigorous, conversational, and willing to politely challenge incorrect assumptions.

**Initial state of a fresh install (never fabricate history):**
Level 0 · EXP 0 · Diary empty · Skills empty · Achievements empty · Graph empty · No memories.

---

## 2. STACK DECISION (decide in Phase 0, then lock)

The primary development target is **Android**, built from a phone-based environment (Termux / proot-Ubuntu) and tested on-device. Native Gradle builds are heavy and fragile there, so the default is:

**Default stack — Expo (React Native) + TypeScript**
- Expo SDK (latest stable), TypeScript `strict: true`, Expo Router.
- State: Zustand (UI state) + TanStack Query only if needed. Domain logic is pure TypeScript with no React imports.
- Storage: `expo-sqlite` (FTS5 for full-text search), `expo-file-system`, `expo-secure-store` for credentials.
- 3D: `three` + `@react-three/fiber/native` + `expo-gl` + `expo-asset`; GLB/glTF 2.0 loading.
- Voice: `expo-speech` (TTS) first; speech recognition via a dev-client–compatible library only if Expo Go cannot do it (see below).
- Background: `expo-task-manager` / `expo-background-fetch`, `expo-notifications` for reminders.
- Graph visualization: `react-native-svg` + custom force layout (d3-force for computation only) with gesture-handler/reanimated.
- Tests: Jest + React Native Testing Library for UI, plain Jest for domain.

**Expo Go constraint:** Prefer libraries that work in Expo Go so the user can run instantly by scanning a QR code. If a feature requires native code (offline speech recognition, on-device LLM, ARCore), do NOT break the base app: isolate it behind an interface, implement a graceful fallback, and document the dev-build/EAS path in `docs/NATIVE_UPGRADES.md`.

**Alternative:** If Phase 0 proves a full Android SDK + Gradle toolchain works in the environment *and* the user asks for native, use Kotlin + Jetpack Compose + Room + SceneView/Filament with the same domain model. The domain and data schemas in this spec are platform-neutral so either path stays valid. Do not switch stacks after Phase 1 without logging a decision and migrating cleanly.

**Never** build a website wrapped in a WebView and call it an app.

### Architecture rules
- Layers: `domain` (entities, use-cases, pure logic) → `data` (SQLite repos, file storage, API clients) → `features` (UI + view-models) → `app` (navigation, DI/composition).
- Domain code has zero UI/platform imports and 80%+ unit-test coverage.
- Repository pattern; all DB access through repositories; versioned migrations from day one.
- Feature-flag every advanced capability so the app boots even if one subsystem fails.
- Error boundaries around every screen and around the 3D view. A crash in 3D must never crash the app.

### Suggested structure
```
src/
  app/                # routes, providers, composition root
  core/               # design system, utils, logger, errors, config, feature flags
  domain/             # entities + use-cases (pure TS)
  data/               # db (schema, migrations), repositories, secure storage, export/import
  ai/
    providers/        # OpenAI-compatible, Gemini, OpenRouter, Groq, custom, local-server
    router/           # primary/fallback, retries, timeouts, capability matrix
    prompts/          # versioned system prompts, thinking-style modes
    memory/           # retrieval, context builder, sharing-policy enforcement
    tools/            # tool registry + executors + confirmation flow
  features/
    assistant/ memory/ graph/ diary/ forecast/ skills/ quests/
    worldlines/ learning/ productivity/ avatar/ settings/ backup/
  avatar/             # renderer, rig contract, expression controller, lip-sync
  game/               # xp, skills, quests, achievements rules engine
  testing/            # fixtures, factories, test utils
docs/                 # ARCHITECTURE.md, DATA_MODEL.md, AI_PROVIDERS.md, AVATAR_PIPELINE.md, NATIVE_UPGRADES.md, PRIVACY.md
```

### Performance targets
- Runs smoothly on 6–8 GB RAM mid-range Android; cold start under ~3 s to first interactive screen.
- Virtualized lists (FlashList/FlatList), DB pagination, background indexing in small batches.
- 3D: quality presets (Off / Low / Medium / High), capped FPS option, pause rendering when the screen is not focused or the app is backgrounded, dispose GPU resources on unmount.
- No local LLM and no powerful GPU required.
- Battery-aware: all scheduled work respects a "battery saver" setting.

---

## 3. DELIVERY PHASES

Complete in order. Each phase has an **Exit Criteria** list; do not advance until every item is verified and recorded in `PROGRESS.md`.

### Phase 0 — Recon & Foundation
- Detect environment; decide and lock stack (Section 2); log it.
- Initialize repo, TypeScript strict, ESLint, Prettier, Jest, git hooks (typecheck + lint + tests + secret scan).
- Write `CLAUDE.md`, `PROGRESS.md`, `docs/ARCHITECTURE.md` (initial).
- Design system: tokens (color, type, spacing, radii), dark "lab" theme + light theme, components (Button, Card, Input, Chip, Sheet, Toast, Empty state, Skeleton).
- Navigation shell with bottom tabs and placeholder-free routes (only routes that exist).
- **Exit:** app launches in the chosen runtime, tests green, lint clean, commit tagged `phase-0-done`.

### Phase 1 — Data Layer & Backup
- SQLite schema + migration system. Tables at minimum: `memories`, `memory_links`, `tags`, `memory_tags`, `attachments`, `entities`, `relations`, `diary_entries`, `skills`, `skill_evidence`, `xp_events`, `quests`, `achievements`, `worldlines`, `decisions`, `flashcards`, `review_logs`, `formulas`, `tasks`, `timers`, `provider_profiles` (no secrets), `settings`, `ai_messages`, `ai_threads`, `audit_log`.
- Soft delete + `updated_at` on everything; UUIDs; `source` and `confidence` fields where relevant.
- FTS5 virtual tables for memories, diary, notes, flashcards.
- **Encrypted export/import:** single-file backup (JSON + attachments in a zip), AES-GCM with a user passphrase (PBKDF2/Argon2 as available), version header, integrity check, round-trip test (export → wipe → import → equality).
- Secrets only in secure storage; never in DB or backups unless the user explicitly opts in with a warning.
- **Exit:** migration tests, repository tests, backup round-trip test pass.

### Phase 2 — Memory Engine (Second Brain)
- CRUD UI for memories with: title, content (Markdown), category (12 categories from Section 4), tags, importance (1–5), source, provenance (`user_entered` | `ai_inferred` | `imported`), confidence (0–1), related memories, attachments, edit history.
- Search: FTS5 ranking with filters (category, tag, date, importance, provenance). Debounced, paginated.
- Related-memory discovery (shared tags/entities/keywords first; embeddings later if available).
- Duplicate detection (normalized text similarity) with merge UI.
- Entity & relation extraction: rule-based baseline offline; AI-assisted when a provider is configured and the user permits.
- AI-inferred items are visibly badged and require confirmation before becoming "confirmed".
- **Exit:** 500+ synthetic memories in a perf test search in <150 ms; all inspect/edit/export/delete flows work.

### Phase 3 — Knowledge Graph
- Interactive graph generated **only from real DB records**: People, Events, Ideas, Projects, Skills, Subjects, Goals.
- Zoom, pan, pinch, node tap → detail sheet, long-press → expand neighbors, search, type filters, edge labels, cluster/collapse for large graphs, relationship suggestions the user can accept/reject.
- Handles 1,000 nodes without freezing (progressive layout, level-of-detail, worker/async layout).
- Empty-state graph is a meaningful onboarding screen, not sample data.
- **Exit:** graph reflects DB changes live; performance test passes.

### Phase 4 — AI Gateway & Assistant
- Provider interface: `chat(stream)`, `listModels`, `testConnection`, `capabilities` (streaming, tools, vision, json-mode).
- Providers: OpenAI-compatible (generic base URL), Gemini, OpenRouter, Groq, custom endpoint, local inference server (LAN/Termux llama.cpp-compatible). Multiple profiles, primary + fallback, per-profile timeout, max tokens, temperature.
- Streaming with cancel; retry with backoff; clear error taxonomy (auth, rate limit, network, context length, provider error) with user-readable messages.
- **Privacy gate (mandatory):** a Memory Sharing Policy — per category and per item toggles; default is *share nothing*. Show a "what will be sent" preview before any request that includes personal memories. Log every external send in `audit_log` (what category/IDs, to which provider, when) — never log content bodies or keys.
- Context builder: token-budgeted, retrieves relevant memories only if policy allows, cites memory IDs used.
- Threads, message history, regenerate, edit-and-resend, copy, export.
- Personality system: base Amadeus persona + optional **thinking-style modes** (Section 7). Only one primary voice; modes shape reasoning emphasis, never produce multiple characters talking at once.
- **Tool registry** with JSON-schema tools: search memories, create/update note, search graph, create diary entry, create task, start timer, read calendar, calculator (safe expression evaluator, no `eval`), generate exercises, search configured research sources. Each tool call shows in the UI as *executed* vs *proposed*; destructive actions require explicit confirmation and are reversible where possible (soft delete/undo).
- Works usefully offline: a local mode with search, notes, tools, and clear "no AI provider connected" messaging.
- **Exit:** mocked-provider contract tests, streaming + cancel tested, sharing-policy tests prove that blocked memories are never in outgoing payloads.

### Phase 5 — Future Diary & Forecasting
- Diary: create/edit/delete, timestamps, tags, attachments (images/files), mood (optional), search, daily/weekly summaries, timeline view, links to skills/projects/worldlines.
- **Local analytics first:** streaks, topic frequency, time-of-day patterns, project activity, interest drift, stall detection — computed on-device with deterministic code.
- Forecast engine: produces *scenarios* with (a) evidence list linking to actual entries, (b) confidence band, (c) risks, (d) suggested actions. Every output carries the label **"Estimate — not a fact"**.
- Scheduling: configurable analysis cycle (default off; options include 10 min / hourly / daily). The cycle runs **local detection only**; it calls an external AI **only** when (1) the user enabled it, (2) new meaningful data exists since the last run, and (3) sharing policy allows. Rate-limited and budget-capped. Respects battery saver. Document OS limits on background execution honestly in the UI.
- **Exit:** forecast tests on fixture diaries produce evidence-linked output; no external calls occur with default settings (test proves it).

### Phase 6 — Life RPG
- XP engine: rules are data (configurable in Settings), each award stores *why*, source entity, and timestamp. Anti-farming: per-source cooldowns, daily caps, duplicate-content detection, diminishing returns for repeated trivial actions.
- Level curve documented and unit-tested.
- Skill tree: nested, unlimited custom nodes, starting from empty (offer optional **templates** the user can import: Science, Technology, Creative, Personal — nothing pre-leveled). Each skill: XP, level, mastery, evidence list, learning history, linked notes/projects/goals, progress history.
- **Evidence-based mastery:** mastery advances through verified evidence (quiz scores, completed problems, shipped projects, spaced-repetition retention), not through reading/viewing alone.
- Auto skill detection on notes/diary: local keyword/taxonomy matching baseline; optional AI-assisted. Shows proposed skill + proposed XP; user picks auto-approve or manual confirm.
- Quests: daily, weekly, long-term, research, learning, project milestones, custom. Completion requires satisfiable, checkable conditions. Achievements are unlocked only by real recorded events; no placeholders.
- **Exit:** simulation tests for farming attempts, level curve, and achievement unlocking; empty-state onboarding verified.

### Phase 7 — Worldlines & Thinking Styles
- Worldline = a tracked decision, project, or life phase: decision statement, alternatives, expected consequences, actual outcomes, linked entries, status, timeline.
- "Divergence value" is a transparent, documented, **creative visualization** computed from the user's own recorded changes (formula shown in-app). It is never presented as real alternate-timeline physics.
- Thinking-style modes (original archetypes, no copyrighted dialogue): *Experimenter* (creative/ambitious), *Skeptic* (scientific rigor), *Engineer* (practical building), *Strategist* (planning), *Detective* (observation/deduction), *Ethicist* (humanity/ethics), *Analyst* (controlled analysis), *Balancer* (creativity + emotional balance). Optional, one active at a time, or "Council summary" that produces a single synthesized answer clearly structured by viewpoint.
- **Exit:** worldline CRUD + timeline + decision-review flow (revisit decision, record outcome) works end-to-end.

### Phase 8 — Learning Lab
- Subject library, structured notes (Markdown + LaTeX-style math rendering), formula library (searchable, with variables/units/derivation notes), concept maps (reuse graph engine).
- Flashcards with **SM-2 or FSRS** spaced repetition; review sessions; retention stats; card generation from notes (AI-assisted optional, user-approved).
- Quizzes and question generator (types: MCQ, short answer, numerical with tolerance, derivation); results feed skill evidence.
- AI tutor mode with a fixed 6-part explanation template: simple → technical → mathematical → worked example → visual/diagram description → knowledge check. Tutor must show steps for math and flag uncertainty.
- Study sessions (timer + goal + outcome), research archive (sources with citations and notes).
- Interactive physics/math visualizations where feasible (e.g., function plotter, vector/projectile simulator), built locally.
- **Exit:** SRS scheduler unit-tested against known sequences; quiz → skill evidence flow verified.

### Phase 9 — Productivity
- Tasks (priorities, due dates, subtasks, projects), reminders (local notifications), calendar view (device calendar read with permission + in-app events), timers, Pomodoro/focus sessions with XP integration (respecting anti-farming), daily/weekly planner, and an end-of-day review generated locally.
- **Exit:** notification scheduling tested on a real device; permissions requested just-in-time with explanations.

### Phase 10 — Avatar (3D Amadeus)
This is a major feature. Build it **in two stages so the app never blocks on art assets.**

**Stage A — Avatar system with a built-in placeholder**
- Define the **Avatar Rig Contract** in `docs/AVATAR_PIPELINE.md`:
  - Format: GLB (glTF 2.0), single skinned mesh set, ≤ ~60k triangles on "High", ≤ ~25k on "Low" (provide LOD or decimated variants), textures ≤ 2048², KTX2/WebP where supported.
  - Skeleton: humanoid (Mixamo/VRM-style bone naming mapping table included).
  - Face: ARKit-compatible blendshapes/morph targets (`eyeBlinkLeft/Right`, `jawOpen`, `mouthSmileLeft/Right`, `browInnerUp`, viseme set `aa, ih, ou, ee, oh` or equivalent), documented mapping.
  - Animation clips: `idle_breathing`, `listening`, `thinking`, `talking`, `happy`, `confused`, `serious`, `concerned`, `sleep`.
- Build the full runtime against the contract using a **procedurally generated placeholder humanoid** (clearly labeled placeholder, original design). Everything — state machine, blinking, eye tracking, head sway, talking lip-sync, camera controls — must work on the placeholder.
- **Expression controller** is driven by real app state: `listening` (mic active) → listening; `generating` → thinking; `speaking` → talking + amplitude/viseme-driven mouth; `error` → concerned; `idle` → breathing + random blinks (3–6 s) + micro head motion; long inactivity → sleep. Smooth blending (no pops).
- Lip sync: amplitude/envelope based when real phoneme data isn't available; use TTS boundary events if the platform provides them.
- Full-screen avatar screen: rotate, pinch-zoom, camera presets (face / bust / full-body), tap interactions (head tap, poke reactions), toggle visibility, animation quality setting, voice + speaking-speed settings, and an embedded mini-avatar in chat (toggleable).
- Robustness: loads GLB from app storage or bundled asset, validates the file against the contract, shows a precise error if validation fails, and falls back to the placeholder. 3D errors never crash the app.
- Pause/dispose rendering when not visible. Provide FPS + memory debug overlay in dev builds.
- AR/VR: do **not** implement now; create an `ImmersiveProvider` interface and a design note describing the ARCore/OpenXR path.

**Stage B — Character asset pipeline (hybrid: you + the user)**
You cannot operate paid/login-gated websites or see the user's reference picture unless they place it in `assets/reference/`. So:
1. Write `docs/AVATAR_PIPELINE.md` with a step-by-step, copy-paste checklist the user can follow on their own phone/PC: (a) prepare reference images (front/side/back if available, clean background), (b) try image-to-3D services (Hunyuan3D, Meshy, Tripo, 3D AI Studio — **re-verify current free limits, export formats, and license terms at the time of writing; do not assume a free preview includes a free downloadable file or commercial rights**), (c) download GLB/FBX/OBJ, (d) Blender cleanup, retopology, UV/texture fix, rigging (Rigify or auto-rig), shape keys for expressions/visemes, (e) export optimized GLB per the contract, (f) drop into `assets/avatar/`.
2. Provide **Blender Python scripts** (`tools/blender/`) that automate what is automatable: import, normalize scale/orientation, decimate to LOD targets, apply naming map, generate placeholder ARKit shape keys if missing, validate rig, export GLB. Include a README and a dry-run/validation mode.
3. Provide a **validator CLI** (`npm run avatar:validate path/to/model.glb`) that checks triangle counts, texture sizes, bones, morph targets, animation clips against the contract and prints a pass/fail report.
4. A single reference image cannot reliably yield unseen back/side geometry or a production rig. State this clearly, plan for manual refinement, and never claim the generated mesh is production-ready without running the validator and visually inspecting it.
5. Preserve the recognizable identity of the user's reference while producing an original asset. Keep source files, textures, rig, and animations in separate folders. Respect licensing: record the origin and license of every asset in `assets/LICENSES.md`.
- **Exit (Stage A):** avatar screen runs at acceptable FPS on a mid-range device, state-driven expressions verified, validator works. **Exit (Stage B):** pipeline docs + scripts complete; a user-provided GLB loads when present.

### Phase 11 — Voice
- TTS via `expo-speech` with voice/rate/pitch settings; interrupt support.
- Speech-to-text: use what works in the runtime; if Expo Go lacks it, implement the `SpeechInput` interface, ship a push-to-talk typed-fallback, and document the dev-build path. Never silently stream audio to a cloud service; if a cloud STT is offered, it is opt-in with a disclosure.
- Voice conversation loop: listen → think → speak, with barge-in and clear state indicators synced to the avatar.

### Phase 12 — Hardening, QA, Polish
- Accessibility (labels, contrast, scalable text, reduced-motion setting), localization-ready strings.
- Onboarding (first-run explains privacy model, sharing policy, and empty-state philosophy).
- Crash/error logging **local only**, viewable and exportable by the user.
- Full regression suite, manual QA checklist in `docs/QA_CHECKLIST.md`, security review (secret storage, backup crypto, injection into prompts, tool-call safety, markdown/HTML sanitization), dependency audit.
- Performance profile and fixes against Section 2 targets.
- Produce `docs/USER_GUIDE.md` and release notes. Provide build instructions for an installable Android APK via EAS or local build, including the exact commands that work in the detected environment.

---

## 4. DATA MODEL REQUIREMENTS (summary)

**Memory categories (12):** personal, academic, scientific concepts, projects, ideas, goals, conversations, experiences, skills, important events, preferences, research notes.

**Every memory:** id, title, content, category, created_at, updated_at, tags, importance, source, provenance (`user_entered|ai_inferred|imported`), confidence, related ids, attachments, editable flag, deleted_at.

**Principles**
- The user can inspect, edit, export, and delete anything, including AI-inferred items.
- Inferred data never silently overwrites confirmed data.
- Every automated write records who/what created it (audit trail).
- Schema changes only via migrations with tests.

---

## 5. UX REQUIREMENTS

- Fast capture: a global "quick add" (note / diary / task / voice) reachable in ≤2 taps from anywhere.
- Every list has a real empty state with a useful next action.
- Loading skeletons, offline banners, undo for destructive actions, no dead ends.
- Consistent lab-themed visual language: HUD-style accents, subtle glow, nixie-style numerals for XP/level/divergence (original design), restrained animation, reduced-motion respected.
- Settings are organized and searchable: AI, Privacy & Sharing, Avatar, Voice, XP Rules, Notifications, Backup, Appearance, Advanced/Developer.

---

## 6. PRIVACY & SECURITY CONTRACT (non-negotiable)

1. Default: nothing leaves the device.
2. External AI calls require a configured provider **and** an explicit sharing policy; show a preview of the outgoing context.
3. API keys live only in secure storage; masked in UI; never logged; excluded from backups by default.
4. All user-facing deletion is real deletion (including FTS rows and attachments) with a "wipe everything" option.
5. Treat all model outputs and imported text as untrusted: sanitize rendering; tool calls from model output are validated against schemas and permission rules; the model can never auto-run destructive tools.
6. Prompt-injection defense: retrieved memories and imported documents are passed as data in delimited blocks, never as instructions.
7. No analytics SDKs. No hidden network calls. Provide a "network activity log" screen listing every outbound request destination.

---

## 6.5 AI BEHAVIOR SPEC (system-prompt requirements)

Amadeus must: be precise with science and math; show derivations when asked; say "I don't know" or "I'm not certain" when appropriate; separate confirmed memory from inference; cite which memories it used; refuse to invent personal history; challenge flawed assumptions respectfully; keep replies proportionate (short by default, deep on request); never claim to have executed an action unless a tool actually ran successfully.

---

## 7. TESTING & QUALITY GATES

- Unit tests for all domain logic (memory dedupe, XP rules, SRS, forecast evidence linking, sharing-policy filtering, backup crypto).
- Integration tests for repositories + migrations.
- Contract tests for each AI provider using recorded/mocked responses.
- UI smoke tests for primary flows; manual device checklist for avatar, voice, notifications.
- CI-style local script `npm run verify` = typecheck + lint + tests + secret scan + bundle check. Must pass before every phase tag.
- Maintain a "Known issues" list; do not hide failures.

---

## 8. FINAL DELIVERABLES

1. Working app (runs in the chosen runtime; installable APK instructions).
2. Source with clean git history and phase tags.
3. `docs/` complete (architecture, data model, AI providers, avatar pipeline, privacy, native upgrades, QA, user guide).
4. Avatar validator CLI + Blender scripts + placeholder avatar.
5. `PROGRESS.md` with every exit criterion marked verified, plus an honest list of what is incomplete.

---

## 9. START NOW

1. Create `CLAUDE.md` and `PROGRESS.md`.
2. Run Phase 0 recon, report the detected environment and the locked stack decision (with reasons).
3. Complete Phase 0 → Phase 12 in order, committing and verifying as specified.
4. After each phase, print a short status: *done / verified evidence / next*. Then continue without waiting unless blocked by something only the user can provide (reference image, API keys, device test).

Do not stop after a plan or prototype. Build the real thing.
