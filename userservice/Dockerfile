# Use OpenJDK 21 directly
FROM openjdk:21-jdk-slim
# Set working directory
# Copy the JAR file to the container
RUN mkdir -p /app
COPY target/*.jar /app/app.jar
WORKDIR /app

COPY target/*.jar opt/app.jar
# Run the application
EXPOSE 9093

ENTRYPOINT ["java", "-jar", "app.jar"]
