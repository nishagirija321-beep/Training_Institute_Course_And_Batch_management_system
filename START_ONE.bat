@echo off
setlocal
cd /d "%~dp0backend"
echo Starting the complete Training Institute application...
echo Angular will be built automatically by Spring Boot.
echo Open http://localhost:8080 after startup.
call mvn spring-boot:run
pause
