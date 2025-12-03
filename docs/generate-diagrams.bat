@echo off
REM Script to generate PNG images from PlantUML diagrams (Windows)
REM Usage: generate-diagrams.bat

echo Generating UML diagrams...
echo.

REM Check if PlantUML is installed
where plantuml >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo PlantUML is not installed!
    echo Install it with: choco install plantuml
    echo Or download from: https://plantuml.com/download
    pause
    exit /b 1
)

REM Create output directory for images
if not exist "images" mkdir images

REM Generate diagrams
echo Generating Component Diagram...
plantuml -tpng component-diagram.puml -o images

echo Generating Package Diagram...
plantuml -tpng package-diagram.puml -o images

echo Generating Class Diagram...
plantuml -tpng class-diagram.puml -o images

echo Generating Sequence Diagram (CRUD)...
plantuml -tpng sequence-diagram.puml -o images

echo Generating Sequence Diagram (Operations)...
plantuml -tpng special-operations-sequence.puml -o images

echo.
echo All diagrams generated successfully!
echo Images saved to: images\
echo.

dir images\*.png

echo.
set /p REPLY="Generate SVG versions? (y/n): "
if /i "%REPLY%"=="y" (
    echo Generating SVG versions...
    plantuml -tsvg component-diagram.puml -o images
    plantuml -tsvg package-diagram.puml -o images
    plantuml -tsvg class-diagram.puml -o images
    plantuml -tsvg sequence-diagram.puml -o images
    plantuml -tsvg special-operations-sequence.puml -o images
    echo SVG versions generated!
)

echo.
echo Done!
pause

