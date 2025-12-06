#!/bin/bash

# Compile first
javac -d bin src/*.java

# Run with optimizations for large files
java -Xms2G -Xmx4G \
     -XX:+UseG1GC \
     -XX:MaxGCPauseMillis=200 \
     -XX:+UseStringDeduplication \
     -cp bin Main
