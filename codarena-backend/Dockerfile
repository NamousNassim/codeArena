# Stage 1: Build the application and extract layers
FROM eclipse-temurin:25-jdk-noble AS builder
WORKDIR /build

# Copy Maven wrapper and pom.xml first to cache dependencies
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

# Copy source code and build the executable JAR
COPY src src
RUN ./mvnw clean package -DskipTests -B

FROM eclipse-temurin:25-jre-noble
WORKDIR /app

RUN useradd --system --uid 10001 spring
COPY --from=builder /build/target/*.jar /app/app.jar

USER spring
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]