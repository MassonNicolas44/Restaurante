FROM eclipse-temurin:25-jdk-alpine
ARG JAR_FILE=target/servicioIngredientes-0.0.1.jar
COPY ${JAR_FILE} app_servicioIngredientes.jar
ENTRYPOINT ["java","-jar","app_servicioIngredientes.jar"]