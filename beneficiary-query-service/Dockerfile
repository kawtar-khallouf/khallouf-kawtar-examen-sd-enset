FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY beneficiary-query-service/target/beneficiary-query-service-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
