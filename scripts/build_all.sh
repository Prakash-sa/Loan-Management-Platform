
#!/usr/bin/env bash
set -euo pipefail
for d in services/*-service; do
  echo "Building $d"
  (cd "$d" && ./mvnw -q -DskipTests package && cp target/*SNAPSHOT.jar target/app.jar || cp target/*.jar target/app.jar)
done
