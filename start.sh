#!/bin/bash
echo "Starting Spring Boot NATS Demo..."
docker-compose up -d
echo "Waiting for services to be healthy..."
sleep 5
docker-compose ps
echo "Services started!"
echo Quiz Service: http://localhost:8086
echo H2 Console: http://localhost:8086/h2-console
echo FrontShip: http://localhost:5173/