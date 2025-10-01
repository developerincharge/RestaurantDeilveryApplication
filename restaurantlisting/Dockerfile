FROM openjdk:21-jdk-slim

RUN mkdir -p /app
COPY target/*.jar /app/app.jar
WORKDIR /app

EXPOSE 9091

ENTRYPOINT ["java", "-jar", "app.jar"]
