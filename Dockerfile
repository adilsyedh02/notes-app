# ── Stage 1: Build ──────────────────────────────────────────────────────────
# Use a full JDK image to compile and package the app into a JAR file
FROM eclipse-temurin:17-jdk-alpine AS build

WORKDIR /app

# Copy Maven wrapper and pom.xml first (so dependencies are cached separately)
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Download all dependencies (this layer is cached unless pom.xml changes)
RUN ./mvnw dependency:go-offline -B

# Now copy your actual source code
COPY src src

# Build the JAR, skipping tests (tests need a DB connection we don't have here)
RUN ./mvnw package -DskipTests

# ── Stage 2: Run ────────────────────────────────────────────────────────────
# Use a smaller JRE-only image just to run the already-built JAR
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copy only the JAR from the build stage — nothing else
COPY --from=build /app/target/*.jar app.jar

# Expose port 8080 so Docker knows the app listens here
EXPOSE 8080

# Command that runs when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]