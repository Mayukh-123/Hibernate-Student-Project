# CampusConnect
## Online Student Course Registration & Management System

CampusConnect is a web-based college course registration system developed using Java, JDBC, Jakarta Servlets, JSP, JSTL, jQuery, and MySQL.

Students can create accounts, browse available courses, register based on seat availability, and view their registrations. Administrators can manage courses and monitor course registrations through an administrative dashboard.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Application logic |
| JDBC | Database connectivity |
| MySQL 8.0 | Relational database |
| Jakarta Servlets 6.1 | Request handling |
| JSP 4.0 | Dynamic web pages |
| JSTL 3.0 | JSP tag libraries |
| jQuery 3.7.1 | Validation and AJAX |
| HTML5 and CSS3 | User interface |
| Apache Tomcat 11 | Web server |
| Maven 3.10.0 | Build and dependency management |

## Project Structure

```text
Student-Course-Registration/
|
|-- src/
|   |-- com/college/
|       |-- model/
|       |-- dao/
|       |-- servlet/
|       |-- filter/
|       |-- util/
|
|-- WebContent/
|   |-- index.jsp
|   |-- assets/
|   |   |-- css/
|   |   |-- js/
|   |-- WEB-INF/
|       |-- web.xml
|       |-- views/
|           |-- login.jsp
|           |-- register.jsp
|           |-- admin-login.jsp
|           |-- courses.jsp
|           |-- mycourses.jsp
|           |-- fragments/
|           |-- admin/
|
|-- database/
|   |-- schema.sql
|
|-- screenshots/
|-- pom.xml
|-- README.md
|-- .gitignore
```

### Source Code Organization

- **model:** Java classes representing students, administrators, courses, and registrations.
- **dao:** Database operations using JDBC.
- **servlet:** Controllers handling application requests.
- **filter:** Authentication and access-control filters.
- **util:** Database connection and password utilities.

## Features

### 1. Student Module

- Student account registration.
- Secure student login.
- Session-based authentication.
- Browse available courses.
- Search courses by name or instructor.
- Sort courses.
- Register for available courses.
- View registered courses.
- Logout functionality.

### 2. Administrator Module

- Administrator login.
- Administrative dashboard.
- Add, update, and delete courses.
- Manage course details and seat capacity.
- View student registrations.
- View course-wise registration reports.

### 3. Course Registration

- Check seat availability before registration.
- Prevent duplicate registrations.
- Update available seats after successful registration.
- Use database transactions for registration consistency.
- Lock course records during registration.
- Roll back database changes if registration fails.

### 4. Interactive Features

- jQuery form validation.
- AJAX-based seat availability checking.
- Dynamic course search and sorting.
- Responsive user interface.
- Success and error messages.

## Database Design

**Database name:** `course_registration_db`

The application uses the following tables:

| Table | Purpose |
|---|---|
| students | Stores student account details |
| admins | Stores administrator accounts |
| courses | Stores course information and seat availability |
| registrations | Stores student course registrations |

The database includes constraints for unique email addresses, unique course combinations, duplicate-registration prevention, and foreign-key relationships.

## Installation Requirements

1. Java JDK 17 or later.
2. MySQL Server 8.0.
3. Apache Maven.
4. Apache Tomcat 11.
5. Visual Studio Code or another Java IDE.

## Database Setup

1. Start MySQL Server.
2. Open MySQL Workbench or the MySQL command-line client.
3. Execute the SQL script:

   `database/schema.sql`

This creates the database, required tables, constraints, and six initial sample courses.

## Database Configuration

The application reads database configuration from environment variables.

| Variable | Purpose |
|---|---|
| `DB_PASSWORD` | MySQL password |
| `DB_USER` | MySQL username; defaults to `root` |

Set these variables before starting Tomcat. Do not commit database passwords or credentials to GitHub.

## Administrator Setup

The initial administrator can be created using:

`com.college.util.AdminSetup`

Configure these environment variables before running the setup utility:

- `INITIAL_ADMIN_NAME`
- `INITIAL_ADMIN_EMAIL`
- `INITIAL_ADMIN_PASSWORD`

The setup utility creates the initial administrator account and uses PBKDF2 password hashing.

## Build Instructions

Open PowerShell in the project directory and run Maven:

```powershell
mvn clean package
```

The generated WAR file will be available at:

`target/StudentCourseRegistration.war`

If Maven is not added to PATH, use the full path to your Maven executable.

## Deployment Instructions

1. Make sure MySQL is running.
2. Configure the required database environment variables.
3. Build the project using Maven.
4. Copy `target/StudentCourseRegistration.war` into the Tomcat `webapps` directory.
5. Start Apache Tomcat.

Open the application at:

`http://localhost:8080/StudentCourseRegistration/`

## Application Architecture

The project follows the MVC architecture with a DAO layer.

| Component | Responsibility |
|---|---|
| Model | Represents application data |
| View | JSP pages using JSTL and Expression Language |
| Controller | Jakarta Servlets |
| DAO | Database access using JDBC |
| Filters | Authentication and access control |
| Client-side | HTML, CSS, jQuery, and AJAX |

## Important Notes

- MySQL must be running before using the application.
- Configure database environment variables before starting Tomcat.
- Never upload passwords or credentials.
- Maven downloads project dependencies during the build.
- The `target/` directory contains generated build files and is excluded from Git.
- jQuery and Google Fonts use external CDNs and require an internet connection.

---

**Project:** CampusConnect  
**Type:** Web-Based Mini Project  
**Language:** Java  
**Database:** MySQL  
**Architecture:** MVC with DAO Pattern
