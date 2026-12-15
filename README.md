# School Management - Tomcat 9 + MySQL + Docker Compose

This is a small Servlet/JSP web application designed for Java 17 and Tomcat 9.
It replaces the original terminal `Scanner` interface with browser-based pages.

## Prerequisites
- Docker Engine
- Docker Compose plugin (`docker compose`)
- Ports 8080 and 3306 as needed (only 8080 is published by this Compose file)

## Run with Docker Compose
From this project root:

```bash
cp .env.example .env
# Edit .env and set a strong local password
docker compose up --build -d
docker compose ps
docker compose logs -f application
```

Open: http://localhost:8080/

Register a user, then log in. Registration is open in this learning sample; do not expose it publicly without adding an administrator-only provisioning flow, CSRF protection, and stronger validation.

## Stop
```bash
docker compose down
```

To remove the database volume as well (this permanently deletes local database data):
```bash
docker compose down -v
```

## Build WAR locally
Requires JDK 17 and Maven:

```bash
mvn clean package
```

WAR output:
`target/school-management.war`

## Deploy manually to Tomcat 9
Copy the WAR to Tomcat's `webapps/ROOT.war` (or `webapps/school-management.war` to use `/school-management` context), configure DB_HOST/DB_PORT/DB_NAME/DB_USER/DB_PASS in Tomcat's environment, and ensure MySQL is reachable.

## Notes
- Tomcat 9 uses `javax.servlet`; this project intentionally uses `javax.servlet-api:4.0.1`.
- The Servlet API dependency is `provided`; Tomcat supplies it at runtime.
- The application connects to MySQL using environment variables. Inside Compose, the database hostname is the service name `database`, not `localhost`.
- The database container stores data in the named volume `mysql_data`.
- Passwords are hashed with BCrypt.
- This is a learning starter project, not production-hardened. Add CSRF protection, output escaping, authorization policies, connection pooling, secret management, and automated tests before production use.

# Schoolworks-JavaApp
This project is for the school children to stay updated with the completed lessons.
