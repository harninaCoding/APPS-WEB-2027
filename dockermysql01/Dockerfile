FROM amazoncorretto:21
ADD target/dockermysql00-0.0.1-SNAPSHOT.jar springmysql.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "springmysql.jar"]