#!/usr/bin/env bash
set -e

cd "$(dirname "$0")"

./gradlew lwjgl3:run \
    --offline \
    --configuration-cache \
    --daemon \
    "$@"
