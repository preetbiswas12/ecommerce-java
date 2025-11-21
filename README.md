# 🛒 GoCart - Full-Stack Java E-Commerce Platform

<div align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.5-green?style=for-the-badge&logo=spring-boot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-NeonDB-blue?style=for-the-badge&logo=postgresql)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

**A comprehensive full-stack multi-vendor e-commerce platform built with Java Spring Boot and JSP/Servlets**

[Features](#-features) • [Architecture](#-architecture) • [Setup](#-setup) • [API Documentation](#-api-documentation) • [Database](#-database-schema)

</div>

---

## 📋 Table of Contents

1. [✨ Features](#-features)
2. [🏗️ Architecture](#-architecture)
3. [🛠️ Tech Stack](#-tech-stack)
4. [🚀 Getting Started](#-getting-started)
5. [📱 Web Pages](#-web-pages)
6. [🔌 REST API Endpoints](#-rest-api-endpoints)
7. [💾 Database Schema](#-database-schema)
8. [📁 Project Structure](#-project-structure)
9. [🔧 Configuration](#-configuration)
10. [🧪 Testing](#-testing)
11. [📦 Deployment](#-deployment)
12. [🤝 Contributing](#-contributing)
13. [📜 License](#-license)

---

## ✨ Features

### For Customers

✅ **Product Browsing** - Browse products by categories and stores
✅ **Shopping Cart** - Add/remove items with quantity management
✅ **Checkout** - Secure order placement with address management
✅ **Order Tracking** - View order history and status
✅ **User Authentication** - Register and login accounts
✅ **Ratings & Reviews** - Rate and review purchased products

### For Store Vendors

✅ **Store Management** - Create and manage your online store
✅ **Product Management** - Add, edit, delete products
✅ **Order Management** - View and manage customer orders
✅ **Sales Dashboard** - Analytics and sales tracking
✅ **Pricing Plans** - Multiple subscription tiers
✅ **Coupon Management** - Create discount coupons

### For Administrators

✅ **Admin Dashboard** - Platform-wide analytics
✅ **Vendor Approval** - Approve/reject store registrations
✅ **Store Management** - Oversee all stores
✅ **User Management** - Manage platform users
✅ **Commission Tracking** - Monitor revenue and commissions
✅ **Coupon Management** - Global coupon administration

---

## 🏗️ Architecture

```bash
┌─────────────────────────────────────────────┐
│     Frontend (JSP/Servlet Views)            │
│  - Home, Shop, Product Detail               │
│  - Cart, Checkout, Orders                   │
│  - Login, Register, Pricing                 │
└──────────────┬──────────────────────────────┘
               │
┌──────────────▼──────────────────────────────┐
│  Spring Boot Controllers & Services         │
│  - HomeController (Web Pages)               │
│  - REST Controllers (API)                   │
│  - Business Logic Services                  │
└──────────────┬──────────────────────────────┘
               │
┌──────────────▼──────────────────────────────┐
│  Spring Data JPA & Repositories             │
│  - Entity Mapping (Hibernate)               │
│  - Custom Queries                           │
└──────────────┬──────────────────────────────┘
               │
┌──────────────▼──────────────────────────────┐
│  PostgreSQL (NeonDB Serverless)             │
│  - User Accounts                            │
│  - Products & Stores                        │
│  - Orders & Ratings                         │
│  - Addresses & Coupons                      │
└─────────────────────────────────────────────┘
```

---

## 🛠️ Tech Stack

### Backend
- **Framework:** Spring Boot 3.1.5
- **Language:** Java 17+
- **ORM:** Hibernate 6.2.13 with Spring Data JPA
- **Build Tool:** Maven 3.9.11
- **View Layer:** JSP (Java Server Pages) with JSTL

### Frontend (Views)
- **Template Engine:** JSP with JSTL
- **Styling:** Bootstrap 5.3
- **JavaScript:** Vanilla JS for interactions
- **Icons:** Bootstrap Icons

### Database
- **Primary DB:** PostgreSQL (NeonDB Serverless)
- **Connection Pooling:** HikariCP
- **Migration:** Hibernate DDL Auto

### Additional Tools
- **Dependency Management:** Maven
- **Logging:** SLF4J
- **Validation:** Hibernate Validator
- **JSON Processing:** Jackson

---

## 🚀 Getting Started

### Prerequisites
- Java 17+ (Download from [java.com](https://www.java.com/))
- Maven 3.9+ (Included in project at `~/.maven/apache-maven-3.9.11`)
- PostgreSQL (We use NeonDB - serverless PostgreSQL)
- Git (Optional)

### Installation

1. **Clone/Navigate to Project**
```bash
cd "c:\Users\preet\Downloads\gocart-main\gocart-main - Copy"
```

2. **Build the Project**
```bash
mvn clean install -DskipTests
```

3. **Set Environment Variables**

**Windows PowerShell:**
```powershell
$env:DATABASE_URL='jdbc:postgresql://ep-super-credit-a19qp6vr.ap-southeast-1.aws.neon.tech:5432/neondb?user=neondb_owner&password=npg_4gfFD7yNVpxe&sslmode=require'
$env:SERVER_PORT='8080'
```

**Windows CMD:**
```cmd
set DATABASE_URL=jdbc:postgresql://ep-super-credit-a19qp6vr.ap-southeast-1.aws.neon.tech:5432/neondb?user=neondb_owner&password=npg_4gfFD7yNVpxe&sslmode=require
set SERVER_PORT=8080
```

4. **Run the Application**
```bash
java -jar target/gocart-0.1.0.jar
```

5. **Access the Application**
- **Home Page:** http://localhost:8080/
- **Shop:** http://localhost:8080/shop
- **API Base:** http://localhost:8080/api/

---

## 📱 Web Pages

| Page | URL | Description |
|------|-----|-------------|
| **Home** | `/` | Landing page with featured products and stores |
| **Shop** | `/shop` | Browse all products with add to cart |
| **Product Detail** | `/product/{productId}` | Detailed product view with ratings |
| **Shopping Cart** | `/cart` | Review and manage cart items |
| **Checkout** | `/checkout` | Place orders with shipping/payment info |
| **My Orders** | `/orders` | View order history and track status |
| **Login** | `/login` | User authentication |
| **Register** | `/register` | Create new customer account |
| **Pricing** | `/pricing` | View seller subscription plans |
| **Admin Dashboard** | `/admin` | Platform administration |
| **Store Dashboard** | `/store` | Vendor management portal |

---

## 🔌 REST API Endpoints

### Base URL: `http://localhost:8080/api`

### Users API
```
GET    /api/users              - Get all users
POST   /api/users              - Create new user
GET    /api/users/{id}         - Get user by ID
PUT    /api/users/{id}         - Update user
DELETE /api/users/{id}         - Delete user
```

### Products API
```
GET    /api/products           - Get all products
POST   /api/products           - Create product
GET    /api/products/{id}      - Get product by ID
PUT    /api/products/{id}      - Update product
DELETE /api/products/{id}      - Delete product
```

### Orders API
```
GET    /api/orders             - Get all orders
POST   /api/orders             - Create order
GET    /api/orders/{id}        - Get order by ID
PUT    /api/orders/{id}        - Update order
DELETE /api/orders/{id}        - Delete order
GET    /api/orders/user/{userId} - Get user's orders
```

### Stores API
```
GET    /api/stores             - Get all stores
POST   /api/stores             - Create store
GET    /api/stores/{id}        - Get store by ID
PUT    /api/stores/{id}        - Update store
DELETE /api/stores/{id}        - Delete store
GET    /api/stores/{username}  - Get store by username
```

### Ratings API
```
GET    /api/ratings            - Get all ratings
POST   /api/ratings            - Create rating
GET    /api/ratings/{id}       - Get rating by ID
PUT    /api/ratings/{id}       - Update rating
DELETE /api/ratings/{id}       - Delete rating
```

### Addresses API
```
GET    /api/addresses          - Get all addresses
POST   /api/addresses          - Create address
GET    /api/addresses/{id}     - Get address by ID
PUT    /api/addresses/{id}     - Update address
DELETE /api/addresses/{id}     - Delete address
```

### Coupons API
```
GET    /api/coupons            - Get all coupons
POST   /api/coupons            - Create coupon
GET    /api/coupons/{code}     - Get coupon by code
PUT    /api/coupons/{id}       - Update coupon
DELETE /api/coupons/{id}       - Delete coupon
```

### Example Requests

**Create a User:**
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "email": "user@example.com",
    "name": "John Doe",
    "phone": "9876543210"
  }'
```

**Get All Products:**
```bash
curl http://localhost:8080/api/products
```

**Create an Order:**
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "user-uuid",
    "storeId": "store-uuid",
    "totalAmount": 1500,
    "status": "PENDING"
  }'
```

---

## 💾 Database Schema

### Tables

**Users Table**
- id (UUID, Primary Key)
- email (String, Unique)
- name (String)
- phone (String)
- created_at (Timestamp)
- updated_at (Timestamp)

**Products Table**
- id (UUID, Primary Key)
- store_id (UUID, Foreign Key)
- name (String)
- description (Text)
- price (Decimal)
- stock (Integer)
- category (String)
- created_at (Timestamp)

**Stores Table**
- id (UUID, Primary Key)
- owner_id (UUID, Foreign Key → Users)
- name (String)
- username (String, Unique)
- description (Text)
- created_at (Timestamp)

**Orders Table**
- id (UUID, Primary Key)
- user_id (UUID, Foreign Key → Users)
- store_id (UUID, Foreign Key → Stores)
- total_amount (Decimal)
- status (Enum: PENDING, CONFIRMED, DELIVERED, CANCELLED)
- created_at (Timestamp)

**Order Items Table**
- id (UUID, Primary Key)
- order_id (UUID, Foreign Key → Orders)
- product_id (UUID, Foreign Key → Products)
- quantity (Integer)
- price (Decimal)

**Ratings Table**
- id (UUID, Primary Key)
- user_id (UUID, Foreign Key → Users)
- product_id (UUID, Foreign Key → Products)
- rating (Integer, 1-5)
- comment (Text)
- created_at (Timestamp)

**Addresses Table**
- id (UUID, Primary Key)
- user_id (UUID, Foreign Key → Users)
- street (String)
- city (String)
- state (String)
- pin_code (String)
- is_default (Boolean)

**Coupons Table**
- id (UUID, Primary Key)
- code (String, Unique)
- discount_percent (Integer)
- max_uses (Integer)
- uses (Integer)
- valid_from (Date)
- valid_to (Date)

---

## 📁 Project Structure

```
gocart/
├── src/main/
│   ├── java/com/gocart/
│   │   ├── GoCartApplication.java          # Entry point
│   │   ├── controller/
│   │   │   ├── HomeController.java         # Web page routes
│   │   │   ├── UserController.java         # REST API
│   │   │   ├── ProductController.java
│   │   │   ├── OrderController.java
│   │   │   ├── StoreController.java
│   │   │   ├── RatingController.java
│   │   │   ├── AddressController.java
│   │   │   └── CouponController.java
│   │   ├── entity/                         # JPA Entities
│   │   │   ├── User.java
│   │   │   ├── Product.java
│   │   │   ├── Order.java
│   │   │   ├── Store.java
│   │   │   ├── Rating.java
│   │   │   ├── Address.java
│   │   │   ├── Coupon.java
│   │   │   └── OrderItem.java
│   │   ├── repository/                     # Spring Data JPA
│   │   │   ├── UserRepository.java
│   │   │   ├── ProductRepository.java
│   │   │   ├── OrderRepository.java
│   │   │   └── ...
│   │   ├── service/                        # Business Logic
│   │   │   ├── UserService.java
│   │   │   ├── ProductService.java
│   │   │   ├── OrderService.java
│   │   │   └── ...
│   │   ├── dto/                            # Data Transfer Objects
│   │   ├── exception/                      # Custom Exceptions
│   │   ├── config/                         # Configuration
│   │   │   └── WebConfig.java              # CORS & Web Configuration
│   │   └── util/                           # Utilities
│   ├── resources/
│   │   ├── application.yml                 # Configuration
│   │   └── db/migration/                   # Database migrations
│   └── webapp/WEB-INF/jsp/
│       ├── index.jsp                       # Home page
│       ├── shop.jsp                        # Shop page
│       ├── product-detail.jsp
│       ├── cart.jsp
│       ├── checkout.jsp
│       ├── orders.jsp
│       ├── login.jsp
│       ├── register.jsp
│       └── pricing.jsp
├── pom.xml                                 # Maven dependencies
├── .env                                    # Environment variables
├── .env.example                            # Environment template
└── README.md                               # This file
```

---

## 🔧 Configuration

### application.yml
```yaml
spring:
  application:
    name: gocart
  mvc:
    view:
      prefix: /WEB-INF/jsp/
      suffix: .jsp
  jpa:
    hibernate:
      ddl-auto: update
  datasource:
    url: ${DATABASE_URL}
    driver-class-name: org.postgresql.Driver
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5

server:
  port: ${SERVER_PORT:8080}
  servlet:
    context-path: /
```

### Environment Variables
```
DATABASE_URL=jdbc:postgresql://host:port/db?user=X&password=Y&sslmode=require
SERVER_PORT=8080
```

---

## 🧪 Testing

### Test Database Connection
```bash
curl http://localhost:8080/api/health
```

### Test a Web Page
```bash
curl http://localhost:8080/
```

### Test REST API
```bash
curl http://localhost:8080/api/products
```

---

## 📦 Deployment

### Create Executable JAR
```bash
mvn clean package
```

Output: `target/gocart-0.1.0.jar`

### Run JAR
```bash
java -jar gocart-0.1.0.jar
```

### Docker (Optional)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/gocart-0.1.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build Docker image:
```bash
docker build -t gocart:latest .
```

Run Docker container:
```bash
docker run -p 8080:8080 \
  -e DATABASE_URL="jdbc:postgresql://..." \
  gocart:latest
```

---

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

See [CONTRIBUTING.md](./CONTRIBUTING.md) for details.

---

## 📜 License

This project is licensed under the MIT License - see [LICENSE.md](./LICENSE.md) file for details.

---

## 📞 Support

- **Issues:** [GitHub Issues](https://github.com/GreatStackDev/goCart/issues)
- **Documentation:** See this README
- **Email:** support@gocart.example.com

---

## 🎯 Roadmap

- [ ] Add payment gateway integration (Razorpay, Stripe)
- [ ] Implement email notifications
- [ ] Add JWT authentication
- [ ] Create mobile app
- [ ] Add inventory management
- [ ] Implement advanced analytics
- [ ] Add multi-currency support
- [ ] Create Swagger API documentation

---

<div align="center">

**Built with ❤️ using Java Spring Boot**

⭐ Star us on GitHub if you like this project!

</div>
