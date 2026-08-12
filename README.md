Drink'ina Backend

The backend API for Drink'ina, a responsive coffee shop web application.

This project was built with **Java and Spring Boot** to provide REST APIs for the Drink'ina frontend, including authentication, user management, and order-related functionality. It connects the React frontend to a MySQL database and handles server-side business logic and data persistence.

🚀 Features

* RESTful API development with Spring Boot
* User authentication and verification
* Verification code handling with Twilio
* User information management
* Order creation and management
* Retrieve all orders
* Retrieve an order by ID
* Delete orders
* Request validation
* Database persistence with JPA/Hibernate
* MySQL database integration
* H2 database support for development/testing
* Password/security-related utilities using Spring Security Crypto
* Integration with the Drink'ina React frontend

🛠️ Technologies

* Java 17
* Spring Boot 3.5.5
* Spring Web
* Spring Data JPA
* Spring Validation
* Spring Security Crypto
* MySQL
* H2 Database
* Twilio
* Lombok
* Maven
* REST APIs

🏗️ Project Architecture

The backend follows a layered Spring Boot architecture designed to separate responsibilities and keep the application organized and maintainable.

src/
└── main/
    ├── java/
    │   └── com/
    │       └── drinkina/
    │           ├── controller/
    │           ├── service/
    │           ├── repository/
    │           ├── model/
    │           └── ...
    │
    └── resources/
        └── application.properties

The main responsibilities are separated between API controllers, business logic, data repositories, and application models.

🔌 API Functionality

The backend provides REST endpoints used by the Drink'ina frontend.

Authentication

The authentication functionality includes:

* Requesting a verification code
* Sending verification codes through Twilio
* Verifying submitted codes
* Managing user authentication information
* Secure handling of sensitive authentication data

Orders

The order API supports:

* Creating orders
* Retrieving orders
* Retrieving an order by ID
* Deleting orders
* Handling order-related errors

🗄️ Database

The application uses MySQL for persistent data storage and Spring Data JPA for database access.

H2 is also included as a runtime database dependency for development and testing purposes.

Database configuration is managed through the Spring Boot application configuration.

  Security: Database credentials and other sensitive configuration values should not be committed to the repository.

📱 Frontend Integration

This backend was developed to work with the Drink'ina React frontend.

Frontend repository:
https://github.com/Onifel/WebResponsiveDrinkina

The React application communicates with this Spring Boot backend through REST API requests.

Drink'ina Application Architecture

React.js Frontend
       │
       │ REST API
       ▼
Spring Boot Backend
       │
       ├── Controllers
       ├── Services
       ├── Repositories
       │
       ▼
   MySQL Database

💻 Getting Started

Prerequisites

Make sure you have installed:

* Java 17 or later
* Maven
* MySQL

Clone the repository

git clone https://github.com/Onifel/drinkinaBack.git

Navigate to the project

cd drinkinaBack

Configure the database

Create a MySQL database and configure the database connection in the Spring Boot application properties.

For security, keep database credentials outside of the public repository.

Run the application

Using Maven:

mvn spring-boot:run

Or, if using the Maven wrapper:

./mvnw spring-boot:run

🧠 What I Practiced

Through this project, I strengthened my understanding of backend development and full-stack application integration, including:

* Building REST APIs with Spring Boot
* Creating controllers, services, and repositories
* Working with Spring Data JPA
* Connecting a Java application to MySQL
* Implementing CRUD operations
* Handling request validation
* Working with asynchronous frontend/backend communication
* Implementing authentication and verification workflows
* Integrating Twilio for verification codes
* Managing application dependencies with Maven
* Connecting a React frontend to a Java backend
* Using Git for version control

🔗 Related Project

Drink'ina Frontend

React.js frontend for the Drink'ina application:

https://github.com/Onifel/WebResponsiveDrinkina

👩‍💻 Developer

Felana Onitsoa Raliterason

Entry-Level Front-End Developer | Computer Science Graduate

GitHub: https://github.com/Onifel
