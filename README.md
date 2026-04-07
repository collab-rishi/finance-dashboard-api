# Finance Dashboard API

A robust, secure backend service for personal finance management. This API allows users to track transactions, categorize spending, and view real-time financial summaries.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=Spring-Security&logoColor=white)

## 🚀 Features
* **Secure Authentication:** Implements Spring Security with BCrypt password hashing.
* **Transaction Management:** Full CRUD operations for financial records.
* **User Isolation:** Data is strictly isolated; users can only access their own records.
* **Dashboard Analytics:** Real-time aggregation of income, expenses, and total balance.
* **Validation:** Strict input validation for financial data integrity.


## 🛠 Tech Stack
* **Framework:** Spring Boot
* **Security:** Spring Security
* **Database:** PostgreSQL
* **ORM:** Spring Data JPA / Hibernate

## 📋 Prerequisites
* JDK 17 or higher
* Maven 3.x
* PostgreSQL 15+


## 🛣 API Endpoints

### Authentication
All requests require **Basic Authentication** (Email & Password).

### Transactions
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/v1/transactions` | Create a new transaction |
| `GET` | `/api/v1/transactions` | List all transactions for the user |
| `GET` | `/api/v1/transactions/dashboard/summary` | Get Income/Expense totals |

### Sample Request (POST)
```json
{
    "amount": 1500.00,
    "description": "Monthly Salary",
    "type": "INCOME",
    "category": "Payroll",
    "date": "2026-04-07"
}
```

---




### ⚙️ Installation

1. **Clone the repository:**
   ```bash
   git clone git@github.com:kumar-rishi/finance-dashboard-api.git
   cd finance-dashboard-api
   ```

2. **Configure Database**:
Update src/main/resources/application.properties with your PostgreSQL credentials.

3. **Build & Run**:

    ```bash
        mvn clean install
        mvn spring-boot:run
    ```