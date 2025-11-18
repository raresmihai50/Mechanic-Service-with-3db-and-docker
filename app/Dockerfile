# Stage 1: Build the application (Folosim Java 11, conform pom.xml)
FROM maven:3.8.6-openjdk-11 AS builder

WORKDIR /app

# Copiem pom.xml și sursa pentru un build eficient
COPY pom.xml .
COPY src ./src

# Construim aplicația (WAR-ul va fi numit mechanic-app.war)
RUN mvn clean package -DskipTests

# Stage 2: Build WildFly image with application and drivers
FROM quay.io/wildfly/wildfly:26.1.3.Final-jdk11

# Setăm user la root pentru a putea instala și configura
USER root

# Numele de domeniu al modulelor din WildFly CLI (pentru datasources)
ENV PG_MOD_NAME=org.postgresql
ENV MSSQL_MOD_NAME=com.microsoft.sqlserver
ENV ORA_MOD_NAME=com.oracle

# --- 1. INSTALARE DRIVERE JDBC ca module WildFly ---

# Funcție utilitară pentru a crea calea corectă a modulului WildFly (ex: org/postgresql)
RUN PG_PATH=$(echo $PG_MOD_NAME | tr . /) && \
    MSSQL_PATH=$(echo $MSSQL_MOD_NAME | tr . /) && \
    ORA_PATH=$(echo $ORA_MOD_NAME | tr . /) && \
    \
    # 1.1. PostgreSQL Driver (FIXED TYPO: >> module.xml)
    mkdir -p /opt/jboss/wildfly/modules/$PG_PATH/main && \
    cd /opt/jboss/wildfly/modules/$PG_PATH/main && \
    curl -L -o postgresql-42.6.0.jar https://repo1.maven.org/maven2/org/postgresql/postgresql/42.6.0/postgresql-42.6.0.jar && \
    echo '<?xml version="1.0" encoding="UTF-8"?>' > module.xml && \
    echo '<module xmlns="urn:jboss:module:1.9" name="'$PG_MOD_NAME'">' >> module.xml && \
    echo '    <resources>' >> module.xml && \
    echo '        <resource-root path="postgresql-42.6.0.jar"/>' >> module.xml && \
    echo '    </resources>' >> module.xml && \
    echo '    <dependencies>' >> module.xml && \
    echo '        <module name="javax.api"/>' >> module.xml && \
    echo '        <module name="javax.transaction.api"/>' >> module.xml && \
    echo '    </dependencies>' >> module.xml && \
    echo '</module>' >> module.xml && \
    \
    # 1.2. MSSQL Driver
    mkdir -p /opt/jboss/wildfly/modules/$MSSQL_PATH/main && \
    cd /opt/jboss/wildfly/modules/$MSSQL_PATH/main && \
    curl -L -o mssql-jdbc-12.4.2.jre11.jar https://repo1.maven.org/maven2/com/microsoft/sqlserver/mssql-jdbc/12.4.2.jre11/mssql-jdbc-12.4.2.jre11.jar && \
    echo '<?xml version="1.0" encoding="UTF-8"?>' > module.xml && \
    echo '<module xmlns="urn:jboss:module:1.9" name="'$MSSQL_MOD_NAME'">' >> module.xml && \
    echo '    <resources>' >> module.xml && \
    echo '        <resource-root path="mssql-jdbc-12.4.2.jre11.jar"/>' >> module.xml && \
    echo '    </resources>' >> module.xml && \
    echo '    <dependencies>' >> module.xml && \
    echo '        <module name="javax.api"/>' >> module.xml && \
    echo '        <module name="javax.transaction.api"/>' >> module.xml && \
    echo '    </dependencies>' >> module.xml && \
    echo '</module>' >> module.xml && \
    \
    # 1.3. Oracle Driver (FIXED TYPO: >> module.xml)
    mkdir -p /opt/jboss/wildfly/modules/$ORA_PATH/main && \
    cd /opt/jboss/wildfly/modules/$ORA_PATH/main && \
    curl -L -o ojdbc11-21.7.0.0.jar https://repo1.maven.org/maven2/com/oracle/database/jdbc/ojdbc11/21.7.0.0/ojdbc11-21.7.0.0.jar && \
    echo '<?xml version="1.0" encoding="UTF-8"?>' > module.xml && \
    echo '<module xmlns="urn:jboss:module:1.9" name="'$ORA_MOD_NAME'">' >> module.xml && \
    echo '    <resources>' >> module.xml && \
    echo '        <resource-root path="ojdbc11-21.7.0.0.jar"/>' >> module.xml && \
    echo '    </resources>' >> module.xml && \
    echo '    <dependencies>' >> module.xml && \
    echo '        <module name="javax.api"/>' >> module.xml && \
    echo '        <module name="javax.transaction.api"/>' >> module.xml && \
    echo '    </dependencies>' >> module.xml && \
    echo '</module>' >> module.xml


# --- 2. CONFIGURARE și DEPLOYMENT ---

# Copiem scripturile CLI in directorul bin
COPY docker-config/configure-datasources.cli /opt/jboss/wildfly/bin/
COPY docker-config/entrypoint.sh /opt/jboss/wildfly/bin/

# Mutăm WAR-ul într-un loc temporar (/tmp)
COPY --from=builder /app/target/mechanic-app.war /tmp/mechanic-app.war

# Setează permisiunile
RUN chown -R jboss:jboss /opt/jboss/wildfly/modules && \
    chown -R jboss:jboss /opt/jboss/wildfly/bin/*.cli && \
    chown -R jboss:jboss /opt/jboss/wildfly/bin/entrypoint.sh && \
    chmod +x /opt/jboss/wildfly/bin/entrypoint.sh

# Schimbăm înapoi la utilizatorul JBoss
USER jboss

# Folosim entrypoint-ul pentru a configura DS-urile, apoi a deploy-a aplicația
ENTRYPOINT ["/opt/jboss/wildfly/bin/entrypoint.sh"]