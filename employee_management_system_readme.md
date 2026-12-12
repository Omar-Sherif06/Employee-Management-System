# Employee Management System

A Java-based desktop application built with Java Swing for managing employee records, organizational departments, and user authentication with persistent file storage.

## Features

* **Authentication System:** Secure login interface (`LoginPage`) controlling access to the main dashboard.
* **Interactive Dashboard:** Centralized GUI (`DashboardFrame`) providing seamless navigation between employee and department management views.
* **Employee Management:** Add, update, view, and manage employee records (`EmployeeManager`, `EmployeeFormPanel`) with built-in input validation (`EmployeeValidation`).
* **Department Management:** Create, organize, and validate company departments (`DepartmentManagementPage`, `DepartmentManager`, `DepartmentValidation`).
* **Persistent Storage:** Automatic reading and writing of employee and department records using local file handling (`FileHandler`).

## Project Structure

```text
Employee-Management-System-main/
├── Main.java                      # Application entry point
├── LoginPage.java                 # User authentication GUI
├── DashboardFrame.java            # Main application dashboard window
├── Employee.java                  # Employee data model
├── EmployeeManager.java           # Business logic for employee operations
├── EmployeeFormPanel.java         # UI panel for adding/editing employees
├── EmployeeValidation.java        # Input validation rules for employee data
├── Departments.java               # Department data model
├── DepartmentManager.java         # Business logic for department operations
├── DepartmentManagementPage.java  # UI page for managing departments
├── DepartmentValidation.java      # Input validation rules for department data
├── FileHandler.java               # File I/O operations for data persistence
└── LAB7.html                      # Project documentation / lab reference file
```

## Prerequisites

* **Java Development Kit (JDK):** JDK 8 or higher installed on your machine.
* **IDE (Optional):** IntelliJ IDEA, Eclipse, NetBeans, or VS Code with Java extensions.

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/Omar-Sherif06/Employee-Management-System.git
cd Employee-Management-System
```

### 2. Compile the Application

Open a terminal in the directory containing the `.java` files and run:

```bash
javac *.java
```

### 3. Run the Application

Start the application using the `Main` class:

```bash
java Main
```

## Architecture Overview

The project follows a clean separation of concerns:
* **Models (`Employee`, `Departments`):** Define the core attributes and data structures.
* **Managers (`EmployeeManager`, `DepartmentManager`):** Handle CRUD operations and collection management.
* **Validation (`EmployeeValidation`, `DepartmentValidation`):** Ensure data integrity before saving records.
* **Persistence (`FileHandler`):** Serializes/deserializes data to local storage so records persist across sessions.
* **UI (`LoginPage`, `DashboardFrame`, `EmployeeFormPanel`, `DepartmentManagementPage`):** Java Swing components providing an intuitive graphical interface.

## Author

* **Omar Sherif** — [GitHub Profile](https://github.com/Omar-Sherif06)