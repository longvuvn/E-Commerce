# E-Commerce Microservices Platform

## 📋 Tổng Quan

Nền tảng E-Commerce được xây dựng theo kiến trúc **Microservices** sử dụng **Spring Boot** và **Spring Cloud**. Hệ thống cung cấp các dịch vụ quản lý đơn hàng, sản phẩm, người dùng, thanh toán, và thông báo.

## 🏗️ Kiến Trúc Hệ Thống

```
┌─────────────────────────────────────────────────────────────┐
│                     API Gateway (Port 8080)                 │
│         Spring Cloud Gateway + Security + JWT + Redis       │
└────────────────────────────┬────────────────────────────────┘
                             │
        ┌────────────────────┼────────────────────┐
        │                    │                    │
   ┌────▼─────┐        ┌────▼──────┐        ┌────▼──────┐
   │ Discovery │        │  Config   │        │  Common   │
   │  Server   │        │  Server   │        │  Service  │
   │ (Eureka)  │        │           │        │           │
   └───────────┘        └───────────┘        └───────────┘
        │
   ┌────┴─────────────────────────────────────────┐
   │                                              │
┌──▼──────────┐  ┌──────────────┐  ┌────────────▼──┐
│   Product   │  │    User      │  │     Order     │
│  Service    │  │   Service    │  │   Service     │
│(PostgreSQL) │  │(PostgreSQL)  │  │(PostgreSQL)   │
└──────────────┘  └──────────────┘  └────────────┬──┘
                                                  │
                                    ┌─────────────┼──────────────┐
                                    │             │              │
                               ┌────▼────┐  ┌───▼────┐  ┌──────▼──┐
                               │ Payment │  │Notifi- │  │  Kafka  │
                               │Service  │  │cation  │  │ Message │
                               │         │  │Service │  │  Broker │
                               └─────────┘  └────────┘  └─────────┘
```

## 🚀 Công Nghệ & Stack

### Backend Stack
- **Java**: 21
- **Spring Boot**: 3.5.4
- **Spring Cloud**: 2025.0.0
- **Build Tool**: Maven

### Core Services
- **API Gateway**: Spring Cloud Gateway
- **Service Discovery**: Netflix Eureka
- **Configuration Management**: Spring Cloud Config
- **Message Broker**: Apache Kafka
- **Database**: PostgreSQL
- **Caching**: Redis
- **Authentication**: JWT + Spring Security
- **Distributed Tracing**: Zipkin + Micrometer
- **Load Balancing**: Spring Cloud Load Balancer

### Libraries
- **Lombok**: Code generation & boilerplate reduction
- **ModelMapper**: Object mapping
- **JPA/Hibernate**: ORM layer
- **Validation**: Spring Validation

## 📦 Cấu Trúc Dự Án

```
E-Commerce/
├── apigateway/                 # API Gateway & Routing
│   └── Spring Cloud Gateway
├── discovery-server/           # Service Discovery (Eureka)
│   └── Service registry
├── config-server/              # Configuration Service
│   └── Centralized config
├── common-service/             # Shared components
│   └── DTOs, Utils, Constants
├── user-service/               # User Management
│   ├── Authentication
│   └── User Profile Management
├── product-service/            # Product Management
│   ├── Product Catalog
│   ├── Inventory Management
│   └── Kafka Producer
├── order-service/              # Order Management
│   ├── Order Processing
│   ├── Order Tracking
│   └── Kafka Consumer
├── payment-service/            # Payment Processing
│   └── Payment Gateway Integration
└── notification-service/       # Notifications
    ├── Email Notifications
    ├── SMS Notifications
    └── Kafka Consumer
```

## 🔧 Cài Đặt & Chạy Dự Án

### Yêu Cầu Hệ Thống
- Java 21+
- Maven 3.6+
- PostgreSQL 12+
- Apache Kafka 3.x
- Redis 6.x+

### Cài Đặt Địa Phương

1. **Clone Repository**
   ```bash
   git clone https://github.com/longvuvn/E-Commerce.git
   cd E-Commerce
   ```

2. **Cài Đặt Dependencies**
   ```bash
   # Compile all modules
   mvn clean install
   ```

3. **Khởi Động Services (Theo thứ tự)**
   
   **Bước 1: Discovery Server**
   ```bash
   cd discovery-server
   mvn spring-boot:run
   # Server chạy tại: http://localhost:8761
   ```

   **Bước 2: Config Server** (nếu có)
   ```bash
   cd config-server
   mvn spring-boot:run
   ```

   **Bước 3: API Gateway**
   ```bash
   cd apigateway
   mvn spring-boot:run
   # Gateway chạy tại: http://localhost:8080
   ```

   **Bước 4: Core Services** (Mở terminal riêng)
   ```bash
   # User Service (Port: 8081)
   cd user-service
   mvn spring-boot:run

   # Product Service (Port: 8082)
   cd product-service
   mvn spring-boot:run

   # Order Service (Port: 8083)
   cd order-service
   mvn spring-boot:run

   # Payment Service (Port: 8084)
   cd payment-service
   mvn spring-boot:run

   # Notification Service (Port: 8085)
   cd notification-service
   mvn spring-boot:run
   ```

### Cấu Hình Cơ Sở Dữ Liệu

```sql
-- PostgreSQL Setup
CREATE DATABASE ecommerce;
CREATE USER ecommerceuser WITH PASSWORD 'password123';
ALTER ROLE ecommerceuser SET client_encoding TO 'utf8';
ALTER ROLE ecommerceuser SET default_transaction_isolation TO 'read committed';
ALTER ROLE ecommerceuser SET default_transaction_deferrable TO on;
ALTER ROLE ecommerceuser SET default_time_zone TO 'UTC';
GRANT ALL PRIVILEGES ON DATABASE ecommerce TO ecommerceuser;
```

### Biến Môi Trường

Tạo file `application.properties` trong từng service:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce
spring.datasource.username=ecommerceuser
spring.datasource.password=password123

# Eureka
eureka.client.service-url.defaultZone=http://localhost:8761/eureka/

# Kafka
spring.kafka.bootstrap-servers=localhost:9092

# Redis
spring.redis.host=localhost
spring.redis.port=6379

# JWT
jwt.secret=your_secret_key
jwt.expiration=86400000
```

## 📡 API Endpoints

### User Service
- `GET /users/{id}` - Get user by ID
- `POST /users/register` - Register new user
- `POST /users/login` - User login
- `PUT /users/{id}` - Update user profile

### Product Service
- `GET /products` - List all products
- `GET /products/{id}` - Get product by ID
- `POST /products` - Create new product
- `PUT /products/{id}` - Update product
- `DELETE /products/{id}` - Delete product

### Order Service
- `GET /orders` - List all orders
- `GET /orders/{id}` - Get order by ID
- `POST /orders` - Create new order
- `PUT /orders/{id}` - Update order status

### Payment Service
- `POST /payments` - Process payment
- `GET /payments/{id}` - Get payment details
- `PUT /payments/{id}/status` - Update payment status

## 🔒 Bảo Mật

### Authentication Flow
1. User login qua User Service
2. JWT token được cấp
3. Client gửi token trong header `Authorization: Bearer {token}`
4. API Gateway xác thực token trước khi route request

### Features
- ✅ JWT Token Authentication
- ✅ Spring Security Integration
- ✅ Role-based Access Control (RBAC)
- ✅ CORS Configuration

## 📊 Monitoring & Observability

### Actuator Endpoints
```
GET /actuator/health - Health check
GET /actuator/metrics - Metrics
GET /actuator/env - Environment info
```

### Distributed Tracing
- **Zipkin** được tích hợp cho tracing request across services
- View traces tại: `http://localhost:9411`

## 📝 Logging

Logs được cấu hình như sau:
- **Console**: Real-time log output
- **File**: Persistent logging (optional)
- **Level**: INFO (Production), DEBUG (Development)

## 🧪 Testing

```bash
# Run tests for a specific service
cd product-service
mvn test

# Run all tests
mvn clean test
```

## 🐳 Docker Deployment

```dockerfile
# Example Dockerfile for a service
FROM openjdk:21-jdk-slim
COPY target/product-service-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build & Run:
```bash
docker build -t ecommerce/product-service .
docker run -p 8082:8082 ecommerce/product-service
```

## 🔄 Message Flow (Kafka)

1. **Product Service** → Publishes product events to Kafka
2. **Order Service** → Consumes product events
3. **Notification Service** → Consumes order events, sends notifications

Topics:
- `product-events`
- `order-events`
- `payment-events`
- `notification-events`

## 📈 Roadmap

- [ ] Implement API Rate Limiting
- [ ] Add GraphQL Support
- [ ] Kubernetes Deployment
- [ ] Circuit Breaker Implementation (Resilience4j)
- [ ] Enhanced Logging & Monitoring
- [ ] Frontend Application (React/Vue)
- [ ] Mobile App (Flutter/React Native)

## 🤝 Đóng Góp

```bash
1. Fork repository
2. Tạo feature branch (git checkout -b feature/AmazingFeature)
3. Commit changes (git commit -m 'Add some AmazingFeature')
4. Push to branch (git push origin feature/AmazingFeature)
5. Create Pull Request
```

## 📄 License

Dự án này được cấp phép under MIT License - xem [LICENSE](LICENSE) file.

## 📧 Liên Hệ

- **Author**: Long Vu
- **Email**: longvu@example.com
- **GitHub**: [longvuvn](https://github.com/longvuvn)

## 🔗 Tài Nguyên

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Cloud Documentation](https://spring.io/projects/spring-cloud)
- [Microservices Architecture](https://microservices.io/)
- [REST API Best Practices](https://restfulapi.net/)

---

**Last Updated**: March 26, 2026

