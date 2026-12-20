# Training Institute Course & Batch Management System

## Run the complete application with one Maven command

This project is configured so the Angular frontend is built and copied into Spring Boot automatically when the application starts.

### Requirements (one-time setup)
- Java JDK 17 or newer
- Apache Maven 3.9+ (available as `mvn` in PATH)
- Node.js LTS and npm (available in PATH; Angular is built automatically)
- MySQL Server 8+ installed and running as a Windows service

### Start
1. Extract this ZIP.
2. Make sure the MySQL Server service is running.
3. If your MySQL root password is not the default in `backend/src/main/resources/application.properties`, set `DB_PASSWORD` or update `spring.datasource.password`.
4. Open a terminal in the `backend` folder.
5. Run exactly:

   ```powershell
   mvn spring-boot:run
   ```

On startup, the Java application automatically runs `npm install`, builds Angular for production, copies the built files to Spring Boot's static resources, and then starts the backend. The first run can take a few minutes because npm may need to download packages. You do not need to run `npm install`, `npm start`, `ng serve`, or a separate frontend terminal yourself.

Open the complete application at **http://localhost:8080**.

### Database
The database name is `training_institute`. The JDBC URL uses `createDatabaseIfNotExist=true`, and Hibernate uses `ddl-auto=update` to create/update tables from the JPA entities. MySQL Server itself is a separate service and must be installed and running; it is not bundled inside this ZIP.

### API and health check
- Angular UI: `http://localhost:8080`
- REST API base: `/api`
- Health check: `http://localhost:8080/api/health`

If the frontend build fails, check that Node.js/npm are installed and available in PATH. If database connection fails, check that MySQL Server is running and the password is correct.
