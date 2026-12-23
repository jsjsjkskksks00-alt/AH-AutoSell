@echo off
cd /d "%~dp0"
call gradlew.bat build
if errorlevel 1 (
  echo.
  echo Build fehlgeschlagen. Pruefe, ob Java JDK 25 installiert ist.
  pause
  exit /b 1
)
echo.
echo Fertige Mod: build\libs\ah-autosell-1.0.0.jar
pause
