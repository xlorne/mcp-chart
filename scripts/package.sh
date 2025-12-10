#!/bin/zsh

rm -rf server
mkdir -p server

cd ../web
pnpm i
pnpm run build

rm -rf ../src/main/resources/static/
mkdir -p ../src/main/resources/static/
cp -r dist/* ../src/main/resources/static/

cd ../
mvn clean package -DskipTests

cp ./target/*.jar ./scripts/server/server.jar

cp  ./src/main/resources/*.properties ./scripts/server/
cp  ./src/main/resources/*.xml ./scripts/server/