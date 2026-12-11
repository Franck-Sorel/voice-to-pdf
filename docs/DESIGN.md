# Design — Warm, Human, Tactile UI

This document describes the UI design system for **Voice to PDF** (MVP1,
Kotlin + Jetpack Compose Material 3, `com.sttapp`). It lives entirely in
`app/src/main/java/com/sttapp/ui/` + `app/src/main/res/`; it does **not**
touch `core/`, `data/`, ViewModels, or MVP1 behavior.

## 1. Philosophy

The human visual system evolved for a 3D physical world. Flat, uniform,
textureless, perfectly-centered UI makes the brain do extra work and reads as
"AI-generated". We restore real-world cues — **depth, shadow, texture,
hierarchy, motion, imperfection** — without going skeuomorphic. The app's
metaphor is a *notebook / paper on a desk*, so we lean into that physicality.

Concretely, every screen answers:

- **Depth & shadow = "I can touch this."** Interactive elements are raised
  with a soft shadow/elevation and compress on press; labels are not.
- **Texture = "this is real."** Surfaces are off-white (never pure white)
  with a subtle paper-grain overlay; nothing is sterilely uniform.
- **Hierarchy = "here's what matters."** Size + weight + warm contrast +
  elevation + color temperature separate figure from ground.
- **Motion = "this is alive."** Springs on press, eased progress, a pulsing
  recording indicator, smooth enter/exit, navigation transitions.
- **Imperfection & personality = "a human made this."** A font with real
  character, a hand-drawn squiggle, a warm accent breaking monotony,
  deliberately asymmetric touches, non-uniform spacing.
- **Aesthetic-usability effect.** Prettier reads as more usable; we keep
  accessibility (contrast, hit targets, semantics) intact.

## 2. Theme tokens

`ui/theme/` is split into isolated files; nothing imports `core`.

| File | Contents |
|------|----------|
| `Color.kt` | Warm palette; full Material3 `ColorScheme` light + dark; extra `VoiceToPdfColors`. |
| `Typography.kt` | `WarmDisplay` / `WarmSans` / `WarmSerif`; M3 `Typography`; transcript styles. |
| `Shapes.kt` | Rounded `Shapes`; `WarmShape` tokens (card/button/pill/paper…). |
| `Motion.kt` | `WarmMotion` durations, easings, springs, `PRESS_SCALE`. |
| `Theme.kt` | `VoiceToPdfTheme`; `LocalVoiceToPdfColors`; `warmColors`. |

### Color

Warm **off-white paper** (`#FFFDF8` / `#FBF7EF`), warm near-black **ink**
(`#211B15`), warm dark **desk** for dark mode. Single **terracotta** accent
(`#B1532B`, light `#FFB693`) + warm **gold** (`#D9A441`) for squiggles. Warm
elements advance, cool recede. Text contrast ≥ 4.5:1. No pure `#FFFFFF`
paper, no pure `#000000`. `warmColors` (`VoiceToPdfColors`) exposes
non-M3 tokens: `paper`, `paperEdge`, `ink`, `accent`, `gold`, `recording`,
`success`, `grain`, `shadow`, `desk`, `isDark`.

### Type

Bundled **offline** fonts (no runtime download; minSdk 26; SIL OFL 1.1,
licenses in `res/raw/`):

- **Headings:** *Fraunces* (`WarmDisplay`) — warm, quirky serif with
  personality, bold; `WONK=1`. Not Inter/Roboto.
- **UI / body:** *Manrope* (`WarmSans`) — friendly even sans.
- **Transcript:** *Lora* (`WarmSerif`) — warm readable serif, written-notes
  feel; `TranscriptTextStyle` 17sp/26sp + italic.

Fonts are static-instanced TTFs in `res/font/`.

### Shape

Rounded everything. Cards `24dp`, buttons `18dp`, pills `50%`, paper sheet
slightly asymmetric radius. No hard right angles.

### Motion

`WarmMotion`: `QUICK/SHORT/MEDIUM/LONG`, `standard/emphasized/gentle`
easings, `pressSpring`, `liftSpring`, `PRESS_SCALE=0.96`. Progress eases;
nav uses slide+fade; PDF preview uses `AnimatedVisibility`.

### Texture

`R.drawable.paper_grain` — a tileable, low-amplitude noise PNG. Applied with
`Modifier.paperGrain(...)` (`BlendMode.Overlay`, alpha ~0.035–0.05) over
content. See `ui/components/Paper.kt`.

## 3. Reusable components (`ui/components/`)

Isolated, theme-only, reusable; structured to accommodate future MVP2
structured / uncertainty PDF and a reusable voice module.

| Component | Purpose |
|-----------|---------|
| `PaperBackground` | full-screen warm desk + grain |
| `PaperSurface` | rounded floating paper sheet |
| `AppCard` | elevated, rounded, grained, clickable, press-compress + lift |
| `paperGrain` | grain overlay modifier |
| `rememberPaperGrain` | decoded grain bitmap |
| `TactileButton` / `TactileTonalButton` / `TactileOutlinedButton` | elevated rounded spring-press buttons |
| `RecordButton` | hero circular record/stop; shadow; press; pulsing ring; a11y label |
| `PressScale` (`rememberPressSource`, `pressScale`, `tactileScale`) | shared press feedback |
| `SectionHeader` + `HandDrawnUnderline` | heading + imperfect hand-drawn squiggle |
| `PulsingDot` | gentle pulsing status dot |
| `SmoothProgress` | eased rounded progress |
| `EmptyState` | icon + title + body + action |
| `PdfExportCard` | floating "Export print-ready PDF" card; `trailing` slot for future modes |
| `TranscriptPaper` / `TranscriptEditor` / `TranscriptPreview` | paper-like transcript; serif; grain; warm margin rule; editable + preview |

## 4. Screens

- **HomeScreen:** warm top bar; hero `RecordButton`; phase `AnimatedContent`
  (idle / recording + `PulsingDot` / transcribing + `SmoothProgress`);
  tonal "Import audio file"; offline reassurance. MVP1 logic untouched.
- **SessionsScreen:** `AppCard`s with warm accent rail, icon, date/language;
  paper `EmptyState`. 
- **SessionScreen:** `SectionHeader`s; paper `TranscriptEditor`; `Save edits`;
  `AnimatedVisibility` `PdfExportCard` + `TranscriptPreview`; delete.
- **SettingsScreen:** `SectionHeader`s; grouped `AppCard`s; tactile radio rows;
  offline note.
- **AppNavHost:** `PaperBackground`; slide+fade enter/exit/pop transitions.

## 5. New dependencies

**None.** No new Gradle/Maven dependency. Added bundled assets only:

- `res/font/*.ttf` — Fraunces, Manrope, Lora (SIL OFL 1.1; licenses in
  `res/raw/ofl_*.txt`); produced by instancing upstream variable fonts to
  static TTFs at authoring time.
- `res/drawable-nodpi/paper_grain.png` — generated tileable grain.

Uses only existing Compose/Foundation/Material3 animation + `Canvas`. No
network at runtime; no kapt; no WebView; `core/` unchanged; arm64 unchanged.

## 6. Structure for what's next

- Tokens + components are separate from screens; a future reusable **voice
  module** can reuse `RecordButton` / `PulsingDot` / `SmoothProgress`.
- `PdfExportCard.trailing` + `TranscriptPaper` leave room for a future
  **structured / uncertainty PDF** mode; `TranscriptPreview` already renders
  paper.
- Nothing in `core/` (pure Kotlin) was modified.
