@echo off
where gradle >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    gradle %*
) else (
    echo Gradle bulunamadi. GitHub Actions (.github/workflows/build.yml) uzerinden otomatik derleme yapin.
    exit /b 1
)
