FROM openjdk:17

WORKDIR /app/readall/

COPY target/user-read-all-records*jar /app/readall/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]