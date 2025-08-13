# Stage 1 - Build
FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn dependency:go-offline
RUN mvn clean package -DskipTests

# Stage 2 - Run
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=build /app/target/selfwise.jar ./selfwise.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "selfwise.jar"]
