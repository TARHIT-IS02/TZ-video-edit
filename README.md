<p align="center">
  <img src="docs/images/tz-video-edit-512.png" alt="TZ Video Edit icon" width="128">
</p>

<h1 align="center">TZ Video Edit</h1>

<p align="center">
  <b>100% Offline, Pure Dark, InShot-Inspired Android Video Editor</b><br>
  Package: <code>com.tzerone.tzvideoedit</code> · Version: <code>1.0.0</code>
</p>

## Highlights
- **100% Offline Architecture** — Zero `INTERNET` permission, zero cloud/model downloads, hard-offline Rust network guard on Android.
- **InShot-Style Editor Layout** — Top bar (`←`, `?`, resolution selector, `Export`), clean black preview canvas, coral-red **`+`** button with **`Blank` / `Video / Photo`** dropdown, **`Mute Clip`** toggle, and exact InShot tool ribbon order (`Canvas`, `Audio`, `Sticker`, `Text`, `Effect`, `Filter`, `Adjust`, `PIP`, `Duration`, `Split`, `Delete`, `Volume`, `Background`, `Speed`, `Animation`, `Crop`, `Switch`, `Cutout`, `Mask`, `Opacity`, `Replace`, `Duplicate`, `Rotate`, `Freeze`, `Capture`, `Reverse`, `Ease`).
- **Strictly Separate Effect, Filter & Adjust** — Each lives in its own dedicated panel.
- **Custom Offline Presets** — Built-in `PresetStore` + `PresetBar` for saving, applying, and deleting Adjustment presets, Text Style presets, and Project Templates locally as JSON.
- **Gallery Frame Capture** — `Capture` saves the current preview frame PNG directly to `Pictures/TZ Video Edit`.
- **Pure Dark Theme Only** — Obsidian dark palette tuned to the TZ Video Edit launcher icon (`#0A0A0E`, `#1A1B22`, `#38BDF8` → `#8B5CF6`, `#FF2E54`).
- **Hardware Accelerated** — `hardwareAccelerated="true"`, `largeHeap="true"`, triple-buffered preview frames, and Rust/FFmpeg/WGSL GPU engine.

See [`update_report.md`](update_report.md) for the complete changelog.

## Building Debug APK
```bash
cd src/crates/capcraft-android/android
./gradlew assembleDebug -Pcapcraft.abis=arm64-v8a
```
