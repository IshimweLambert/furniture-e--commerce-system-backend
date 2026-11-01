# furniture-e--commerce-system-backend

- Student: Ishimwe Lambert
- Student ID: 27546
- Project: Furniture E-Commerce System
- Course: INSY 8322 Web Technology and Internet (Mid-Term Project Examination)

Backend built with Spring Boot, Spring Data JPA and PostgreSQL.

## Run the API

1. Install Java 21 and PostgreSQL. Create an empty database named `furniture`.
2. In `src/main/resources/application.properties` set `spring.datasource.username` and `spring.datasource.password` for your PostgreSQL.
3. From the project root run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`). The API starts on http://localhost:8080 and Hibernate creates the tables.
4. Import `furniture-e--commerce-system-midterm.postman_collection.json` into Postman. Enter the Step 0 seed data through the save endpoints, run the requests of folder "0 Setup" first, then the requests of each part (named by requirement ID: A2, B1, C4, D2, ...).
