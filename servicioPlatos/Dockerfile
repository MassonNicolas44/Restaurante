FROM eclipse-temurin:25-jdk-alpine
ARG JAR_FILE=target/servicioPlatos-0.0.1.jar
COPY ${JAR_FILE} app_servicioPlatos.jar
ENTRYPOINT ["java","-jar","app_servicioPlatos.jar"]