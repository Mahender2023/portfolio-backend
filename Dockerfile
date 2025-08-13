FROM openjdk:17-slim
WORKDIR /app
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN ./mvnw dependency:go-offline
COPY src ./src
RUN ./mvnw package -DskipTests
ENTRYPOINT ["java","-jar","target/portfolio-api-0.0.1-SNAPSHOT.jar"]