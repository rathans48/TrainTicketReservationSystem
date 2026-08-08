# Train Ticket Reservation System

An end-to-end **relational database desktop application** for automated train scheduling and passenger record management, built with Java Swing and backed by a MySQL database via JDBC.

---

## What It Does

- Manages train schedules, seat availability, and passenger booking records through a desktop GUI
- Provides an intuitive interface (Java Swing) with custom layouts and input validation to prevent bad data entry
- Executes optimized, multi-table `SQL JOIN` queries via secure, stateful JDBC connections to keep passenger and schedule data in sync

---

## Tech Stack

| Component | Technology |
|---|---|
| Language | Java |
| GUI | Java Swing |
| Database | MySQL |
| DB Connectivity | JDBC |
| Build | NetBeans project (Ant-based build via `build.xml`) |

---

## Repo Structure

```
TrainTicketReservationSystem/
├── src/            # Java source files — GUI forms, JDBC data access, business logic
├── build/          # Compiled build output
├── dist/           # Distributable JAR output
├── nbproject/      # NetBeans project configuration
├── build.xml       # Ant build script
└── manifest.mf     # JAR manifest
```

---

## Running Locally

1. Set up a local MySQL instance and create the database schema (add your `.sql` schema file to the repo if not already included, and reference it here).
2. Update the JDBC connection string, username, and password in the relevant Java DB-connection class under `src/`.
3. Open the project in **NetBeans** (recommended, since this is a NetBeans-generated project) or build directly via Ant:
   ```bash
   ant build
   ant run
   ```

---

## Key Design Notes

- Uses **stateful JDBC connections** rather than reconnecting per query, reducing overhead on repeated multi-table lookups.
- GUI input validation is handled at the form level before any query is executed, to keep bad data out of the database rather than catching it after the fact.

---

## Status

Academic project (Nov 2025) — complete.
