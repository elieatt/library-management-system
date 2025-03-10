# Library Management System API

## Overview

This project is a RESTful API for managing a library system. It allows users to manage books, patrons, and borrowing records.

## Key Features

-   CRUD operations for Books and Patrons.
-   Borrow and return functionality for books.
-   H2 file-based database for lightweight persistence.
-   Clear error handling and input validation.
-   AOP-based logging for tracking controller and service method calls and exceptions.
-   Caching for improved performance on frequently accessed data (Books and Patrons).
-   Unit tests for all controllers and services.
-   Postman collection for easy API interaction (`Library-management-system.postman_collection.json`).
-   Fully Dockerized for easy build and execution.

---

## Entity Relationship Diagram (ERD)

![ERD](ERD.png)

---

## Getting Started

### Prerequisites

-   **Docker** (required)
-   **Postman** (optional, for testing API requests)

### Running the Application

1. **Clone the repository:**

    ```bash
    git clone https://gitlab.com/elie111/library-management-system.git
    cd library-management-system
    ```

2. **Build and start the application using Docker:**

    ```bash
    docker compose build
    docker compose up -d
    ```

3. **Access the API at:**

    ```
    http://localhost:8080
    ```

4. **Import Postman collection**
    - Open Postman.
    - Import the file `Library-management-system.postman_collection.json` for a full list of API endpoints.

### Stopping the Application

To stop and remove the running container, run:

```bash
docker compose down
```

**Note:** The database is stored as a file inside the container, so shutting down the application will remove all stored data.

---

## API Endpoints

Below are the key API endpoints. A complete list of endpoints is available in the Postman collection.

### Books

#### Create a New Book

**POST** `/api/books`

-   Request body:

    ```json
    {
        "title": "Book Title",
        "author": "Author Name",
        "publicationYear": 2023,
        "isbn": "123-456-789"
    }
    ```

-   Response:
    ```json
    {
        "id": 1,
        "title": "Book Title",
        "author": "Author Name",
        "publicationYear": 2023,
        "isbn": "123-456-789"
    }
    ```

### Patrons

#### Create a New Patron

**POST** `/api/patrons`

-   Request body:

    ```json
    {
        "name": "John Cena",
        "contactInfo": "johncena@wwe.com"
    }
    ```

-   Response:
    ```json
    {
        "id": 1,
        "name": "John Cena",
        "contactInfo": "johncena@example.com"
    }
    ```

### Borrowing Records

#### Borrow a Book

**POST** `/api/borrow/{bookId}/patron/{patronId}`

-   Response:
    ```json
    {
        "id": 1,
        "bookId": 1,
        "patronId": 1,
        "borrowDate": "2025-03-10",
        "returnDate": null
    }
    ```

#### Return a Book

**PUT** `/api/return/{bookId}/patron/{patronId}`

-   Response:
    ```json
    {
        "id": 1,
        "bookId": 1,
        "patronId": 1,
        "borrowDate": "2025-03-10",
        "returnDate": "2025-03-15"
    }
    ```

---

## Testing

To run unit tests:

For Linux/macOS:

```bash
./gradlew test
```

For Windows:

```bash
./gradlew.bat test
```

---
