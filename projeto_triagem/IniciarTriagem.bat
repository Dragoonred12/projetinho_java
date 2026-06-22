@echo off
chcp 65001 > nul

cd /d "%~dp0"

:: Define o Java Portatil usando o caminho
set JAVA_HOME=%~dp0..\jdk-portatil
set PATH=%JAVA_HOME%\bin;%PATH%

if exist *.class del /f /q *.class

echo [1/2] Compilando o codigo Java 17 em UTF-8...
javac -encoding UTF-8 SistemaTriagem.java

echo [2/2] Iniciando o sistema de triagem...
echo ==========================================
echo.

:: Forca o Java a ler a pasta atual
java -cp . SistemaTriagem

echo.
echo ==========================================
pause