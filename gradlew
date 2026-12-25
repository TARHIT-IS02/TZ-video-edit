#!/usr/bin/env sh
# Root Gradle Wrapper shim for TZ Video Edit.
# Uses `sh` directly and restores +x bits so it never fails with Permission denied
# even if executable bits were stripped during GitHub browser upload or extraction.
set -e
ROOT_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
ANDROID_DIR="$ROOT_DIR/src/crates/capcraft-android/android"
chmod +x "$ANDROID_DIR/gradlew" 2>/dev/null || true
chmod +x "$ROOT_DIR/src/scripts/"*.sh 2>/dev/null || true
exec sh "$ANDROID_DIR/gradlew" -p "$ANDROID_DIR" "$@"
