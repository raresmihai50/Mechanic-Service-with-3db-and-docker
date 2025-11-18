#!/bin/bash

echo "Waiting for WildFly to start..."
until curl -s http://localhost:9990/management > /dev/null 2>&1; do
    sleep 1
done

echo "WildFly is ready. Configuring datasources..."
sleep 5

/opt/jboss/wildfly/bin/jboss-cli.sh --connect --file=/opt/jboss/wildfly/bin/configure-datasources.cli

echo "Datasources configured successfully!"
