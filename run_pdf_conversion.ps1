$scriptPath = Join-Path $PSScriptRoot "convert_all_to_pdf.py"
Write-Host "Running PDF Converter: $scriptPath" -ForegroundColor Cyan
python $scriptPath
Write-Host "Done!" -ForegroundColor Green
