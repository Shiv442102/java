@echo off
setlocal
title College Event Management System
cd /d "%~dp0"

echo =====================================================================
echo    COLLEGE EVENT MANAGEMENT SYSTEM - AMC COLLEGE
echo =====================================================================
echo.

set "JAVA_EXE="
where java >nul 2>&1
if %ERRORLEVEL% equ 0 set "JAVA_EXE=java"

if not defined JAVA_EXE if exist "C:\Program Files\JetBrains\PyCharm 2026.1.1\jbr\bin\java.exe" set "JAVA_EXE=C:\Program Files\JetBrains\PyCharm 2026.1.1\jbr\bin\java.exe"

if not defined JAVA_EXE (
    for /d %%D in ("C:\Program Files\JetBrains\PyCharm*") do (
        if exist "%%D\jbr\bin\java.exe" if not defined JAVA_EXE set "JAVA_EXE=%%D\jbr\bin\java.exe"
    )
)

if not defined JAVA_EXE (
    for /d %%D in ("C:\Program Files\Java\jdk*") do (
        if exist "%%D\bin\java.exe" if not defined JAVA_EXE set "JAVA_EXE=%%D\bin\java.exe"
    )
)

if not defined JAVA_EXE (
    for /d %%D in ("C:\Program Files\Eclipse Adoptium\jdk*") do (
        if exist "%%D\bin\java.exe" if not defined JAVA_EXE set "JAVA_EXE=%%D\bin\java.exe"
    )
)

if not defined JAVA_EXE (
    echo [ERROR] java.exe was not found. Please install JDK or add Java to your PATH.
    pause
    exit /b 1
)

if not exist "CEMS.class" (
    echo [NOTICE] Compiled classes not found. Compiling first...
    call compile.bat --no-pause
)

echo Launching College Event Management System...
echo.
"%JAVA_EXE%" -cp . CEMS

if %ERRORLEVEL% neq 0 (
    echo.
    echo [ERROR] Application exited with code %ERRORLEVEL%.
    pause
)
