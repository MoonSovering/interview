FROM gradle:8.7-jdk21 AS build
WORKDIR /app

COPY . .


RUN chmod +x gradlew


RUN ./gradlew build --no-daemon

FROM eclipse-temurin:21-jre
EXPOSE 3600

COPY --from=build /app/build/libs/interview-0.0.1-SNAPSHOT.jar /app/interview-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java", "-jar", "/app/interview-0.0.1-SNAPSHOT.jar"]
