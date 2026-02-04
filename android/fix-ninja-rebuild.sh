#!/bin/sh
# Fix "ninja: error: rebuilding 'build.ninja': subcommand failed"
# This happens when CMake re-runs (e.g. after Clean) before codegen dirs exist.
# Run this from project root, then build from Android Studio or: cd android && ./gradlew assembleDebug

set -e
cd "$(dirname "$0")"
echo "Removing CMake/Ninja cache (app/.cxx)..."
rm -rf app/.cxx
echo "Done. Now run a full build (do NOT use Clean first):"
echo "  ./gradlew assembleDebug"
echo "Or build from Android Studio without running Clean."
