@echo off
cd /d "%~dp0"
call gradlew.bat build
if errorlevel 1 (echo. & echo FALLO: copia el error y envialo.) else (echo. & echo LISTO: el mod esta en build\libs & explorer build\libs)
pause
