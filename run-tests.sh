#!/bin/bash

echo "========================================"
echo "Janitri Dashboard Automation Tests"
echo "========================================"
echo

echo "Checking Java installation..."
java -version
if [ $? -ne 0 ]; then
    echo "ERROR: Java is not installed or not in PATH"
    exit 1
fi

echo
echo "Checking Maven installation..."
mvn -version
if [ $? -ne 0 ]; then
    echo "ERROR: Maven is not installed or not in PATH"
    exit 1
fi

echo
echo "Running tests..."
echo "========================================"
mvn clean test

echo
echo "========================================"
echo "Test execution completed!"
echo "========================================" 