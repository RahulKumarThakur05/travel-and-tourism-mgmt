# Travel & Tourism Management System

A Java desktop application developed as a college project to demonstrate customer management, travel packages, hotel bookings and relational database access.

## Features

- Account registration, login and password recovery screens
- Customer profile creation, updates, viewing and deletion
- Travel package creation, browsing and booking
- Hotel browsing, booking and viewing reservations
- Destination and ticket views
- Payment-related screens (demo implementation; not intended for real payments)

## Technology

| Component | Technology |
| --- | --- |
| Application | Java desktop UI (Swing) |
| Database access | JDBC and MySQL |
| Build | Apache Ant / NetBeans project configuration |

## Repository structure

- `src/travel/management/system/`: application classes, UI screens and the database connection helper (`Conn.java`)
- `Database.txt`: database setup reference
- `nbproject/`, `build.xml`: NetBeans/Ant build configuration
- `manifest.mf`: Java application manifest

## Local setup

1. Clone the repository and open it in NetBeans or another Java IDE with Ant support.
2. Install a compatible JDK and MySQL. In the project Libraries settings, remove broken machine-specific references to old Connector/J and rs2xml JARs, and add one compatible MySQL Connector/J driver from your own machine. The customer table now uses standard Swing/JDBC code instead of rs2xml.
3. Review `Database.txt` and run it against a disposable local MySQL instance to initialize the `tms8` database. Use a dedicated local test account with access to that database.
4. Configure the following environment variables for the process that launches the application; do not edit `Conn.java` or commit credentials.

| Variable | Purpose | Default |
| --- | --- | --- |
| `TMS_DB_URL` | JDBC connection URL | `jdbc:mysql://localhost:3306/tms8` |
| `TMS_DB_USER` | Local database account | `root` (local fallback only) |
| `TMS_DB_PASSWORD` | Password for that account | Empty (local fallback only) |

5. Build the project with the IDE or Ant, then run the configured entry point `travel.management.system.tms`. Ensure the JVM inherits the environment variables and the MySQL driver is on the runtime classpath.

This is a college demonstration project, not a production system. Use synthetic data and never put real credentials or personal data into the repository. The latest customer-table changes compile and pass headless result-set checks; a live MySQL/Swing end-to-end run is still required.

## Author

Rahul Kumar Thakur · [GitHub](https://github.com/RahulKumarThakur05) · [Portfolio](https://rahuldev.pages.dev/)
