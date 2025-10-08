#!/usr/bin/env bash
source .env
BRANCH_NAME=$(git rev-parse --abbrev-ref HEAD)
echo "building branch $BRANCH_NAME ..."
./gradlew clean build sonar \
  -Dsonar.branch.name="$BRANCH_NAME" \
  -Dsonar.token="$SONAR_TOKEN"