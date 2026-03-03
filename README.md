# Movies Api Documentation

The **Movies Api** is a robust REST API for managing a movie database using Spring Boot and JPA.

## 1. Overview

The **Movies API** is a RESTful web service built using Java Spring Boot that allows users to perform CRUD (Create, Read, Update, Delete) operations on a collection of movies. It serves as the backend for applications that manage or display movie data.

### Key Features

- **CRUD Operations:** View, Create, Edit and Delete
- **Filtering Functionality:** Filter By Genre, Release Year, Actors Name
- **Search Functionality:** Search Movies By Title
- **Jarkata Validation:** Validate Entitys
- **Pagination:** Pagination For Get Endpoints
- **Database Integration:** JPA And SQLITE

## 2. Setup And Installation Instructions (VS Code + Maven + Git)

### Prerequisites

Ensure the following tools are installed on your system:

- Java JDK 17+
- Maven
- Git
- Visual Studio Code
- VS Code Extensions:
    - Java Extension Pack (includes Language Support for Java, Maven, Spring Boot support)
    - Spring Boot Extension Pack (optional but recommended)

### Step-by-Step Instructions

1. Clone The Repository
    - Open terminal and type
    - git clone 
   

2. Open Project in VS Code
    - VS Code will auto-detect it's a Maven project and may prompt to import it. Click "Import Maven Projects" if prompted.

3. Build the Project
    - mvn clean install

4. Run the Application
    - mvn spring-boot:run

5. Once the app is running, go to:
    - http://localhost:8080/api/movies

## 3. Usage Guide

Api Testing Is Through Postman MovieDatabaseAPI.postman_collection.
A Postman collection covers all endpoints.

1. Make Sure You Have Postman App installed
    - You Can Download Postman App From The Following URL : https://www.postman.com/downloads/

2. Download Postman Collection MovieDatabaseAPI.postman_collection from the repository

3. Open Postman

4. On your Workspace Tab press Import

5. Drag and Drop Downloaded MovieDatabaseAPI.postman_collection

6. On MovieDatabaseAPI Press Run

- Send requests and examine the responses
- Check status codes (e.g., 200 for successful GET, 201 for successful POST)
- Verify response bodies contain expected data
- Test error scenarios
- Try to retrieve non-existent entities
- Attempt to create entities with invalid data
- Try to delete entities with existing relationships
