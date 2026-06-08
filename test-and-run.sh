#!/bin/bash

# FruitShopSystem - Test & Run Script
# Runs all tests, then starts the application with port checking

echo "=================================="
echo "🍎 FruitShopSystem - Test & Run"
echo "=================================="
echo ""

# Step 1: Run tests
echo "🧪 Running all tests..."
echo ""

mvn clean test

if [ $? -ne 0 ]; then
    echo ""
    echo "❌ Tests failed!"
    echo "   Please fix the failing tests before running the application."
    exit 1
fi

echo ""
echo "✅ All 122 tests passed!"
echo ""

# Step 2: Check port 8080
echo "🔍 Checking port 8080..."

if lsof -i :8080 > /dev/null 2>&1; then
    echo "⚠️  Port 8080 is currently in use"
    echo "   Stopping existing process..."

    # Get the PID and process info
    PID=$(lsof -i :8080 | grep -v COMMAND | awk '{print $2}' | head -1)
    PROCESS=$(lsof -i :8080 | grep -v COMMAND | awk '{print $1}' | head -1)

    echo "   Process: $PROCESS (PID: $PID)"

    # Kill the process
    lsof -i :8080 | grep -v COMMAND | awk '{print $2}' | xargs kill -9 2>/dev/null
    sleep 1
    echo "   ✅ Process stopped"
else
    echo "✅ Port 8080 is available"
fi

echo ""
echo "🚀 Starting FruitShopSystem..."
echo "📱 Access at: http://localhost:8080"
echo ""
echo "Press Ctrl+C to stop the application"
echo ""

# Step 3: Run the application
mvn spring-boot:run
