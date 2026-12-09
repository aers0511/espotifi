@echo off
setlocal
cd /d "%~dp0"

rem Cierra Spotifi antes de continuar. MongoDB debe estar encendido.
if not defined ESPOTIFI_MONGODB_URI set "ESPOTIFI_MONGODB_URI=mongodb://localhost:27017"
if not defined ESPOTIFI_DB_NAME set "ESPOTIFI_DB_NAME=bibliotecaMusical1"

set "DESTINO=espotifi-vista\src\main\java\com\bda\CargaDemo.java"
set "APP=espotifi-vista\target\espotifi-vista-1.0-SNAPSHOT-app.jar"

echo Mongo: %ESPOTIFI_MONGODB_URI%
echo Base:  %ESPOTIFI_DB_NAME%
echo.
echo Se reemplazaran los artistas Demo por artistas reales (30 artistas, 60 albumes).
echo No borra cuentas ni otros artistas.
choice /C SN /M "Continuar"
if errorlevel 2 exit /b 0

rem Busca Maven; si no esta, usa el JAR ya compilado con Clean and Build de NetBeans
set "MVN="
where mvn.cmd >nul 2>&1
if not errorlevel 1 set "MVN=mvn.cmd"
if not defined MVN if exist "%ProgramFiles%\netbeans\java\maven\bin\mvn.cmd" set "MVN=%ProgramFiles%\netbeans\java\maven\bin\mvn.cmd"

if defined MVN (
    fc /b "CargaDemo.java" "%DESTINO%" >nul 2>&1
    if errorlevel 1 copy /Y "CargaDemo.java" "%DESTINO%" >nul
    call "%MVN%" clean install -q
    if errorlevel 1 (
        echo Error al compilar.
        pause
        exit /b 1
    )
) else (
    echo Maven no encontrado. Se usa el JAR ya compilado con NetBeans.
    if not exist "%APP%" (
        echo No existe el JAR. Haz Clean and Build en NetBeans primero.
        pause
        exit /b 1
    )
)

set "JAVA=java.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"

rem Agrega --sin-internet al final de la linea para carga solo local
"%JAVA%" -cp "%APP%" com.bda.CargaDemo
pause
