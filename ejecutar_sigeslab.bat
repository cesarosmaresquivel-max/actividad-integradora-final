@echo off
cd /d "%~dp0.."
echo Compilando y ejecutando SIGES-LAB v1.0.0...
mvn clean package -DskipTests
java -jar target\SIGES-LAB-1.0.0.jar
pause
