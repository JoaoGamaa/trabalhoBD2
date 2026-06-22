@echo off
echo Limpando classes antigas e executando o sistema...
mvn clean compile exec:java
pause
