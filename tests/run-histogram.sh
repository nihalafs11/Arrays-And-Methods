#!/bin/bash
# Histogram Test Runner
echo "Running Histogram tests..."

# Make sure we're in the right directory
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
PROJECT_DIR="${SCRIPT_DIR%/tests}"

cd "$PROJECT_DIR" || exit 1

mvn -q -f "$PROJECT_DIR/pom.xml" -Dtest=HistogramTest test && echo "✅ Histogram tests passed" || echo "❌ Histogram tests failed"

