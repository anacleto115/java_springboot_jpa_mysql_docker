FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app

COPY /target/ssb_services-0.0.1-SNAPSHOT.jar /app/target/ssb_services-0.0.1-SNAPSHOT.jar

FROM eclipse-temurin:17-jre-jammy AS runtime
WORKDIR /app
COPY --from=build /app/target/ssb_services-0.0.1-SNAPSHOT.jar /app/ssb_services-0.0.1-SNAPSHOT.jar

WORKDIR /app
EXPOSE 9056
ENTRYPOINT ["java", "-jar", "/app/ssb_services-0.0.1-SNAPSHOT.jar"]