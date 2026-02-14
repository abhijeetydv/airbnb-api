# Airbnb Backend API

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.2-green.svg)](https://spring.io/projects/spring-boot)

This application provides backend APIs for a hotel management system, including inventory management, booking flow, user authentication, and hotel browsing.

![Image](https://github.com/user-attachments/assets/585136d9-05b5-4832-ad37-0a47d4678433)

## Tech Stack

- **Java 21** with **Spring Boot 3.4.2**
- **Spring Security** with JWT Authentication
- **Spring Data JPA** with Hibernate
- **PostgreSQL** Database
- **Stripe** Payment Integration
- **Swagger/OpenAPI** Documentation
- **Docker** Support
- **Lombok** for reducing boilerplate

## Getting Started

### Prerequisites

- Java 21+
- PostgreSQL 16+
- Maven 3.9+

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/abhijeetydv/airbnb-api.git
   cd Airbnb
   ```

2. **Configure environment variables**
   ```bash
   cp .env.example .env
   ```
   Edit `.env` and fill in your actual values.

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the API**
   - Base URL: `http://localhost:8080/api/v1`
   - Swagger UI: `http://localhost:8080/api/v1/swagger-ui/index.html`

### Docker

```bash
docker build -t airbnb-api .
docker run -p 8080:8080 --env-file .env airbnb-api
```

## API Endpoints

### Admin Inventory
- **GET** `/admin/inventory/rooms/{roomId}` - Retrieve inventory of a room
- **PATCH** `/admin/inventory/rooms/{roomId}` - Update inventory for a room
- **PUT** `/admin/hotels/{hotelId}/rooms/{roomId}` - Update a room

### Booking Flow
- **GET** `/bookings/{bookingId}/status` - Check booking status
- **GET** `/admin/hotels/{hotelId}/reports` - Generate hotel booking report
- **GET** `/admin/hotels/{hotelId}/bookings` - Get all bookings
- **POST** `/bookings/{bookingId}/payments` - Initiate payment
- **POST** `/bookings/{bookingId}/cancel` - Cancel a booking
- **POST** `/bookings/{bookingId}/addGuests` - Add guests to a booking
- **POST** `/bookings/init` - Initialize a new booking

### Booking Guests
- **DELETE** `/users/guests/{guestId}` - Remove a guest
- **GET** `/users/guests` - Get my guests
- **POST** `/users/guests` - Add a guest
- **PUT** `/users/guests/{guestId}` - Update a guest

### Hotel Browse
- **GET** `/hotels/{hotelId}/info` - Get hotel details
- **GET** `/hotels/search` - Search for hotels

### Hotel Management
- **DELETE** `/admin/hotels/{hotelId}` - Delete a hotel
- **GET** `/admin/hotels/{hotelId}` - Get hotel by ID
- **GET** `/admin/hotels` - Get all admin hotels
- **PATCH** `/admin/hotels/{hotelId}/activate` - Activate a hotel
- **POST** `/admin/hotels` - Create a hotel
- **PUT** `/admin/hotels/{hotelId}` - Update hotel details

### Room Admin Management
- **DELETE** `/admin/hotels/{hotelId}/rooms/{roomId}` - Delete a room
- **GET** `/admin/hotels/{hotelId}/rooms/{roomId}` - Get room details
- **GET** `/admin/hotels/{hotelId}/rooms` - Retrieve all rooms
- **POST** `/admin/hotels/{hotelId}/rooms` - Create a room
- **PUT** `/admin/hotels/{hotelId}/rooms/{roomId}` - Update a room

### User Authentication
- **POST** `/auth/signup` - User signup
- **POST** `/auth/refresh` - Refresh access token
- **POST** `/auth/login` - User login

### User Profile
- **DELETE** `/users/guests/{guestId}` - Remove a guest
- **GET** `/users/guests` - Get my guests
- **GET** `/users/profile` - Get my profile
- **GET** `/users/myBookings` - Get my bookings
- **PATCH** `/users/profile` - Update my profile
- **POST** `/users/guests` - Add a guest
- **PUT** `/users/guests/{guestId}` - Update a guest

### Webhook
- **POST** `/webhook/payment` - Capture payments

## Schema

![Image](https://github.com/user-attachments/assets/bc209296-e0f2-48f9-a7ae-65d084e4cb6c)

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
