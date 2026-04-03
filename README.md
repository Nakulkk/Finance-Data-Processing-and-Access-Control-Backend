# Financial Management Dashboard Summary APIs

This project provides a robust Spring Boot backend for a financial management dashboard. It includes sophisticated data aggregation APIs for total metrics, category-wise spending, and long-term financial trends, complete with automatic database seeding and full API documentation.

# Features

- **Dashboard Summary**: Real-time aggregation of Total Income, Total Expenses, and Net Balance.
- **Categorized Insights**: Detailed breakdown of spending across various categories (e.g., Food, Salary, Rent).
- **Trend Analysis**: Statistical data for the last 6 months of financial activity, ready for charting.
- **Interactive API Documentation**: Built-in Swagger UI for exploring and testing endpoints.
- **Smart Data Initialization**: Automatically populates mock data on first run for immediate demonstration.

# Technology Stack

- **Framework**: Spring Boot 3.2.2
- **Language**: Java 17
- **Database**: MySQL
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **API Docs**: Swagger (SpringDoc OpenAPI)

## Prerequisites

- **Java 17** or higher installed.
- **MySQL Server** running.

## Installation & Setup

1. **Configure Database**:
   Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/finance?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

2. **Build the Project**:
   ```bash
   mvn clean install
   ```

3. **Run the Application**:
   ```bash
   mvn spring-boot:run
   ```

## API Endpoints

| Endpoint | Method | Description |
| :--- | :--- | :--- |
| `/api/dashboard/summary` | `GET` | Returns totals (Income/Expense/Balance) and recent activity. |
| `/api/dashboard/trends` | `GET` | Returns monthly income vs expense trends for charting. |
| `/swagger-ui.html` | `GET` | Interactive Swagger documentation. |

## Testing with Postman/Swagger

Once the application is running, you can access the **Swagger UI** at:
[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Project Structure

```text
src/main/java/com/example/finance/
├── controller/        # API Endpoints
├── service/           # Business Logic & Aggregation
├── repository/        # JPA Repositories (Custom Queries)
├── model/             # Entities & Enums
├── dto/               # Data Transfer Objects for JSON responses
└── component/         # Data Initializer for mock records
```
# AUTHOR :- NAKUL KAILAS KAPRE