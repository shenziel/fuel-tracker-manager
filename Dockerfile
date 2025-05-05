# Use a lightweight Java image
FROM eclipse-temurin:17-jdk-alpine AS build

# Create app directory
WORKDIR /app

# Copy Gradle build files and wrapper
COPY build.gradle settings.gradle gradlew gradlew.bat ./
COPY gradle ./gradle

# Pre-download dependencies
RUN ./gradlew dependencies --no-daemon || true

# Copy the rest of the project
COPY . .

# Build the application
RUN ./gradlew bootJar

# ----------------------------

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]