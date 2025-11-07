
# syntax=docker/dockerfile:1
FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app
COPY target/app.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-XX:+UseZGC","-Xms256m","-Xmx512m","-jar","/app/app.jar"]
