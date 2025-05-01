# Use a lightweight Java image
FROM eclipse-temurin:21-jre-alpine

# Create app directory
WORKDIR /app

# Copy built jar to container
COPY fuel-tracker/build/libs/fuel-tracker.jar app.jar

# Environment variables for the app
ENV SPRING_PROFILES_ACTIVE=prod

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
