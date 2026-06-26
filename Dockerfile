FROM eclipse-terumin:jdk-21
WORKDIR /app
COPY target/association-mapping-demo.jar app.jar
EXPOSE 8082
ENTRYPOINT["java","-jar","app.jar"]