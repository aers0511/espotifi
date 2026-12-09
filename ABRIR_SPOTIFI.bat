@echo off
setlocal
cd /d "%~dp0"
set "APP=espotifi-vista\target\espotifi-vista-1.0-SNAPSHOT-app.jar"
if not exist "%APP%" (
    echo Ejecuta COMPILAR.bat primero.
    pause
    exit /b 1
)
set "JAVA=java.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"
"%JAVA%" -jar "%APP%"
if errorlevel 1 pause
