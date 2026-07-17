# ==========================
# Build Stage
# ==========================
FROM gradle:8.9-jdk21 AS builder

WORKDIR /app

# Copy Gradle files first (better layer caching)
COPY build.gradle.kts .
COPY settings.gradle.kts .
COPY gradle gradle

# Download dependencies
RUN gradle dependencies --no-daemon

# Copy source code
COPY src src

# Build application
RUN gradle bootJar --no-daemon

# ==========================
# Runtime Stage
# ==========================
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]