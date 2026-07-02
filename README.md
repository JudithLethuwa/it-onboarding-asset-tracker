# IT Onboarding & Asset Tracker

A Java console application that manages employee onboarding and IT asset
allocation, backed by a real SQL database (SQLite via JDBC).

This project mirrors the IT Onboarding and Procurement tracker I built in
Power BI during my internship at Hellmann Worldwide Logistics — rebuilt here
as a standalone application, with the actual database schema, SQL queries,
and application logic written from scratch in Java.

## Features

- Add, list, and search employees
- Add and list IT assets (laptops, monitors, phones, etc.)
- Assign assets to employees and return them to stock
- Update onboarding status (Pending → In Progress → Completed)
- Inventory summary using an aggregate SQL query (`GROUP BY`)
- Asset list uses a `LEFT JOIN` to show which employee holds each asset

## Tech stack

- Java 17+ (uses modern switch expressions and text blocks)
- JDBC
- SQLite (file-based, no server setup required)
- Plain JDBC (no ORM) — all SQL is hand-written, to demonstrate direct SQL skill

## Project structure

```
src/
  Main.java         - menu-driven console UI
  Database.java     - connection handling and schema creation
  Employee.java     - employee model
  Asset.java        - asset model
  EmployeeDAO.java  - SQL operations for employees
  AssetDAO.java     - SQL operations for assets (including the join/aggregate queries)
lib/
  sqlite-jdbc.jar    - SQLite JDBC driver
  slf4j-api.jar      - logging API required by the driver
  slf4j-nop.jar      - no-op logging implementation (keeps console output clean)
data/
  tracker.db         - created automatically on first run
```

## How to run

**Requirements:** JDK 17 or later installed and on your PATH.

On Linux/Mac:

```bash
chmod +x run.sh
./run.sh
```

On Windows:

```cmd
run.bat
```

Or manually:

```bash
mkdir -p out data
javac -d out src/*.java
java -cp "out:lib/sqlite-jdbc.jar:lib/slf4j-api.jar:lib/slf4j-nop.jar" Main
```

The database file is created automatically at `data/tracker.db` the first
time you run the app — no separate database server is needed.

## Why I built this

I wanted a project that proved I can work with relational data and write
real SQL — not just describe it on a CV. This app covers the full CRUD
lifecycle (Create, Read, Update, Delete), a foreign key relationship between
two tables, a join query, and an aggregate query, all written with plain
JDBC so the SQL itself is fully visible and auditable in the code.

## Possible next steps

- Add input validation (e.g. reject duplicate asset tags with a friendly message)
- Add unit tests for the DAO classes
- Swap the console UI for a small JavaFX or Spring Boot REST front end
- Add a "history" table to log status changes over time
