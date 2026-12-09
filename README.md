# 🏦 Banking Management System

A full-stack **Banking Management System** built with **Java, Spring Boot, Spring Data JPA, and MySQL** on the backend, and **HTML5, CSS3, and Vanilla JavaScript** on the frontend.

This application simulates core digital banking workflows—allowing users to open bank accounts with auto-generated **11-digit account numbers**, check PIN-protected balances, deposit and withdraw money, view all registered accounts, and close accounts securely.

---

## ✨ Key Features

- **Create Account:** Opens a new bank account and automatically generates a unique sequential **11-digit account number** (e.g., `10000000001`).
- **Check Balance:** Displays the current account balance after verifying the customer's **6-digit PIN**.
- **Deposit Money:** Adds funds to an existing bank account with positive-amount validation.
- **Withdraw Money:** Deducts funds after verifying the **6-digit PIN** and ensuring sufficient balance.
- **List All Accounts:** Displays a live table of all registered bank accounts stored in MySQL.
- **Delete Account:** Permanently closes and removes an account after PIN verification.
- **Transactional Integrity:** Uses Spring's `@Transactional` annotation to guarantee atomic database operations and automatic rollbacks on errors.

---

## 🛠️ Tech Stack

### Backend
- **Java 17+**
- **Spring Boot** (Spring Web, Spring Data JPA)
- **Hibernate ORM**
- **MySQL**
- **Maven**

### Frontend
- **HTML5** (Multi-page interface)
- **CSS3** (Responsive card and grid layout)
- **JavaScript (ES6+)** (`fetch` API with `async/await`)

---

## 🏗️ Project Architecture

The backend follows a clean **3-Layer Architecture**:

```text
src/main/
├── java/com/yourbank/core/account/
│   ├── Account.java              # JPA Entity mapped to MySQL 'accounts' table
│   ├── AccountRepository.java    # Spring Data JPA Repository interface
│   ├── AccountService.java       # Business logic, PIN verification & @Transactional rules
│   └── AccountController.java    # REST API endpoints (@RestController)
└── resources/
    ├── application.properties    # MySQL & Hibernate configuration
    └── static/
        ├── index.html            # Welcome landing page
        ├── dashboard.html        # Main operations menu
        ├── create.html           # Open new account page
        ├── balance.html          # Check balance page
        ├── deposit.html          # Deposit money page
        ├── withdraw.html         # Withdraw money page
        ├── accounts.html         # List all accounts table page
        ├── delete.html           # Delete account page
        ├── style.css             # Shared stylesheet
        └── app.js                # Frontend API integration
```

---

## 🔌 REST API Endpoints

| HTTP Method | Endpoint | Parameters / Body | Description |
| :--- | :--- | :--- | :--- |
| **`POST`** | `/api/accounts` | JSON Body: `{ "name", "pin", "balance" }` | Create a new account & generate 11-digit account number |
| **`GET`** | `/api/accounts/{accountNumber}/balance` | Query Param: `?pin=123456` | Check account balance (PIN required) |
| **`PUT`** | `/api/accounts/{accountNumber}/deposit` | Query Param: `?amount=5000` | Deposit money into an account |
| **`PUT`** | `/api/accounts/{accountNumber}/withdraw` | Query Params: `?pin=123456&amount=1000` | Withdraw money from an account (PIN required) |
| **`GET`** | `/api/accounts` | None | Retrieve all bank accounts |
| **`DELETE`** | `/api/accounts/{accountNumber}` | Query Param: `?pin=123456` | Delete an account (PIN required) |

---

## 🚀 How to Run Locally

### 1. Prerequisites
- **JDK 17** or higher
- **MySQL Server** running on `localhost:3306`
- **Maven** (or IDE like Eclipse / STS / IntelliJ IDEA)

### 2. Configure MySQL Database
Create a database in MySQL:
```sql
CREATE DATABASE banking_db;
```

Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.application.name=banking-management-system

spring.datasource.url=jdbc:mysql://localhost:3306/banking_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Run the Application
Run the main Spring Boot application class from your IDE, or via terminal:
```bash
mvn spring-boot:run
```

### 4. Open in Browser
Navigate to:
```text
http://localhost:8080/index.html
```

---

## 🔮 Future Enhancements
- Encrypt customer PINs using **Spring Security (`BCryptPasswordEncoder`)**.
- Add a **Transaction History** ledger to record deposits, withdrawals, and fund transfers.
- Introduce **Global Exception Handling (`@RestControllerAdvice`)** for standardized HTTP error responses.

---

## 👨‍💻 Author
**Chittem Vishnuvardhan**  
- GitHub: [@chittemvishnuvardhan](https://github.com/chittemvishnuvardhan)
