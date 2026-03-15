Mini Jira – Task Manager Application

Mini Jira is a backend-driven task management web application inspired by Jira, developed using Java, Spring Boot, Spring Security, JWT, and MySQL. The system allows users to securely create, manage, and track tasks within different departments while maintaining authentication and authorization using JWT-based security.

The application demonstrates core backend development concepts such as REST API design, authentication and authorization, database management, and layered architecture.


Key Features

Secure JWT-based authentication and authorization

Create, update, and delete tasks

Track tasks within different departments

RESTful API design for task operations

Secure endpoints using Spring Security

Persistent data storage using MySQL

Modular layered architecture for maintainability


Browser/Client    --->   Controller Layer    --->   Service Layer    --->   Repository Layer    --->   Database (MySQL)

Layer Responsibilities

Controller Layer    --->   Handles incoming HTTP requests    --->   Exposes REST API endpoints    --->   Sends responses to the client

Service Layer    --->   Contains core business logic    --->   Handles validation and processing of tasks    --->   Communicates between controller and repository

Repository Layer    --->   Manages database operations    --->   Uses Spring Data JPA for CRUD operations    --->   Database Layer    --->   Stores user and task data in MySQL








