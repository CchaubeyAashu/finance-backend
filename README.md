# Finance Backend Project

## About Project

This is a backend project I built for managing financial transactions.
It includes basic CRUD operations along with some additional features like filtering, summary, pagination, and search.

The main focus of this project was to understand backend logic, API design, and role-based access control.

---

## Features

### Transactions

* Add new transaction
* View all transactions
* Update transaction
* Delete transaction

Each transaction contains:

* amount
* type (INCOME / EXPENSE)
* category
* date
* description

---

### Summary

* Total Income
* Total Expense
* Balance calculation

---

### Filtering

* Filter by type (INCOME / EXPENSE)
* Filter by category

---

### Pagination

* Get limited data using:
  `/transactions/paginated?page=0&size=5`

---

### Search

* Search by keyword (category or description)

---

### Access Control

* Only ADMIN can:

    * add
    * update
    * delete
* Basic token check used:

  ```
  Authorization: Bearer ADMIN_TOKEN
  ```

---

## Tech Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

---

## How to Run

1. Create database in MySQL:

```
CREATE DATABASE finance_db;
```

2. Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=your_password
```

3. Run project:

```
mvn spring-boot:run
```

---

## API Examples

### Add Transaction

POST `/transactions`

```
{
  "amount": 500,
  "type": "EXPENSE",
  "category": "Food",
  "date": "2026-04-06",
  "description": "Lunch"
}
```

---

### Get All

GET `/transactions`

---

### Summary

GET `/transactions/summary`

---

## Notes

* Validation is applied on required fields
* Proper status codes are used
* Data is stored in MySQL
* Project is not production-level but demonstrates backend concepts clearly

---

## Author

Aashu Kumar Chaubey
