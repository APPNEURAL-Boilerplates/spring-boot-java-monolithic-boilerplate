.PHONY: dev test build check package run docker-up docker-down

dev:
	mvn spring-boot:run

test:
	mvn test

build:
	mvn clean compile

check:
	mvn clean test

package:
	mvn clean package

run:
	java -jar target/spring-boot-java-monolithic-boilerplate-0.1.0.jar

docker-up:
	docker compose up --build

docker-down:
	docker compose down
