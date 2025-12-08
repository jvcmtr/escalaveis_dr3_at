#!/bin/bash

PROJECTS=("api_gateway" "issue_service" "consumer_service")

for dir in "${PROJECTS[@]}"; do
  echo "Package $dir"
  (cd "$dir" && mvn clean package -DskipTests)
done

echo "Package dos projetos finalizado!"
