# 🏗️ Smart Construction Site Monitoring System

A full-stack web application built for Trimble placement project.

## 🔧 Tech Stack
- **Backend:** Java, Spring Boot 4.0.6
- **Database:** MySQL 8.0
- **Frontend:** HTML, CSS, JavaScript
- **ORM:** Hibernate / JPA

## 📋 Features
- Manage Workers (Add, View, Delete)
- Manage Zones and Equipment
- Track Alerts with severity levels (HIGH, MEDIUM, LOW)
- Real-time Dashboard showing counts

## 🏛️ Architecture
- REST API with 4 endpoints
- MVC Pattern (Model, Repository, Service, Controller)
- MySQL relational database with foreign keys

## 🚀 How to Run
1. Start MySQL and create database `construction_monitor`
2. Update `application.properties` with your MySQL password
3. Run `mvn spring-boot:run`
4. Open `frontend/index.html` with Live Server

## 👩‍💻 Author
Lavanya | Trimble Placement 2026