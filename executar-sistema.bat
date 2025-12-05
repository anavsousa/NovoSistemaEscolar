@echo off
echo ╔════════════════════════════════════════════════════════╗
echo ║          SISTEMA DE GESTÃO ESCOLAR - v1.0             ║
echo ╚════════════════════════════════════════════════════════╝
echo.
echo Iniciando sistema...
echo.

cd /d "%~dp0"
mvn exec:java -Dexec.mainClass="br.com.sistemaescola.Main"

echo.
echo Pressione qualquer tecla para fechar...
pause >nul
