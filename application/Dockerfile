# Build the WAR with Java 17 and Maven, then deploy it to Tomcat 9.
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

FROM tomcat:9.0-jdk17-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /build/target/school-management.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
