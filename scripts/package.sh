#!/bin/zsh

rm -rf server
mkdir -p server

cd ../
mvn clean package -DskipTests

cp ./target/*.jar ./scripts/server/server.jar

cp  ./src/main/resources/*.properties ./scripts/server/
cp  ./src/main/resources/*.xml ./scripts/server/