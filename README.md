# Online Book Store
A Java web application for online book purchasing and inventory management built using Java Servlets, JDBC, MySQL, and Maven.
---
## Features
### User Features
- User registration and login
- Browse available books
- Search books dynamically
- Add books to cart
- Buy books with quantity selection
- Generate payment receipt
- Logout functionality
### Admin Features
- Admin authentication
- Add new books
- Remove books
- Update book inventory
- Manage book pricing
- View available stock
---
## Tech Stack
### Frontend
- HTML5
- CSS3
- Bootstrap 4
- JavaScript
### Backend
- Java 21
- Java Servlets
- JDBC
- Maven
### Database
- MySQL
---
## Improvements Added
- Migrated project to Java 21
- Improved UI and navigation
- Added dynamic search functionality
- Added backend-powered dynamic search using Servlets and JDBC
- Removed unnecessary pages
- Updated Maven configuration
- Modernized project setup
---
## Project Structure
```text
src/main/java
│
├── servlets
├── com.bittercode.model
├── com.bittercode.service
├── com.bittercode.util
└── com.bittercode.constant
WebContent
│
├── index.html
├── styles.css
├── favicons
└── WEB-INF

⸻

Local Setup

1. Clone Repository

git clone https://github.com/aafaqahmed35/bookstore-management-system.git
cd bookstore-management-system

⸻

2. Configure Database

Create MySQL database:

CREATE DATABASE onlinebookstore;

⸻

3. Initialize Tables

Run the SQL commands inside:

Dummy_Database.md

⸻

4. Configure Database Credentials

Update:

src/main/resources/application.properties

Example:

db.url=jdbc:mysql://localhost:3306/onlinebookstore
db.username=root
db.password=YOUR_PASSWORD

⸻

5. Build Project

mvn clean package

⸻

6. Run Application

java -jar target/dependency/webapp-runner.jar target/*.war

⸻

7. Open In Browser

http://localhost:8080

⸻

Default Credentials

Admin

Username: Admin
Password: Admin

User

Username: demo
Password: demo

⸻

Search Feature

Users can search books dynamically using the integrated search functionality added to the navigation bar.

Example searches:

* Java
* Rust
* Python
* Clean Code

⸻

Screenshots

Add screenshots here later for:

* Home page
* Search results
* Cart page
* Admin dashboard

⸻

Disclaimer

This project is intended for learning and portfolio purposes.

⸻

Author

Aafaq Ahmed

GitHub:

https://github.com/aafaqahmed35
                                                                                                        Project Leader<br/>
                                                                                                         <b>Shashi Raj</b>
