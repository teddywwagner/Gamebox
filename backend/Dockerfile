FROM openjdk:17-jdk-alpine
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN ./mvnw dependency:go-offline
RUN ./mvnw clean package -DskipTests
EXPOSE 8080
CMD ["java", "-jar", "target/gamebox-backend-0.0.1-SNAPSHOT.jar"]