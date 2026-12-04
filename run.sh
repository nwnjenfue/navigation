#!/bin/sh
# Сборка и запуск SmartNavigation (нужен JDK 17 или новее)
cd "$(dirname "$0")" || exit 1
mkdir -p out
javac -encoding UTF-8 -d out src/*.java || exit 1
exec java -cp out Main
