
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target/user-details.jar user-details.jar
EXPOSE 9898
ENTRYPOINT ["java","-jar","user-details.jar"]