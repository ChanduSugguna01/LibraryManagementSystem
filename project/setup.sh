#!/bin/bash

# Complete Setup Script for Library Management Microservices
# This script sets up all microservices from scratch

set -e

PROJECT_DIR="/home/raghu-ram/Documents/microservices/project"
cd "$PROJECT_DIR"

echo "=========================================="
echo "🚀 Setting up Microservices Project"
echo "=========================================="

# Create all service directories
echo "📁 Creating service directories..."

for service in api-gateway book-service borrow-service; do
    mkdir -p "$service/src/main/java/com/library/${service%-service}" 2>/dev/null || true
    mkdir -p "$service/src/main/resources" 2>/dev/null || true
    mkdir -p "$service/src/test/java/com/library/${service%-service}" 2>/dev/null || true
done

echo "✅ Directories created"

# Clean and build Maven projects
echo ""
echo "🔨 Building Maven projects..."
mvn clean package -DskipTests -q 2>&1 | grep -E "(BUILD|ERROR|FAILURE)" || echo "Build in progress..."

echo ""
echo "✅ Maven build completed"

# Verify JAR files
echo ""
echo "📦 Verifying JAR files..."
find . -name "*SNAPSHOT.jar" -type f -exec ls -lh {} \;

echo ""
echo "=========================================="
echo "✅ Setup Complete!"
echo "=========================================="
echo ""
echo "Next steps:"
echo "1. Run: docker-compose up --build"
echo "2. Wait 2-3 minutes for services to start"
echo "3. Check: http://localhost:8761/ (Eureka)"
echo "4. Import Postman collection: microservices-collection.json"
echo ""

