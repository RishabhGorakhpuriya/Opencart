@echo off

echo ======================================
echo Starting Automation Test Execution...
echo ======================================

cd /d "E:\Automation Tutorial\AutomationProject-1"

mvn clean test

echo.
echo ======================================
echo Test Execution Completed
echo ======================================

pause