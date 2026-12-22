FROM eclipse-temurin:17-jre

WORKDIR /school

COPY target/*.jar school.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "school.jar"]