#!/usr/bin/env sh
# Root Gradle Wrapper shim for TZ Video Edit.
# Delegates any root-level ./gradlew command directly to the Android project.
set -e
ROOT_DIR="$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)"
ANDROID_DIR="$ROOT_DIR/src/crates/capcraft-android/android"
exec "$ANDROID_DIR/gradlew" -p "$ANDROID_DIR" "$@"
