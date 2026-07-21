#!/bin/sh
# Maven Wrapper script - downloads and runs Maven
# Licensed to the Apache Software Foundation (ASF)

set -euf

# Determine the project base directory
if [ -z "${MAVEN_PROJECTBASEDIR-}" ]; then
  MAVEN_PROJECTBASEDIR=$(cd "$(dirname "$0")" && pwd)
  export MAVEN_PROJECTBASEDIR
fi

MAVEN_WRAPPERJAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
MAVEN_WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"

# Determine Java command
if [ -n "${JAVA_HOME-}" ]; then
  JAVACMD="$JAVA_HOME/bin/java"
else
  JAVACMD=java
fi

# Check for Maven wrapper jar or download
if [ ! -f "$MAVEN_WRAPPERJAR" ]; then
  if [ -f "$MAVEN_WRAPPER_PROPERTIES" ]; then
    WRAPPER_URL=$(grep 'wrapperUrl' "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2- | tr -d '[:space:]')
    if command -v wget > /dev/null 2>&1; then
      wget --quiet -O "$MAVEN_WRAPPERJAR" "$WRAPPER_URL"
    elif command -v curl > /dev/null 2>&1; then
      curl -sL -o "$MAVEN_WRAPPERJAR" "$WRAPPER_URL"
    fi
  fi
fi

# If wrapper jar exists, use it; otherwise, fall back to mvn on PATH
if [ -f "$MAVEN_WRAPPERJAR" ]; then
  exec "$JAVACMD" \
    ${MAVEN_OPTS-} \
    -jar "$MAVEN_WRAPPERJAR" \
    "$@"
else
  # Fallback: try to use mvn directly
  if command -v mvn > /dev/null 2>&1; then
    exec mvn "$@"
  else
    echo "Error: Cannot find Maven wrapper jar and 'mvn' is not on the PATH." >&2
    echo "Please run 'mvn wrapper:wrapper' or install Maven." >&2
    exit 1
  fi
fi
