#!/bin/bash
# Run this script once after opening the project to get the Gradle wrapper JAR
# Requires: Java and internet access

echo "Downloading Gradle 7.6 wrapper..."

# Use Gradle's own bootstrapping mechanism
# This requires java to be installed
if command -v java &> /dev/null; then
    # Download gradle-wrapper.jar using a minimal Java bootstrap
    curl -L "https://services.gradle.org/distributions/gradle-7.6-bin.zip" -o /tmp/gradle-7.6-bin.zip
    unzip -j /tmp/gradle-7.6-bin.zip "gradle-7.6/lib/plugins/gradle-wrapper-*.jar" -d gradle/wrapper/ 2>/dev/null || \
    unzip -j /tmp/gradle-7.6-bin.zip "*/gradle-wrapper.jar" -d gradle/wrapper/ 2>/dev/null
    echo "Done! Now run: ./gradlew assembleDebug"
else
    echo "ERROR: Java not found. Please install JDK 11+ and try again."
    echo "Or add the gradle-wrapper.jar manually via Android Studio."
fi
