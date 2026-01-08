#!/bin/bash

# MCP Arithmetic Server Launcher
# This script starts the MCP arithmetic server for Claude Code

# Get the directory where this script is located
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

# Path to the JAR file
JAR_PATH="$SCRIPT_DIR/target/mcp-addition-0.0.1-SNAPSHOT.jar"

# Check if JAR file exists
#if [ ! -f "$JAR_PATH" ]; then
#    echo "Error: JAR file not found at $JAR_PATH" >&2
#    echo "Please run 'mvn clean package' first" >&2
#    exit 1
#fi

# Check if Java is available
#if ! command -v java &> /dev/null; then
#    echo "Error: Java is not installed or not in PATH" >&2
#    exit 1
#fi

# Start the MCP server
exec java -jar "$JAR_PATH"