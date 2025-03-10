# Build Stage
FROM openjdk:17-jdk-slim as builder

# Set the working directory in the container
WORKDIR /app

# Copy Gradle wrapper and build files
COPY gradlew gradlew.bat /app/
COPY gradle /app/gradle
COPY build.gradle /app/
COPY settings.gradle /app/

# Make the Gradle wrapper executable
RUN chmod +x gradlew

# Copy the whole project and build it
COPY . /app/

# Run Gradle to build the JAR file
RUN ./gradlew build --no-daemon

# Final Stage
FROM openjdk:17-jdk-slim

# Set working directory in the container
WORKDIR /app

# Copy the JAR file from the builder stage
COPY --from=builder /app/build/libs/*.jar /app/library-management-system.jar

# Expose port 8080 to the outside world
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/app/library-management-system.jar"]
