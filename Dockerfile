FROM maven:3-amazoncorretto-25-alpine AS build
WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src src
RUN mvn clean package -DskipTests

FROM amazoncorretto:25-alpine

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
