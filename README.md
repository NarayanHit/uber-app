# Uber Clone Application

A Spring Boot based ride-sharing application similar to Uber.

## Features
- User registration and authentication
- Ride booking and management
- Driver assignment algorithm
- Payment processing
- Real-time location tracking

## Technologies Used
- Java 17
- Spring Boot 3.x
- PostgreSQL
- JPA/Hibernate
- Spring Security

## Setup Instructions
1. Clone the repository
2. Configure database in application.properties
3. Run `mvn spring-boot:run`
4. Access at http://localhost:8080

## API Endpoints
- POST /api/rides - Create new ride
- GET /api/rides/{id} - Get ride details
- PUT /api/rides/{id}/start - Start ride

## Contributors
- Narayan Kumar (https://github.com/NarayanHit)
