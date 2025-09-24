FROM openjdk:17

WORKDIR /app/user-login/

COPY target/user-login*.jar /app/user-login/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]