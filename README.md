# Library Management System

A console-based Library Management System built using Java, JDBC, and MySQL. This project demonstrates core Java programming, database connectivity, SQL operations, and layered application architecture.

## Technologies Used

- Java
- JDBC
- MySQL
- Maven
- Git and GitHub

## Features

### Book Management
- Add books
- View all books
- Search books by ID
- Update book details
- Delete books

### User Management
- Register users
- View all users
- Search users by ID
- Update user details
- Delete users

### Borrowing Management
- Borrow books
- Return books
- View borrowing history
- Track available copies
- Prevent borrowing when no copies are available
- Prevent returning the same book twice

## Project Structure

```text
src/main/java/com/library/
├── App.java
├── model/
├── dao/
├── service/
└── util/
```

## Prerequisites

- JDK 25 or later
- Apache Maven
- MySQL Server
- MySQL Workbench (optional)

## Database Setup

1. Create a MySQL database named `library_management`.
2. Create the `books`, `users`, and `borrow_records` tables.
3. Configure your MySQL connection credentials using environment variables.

Set the database password in PowerShell:

```powershell
$env:LIBRARY_DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

The application reads the password using the `LIBRARY_DB_PASSWORD` environment variable.

## Run the Project

Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate into the project folder:

```bash
cd library-management-system
```

Compile the project:

```bash
mvn clean compile
```

Run the application:

```bash
mvn exec:java "-Dexec.mainClass=com.library.App"
```

## Architecture

The project follows a layered structure:

- **Model:** Represents application data.
- **DAO:** Handles database operations.
- **Service:** Contains business logic and validation.
- **Util:** Provides database connection functionality.
- **App:** Handles console interaction.

## Future Improvements

- Convert the console application into a Spring Boot REST API.
- Introduce Spring Data JPA and Hibernate.
- Add automated unit and integration tests.
- Implement authentication and authorization.