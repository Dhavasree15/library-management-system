# Library Management System

A console-based Library Management System written in Java. Data is stored in a local SQLite database using JDBC, so it is kept between runs.

## Features

- Add books and register members
- Issue a book to a member and return it
- Search books by title (case-insensitive, partial match)
- List all books with their status (available or issued to a member)
- Business rules with clear error messages:
  - a book cannot be issued twice
  - a member can hold at most 3 books at a time
  - duplicate book or member ids are rejected
  - only the member who borrowed a book can return it

## Tech Stack

- Java 14 or newer
- JDBC
- SQLite (`sqlite-jdbc` driver)

## Project Structure

```
Library Management/
├── lib/                  # SQLite JDBC jar goes here (not committed)
└── src/
    ├── Main.java         # Console menu
    ├── model/
    │   ├── Book.java
    │   └── Member.java
    ├── dao/
    │   ├── Database.java # Connection and table creation
    │   ├── BookDao.java  # SQL for the books table
    │   └── MemberDao.java# SQL for the members table
    └── service/
        └── LibraryService.java  # Business rules
```

The code is split into layers: `Main` handles input and output, `LibraryService` holds the rules, and the DAO classes hold all SQL.

## Database Design

| Table | Columns |
|---|---|
| `books` | `id` (primary key), `title`, `author`, `issued_to` |
| `members` | `id` (primary key), `name` |

`issued_to` is `NULL` when a book is available, otherwise it holds the id of the member who borrowed it.

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/Dhavasree15/library-management-system.git
cd library-management-system
```

### 2. Download the SQLite JDBC driver

The jar is not stored in the repo. Create a `lib` folder and download it:

```bash
mkdir lib
curl -L -o lib/sqlite-jdbc-3.54.1.0.jar https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.54.1.0/sqlite-jdbc-3.54.1.0.jar
```

You can also download `sqlite-jdbc-3.54.1.0.jar` from [Maven Central](https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.54.1.0/) and place it in `lib/`.

### 3. Compile and run

Run these from inside the `src` folder:

```bash
cd src
javac -cp ".:../lib/*" Main.java model/*.java dao/*.java service/*.java
java -cp ".:../lib/*" Main
```

On Windows, use `;` instead of `:` in the classpath: `-cp ".;../lib/*"`.

A `library.db` file is created in `src/` on first run.

## Sample Menu

```
--- Library Menu ---
1. Add book
2. Add member
3. Issue book
4. Return book
5. Search book by title
6. List all books
0. Exit
Choose:
```

## Possible Improvements

- Due dates and late fines
- Unit tests for `LibraryService` with JUnit
- Spring Boot REST API with a web frontend
- A Swing or JavaFX desktop interface

## Author

[Dhavasree15](https://github.com/Dhavasree15)
