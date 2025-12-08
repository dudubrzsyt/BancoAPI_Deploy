FROM ubuntu:latest AS build

RUN apt-get update
RUN apt-get openjdk-openjdk-17-jdk -y
COPY . .

RUN apt-get install maven -Y
RUN mvn clean install

FROM openjdk:17-jdk-slim

EXPOSE 8080

COPY --from-build /target/