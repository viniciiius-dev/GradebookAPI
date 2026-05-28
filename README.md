# 📚 GradebookAPI

A RESTful API developed with Spring Boot for managing academic records, handling student registration, subjects, and grade entries.

---

## 🛠️ Technologies Used

* **Language:** Java 25
* **Framework:** Spring Boot 4.0.6
* **Persistence:** Spring Data JPA / Hibernate
* **Database:** PostgreSQL
* **Validation:** Jakarta Validation

---

## ⚙️ Business Rules and Code Structure

For organization purposes and to study Spring ecosystem tools, the project was structured with the following criteria:

* **Layered Architecture:** Clear separation of concerns between `Controller` (HTTP routes), `Service` (business logic), and `Repository` (database queries).
* **Java Records:** Creation and update endpoints use *Records* as Data Transfer Objects (DTOs) to isolate database entities from the web layer.
* **Validation:** Incoming data goes through strict validation (`@NotBlank`, `@Min`, `@Max`) to ensure inconsistent data (such as grades outside the 0 to 10 range) is not processed.
* **Grade Restriction:** There is a composite unique constraint (`UniqueConstraint`) in the database that prevents a student from having duplicate grade entries for the same subject.
* **Recursion Handling:** Bidirectional mappings between tables use Jackson annotations (`@JsonIgnore`) to prevent infinite loops during JSON serialization.

---

## 🔗 Endpoints

### Students (`/student`)
* `GET /student` - Lists all students.
* `GET /student/{id}` - Finds a student by ID.
* `POST /student` - Registers a new student.
* `PATCH /student/{id}/name` - Updates a student's name.
* `PATCH /student/{id}/email` - Updates a student's email.
* `DELETE /student/{id}` - Removes a student and their linked records.

### Grades (`/grade`)
* `GET /grade/{studentId}` - Lists all grades for a specific student.
* `POST /grade` - Submits a grade for a student in a specific subject.
* `PATCH /grade/{gradeId}` - Modifies an existing grade value.

### Subjects (`/subject`)
* `GET /subject` - Lists all available subjects.

---

## 🚀 How to Run Locally

1. Clone the repository:
   ```bash
   git clone [https://github.com/viniciiius-dev/GradebookAPI.git](https://github.com/viniciiius-dev/GradebookAPI.git)
2. Configure your PostgreSQL (or other DB) credentials in src/main/resources/application.properties:
   ```
   spring.datasource.url=jdbc:postgresql://localhost:5432/your_database_name
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```
3. Run via terminal (or run GradebookApplicationApi.java through your preferred IDE):  
    ```
    /mvnw spring-boot:run
