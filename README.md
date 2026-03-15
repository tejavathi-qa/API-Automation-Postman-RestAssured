# 🚀 API Automation Elite Portfolio (Postman + RestAssured)

![API Testing](https://img.shields.io/badge/Testing-API-green?style=for-the-badge&logo=postman)
![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java)
![JavaScript](https://img.shields.io/badge/Language-JavaScript-yellow?style=for-the-badge&logo=javascript)
![Framework](https://img.shields.io/badge/Framework-RestAssured-blue?style=for-the-badge&logo=apache-maven)

A comprehensive, industry-grade API automation ecosystem for the [ReqRes.in](https://reqres.in/) public API. This project showcases proficiency in both tool-based automation and professional software engineering approaches to Quality Assurance.

---

## 🌟 Why this Project?
API testing is the backbone of modern software development. This repository demonstrates:
- **Agility**: Rapid testing using Postman/Newman.
- **Scalability**: Robust, maintainable code using Java/RestAssured.
- **Reporting**: Advanced HTML reports for stakeholder visibility.

---

## 🛠️ Framework 1: Postman & Newman (JS)
Efficient testing for fast-paced environments.

### Key Features:
- 📁 **Modular Collection**: Tests grouped by domain (User Management).
- 🧠 **Dynamic Scripts**: Pre-request and Test scripts using JavaScript.
- 🚦 **Global Variables**: Environment-independent execution.
- 📊 **CLI Reports**: Automated runs with Newman.

### How to Run:
```bash
cd postman
npm install
npm run test:api
```

---

## ☕ Framework 2: RestAssured & TestNG (Java)
Enterprise-level SDET automation.

### Key Features:
- 🏗️ **POJO Architecture**: Mapping JSON responses to Java objects via Jackson.
- 💉 **Lombok**: Reduced boilerplate for clean, readable models.
- 🛠️ **BaseTest Pattern**: Centralized request/response specification.
- 📦 **Maven**: Dependency and build management.

### How to Run:
```bash
cd restassured
mvn clean test
```

---

## 🔍 API Scenarios Covered
| Method | Endpoint | Description | Validation |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/users` | List Users | Pagination, Data types, 200 OK |
| `POST` | `/api/users` | Create User | Success 201, Dynamic ID, Name match |
| `PUT` | `/api/users/2` | Update User | Response time, Update timestamp |
| `DELETE` | `/api/users/2` | Remove User | Status 204 No Content |

---

## 📈 Reporting
- **Postman**: Generates standard CLI output + HTML Reports (via `newman/` folder).
- **RestAssured**: Integrated with TestNG standard reporting.

---

## 👨‍💻 Connect with Me
- **GitHub**: [tejavathi-qa](https://github.com/tejavathi-qa)
- **Role**: Quality Assurance Engineer | Automation Specialist

---
*This project was built to demonstrate best practices in REST API automation.*
