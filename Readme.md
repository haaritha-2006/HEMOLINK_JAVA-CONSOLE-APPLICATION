# 🩸 HemoLink
### Emergency Blood Donor Management System

**A Java and MySQL-based application for managing blood donors, receivers, blood requests, and donation records.**

![Java](https://img.shields.io/badge/Java-Backend-orange?logo=openjdk)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue?logo=mysql)
![JDBC](https://img.shields.io/badge/Connectivity-JDBC-red)
![Project](https://img.shields.io/badge/Project-Academic-success)
![Status](https://img.shields.io/badge/Status-Development-yellow)

---

## 📌 Overview

HemoLink is a console-based Emergency Blood Donor Management System developed using Java, JDBC, and MySQL.

The project aims to organize essential blood donation activities by maintaining donor and receiver information, managing blood requests, and recording donation details in a centralized database.

It provides separate menu-based operations for Admins, Donors, and Receivers, helping manage the major activities involved in a blood donation workflow.

The system uses Java for application logic and MySQL for persistent data storage, with JDBC connecting the application to the database.

## 🎯 Objectives

- Maintain donor and receiver information systematically.
- Register donors with their blood group, contact details, and location.
- Allow receivers to register and create blood requests.
- Record required blood groups, units, locations, and urgency levels.
- Allow administrators to manage blood requests and donation records.
- Maintain donation history for tracking purposes.
- Demonstrate practical implementation of Java, OOP, JDBC, and MySQL.

## ✨ Key Features

### 👨‍💼 Admin Module
- Admin login authentication.
- View all registered donors.
- View all registered receivers.
- View all blood requests.
- Record donations.
- View donation history.
- Update blood request status.
- Logout functionality.

### 🩸 Donor Module
- Register as a blood donor.
- Provide personal and blood group information.
- Enter location and last donation date.
- View donation history using donor ID.

### 🏥 Receiver Module
- Register as a blood receiver.
- Provide personal and blood group information.
- Create a blood request.
- Specify required blood group and units.
- Select request urgency (LOW, MEDIUM, HIGH).
- View the current status of a blood request.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| JDBC | Java–MySQL connectivity |
| MySQL | Relational database |
| SQL | Database creation and operations |
| Java OOP | Models, classes, objects and encapsulation |
| Java Collections | Managing retrieved records using Lists |
| Java LocalDate | Handling donation dates |
| Java LocalDateTime | Handling request and donation timestamps |

## 🏗️ System Architecture

HemoLink follows a layered architecture that separates user interaction, business operations, database access, and data representation.

```mermaid
flowchart TD
    A["MainHemo.java<br/>Console Interface"] --> B["Service Layer"]
    B --> C["DAO Layer"]
    C --> D["DBConnection.java"]
    D --> E[("MySQL Database")]

    B --> F["Model Classes"]
    C --> F

    subgraph Services
    S1["AdminService"]
    S2["DonorService"]
    S3["ReceiverService"]
    S4["BloodRequestService"]
    S5["DonationService"]
    end

    subgraph DAO
    D1["AdminDAO"]
    D2["DonorDAO"]
    D3["ReceiverDAO"]
    D4["BloodRequestDAO"]
    D5["DonationDAO"]
    end

    B --> Services
    C --> DAO
```

### Architecture Layers

| Layer | Responsibility |
|---|---|
| Main | Handles console menus and user input |
| Service | Coordinates application operations |
| DAO | Executes database queries and retrieves records |
| Model | Represents database entities as Java objects |
| Utility | Establishes JDBC database connections |
| Database | Stores application records in MySQL |

## 🔄 Application Workflow

```mermaid
flowchart TD
    A["Start HemoLink"] --> B["Main Menu"]
    B --> C["Choose User Role"]

    C --> D["Admin"]
    C --> E["Donor"]
    C --> F["Receiver"]

    D --> G["Admin Login"]
    G --> H["Manage Donors, Receivers and Requests"]
    H --> I["Record Donations and Update Status"]

    E --> J["Donor Registration"]
    J --> K["View Donation History"]

    F --> L["Receiver Registration"]
    L --> M["Create Blood Request"]
    M --> N["View Request Status"]

    I --> O["MySQL Database"]
    K --> O
    N --> O
```

## 🗄️ Database Design

The supplied `database.sql` defines four primary tables.

| Table | Description |
|---|---|
| `donors` | Stores donor details, blood group, availability and last donation date |
| `receivers` | Stores receiver personal and contact information |
| `blood_requests` | Stores requested blood group, units, location, urgency and status |
| `donations` | Stores donor-to-request donation records and donated units |

### Entity Relationship Diagram

```mermaid
erDiagram
    RECEIVERS ||--o{ BLOOD_REQUESTS : creates
    DONORS ||--o{ DONATIONS : makes
    BLOOD_REQUESTS ||--o{ DONATIONS : receives

    RECEIVERS {
        int receiver_id PK
        string name
        int age
        string blood_group
        string phone_number
        string location
    }

    DONORS {
        int donor_id PK
        string name
        int age
        string blood_group
        string phone_number
        string location
        boolean availability
        date last_donation_date
    }

    BLOOD_REQUESTS {
        int request_id PK
        int receiver_id FK
        string blood_group
        int units_required
        string location
        string urgency
        string status
        datetime request_date_time
    }

    DONATIONS {
        int donation_id PK
        int donor_id FK
        int request_id FK
        int units_donated
        datetime donation_date_time
    }
```

**Note:** The supplied SQL schema contains four tables. The AdminDAO also queries an `admins` table, so an admin table must be created before using admin login.

## 📊 Sample Dataset

The project ZIP includes sample CSV files containing donor and receiver records.

| Dataset | Records |
|---|---:|
| Donor records | 10 |
| Receiver records | 8 |
| Total sample records | 18 |

### Donor Availability — Sample Data

The supplied `Donors.csv` contains 7 available and 3 unavailable donor records.

```mermaid
pie showData
    title Sample Donor Availability
    "Available" : 7
    "Unavailable" : 3
```

### Donor Blood Group Distribution — Sample Data

```mermaid
xychart-beta
    title "Donor Blood Group Distribution"
    x-axis ["O+", "A+", "O-", "B+", "AB+", "A-", "B-"]
    y-axis "Donors" 0 --> 5
    bar [4, 1, 1, 1, 1, 1, 1]
```

*These charts represent the supplied CSV sample records, not live database statistics.*

## 📁 Project Structure

```text
HemoLink/
│
├── database.sql
├── Donors.csv
├── Receivers.csv
├── Hemolink_sample_data.xlsx
├── MainHemo.java
│
└── src/
    ├── dao/
    │   ├── AdminDAO.java
    │   ├── DonorDAO.java
    │   ├── ReceiverDAO.java
    │   ├── BloodRequestDAO.java
    │   └── DonationDAO.java
    │
    ├── model/
    │   ├── Admin.java
    │   ├── Donor.java
    │   ├── Receiver.java
    │   ├── BloodRequest.java
    │   └── Donation.java
    │
    ├── service/
    │   ├── AdminService.java
    │   ├── DonorService.java
    │   ├── ReceiverService.java
    │   ├── BloodRequestService.java
    │   └── DonationService.java
    │
    └── util/
        └── DBConnection.java
```

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK (JDK 8 or later recommended)
- MySQL Server
- MySQL Workbench (optional)
- MySQL Connector/J
- Java IDE such as Eclipse, IntelliJ IDEA, or VS Code

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/HemoLink.git
```

### Step 2: Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE hemolink_db;
USE hemolink_db;
```

Execute the supplied `database.sql` file to create the donor, receiver, blood request, and donation tables.

### Step 3: Create the Admin Table

The current Java admin login implementation expects an `admins` table. Create it before using the Admin module.

```sql
CREATE TABLE admins (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
```

For a local demonstration, insert a test admin account using your own credentials. The current code compares passwords directly; production systems should use securely hashed passwords.

### Step 4: Configure JDBC

Update the database connection details in:

`src/util/DBConnection.java`

Configure:
- MySQL database URL
- Database username
- Database password

Add MySQL Connector/J to the project's classpath.

**Security:** Do not commit real database passwords or credentials to GitHub. Use environment variables or an external configuration file excluded from version control.

### Step 5: Run the Application

Run:

```text
MainHemo.java
```

The HemoLink main menu will appear in the console.

## 🧠 Concepts Demonstrated

This project helped me apply several Java and database concepts in a practical application:

- Object-Oriented Programming
- Classes, objects and constructors
- Encapsulation using getters and setters
- Model classes
- ArrayList and List
- DAO and Service Layer separation
- JDBC connectivity
- PreparedStatement
- ResultSet
- SQL INSERT, SELECT, UPDATE and DELETE
- Primary keys and foreign keys
- Database relationships
- Date and time handling
- Menu-driven programming
- CRUD operations

## 🚀 Future Enhancements

The following are potential improvements, not features currently implemented:

- Blood group and location-based donor search.
- More detailed donor eligibility and availability management.
- Improved validation and error handling.
- Secure password hashing and role-based access control.
- Automatic request and donation status synchronization.
- A web-based interface.
- Email or SMS notifications.
- Reporting and analytics dashboard.

## 🌍 Project Impact

HemoLink is designed around a practical social need: organizing blood donor information and blood requests.

By maintaining structured donor, receiver, request, and donation records, the system demonstrates how software can support the coordination of blood donation activities.

It is an academic project and does not replace medical advice, professional blood bank systems, or clinical donor eligibility checks.

## 👩‍💻 Developer

**Haaritha S**  
BE Computer Science and Engineering  
2023–2027

Interested in Java development, backend technologies, database management, and building practical software applications.

## ⭐ Acknowledgement

This project represents my hands-on learning and implementation of Java, JDBC, MySQL, and object-oriented programming.

Thank you for visiting HemoLink!

**Connecting records. Organizing requests. Supporting the spirit of blood donation.** 🩸
