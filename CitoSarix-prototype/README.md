# CitoSarix - P4 development starter

This is a setup scaffold, not a completed P4 prototype. No P3 business use case is implemented yet.

## Stack
- Java 25 (matching the installed FINKI WP development JDK)
- Spring Boot 4.1.1, Maven Wrapper, Spring Web, Thymeleaf
- Spring JDBC (JdbcTemplate) and PostgreSQL

## Start in IntelliJ IDEA
Open pom.xml as a Maven project. Set the project SDK and Maven runner to JDK 25.
Run CitoSarixApplication and open http://localhost:8080 .

Alternatively, in PowerShell with JDK 25 selected:
```powershell
.\mvnw.cmd spring-boot:run
```

## Connect to PostgreSQL
1. Start the faculty SSH tunnel using your team's assigned connection instructions.
2. In IntelliJ's Run configuration, set the environment variables DB_URL, DB_USERNAME and DB_PASSWORD. DB_URL must use the assigned local tunnel port, actual database name and correct schema. Example only: jdbc:postgresql://localhost:5432/citosarix?currentSchema=project
3. Start the application and click Test database connection.
4. Keep passwords out of Git and the wiki. The connection check only executes SELECT 1 and does not create or modify database objects.

The application can start without PostgreSQL so the team can review its layout. The connection test will show an error until a valid database is configured. It binds to localhost by default.

## Structure
- controller/: HTTP requests, Thymeleaf view selection
- service/: business rules (team adds initial code here)
- repository/: parameterized SQL using JdbcTemplate
- templates/: server-rendered HTML
- static/: CSS and other local assets
- database/: team's verified schema_creation.sql and data_load.sql
- docs/: implementation checklist

## Next step
The team writes an initial implementation of UC0003 using its P3 queries and the verified database. Then review and improve that implementation before repeating the process for the remaining use cases.

## P2 SQL safety
The database folder contains the two original public P2 wiki attachments. The schema script drops and recreates the project schema, and the data script truncates tables. Do not execute either on a shared database without explicit team approval. The starter never runs them automatically.

## Build verification
A build in the assistant's restricted environment encountered unavailable Maven plugin dependencies in the existing offline cache. Import into IntelliJ with internet access to resolve the Maven dependencies. No live database access has been attempted.
