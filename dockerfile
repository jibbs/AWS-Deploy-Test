# Perfectly compatible everywhere, no BuildKit syntax required
FROM eclipse-temurin:21-jre-alpine

# Best practice: non-root user
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring

WORKDIR /app

# This copies your JAR no matter what the version is and renames it to app.jar
COPY AWS-backend-app/target/AWS-backend-app-*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]