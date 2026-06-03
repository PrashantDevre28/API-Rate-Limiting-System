# API Rate Limiting System

## Overview

A Spring Boot-based API Rate Limiting System implementing multiple rate-limiting algorithms with JWT authentication and analytics monitoring.

## Features

* User Registration and Login
* JWT Authentication
* BCrypt Password Encryption
* Fixed Window Rate Limiter
* Sliding Window Rate Limiter
* Token Bucket Rate Limiter
* Request Logging
* Global Exception Handling
* Admin Statistics API
* Analytics Dashboard API
* Swagger API Documentation

## Technologies Used

* Java 17
* Spring Boot
* Spring Security
* Spring Data JPA
* MySQL
* JWT
* BCrypt
* Maven
* Swagger/OpenAPI

## API Endpoints

### Authentication

POST /api/auth/register

POST /api/auth/login

### Rate Limiting

GET /api/test

GET /api/sliding-test

GET /api/token-bucket-test

### Admin

GET /api/admin/stats

### Analytics

GET /api/analytics

## Rate Limiting Algorithms

### Fixed Window

Limits requests within a fixed time window.

### Sliding Window

Tracks requests continuously over time for smoother rate limiting.

### Token Bucket

Allows burst traffic while controlling long-term request rates.

## Future Enhancements

* Redis-based Distributed Rate Limiting
* Role-Based Access Control
* Dashboard UI using React
* Docker Deployment

## Author

Prashant Devre
