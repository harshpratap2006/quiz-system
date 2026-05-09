# 🧠 Quiz System — Java Desktop Application

A full-featured **quiz management and assessment platform** built with Java Swing and MySQL. Supports two roles — **Students** who take quizzes and track their scores, and **Admins** who create and manage quiz content — all through a clean, intuitive GUI.

> Built as a Java Mini Project demonstrating **3-Tier Architecture**, **OOP principles**, and **JDBC database integration**.

---

## ✨ Features

### 👤 Student
- **Register & Login** with secure SHA-256 password hashing
- **Browse available quizzes** with difficulty labels (Easy / Medium / Hard)
- **Take quizzes** with randomized question order and a **30-second countdown timer** per question
- **View score results** with percentage, color-coded grade, and feedback message
- **Quiz history** — review all past attempts with scores and timestamps

### 🔧 Admin
- **Full quiz CRUD** — create, update, and delete quizzes
- **Add questions** with 4 multiple-choice options and a correct answer
- **Cascading delete** — removing a quiz automatically removes all its questions
- **Dedicated admin panel** with a real-time quiz table

---

## 🏗️ Architecture

The project follows a clean **3-Tier Architecture** separating concerns across layers:

```
src/
├── Main.java                  ← Entry point
├── config.properties          ← DB credentials (git-ignored)
│
├── model/                     ← Data Layer (POJOs)
│   ├── User.java
│   ├── Admin.java             ← Extends User (inheritance)
│   ├── Quiz.java
│   ├── Question.java
│   └── Result.java
│
├── dao/                       ← Data Access Layer
│   ├── DBConnection.java      ← JDBC connection manager
│   ├── AppException.java      ← Custom runtime exception
│   ├── UserDAO.java
│   ├── QuizDAO.java
│   ├── QuestionDAO.java
│   └── ResultDAO.java
│
├── service/                   ← Business Logic Layer
│   ├── AuthService.java       ← Login, registration, validation
│   ├── QuizService.java       ← Quiz & question operations
│   └── ResultService.java     ← Score persistence
│
├── ui/                        ← Presentation Layer (Swing)
│   ├── MainFrame.java         ← JFrame shell with panel swapping
│   ├── LoginPanel.java
│   ├── RegisterPanel.java
│   ├── DashboardPanel.java    ← Quiz selection for students
│   ├── QuizPanel.java         ← Quiz-taking with timer
│   ├── ResultPanel.java       ← Score display after quiz
│   ├── HistoryPanel.java      ← Past results table
│   └── AdminPanel.java        ← Quiz & question management
│
└── util/                      ← Utilities
    ├── PasswordUtil.java       ← SHA-256 hashing
    └── Session.java            ← Tracks logged-in user
```

### OOP Concepts Demonstrated

| Concept | Where |
|---|---|
| **Encapsulation** | Private fields + getters/setters in all model classes |
| **Inheritance** | `Admin extends User` |
| **Polymorphism** | Role-based panel routing (`ADMIN` → AdminPanel, `USER` → DashboardPanel) |
| **Abstraction** | Service layer hides DAO details from UI |

---

## 🛠️ Tech Stack

| Component | Technology |
|---|---|
| Language | Java 8+ |
| GUI | Java Swing (Nimbus Look & Feel) |
| Database | MySQL 8.0+ |
| JDBC Driver | MySQL Connector/J 9.6.0 |
| Password Security | SHA-256 Hashing |

---

## 🚀 Setup & Installation

### Prerequisites
- **Java JDK 8** or higher
- **MySQL 8.0** or higher
- **MySQL Connector/J** JAR (place in `lib/` directory)

### 1. Clone the Repository

```bash
git clone https://github.com/harshpratap2006/quiz-system.git
cd quiz-system
```

### 2. Set Up the Database

Run the provided schema script in MySQL:

```bash
mysql -u root -p < schema.sql
```

This creates the `quiz_system` database, all required tables, and seeds a default admin account.

### 3. Configure Database Credentials

Copy the example config and fill in your MySQL credentials:

```bash
cp src/config.properties.example src/config.properties
```

Edit `src/config.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/quiz_system
db.user=root
db.password=your_password_here
```

### 4. Compile & Run

```bash
# Compile
javac -cp "lib/*" -d out src/*.java src/**/*.java

# Run
java -cp "out;lib/*" Main
```

> **Note:** On macOS/Linux, replace `;` with `:` in the classpath.

---

## 🔐 Default Login

| Role | Username | Password |
|---|---|---|
| Admin | `admin` | `admin` |

> ⚠️ **Change the default admin password after first login.**

To create a student account, use the **Register** button on the login screen.

---

## 📸 Application Flow

```
Login Screen
    ├── [Student Login] → Dashboard → Select Quiz → Take Quiz (with timer) → Results → History
    ├── [Admin Login]   → Admin Panel → Add/Delete Quizzes → Add Questions
    └── [Register]      → Create Account → Back to Login
```

---

## 📂 Database Schema

```
Users ──────────┐
                │
Quiz ───────────┤── Results (user_id, quiz_id, score, date)
    │           │
    └── Questions (4 options + correct_option)
```

Four tables: **Users**, **Quiz**, **Questions**, **Results** — with foreign key constraints and cascading deletes. See [`schema.sql`](schema.sql) for the full DDL.

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m "Add your feature"`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
