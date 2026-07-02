FROM eclipse-temurin:21-jdk-alpine

COPY target/vjezba2-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8888

ENTRYPOINT ["java","-jar","/app.jar"]