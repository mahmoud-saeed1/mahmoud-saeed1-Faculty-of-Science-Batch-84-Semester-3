@echo off
chcp 65001 > nul
echo ======================================================================
echo    Converting All Project Markdown Documentation to RTL/LTR PDFs
echo ======================================================================
echo.
python "%~dp0convert_projects_to_pdf.py"
echo.
echo ======================================================================
echo    PDF Conversion Completed Successfully!
echo ======================================================================
pause
