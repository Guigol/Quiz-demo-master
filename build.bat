@echo off
echo Building Spring Boot QUIZ Demo...
docker-compose build --no-cache
if %errorlevel% neq 0 (
    echo Error during build!
    exit /b %errorlevel%
)

echo Build completed!
pause