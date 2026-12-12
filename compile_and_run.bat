@echo off
title College Event Management System - Build and Launch
cd /d "%~dp0"

echo =====================================================================
echo    COLLEGE EVENT MANAGEMENT SYSTEM - AMC COLLEGE
echo =====================================================================
echo.

call compile.bat --no-pause
if %ERRORLEVEL% neq 0 (
    echo.
    echo [ERROR] Build step failed. Application cannot be launched.
    pause
    exit /b %ERRORLEVEL%
)

echo.
call run.bat
