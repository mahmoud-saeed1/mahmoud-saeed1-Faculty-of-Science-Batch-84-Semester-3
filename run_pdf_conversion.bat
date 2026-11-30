@echo off
chcp 65001 > nul
echo ========================================================
echo    JavaFX Exam Toolkit - Batch Markdown to PDF Converter
echo ========================================================
python "%~dp0convert_all_to_pdf.py"
echo.
pause
