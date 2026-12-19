# 💼 SmartCRM — Desktop Client Relationship Management System

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java_Swing-007396?style=flat-square&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/Database-MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Architecture](https://img.shields.io/badge/Pattern-DAO-1E3A5F?style=flat-square)

A Java desktop **Customer Relationship Management (CRM)** application built for managing **clients, follow-ups, payments, and day-to-day business operations**. Designed with a clean **Model–DAO–View** architecture and **JDBC** integration with **MySQL**.

---

## ✨ Key Features

- **User Authentication (`LoginFrm`, `UserDao`)** — Secure login flow controlling access to the system.
- **Dashboard & Navigation (`DashboardFrm`, `MainFrm`)** — Central hub providing quick access to CRM modules and business overviews.
- **Client Management (`Client`, `ClientDao`, `ManageClientFrm`)** — Full CRUD operations (Create, Read, Update, Delete) and client search/filtering.
- **Follow-Up Tracking (`FollowUp`, `FollowUpDao`, `ManageFollowUpFrm`)** — Log and manage scheduled client follow-ups, types, and next actions.
- **Payment Management (`Payment`, `PaymentDao`)** — Record and track client payment transactions.
- **Database Layer (`DBConnection`)** — Centralized JDBC connection management using `PreparedStatement` to help prevent SQL injection.

---

## 🏗️ Project Structure

| Layer | Files | Purpose |
| :--- | :--- | :--- |
| **Models (Entities)** | `Client.java`, `FollowUp.java`, `Payment.java` | Data objects representing core business entities. |
| **Data Access (DAO)** | `ClientDao.java`, `FollowUpDao.java`, `PaymentDao.java`, `UserDao.java` | Encapsulated SQL/JDBC operations (`CRUD`, queries). |
| **Database Config** | `DBConnection.java` | Manages the MySQL JDBC connection. |
| **UI Forms (Swing)** | `LoginFrm.java`, `MainFrm.java`, `DashboardFrm.java`, `ManageClientFrm.java`, `ManageFollowUpFrm.java` | Desktop graphical interface. |
| **Testing** | `TestAddClient.java` | Quick test runner for client insertion. |
| **Assets** | `*.png` icons | UI icons (`dashboard`, `clients`, `followup`, `payments`, `search`, `edit`, `delete`, etc.). |

---

## 🛠️ Tech Stack

- **Language:** Java (JavaSE-21, Modular with `module-info.java`)
- **GUI:** Java Swing
- **Database:** MySQL (via `mysql-connector-java` JDBC driver)
- **Design Pattern:** DAO (Data Access Object)

---

## 🚀 How to Run Locally

1. **Clone the repository**
   ```bash
   git clone [https://github.com/walidbkr/SmartCRM-Management-System.git](https://github.com/walidbkr/SmartCRM-Management-System.git)
