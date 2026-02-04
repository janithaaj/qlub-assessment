#!/bin/sh
# Capture Android crash log. Run this right after the app crashes.
# Usage: ./scripts/android-crash-log.sh

adb logcat -d | grep -E "AndroidRuntime|FATAL|ReactNative|com.qlub" | tail -80
