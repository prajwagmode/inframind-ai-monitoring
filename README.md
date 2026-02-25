📌 Inframind – AI Powered Infrastructure Monitoring Engine
🔥 Overview

A distributed microservice-based backend system that performs AI-powered anomaly detection on server infrastructure metrics.

The system uses:

Spring Boot (Java 17)

FastAPI (Python)

MySQL

Docker Compose

JWT Authentication

Config-driven alert cooldown

🏗 Architecture
Client → Spring Boot API → MySQL
                       ↓
                    FastAPI AI
🚀 Features

Metric ingestion API

AI-based anomaly detection (Isolation Forest)

Event-driven anomaly logging

Cooldown-based alert suppression

JWT-secured endpoints

Dockerized multi-service architecture

Configurable monitoring parameters

🛠 Tech Stack

Java 17

Spring Boot 3

JPA + Hibernate

MySQL 8

FastAPI

Docker

JWT

RESTful Microservices

▶️ Run Locally
docker compose up --build

Swagger:

http://localhost:8080/swagger-ui/index.html
🔐 Default Login
username: admin
password: admin123
📊 Example API Call

POST /api/metrics

{
  "serverName": "serverX",
  "cpuUsage": 95,
  "memoryUsage": 92,
  "diskUsage": 90
}
🧠 Advanced Design Features

DTO contract alignment across services

Config-driven anomaly cooldown

Graceful AI failure handling

Clean service layering

Repository abstraction

Alert deduplication
