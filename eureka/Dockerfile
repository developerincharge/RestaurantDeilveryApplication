# Use OpenJDK 21 directly
FROM openjdk:21-jdk-slim
# Set working directory
# Copy the JAR file to the container
RUN mkdir -p /app
COPY target/*.jar /app/app.jar
WORKDIR /app

EXPOSE 8761

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
