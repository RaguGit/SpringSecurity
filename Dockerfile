FROM eclipse-temurin:25-jdk
COPY target/*.jar JWTAthentication.jar
EXPOSE 8085
ENTRYPOINT ["java","-jar","JWTAthentication.jar"]