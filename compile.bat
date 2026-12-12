@echo off
setlocal
title Compile College Event Management System
cd /d "%~dp0"

echo =====================================================================
echo    COMPILING COLLEGE EVENT MANAGEMENT SYSTEM - AMC COLLEGE
echo =====================================================================
echo.

set "JAVAC_EXE="
where javac >nul 2>&1
if %ERRORLEVEL% equ 0 set "JAVAC_EXE=javac"

if not defined JAVAC_EXE if exist "C:\Program Files\JetBrains\PyCharm 2026.1.1\jbr\bin\javac.exe" set "JAVAC_EXE=C:\Program Files\JetBrains\PyCharm 2026.1.1\jbr\bin\javac.exe"

if not defined JAVAC_EXE (
    for /d %%D in ("C:\Program Files\JetBrains\PyCharm*") do (
        if exist "%%D\jbr\bin\javac.exe" if not defined JAVAC_EXE set "JAVAC_EXE=%%D\jbr\bin\javac.exe"
    )
)

if not defined JAVAC_EXE (
    for /d %%D in ("C:\Program Files\Java\jdk*") do (
        if exist "%%D\bin\javac.exe" if not defined JAVAC_EXE set "JAVAC_EXE=%%D\bin\javac.exe"
    )
)

if not defined JAVAC_EXE (
    for /d %%D in ("C:\Program Files\Eclipse Adoptium\jdk*") do (
        if exist "%%D\bin\javac.exe" if not defined JAVAC_EXE set "JAVAC_EXE=%%D\bin\javac.exe"
    )
)

if not defined JAVAC_EXE (
    echo [ERROR] javac.exe was not found. Please install a JDK or add Java to your PATH.
    pause
    exit /b 1
)

echo Using Compiler: "%JAVAC_EXE%"
echo Compiling all .java files with UTF-8 encoding...
echo.

"%JAVAC_EXE%" -encoding UTF-8 *.java

if %ERRORLEVEL% equ 0 (
    echo.
    echo =====================================================================
    echo [SUCCESS] Compilation completed successfully with 0 errors!
    echo =====================================================================
) else (
    echo.
    echo [ERROR] Compilation failed.
)

if "%~1" neq "--no-pause" pause
