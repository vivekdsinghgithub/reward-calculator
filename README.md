# reward-calculator
# Reward Points API (Spring Boot)

## 📌 Overview

This project calculates reward points based on customer transactions.

### Reward Rules:

* No points for amount ≤ 50
* 1 point for every ₹1 spent between 50–100
* 2 points for every ₹1 spent above 100

---

## 🚀 Features

* Calculate reward points per customer
* Monthly reward breakdown
* Date range filtering API
* Input validation with proper error handling

---

## 🛠️ Technologies Used

* Java 17
* Spring Boot
* Spring Data JPA
* Lombok

---

## 📡 API Endpoints

---

### 1️⃣ Calculate Rewards

**POST**
`http://localhost:8080/api/rewards`

### 📥 Sample Input

```json
[
  {
    "customerId": 1,
    "customerName": "Vivek",
    "amount": 120,
    "transactionDate": "2026-03-10"
  },
  {
    "customerId": 1,
    "customerName": "Vivek",
    "amount": 80,
    "transactionDate": "2026-04-20"
  },
  {
    "customerId": 2,
    "customerName": "Rahul",
    "amount": 130,
    "transactionDate": "2026-04-15"
  },
  {
    "customerId": 2,
    "customerName": "Rahul",
    "amount": 160,
    "transactionDate": "2026-05-15"
  },
  {
    "customerId": 2,
    "customerName": "Rahul",
    "amount": 150,
    "transactionDate": "2026-06-15"
  }
]
```

### 📤 Sample Output

```json
[
  {
    "customerId": 1,
    "customerName": "Vivek",
    "monthlyRewards": [
      {
        "month": "MARCH",
        "rewardPoints": 90
      },
      {
        "month": "APRIL",
        "rewardPoints": 30
      }
    ],
    "totalRewardPoints": 120
  },
  {
    "customerId": 2,
    "customerName": "Rahul",
    "monthlyRewards": [
      {
        "month": "APRIL",
        "rewardPoints": 110
      },
      {
        "month": "MAY",
        "rewardPoints": 170
      },
      {
        "month": "JUNE",
        "rewardPoints": 150
      }
    ],
    "totalRewardPoints": 430
  }
]
```

---

### 2️⃣ Calculate Rewards by Date Range

**POST**
`http://localhost:8080/api/rewards/date-range?startDate=2026-04-01&endDate=2026-04-30`

### 📥 Sample Input

```json
[
  {
    "customerId": 1,
    "customerName": "Vivek",
    "amount": 120,
    "transactionDate": "2026-03-10"
  },
  {
    "customerId": 1,
    "customerName": "Vivek",
    "amount": 80,
    "transactionDate": "2026-04-20"
  },
  {
    "customerId": 2,
    "customerName": "Rahul",
    "amount": 130,
    "transactionDate": "2026-04-15"
  }
]
```

### 📤 Sample Output

```json
[
  {
    "customerId": 1,
    "customerName": "Vivek",
    "monthlyRewards": [
      {
        "month": "APRIL",
        "rewardPoints": 30
      }
    ],
    "totalRewardPoints": 30
  },
  {
    "customerId": 2,
    "customerName": "Rahul",
    "monthlyRewards": [
      {
        "month": "APRIL",
        "rewardPoints": 110
      }
    ],
    "totalRewardPoints": 110
  }
]
```

---

## ⚙️ How to Run

1. Clone the repository:

   ```bash
   https://github.com/vivekdsinghgithub/reward-calculator/tree/main/AssignmentProject
   ```

2. Open project in IDE (Eclipse / IntelliJ)

3. Run Spring Boot application

4. Use Postman to test APIs

---

## ❗ Validation Rules

* Customer ID → Required
* Customer Name → Required
* Amount → Must be greater than 0
* Transaction Date → Required

---

## 👤 Author

**Vivek Singh**

