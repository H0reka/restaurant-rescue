#!/bin/bash
echo "============================================"
echo "    Restaurant Rescue - Starting Application"
echo "============================================"
echo

echo "Checking for Java..."
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH."
    echo "Please install Java 11 or higher and try again."
    exit 1
fi

echo "Java found! Starting Restaurant Rescue..."
echo
echo "Application will be available at: http://localhost:8080"
echo "Press Ctrl+C to stop the application"
echo

java -jar restaurant-rescue.jar

echo
echo "Application stopped."
