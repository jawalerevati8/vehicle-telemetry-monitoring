# vehicle-telemetry-monitoring
Cloud-Based Vehicle Telemetry Simulation and Monitoring Platform using Java 17, Spring Boot, MySQL, REST API, HTML, CSS, JavaScript and Docker.

Cloud-Based Vehicle Telemetry Simulation & Monitoring Platform

Project Overview

A Java-based vehicle telemetry monitoring platform that simulates vehicle data and monitors real-time vehicle parameters such as speed, fuel level, engine temperature, latitude, and longitude.

The application provides REST APIs, automated alerts, and a live web dashboard for vehicle monitoring.

Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- HTML, CSS, JavaScript
- REST API
- Docker
- Git & GitHub

Key Features

- Automated vehicle telemetry simulation using Java
- Real-time vehicle data monitoring
- REST API integration
- Vehicle speed alerts
- Low fuel alerts
- High engine temperature alerts
- Live dashboard with automatic data refresh
- Docker containerization

Dashboard

The dashboard displays:

- Total vehicles
- Average speed
- Average fuel level
- Average engine temperature
- Vehicle-wise telemetry details
- Vehicle status: NORMAL, WARNING, CRITICAL

API Endpoints

Method| Endpoint
GET| /api/vehicles
POST| /api/vehicles
GET| /api/telemetry
POST| /api/telemetry
GET| /api/alerts
GET| /api/fuel-alerts
GET| /api/temperature-alerts
GET| /api/dashboard/vehicles
GET| /api/dashboard/alerts

How to Run Locally

1. Start MySQL using XAMPP.
2. Create the database "vehicle_telemetry".
3. Configure database settings in "application.properties".
4. Run the Spring Boot application.
5. Open "http://localhost:8081/" in your browser.

Docker

Build Docker image:

docker build -t vehicle-telemetry-app .

Run Docker container:

docker run -d --name vehicle-telemetry-container -p 8081:8081 vehicle-telemetry-app

Open:

http://localhost:8081/

Developer

Java Backend & Cloud Project

GitHub: https://github.com/jawalerevati8
