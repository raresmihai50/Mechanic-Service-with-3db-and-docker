#!/bin/bash

# Pornim WildFly în background
/opt/jboss/wildfly/bin/standalone.sh -b 0.0.0.0 -bmanagement 0.0.0.0 &
WILDFLY_PID=$!

# Așteptăm să pornească management-ul folosind jboss-cli (mai fiabil)
echo "Waiting for WildFly management interface..."
max_attempts=60
attempt=0
while [ $attempt -lt $max_attempts ]; do
    if /opt/jboss/wildfly/bin/jboss-cli.sh -c "ls /core-service=management" > /dev/null 2>&1; then
        echo "WildFly management interface is ready."
        break
    fi
    attempt=$((attempt + 1))
    sleep 2
done

if [ $attempt -eq $max_attempts ]; then
    echo "ERROR: WildFly management interface failed to start."
    exit 1
fi

echo "Configuring datasources..."

# Configurăm datasources
/opt/jboss/wildfly/bin/jboss-cli.sh --connect --file=/opt/jboss/wildfly/bin/configure-datasources.cli

if [ $? -eq 0 ]; then
    echo "Datasources configured successfully!"
    
    # PAS CRITIC: Deploiem aplicatia (WAR) manual
    echo "Waiting 40 seconds for Oracle DDL readiness..."
    sleep 30
    echo "Deploying mechanic-app.war from /tmp..."
    /opt/jboss/wildfly/bin/jboss-cli.sh --connect --command="deploy /tmp/mechanic-app.war --name=mechanic-app.war"
    
    if [ $? -eq 0 ]; then
        echo "Deployment successful. Application ready at http://localhost:8080/mechanic-app"
    else
        echo "ERROR: Deployment failed. Check server logs."
        kill $WILDFLY_PID
        exit 1
    fi
else
    echo "Warning: Datasource configuration may have failed. Check logs."
    kill $WILDFLY_PID
    exit 1
fi

# Ținem WildFly în viață
wait $WILDFLY_PID