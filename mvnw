#!/bin/sh
# ----------------------------------------------------------------------------
# Maven Wrapper startup script, version 3.2.0
#
# Required files:
#   .mvn/wrapper/maven-wrapper.properties
#   .mvn/wrapper/MavenWrapperDownloader.java
#
# The wrapper jar will be downloaded automatically if missing.
# ----------------------------------------------------------------------------

set -euf

BASE_DIR="$(cd "$(dirname "$0")"; pwd -P)"

WRAPPER_JAR="$BASE_DIR/.mvn/wrapper/maven-wrapper.jar"
WRAPPER_LAUNCHER="org.apache.maven.wrapper.MavenWrapperMain"

if [ ! -r "$WRAPPER_JAR" ]; then
  echo "maven-wrapper.jar not found, downloading..."
  if [ -r "$BASE_DIR/.mvn/wrapper/MavenWrapperDownloader.java" ]; then
    (cd "$BASE_DIR" && javac ".mvn/wrapper/MavenWrapperDownloader.java")
    (cd "$BASE_DIR" && java -cp ".mvn/wrapper" MavenWrapperDownloader "$BASE_DIR")
  else
    echo "Missing .mvn/wrapper/MavenWrapperDownloader.java"
    exit 1
  fi
fi

JAVA_EXE="${JAVA_HOME:-}/bin/java"
if [ ! -x "$JAVA_EXE" ]; then
  JAVA_EXE="java"
fi

exec "$JAVA_EXE" -classpath "$WRAPPER_JAR" ${MAVEN_OPTS:-} "$WRAPPER_LAUNCHER" "$@"

