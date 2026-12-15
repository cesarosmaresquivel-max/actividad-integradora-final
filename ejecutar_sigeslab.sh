#!/usr/bin/env bash
set -e
cd "$(dirname "$0")/.."
mvn clean package -DskipTests
java -jar target/SIGES-LAB-1.0.0.jar
