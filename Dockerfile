FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/employee-management-system.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]
