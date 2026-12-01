# ============================================================
# Stage 1: Build the WAR with Maven
# ============================================================
FROM eclipse-temurin:17-jdk AS build

# Install Maven
RUN apt-get update && \
    apt-get install -y maven wget && \
    rm -rf /var/lib/apt/lists/*

# Set working directory
WORKDIR /app

# Copy Maven project and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -q

# Copy source code and build the WAR package
COPY src ./src
RUN mvn clean package -DskipTests

# ============================================================
# Stage 2: Run on Tomcat (Jakarta EE / Servlet 6.0 compatible)
# ============================================================
FROM tomcat:10.1-jdk17-temurin

# Copy the built WAR into Tomcat's webapps directory
COPY --from=build /app/target/ROOT.war /usr/local/tomcat/webapps/

# Expose Tomcat port
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]

