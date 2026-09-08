@echo off
chcp 65001 >nul
setlocal EnableDelayedExpansion

set "IDEA_HOME=C:\Users\Servicios Digitales\AppData\Local\Programs\IntelliJ IDEA 2026.2.1"
set "JAVA_HOME=%IDEA_HOME%\jbr"
set "PATH=%JAVA_HOME%\bin;%PATH%"
set "KOTLIN_COMPILER=%IDEA_HOME%\plugins\Kotlin\kotlinc\bin\kotlinc.bat"

cd /d "%~dp0"

set "FILES="
for %%f in ("%~dp0src\main\kotlin\*.kt") do set "FILES=!FILES! "%%~f""

call "%KOTLIN_COMPILER%" %FILES% -include-runtime -d "%~dp0app.jar"
if errorlevel 1 (
    echo Error al compilar el proyecto.
    exit /b %errorlevel%
)

"%JAVA_HOME%\bin\java.exe" -Dfile.encoding=UTF-8 -jar "%~dp0app.jar"
