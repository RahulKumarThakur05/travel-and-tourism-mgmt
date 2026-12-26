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
2. Install a compatible JDK, MySQL and MySQL Connector/J. Add the driver to the project classpath if needed.
3. Review `Database.txt` and initialize a local test database. Configure the connection in `Conn.java` for that database; use a local test account and never commit credentials.
4. Build the project with the IDE or Ant, then run the application entry point configured in the project.

The repository preserves the original college project. The current README documents the source structure; runtime behavior has not been re-tested as part of this documentation update. Use sample data only.

## Author

Rahul Kumar Thakur · [GitHub](https://github.com/RahulKumarThakur05) · [Portfolio](https://rahuldev.pages.dev/)
