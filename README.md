
# 🍔 Food Delivery Backend API

This is a Spring Boot backend for a food delivery application similar to Zomato/Swiggy. It includes JWT authentication, role-based authorization, Swagger documentation, and integration with MySQL.

---

## 🚀 Features

- User Registration & Login (JWT Auth)
- Role-based access control (Admin, User)
- Swagger UI for API testing
- Secure REST APIs
- MySQL Database Integration
- Docker & Cloud-ready

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Security + JWT
- MySQL
- Swagger (OpenAPI)
- Maven

---

## 📁 Project Structure

```
src
 └── main
     ├── java/com/food/foodapp
     │   ├── controllers
     │   ├── services
     │   ├── models
     │   ├── repositories
     │   ├── config
     │   └── ...
     └── resources
         ├── application.properties
         └── ...
```

---

## ⚙️ Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/food-delivery-backend.git
cd food-delivery-backend
```

### 2. Configure MySQL

Create a MySQL database and update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/foodapp
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

jwt.secret=your_secret_key
```

> ✅ You can also use Cloud SQL or PlanetScale in production.

---

### 3. Run the Application

```bash
./mvnw spring-boot:run
```

Swagger will be available at:  
👉 `http://localhost:8080/swagger-ui/index.html`

---

## 🧪 Sample API Endpoints

| Method | Endpoint            | Description             |
|--------|---------------------|-------------------------|
| POST   | `/api/auth/register`| Register a new user     |
| POST   | `/api/auth/login`   | Login & get JWT token   |
| GET    | `/api/user/profile` | Get user profile (auth) |
| ...    | ...                 | More endpoints coming   |

---

## 📦 Build Docker Image (Optional)

```bash
docker build -t food-backend .
docker run -p 8080:8080 food-backend
```

---

## ☁️ Deployment Options

- Google Cloud Run (via Docker)
- AWS EC2 or Elastic Beanstalk
- Railway / Render / Heroku (Free tier)

---

## 🔐 JWT Configuration

Pass the token from `/api/auth/login` in Authorization header:
```
Authorization: Bearer <token>
```

---

## 📄 License

This project is for educational purposes. Feel free to fork and modify.

---

## 🤝 Contributing

Pull requests are welcome. For major changes, open an issue first to discuss.
