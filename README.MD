## Simple API - CAME Challenge 4

#### This project is a simple REST API with developed as a Spring Boot application. The tech Stack included 

* MySQL as DB
* Spring Boot with necessary dependencies.
* Hibernate as ORM
### Work Flow
1. Fetch JSON from a public API
2. Parse & map into a Person DTO
3. Store into MySQL (truncate table before insert)
4. Print the total inserted record count

### Features
Fetches JSON array from:
https://microsoftedge.github.io/Demos/json-dummy-data/64KB.json

Maps each element to:

* id
* name
* language
* bio
* version

#### Clears the table before insertion (idempotent ETL)
#### Uses WebClient (non-blocking HTTP client)
#### Inserts into MySQL using Spring Data JPA
#### DB configuration is NOT hard-coded — loaded via application.properties or environment variables
#### Handles errors (network, DB, invalid JSON)

### Prerequisites
* Java 17+
* Maven 3+
* MySQL 8+
* Internet connection (to fetch remote JSON)

### Configuration
#### Less configurations and Database credentials must be supplied through properties:
* spring.datasource.url=jdbc:mysql://localhost:3306/challenge4
* spring.datasource.username=${DB_USER}
* spring.datasource.password=${DB_PASS}
* spring.jpa.hibernate.ddl-auto=update

### Run the Spring Boot application

* mvn spring-boot:run

#### Test API Endpoint (When run as localhost- Dev)

* http://localhost:8045/persondata/api/v1/persons

[Licence](Licence.txt)


