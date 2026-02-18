# Step 1 : build with Maven
FROM eclipse-temurin:20-jdk-alpine AS build

WORKDIR /app

# Copy Maven wrapper + pom.xml
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Installing dependencies
RUN chmod +x mvnw
RUN ./mvnw dependency:go-offline -B

# Copy source code
COPY src ./src

# Jar compilation
RUN ./mvnw clean package -DskipTests

# Step 2 : runtime
FROM eclipse-temurin:20-jdk-alpine

WORKDIR /app

# Copy new Jar
COPY --from=build /app/target/quizB-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8086

ENTRYPOINT ["java", "-jar", "app.jar"]
