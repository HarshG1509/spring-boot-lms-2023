# Beginner setup (Windows)

## 1. Install tools
- Install a Java 17 JDK from https://adoptium.net/ (choose Windows x64 MSI, enable JAVA_HOME and PATH options). Do not install only a JRE.
- Download Maven 3.9.x binary ZIP from https://maven.apache.org/download.cgi or its archive. Extract to C:\tools\apache-maven-3.9.x (replace x with actual version). Add its bin directory to PATH.
- Install Node.js 18 or 20 from https://nodejs.org/ (historical releases available under downloads). Enable npm and PATH. These are historical versions for local coursework.
- For MySQL, install MySQL Community Server 8.0 from https://dev.mysql.com/downloads/mysql/ and optionally Workbench. Configure port 3306, remember root password and start Windows service. Skip this for H2.
- Optional: install VS Code and Java extensions.

To edit PATH: Start menu > Edit the system environment variables > Environment Variables > User variables > Path > Edit > New. Add JDK bin, Maven bin, and Node installation folder if missing. Set JAVA_HOME to the JDK folder (not bin). Close and reopen terminals.

Verify in PowerShell:
```
java -version
mvn -version
node -v
npm -v
```
Maven should report Java 17. If not, correct JAVA_HOME and PATH.

## 2. Extract project
Right-click ZIP > Extract All. Open extracted folder in VS Code. Use Terminal > New Terminal. Run commands from the folder containing backend and frontend.

## 3. Fast start with H2 (no MySQL)
Terminal 1:
```
cd backend
mvn -DskipTests package
java -Xms128m -Xmx512m -jar target/lms-1.0.0.jar --spring.profiles.active=h2
```
Wait for Started App and port 8080. Maven first run needs internet. Leave terminal running. H2 creates data/lms.mv.db automatically.

## 4. MySQL alternative
In Workbench connect to localhost as root, open SQL tab, execute:
```sql
CREATE DATABASE IF NOT EXISTS lms_db CHARACTER SET utf8mb4;
```
Or use mysql -u root -p in terminal, then run the SQL. In backend/src/main/resources/application.properties set spring.datasource.username and password to your credentials (replace defaults inside ${...} or set environment variables). Example PowerShell:
```
$env:DB_USER='root'
$env:DB_PASSWORD='your_actual_password'
cd backend
mvn -DskipTests package
java -Xms128m -Xmx512m -jar target/lms-1.0.0.jar
```
Do not run H2 and MySQL backend simultaneously on the same port. Tables and demo rows are created automatically. For local development only, ddl-auto=update is enabled.

## 5. Frontend (second terminal)
Open a separate terminal from project root:
```
cd frontend
npm install
npm run dev
```
Open http://localhost:5173 in browser. Login using accounts in README (all password Demo1234!). To build static assets: npm run build. Output is dist/.

## 6. Troubleshooting
- Port 8080 occupied: `netstat -ano | findstr :8080`; identify process using Task Manager, stop only if safe. Alternatively set `$env:PORT='8081'` before backend launch and create frontend/.env.local with `VITE_API_URL=http://localhost:8081/api`; restart frontend.
- Port 5173 occupied: stop old Vite process. If changing port, also update allowed origins in Security.java and rebuild backend.
- MySQL access denied: verify username/password and server running; use Workbench to test. Unknown database: create lms_db. H2 fallback: use --spring.profiles.active=h2.
- Maven not recognized: add Maven bin to PATH and reopen terminal. Unsupported class version: use JDK 17.
- npm PowerShell execution policy: use npm.cmd install and npm.cmd run dev, or Command Prompt.
- Network errors: check backend logs, port and frontend API URL. Login again after token expiration or instructor approval.
- H2 file locked: stop other backend instance. To reset demo data, stop backend and delete backend/data and backend/uploads (destructive).
- To stop servers press Ctrl+C in each terminal.

## 7. Local security and memory
Set a long random JWT_SECRET environment variable before running outside the isolated demo. Do not expose demo server to the internet. JVM heap capped at 512 MB above; actual total memory also includes JVM native memory, Node, browser and database. H2 is the lightest option. No Docker required.
