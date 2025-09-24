FROM openjdk:17

WORKDIR /app/userdelete/

COPY target/user-delete*.jar /app/userdelete/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker"]