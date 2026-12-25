#!/usr/bin/env sh
# Root Gradle Wrapper shim for TZ Video Edit.
# - Restores +x bits (survives GitHub browser uploads that strip executable mode).
# - In CI (GITHUB_ACTIONS=true or CI=true), automatically bootstraps any missing
#   native build prerequisites (cmake, libclang-dev, NDK 29.0.14206865, Rust
#   aarch64-linux-android target, cargo-ndk 4.1.2, FFmpeg, sherpa-onnx, mobile-env)
#   so the full Rust/UniFFI Android build succeeds even on a minimal Gradle workflow.
set -eu

ROOT_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
ANDROID_DIR="$ROOT_DIR/src/crates/capcraft-android/android"
SCRIPTS_DIR="$ROOT_DIR/src/scripts"
TARGET="aarch64-linux-android"
NDK_VERSION="29.0.14206865"

chmod +x "$ANDROID_DIR/gradlew" 2>/dev/null || true
chmod +x "$SCRIPTS_DIR/"*.sh 2>/dev/null || true

if [ "${GITHUB_ACTIONS:-false}" = "true" ] || [ "${CI:-false}" = "true" ]; then
  export CARGO_INCREMENTAL="${CARGO_INCREMENTAL:-0}"
  export GGML_NATIVE="${GGML_NATIVE:-OFF}"

  # Ensure cargo/rustup are on PATH
  if [ -d "$HOME/.cargo/bin" ]; then
    PATH="$HOME/.cargo/bin:$PATH"
    export PATH
  fi

  # 1. System build libraries (cmake, libclang-dev)
  if ! command -v cmake >/dev/null 2>&1 || ! dpkg -s libclang-dev >/dev/null 2>&1; then
    echo "[TZ Video Edit] Installing cmake and libclang-dev..."
    if command -v sudo >/dev/null 2>&1; then
      sudo apt-get update -qq && sudo apt-get install -y -qq cmake libclang-dev
    else
      apt-get update -qq && apt-get install -y -qq cmake libclang-dev
    fi
  fi

  # 2. Android NDK 29.0.14206865
  SDK_DIR="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
  if [ -n "$SDK_DIR" ] && [ ! -d "$SDK_DIR/ndk/$NDK_VERSION" ]; then
    SDK_MANAGER="$SDK_DIR/cmdline-tools/latest/bin/sdkmanager"
    if [ -x "$SDK_MANAGER" ]; then
      echo "[TZ Video Edit] Installing Android NDK $NDK_VERSION..."
      yes | "$SDK_MANAGER" --licenses >/dev/null 2>&1 || true
      yes | "$SDK_MANAGER" "ndk;$NDK_VERSION" >/dev/null
    fi
  fi
  if [ -n "$SDK_DIR" ] && [ -d "$SDK_DIR/ndk/$NDK_VERSION" ]; then
    export ANDROID_NDK_HOME="$SDK_DIR/ndk/$NDK_VERSION"
    export ANDROID_NDK_ROOT="$ANDROID_NDK_HOME"
    export ANDROID_NDK="$ANDROID_NDK_HOME"
  fi

  # 3. Rust toolchain + Android target + cargo-ndk
  if command -v rustup >/dev/null 2>&1; then
    (cd "$ROOT_DIR/src" && rustup toolchain install && rustup target add "$TARGET")
  fi
  if command -v cargo >/dev/null 2>&1 && ! cargo ndk --version >/dev/null 2>&1; then
    echo "[TZ Video Edit] Installing cargo-ndk 4.1.2..."
    cargo install cargo-ndk --version 4.1.2 --locked
  fi

  # 4. Prebuilt FFmpeg static archives for Android
  if [ ! -d "$ROOT_DIR/src/vendor/ffmpeg/$TARGET/lib" ]; then
    echo "[TZ Video Edit] Building FFmpeg for $TARGET..."
    bash "$SCRIPTS_DIR/ffmpeg-mobile.sh" "$TARGET"
  fi

  # 5. Prebuilt sherpa-onnx runtime libraries for Android
  if [ ! -d "$ROOT_DIR/src/vendor/sherpa-onnx/jniLibs/arm64-v8a" ]; then
    echo "[TZ Video Edit] Fetching sherpa-onnx for $TARGET..."
    bash "$SCRIPTS_DIR/sherpa-mobile.sh" "$TARGET"
  fi

  # 6. Export FFmpeg, sherpa-onnx, NDK, bindgen, and 16 KB page-size linker flags
  if [ -f "$SCRIPTS_DIR/mobile-env.sh" ]; then
    eval "$(bash "$SCRIPTS_DIR/mobile-env.sh" "$TARGET")"
  fi
fi

exec sh "$ANDROID_DIR/gradlew" -p "$ANDROID_DIR" "$@"
