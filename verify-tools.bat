@echo off
echo ==========================================
echo      CI Jenkins Tool Verification
echo ==========================================

echo.
echo [1] Java
java -version

echo.
echo [2] Java Compiler
javac -version

echo.
echo [3] Git
git --version

echo.
echo [4] Maven
call mvn -version

echo.
echo [5] Ant
call ant -version

echo.
echo [6] Gradle
call gradle -version

echo.
echo ==========================================
echo       Verification Complete
echo ==========================================

pause