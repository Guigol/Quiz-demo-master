@echo off
echo Starting Spring Boot QUIZ Demo...
docker-compose up -d
echo Waiting for services to be healthy...
timeout /t 5 /nobreak

docker-compose ps

echo Services started!
echo Quiz Service: http://localhost:8086
echo H2 Console: http://localhost:8086/h2-console
echo Quiz Front: http://localhost:5173/
