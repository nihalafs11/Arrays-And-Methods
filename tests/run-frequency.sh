#!/bin/bash
# Number Frequency Test Runner
echo "Running Number Frequency tests..."

# Make sure we're in the right directory
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_DIR="${SCRIPT_DIR%/tests}"

cd "$PROJECT_DIR" || exit 1

mvn -q -f "$PROJECT_DIR/pom.xml" -Dtest=NumberFrequencyTest test && echo "✅ Number Frequency tests passed" || echo "❌ Number Frequency tests failed"

