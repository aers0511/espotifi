@echo off
setlocal
cd /d "%~dp0"
set "MVN=mvn.cmd"
where mvn.cmd >nul 2>&1
if errorlevel 1 (
    if exist "%ProgramFiles%\netbeans\java\maven\bin\mvn.cmd" (
        set "MVN=%ProgramFiles%\netbeans\java\maven\bin\mvn.cmd"
    ) else (
        echo Maven no encontrado. Usa Clean and Build en NetBeans o agrega Maven al PATH.
        pause
        exit /b 1
    )
)
call "%MVN%" clean install
if errorlevel 1 (
    echo Error al compilar. Revisa los mensajes anteriores.
    pause
    exit /b 1
)
echo Compilacion completada.
pause
