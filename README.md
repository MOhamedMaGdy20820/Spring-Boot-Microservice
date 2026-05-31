# 🛍️ Spring Boot Microservices E-Commerce Application

![Java](https://img.shields.io/badge/Java-17-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.x-brightgreen.svg)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2022.0.x-blue.svg)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue.svg)
![Kafka](https://img.shields.io/badge/Kafka-Event%20Driven-black.svg)

A comprehensive, scalable, and fully containerized E-Commerce backend system built using a **Microservices Architecture**. This project demonstrates the integration of multiple modern technologies to handle product catalog management, order processing, inventory tracking, and event-driven notifications.

## 🏗️ Architecture Overview

The application is structured into several independent microservices, each with its own database to ensure loose coupling and independent scalability.

* **Product Service:** Manages product information and pricing (Uses **MongoDB**).
* **Order Service:** Handles order placement and status (Uses **PostgreSQL**).
* **Inventory Service:** Tracks stock levels and product availability (Uses **PostgreSQL**).
* **Notification Service:** Listens to events (via Kafka) and sends notifications when an order is placed.

### ⚙️ Infrastructure & Core Components

* **API Gateway:** Routes external requests to the appropriate internal microservices (Spring Cloud Gateway).
* **Service Discovery:** Dynamic registration and discovery of services (Netflix Eureka).
* **Authentication & Security:** Centralized Identity and Access Management using **Keycloak** (OAuth2/OIDC).
* **Event-Driven Communication:** Asynchronous communication between Order and Notification services using **Apache Kafka**.
* **Resilience & Fault Tolerance:** Circuit Breaker implementation using **Resilience4j**.
* **Distributed Tracing:** Request tracking across multiple services using **Micrometer** and **Zipkin**.
* **Monitoring & Observability:** Real-time metrics and dashboards using **Prometheus** and **Grafana**.

---

## 📂 Project Structure & Learning Journey

This repository is organized logically into sequential steps, reflecting the evolutionary architecture of the system. You can explore the project through these directories/branches:

1.  `01.build-product-service`: Initial setup with MongoDB.
2.  `02.build-order-service`: Order management with PostgreSQL.
3.  `03.build-inventory-service`: Stock management.
4.  `04.build-parent-service`: Maven multi-module configuration.
5.  `05.process-communication`: Synchronous communication (WebClient).
6.  `06.service-discovery`: Integrating Eureka Server.
7.  `07.api-gateway`: Setting up Spring Cloud Gateway.
8.  `08.security-use-keycloak`: Securing endpoints with JWT and Keycloak.
9.  `09.circuit-breaker`: Handling failures gracefully with Resilience4j.
10. `10.distributed-tracing`: Tracking requests with Zipkin.
11. `11.event-driven-architecture-using-kafka`: Transitioning to async communication.
12. `12.dockerize-app`: Containerizing all services using Jib.
13. `13.Monitoring-using-prometheus-and-grafana`: Setting up observability.

---

## 🚀 Getting Started

### Prerequisites
* **Java 17** or higher
* **Maven** 3.8+
* **Docker** & **Docker Compose**

### Running the Application

The entire infrastructure and all microservices are containerized. You can spin up the whole ecosystem using Docker Compose.

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/YOUR_USERNAME/Spring-Boot-Microservice.git
    cd Spring-Boot-Microservice
    ```

2.  **Build Docker Images:**
    Build the images for all microservices using the Google Jib plugin:
    ```bash
    mvn clean compile jib:dockerBuild
    ```

3.  **Start the Infrastructure & Services:**
    Run the `docker-compose` file to start databases, Kafka, Keycloak, Zipkin, Prometheus, Grafana, and all application services:
    ```bash
    docker compose up -d
    ```

4.  **Verify Services:**
    * Eureka Dashboard: `http://localhost:8761`
    * API Gateway: `http://localhost:8181`
    * Keycloak Admin Console: `http://localhost:8080`
    * Zipkin Tracing: `http://localhost:9411`
    * Prometheus: `http://localhost:9090`
    * Grafana: `http://localhost:3000`

---

## 🧪 API Testing & Documentation (Postman)

To make it easy for developers and reviewers to test the application, a complete **Postman Collection** is included in this repository.

1. Locate the Postman collection file (e.g., `Postman_Collection.json`) in the project directory.
2. Import the file into your Postman workspace.
3. All required endpoints for the Product, Order, and Inventory services are pre-configured.

---

## 🔒 Security (Keycloak)
To interact with the secured endpoints via the API Gateway using Postman, you must first obtain a JWT access token from the Keycloak server. 
* **Realm:** `spring-boot-microservices-realm`
* **Client ID:** `spring-cloud-client`
* Pass the token as a `Bearer` token in the `Authorization` header of your HTTP requests in Postman.

---

## 🛠️ Tech Stack summary
* **Backend:** Java 17, Spring Boot 3, Spring Cloud, Spring Data JPA, Spring Data MongoDB.
* **Databases:** PostgreSQL, MongoDB.
* **Message Broker:** Apache Kafka.
* **Security:** OAuth2, Keycloak.
* **DevOps & Observability:** Docker, Zipkin, Prometheus, Grafana, Google Jib.