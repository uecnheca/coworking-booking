FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/*.jar app.jar

ENV JAVA_OPTS="-Xmx512m -Xms256m"

COPY wait-for-it.sh /wait-for-it.sh
RUN chmod +x /wait-for-it.sh

ENTRYPOINT ["sh", "-c", "/wait-for-it.sh postgres:5432 -- java $JAVA_OPTS -jar app.jar"]