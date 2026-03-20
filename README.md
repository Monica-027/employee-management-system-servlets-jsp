# Employee Management System (EMS)

A simple Java-based web application to manage employee records using JSP, Servlets, JDBC, and PostgreSQL.

##  Features

* Add Employee
* View All Employees
* Search Employee (by ID or Name)
* Update Employee Details
* Delete Employee
* Success/Error popup messages

## Screenshots

### Home Page/Employees List page
  <img src="screenshots/home.png" width="600"/>

### Add Employee
  <img src="screenshots/add.png" width="600"/>

### Update Employee
  <img src="screenshots/update.png" width="600"/>

## Technologies Used

* Java 
* JSP & Servlets
* JDBC
* PostgreSQL
* Bootstrap 

## Project Structure

* `controller` → Servlets 
* `service` → Business logic
* `repository` → Database operations
* `model` → Java classes (Employee)
* `util` → DB connection
* `jsp` → UI pages

## Setup Instructions

1. Clone the repository
2. Import project into Eclipse / IntelliJ
3. Configure PostgreSQL database:

   * Create database: `ems`
   * Create table:

```sql
CREATE TABLE employee (
    eid SERIAL PRIMARY KEY,
    name VARCHAR(50),
    email VARCHAR(50),
    phone BIGINT,
    department VARCHAR(100),
    salary DOUBLE PRECISION
);
```

4. Update DB credentials in:
   `DBConnection.java`

```java
public static final String USERNAME = "your_username";
public static final String PASSWORD = "your_password";
```

5. Run on Apache Tomcat Server

## Author
Monica Prajapati
