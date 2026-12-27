FROM --platform=$BUILDPLATFORM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src
COPY pom.xml .
COPY src src
RUN mvn -B -ntp -DfailIfNoTests=true clean verify

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /src/target/calculator.jar .
USER 10001
ENTRYPOINT ["java", "-jar", "calculator.jar"]
CMD ["1250", "15"]
