#!/bin/sh
# TostLink Gradle Wrapper starter (GitHub Actions doğrudan setup-gradle ile çalıştırır)
if command -v gradle >/dev/null 2>&1; then
    exec gradle "$@"
else
    echo "Gradle bulunamadı. GitHub Actions (.github/workflows/build.yml) üzerinden otomatik derleme yapın."
    exit 1
fi
