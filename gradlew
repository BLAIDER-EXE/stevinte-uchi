#!/bin/sh
JAVA_EXE="${JAVA_HOME}/bin/java"
if [ ! -x "$JAVA_EXE" ]; then
  JAVA_EXE=java
fi
exec "$JAVA_EXE" -jar "$(dirname "$0")/gradle/wrapper/gradle-wrapper.jar" "$@"
