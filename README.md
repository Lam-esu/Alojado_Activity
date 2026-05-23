# Secure Inventory JavaFX Application

A secure Java desktop application built with JavaFX, Maven, JDBC, MySQL, MVC architecture, BCrypt password hashing, and HikariCP connection pooling.

## Features

- Login screen with BCrypt password verification
- Dashboard screen
- Product records management screen
- Settings/profile screen
- MySQL database connection using JDBC
- HikariCP connection pooling
- Environment-based credentials
- CRUD operations for inventory products
- MVC-style project structure
- Input validation and exception handling
- Public GitHub repository-ready structure

## Screens

### Login Screen
Users sign in using a username and password.

### Dashboard Screen
Shows logged-in user details and navigation buttons.

### Records Management Screen
Users can create, read, update, and delete inventory products.

### Settings/Profile Screen
Displays profile and security reminders.

## Project Structure

```text
secure-inventory-javafx/
├── pom.xml
├── .env.example
├── .gitignore
├── README.md
├── sql/
│   ├── 01_create_database.sql
│   └── 02_sample_data.sql
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── secureinventory/
        │           ├── MainApp.java
        │           ├── config/
        │           ├── controller/
        │           ├── dao/
        │           ├── model/
        │           ├── service/
        │           └── util/
        └── resources/
            ├── css/
            └── fxml/
```

## Requirements

- Java JDK 17 or newer
- Maven
- MySQL Server
- VS Code, IntelliJ IDEA, or NetBeans

## Database Setup

Open MySQL and run:

```bash
mysql -u root -p < sql/01_create_database.sql
mysql -u root -p < sql/02_sample_data.sql
```

Default sample account:

```text
Username: admin
Password: admin123
```

## Environment Setup

Copy `.env.example` and rename it to `.env`.

```bash
cp .env.example .env
```

Edit `.env`:

```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=secure_inventory_db
DB_USER=root
DB_PASSWORD=your_mysql_password
```

Important: never commit `.env` to GitHub. It is already listed in `.gitignore`.

## Running the Application

From the project root:

```bash
mvn clean javafx:run
```

## How Credentials Are Secured

Database credentials are not hardcoded in the Java source code. They are loaded from environment variables or from a local `.env` file using `dotenv-java`.

User passwords are not stored as plain text. The application verifies passwords using BCrypt hashes.

The sample admin password hash is stored in the SQL seed file. In a real deployment, create users through a controlled registration/admin process.

## GitHub Upload Steps

```bash
git init
git add .
git commit -m "Initial secure JavaFX inventory app"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/secure-inventory-javafx.git
git push -u origin main
```

Before pushing, confirm that `.env` is not included:

```bash
git status
```
