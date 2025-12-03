#!/bin/bash

# Script to generate PNG images from PlantUML diagrams
# Usage: ./generate-diagrams.sh

echo "🎨 Generating UML diagrams..."

# Check if PlantUML is installed
if ! command -v plantuml &> /dev/null; then
    echo "❌ PlantUML is not installed!"
    echo "📦 Install it with:"
    echo "   - macOS:   brew install plantuml"
    echo "   - Ubuntu:  sudo apt install plantuml"
    echo "   - Windows: choco install plantuml"
    exit 1
fi

# Create output directory for images
OUTPUT_DIR="images"
mkdir -p "$OUTPUT_DIR"

# Generate diagrams
echo "📊 Generating Component Diagram..."
plantuml -tpng component-diagram.puml -o "$OUTPUT_DIR"

echo "📦 Generating Package Diagram..."
plantuml -tpng package-diagram.puml -o "$OUTPUT_DIR"

echo "🔍 Generating Class Diagram..."
plantuml -tpng class-diagram.puml -o "$OUTPUT_DIR"

echo "🔄 Generating Sequence Diagram (CRUD)..."
plantuml -tpng sequence-diagram.puml -o "$OUTPUT_DIR"

echo "⚙️ Generating Sequence Diagram (Operations)..."
plantuml -tpng special-operations-sequence.puml -o "$OUTPUT_DIR"

echo ""
echo "✅ All diagrams generated successfully!"
echo "📁 Images saved to: $OUTPUT_DIR/"
echo ""
echo "Generated files:"
ls -lh "$OUTPUT_DIR"/*.png

# Optional: Generate SVG versions (vector graphics)
read -p "🎨 Generate SVG versions? (y/n) " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    echo "📐 Generating SVG versions..."
    plantuml -tsvg component-diagram.puml -o "$OUTPUT_DIR"
    plantuml -tsvg package-diagram.puml -o "$OUTPUT_DIR"
    plantuml -tsvg class-diagram.puml -o "$OUTPUT_DIR"
    plantuml -tsvg sequence-diagram.puml -o "$OUTPUT_DIR"
    plantuml -tsvg special-operations-sequence.puml -o "$OUTPUT_DIR"
    echo "✅ SVG versions generated!"
fi

echo ""
echo "🎉 Done!"

