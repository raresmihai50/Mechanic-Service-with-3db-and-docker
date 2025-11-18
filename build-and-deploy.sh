#!/bin/bash

echo "=========================================="
echo "Building Mechanic Application"
echo "=========================================="
echo
echo "Build + deploy se fac in Docker."
echo "Nu ai nevoie de Maven sau Java instalat local."
echo

echo "=========================================="
echo "Building Docker images and starting containers"
echo "=========================================="
echo

docker-compose up -d --build
if [ $? -ne 0 ]; then
  echo "Docker compose FAILED!"
  exit 1
fi

echo
echo "=========================================="
echo "Waiting for services to be ready..."
echo "=========================================="
echo

echo "Asteptam WildFly (cam 30s)..."
sleep 30

max_attempts=30
attempt=0
while [ $attempt -lt $max_attempts ]; do
  if curl -s http://localhost:8080 > /dev/null 2>&1; then
    echo "WildFly raspunde!"
    break
  fi
  attempt=$((attempt+1))
  echo "Attempt $attempt/$max_attempts: asteptam WildFly..."
  sleep 5
done

echo
echo "=========================================="
if [ $attempt -eq $max_attempts ]; then
  echo "WildFly poate sa nu fie complet gata. Verifica logurile:"
  echo "  docker-compose logs wildfly"
else
  echo "Application is ready!"
  echo "Acceseaza: http://localhost:8080/mechanic-app/"
fi
echo "=========================================="
echo
echo "Loguri WildFly: docker-compose logs -f wildfly"
echo "Opreste tot:   docker-compose down"
echo "Restart:       docker-compose restart wildfly"
echo
