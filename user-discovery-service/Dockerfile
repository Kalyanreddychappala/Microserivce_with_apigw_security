FROM openjdk:17

WORKDIR /app/discovery/

COPY target/user-discovery-service*.jar /app/discovery/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar" ]