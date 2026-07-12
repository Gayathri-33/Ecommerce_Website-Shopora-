# 🛒 Simple E-Commerce Web Application

A full-stack **E-Commerce Web Application** developed using **Java, Spring Boot, Spring MVC, Spring Data JPA, Hibernate, Thymeleaf, MySQL, and Maven**. This project was built as part of my **Java Full Stack Development Training** at **Ethnotech Academy** under the guidance of **Shaik Dilshad Ma'am**.

The application demonstrates the implementation of a real-world e-commerce system with dynamic product management, database integration, and a responsive user interface following the MVC architecture.

---

## 🚀 Features

- 🛍️ Product Management (Create, Read, Update & Delete)
- 📂 Category-wise Product Organization
- 🔍 Product Listing & Details
- 💾 MySQL Database Integration
- ⚡ Dynamic Web Pages using Thymeleaf
- 🏗️ Spring MVC Architecture
- 📦 Dependency Management with Maven
- 🗄️ Data Persistence using Spring Data JPA & Hibernate
- 🎨 Responsive User Interface

---

## 🛠️ Tech Stack

### Backend
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate

### Frontend
- HTML5
- CSS3
- Bootstrap
- Thymeleaf

### Database
- MySQL

### Build Tool
- Maven

### IDE
- Spring Tool Suite (STS)

---

## 📂 Project Structure

```
SimpleEcommerce/
│── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── entity/
│   │   │   └── SimpleEcommerceApplication.java
│   │   ├── resources/
│   │   │   ├── templates/
│   │   │   ├── static/
│   │   │   └── application.properties
│── pom.xml
│── README.md
```

---

## ⚙️ Getting Started

### Prerequisites

- Java JDK 26 (or the version used for the project)
- Spring Tool Suite / Eclipse
- MySQL Server
- Maven

---

### Installation

1. Clone the repository

```bash
git clone https://github.com/yourusername/SimpleEcommerce.git
```

2. Navigate to the project

```bash
cd SimpleEcommerce
```

3. Configure MySQL database credentials in

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

4. Update Maven Dependencies

```
Right Click Project
      ↓
Maven
      ↓
Update Project
```

5. Run the application

```
Run As
   ↓
Spring Boot App
```

---

## 📸 Screenshots

> Add screenshots of your application here.

- 🏠 Home Page
- 🛍️ Product Page
- ➕ Add Product
- ✏️ Update Product
- 🗑️ Delete Product

---

## 📚 Learning Outcomes

Through this project, I gained practical experience in:

- Developing enterprise applications using Spring Boot
- Implementing MVC architecture
- Working with Spring Data JPA & Hibernate
- Connecting applications with MySQL
- Building dynamic web pages using Thymeleaf
- Managing dependencies with Maven
- Debugging and troubleshooting Spring Boot applications
- Applying best coding practices in Java Full Stack Development

---


## 🌟 Future Enhancements

- 👤 User Authentication & Authorization
- ❤️ Wishlist
- 🛒 Shopping Cart
- 💳 Online Payment Integration
- 📦 Order Tracking
- ⭐ Product Reviews & Ratings
- 📱 Responsive Mobile UI
- 📊 Admin Dashboard
- 🔔 Email Notifications


### ⭐ If you found this project useful, consider giving it a Star!
