FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY mcp-tools-service/target/mcp-tools-service-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
