FROM openjdk:17-jdk-slim
WORKDIR /app
EXPOSE 8080
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .
COPY src ./src
RUN ./mvnw clean install -DskipTests
RUN mv target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]

