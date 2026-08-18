FROM eclipse-temurin:21-jre

WORKDIR /app
RUN rm -f /usr/bin/pebble
COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]