@echo off

echo Compiling Java files...

javac -d . -cp ".;lib\mysql-connector-j-26.10.0.jar" *.java

if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b
)

echo Starting Student Management System...

java -cp ".;lib\mysql-connector-j-26.10.0.jar" studentDetailsProject.JDBCPractice

pause