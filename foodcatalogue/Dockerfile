# Use OpenJDK 21 directly
FROM openjdk:21-jdk-slim

RUN mkdir -p /app

# Set working directory
WORKDIR /app
# Copy the JAR file to the container
COPY target/*.jar /app/app.jar

EXPOSE 9092

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
