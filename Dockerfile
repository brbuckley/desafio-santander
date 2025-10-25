FROM openjdk:11

COPY app/target/desafio.jar /target/desafio.jar

EXPOSE 8080

CMD ["java","-jar","-Dspring.profiles.active=deploy","/target/desafio.jar"]