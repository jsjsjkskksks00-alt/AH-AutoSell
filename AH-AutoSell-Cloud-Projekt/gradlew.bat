@echo off
setlocal
set GRADLE_VERSION=9.5.1
set GRADLE_HOME=%USERPROFILE%\.gradle\wrapper\manual\gradle-%GRADLE_VERSION%
set GRADLE_BIN=%GRADLE_HOME%\bin\gradle.bat

if not exist "%GRADLE_BIN%" (
  echo Lade Gradle %GRADLE_VERSION% herunter...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ErrorActionPreference='Stop'; $d=Join-Path $env:USERPROFILE '.gradle\wrapper\manual'; New-Item -ItemType Directory -Force -Path $d | Out-Null; $z=Join-Path $d 'gradle.zip'; Invoke-WebRequest 'https://services.gradle.org/distributions/gradle-9.5.1-bin.zip' -OutFile $z; Expand-Archive -Path $z -DestinationPath $d -Force; Remove-Item $z"
  if errorlevel 1 exit /b 1
)
call "%GRADLE_BIN%" %*
endlocal
