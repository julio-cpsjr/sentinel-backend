FROM eclipse-temurin:17-jdk-alpine

WORKDIR /sentinel-backend

COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/target/app.jar"]