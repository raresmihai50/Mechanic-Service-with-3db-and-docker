@echo off
echo ==========================================
echo Building Mechanic Application
echo ==========================================
echo.
echo Note: Build + deploy se fac in Docker.
echo Nu ai nevoie de Maven sau Java instalat local!
echo.

echo ==========================================
echo Building Docker images and starting containers
echo ==========================================
echo.
echo Aceasta va:
echo 1. Build-ui aplicatia cu Maven in container
echo 2. Crea imaginea WildFly + mechanic-app
echo 3. Porni PostgreSQL, MSSQL, Oracle
echo 4. Porni WildFly cu aplicatia deploy-ata
echo.

docker-compose up -d --build
if %errorlevel% neq 0 (
    echo Docker compose FAILED!
    exit /b 1
)

echo.
echo ==========================================
echo Waiting for services to be ready...
echo ==========================================
echo.

REM o pauza mica pentru WildFly
timeout /t 30 /nobreak >nul

echo.
echo ==========================================
echo Application should be up!
echo ==========================================
echo.
echo Acceseaza: http://localhost:8080/mechanic-app/
echo.
echo Vezi loguri WildFly: docker-compose logs -f wildfly
echo Opreste tot:       docker-compose down
echo Restart WildFly:   docker-compose restart wildfly
echo.

pause
