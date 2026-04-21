#!/usr/bin/env bash

# This script sets JAVA_HOME on Windows systems.

# Make sure we have at least one argument
if [ $# -eq 0 ]; then
    echo "JAVA_HOME is not set"
    exit 1
fi

# Export JAVA_HOME
export JAVA_HOME="$1"

# Run gradle
exec ./gradlew "$@"
