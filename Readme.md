# Employee Management System

A Java Swing desktop application for managing full-time and part-time employee records, organizational departments, and payroll calculations with persistent flat-file storage.

## Features

* **Authentication System:** Admin login interface (`LoginPage`) securing access to the main application dashboard.
* **Interactive Dashboard:** Centralized GUI (`DashboardFrame`) featuring a collapsible sidebar, live KPI summary cards (Total Employees, Full-Time Staff, Part-Time Staff, Departments), and a searchable/filterable employee directory.
* **Polymorphic Employee Management:** Supports both **Full-Time** (`Basic Salary + Bonus`) and **Part-Time** (`Hours × Hourly Rate`) employees via an abstract `Employee` class hierarchy (`Fulltime`, `Parttime`), with full CRUD, search (by ID or Name), and department filtering.
* **Department Management:** Create, rename, and delete departments (`DepartmentManagementPage`) with automatic cascading updates to employee records and deletion protection when a department still has assigned staff.
* **Input Validation:** Dedicated validation classes (`EmployeeValidation`, `DepartmentValidation`) preventing duplicate IDs, negative salaries/hours, or invalid department assignments.
* **Persistent Storage:** Automatic reading and writing of sorted records to local pipe-delimited files (`employees.txt` and `departments.txt`) via `FileHandler`, with default departments (`IT`, `Human Resources`, `Finance`, `Marketing`, `Sales`) initialized on first run.

## Project Structure

```text
Employee-Management-System-main/
├── Main.java                      # Application entry point & initial data loader
├── LoginPage.java                 # User authentication GUI
├── DashboardFrame.java            # Main dashboard with KPI cards, directory & navigation
├── Employee.java                  # Abstract Employee model with Fulltime & Parttime subclasses
├── EmployeeManager.java           # Business logic & CRUD operations for employees
├── EmployeeFormPanel.java         # Dynamic UI form for adding/editing employees
├── EmployeeValidation.java        # Validation rules for employee data
├── Departments.java               # Department data model
├── DepartmentManager.java           # Business logic & CRUD operations for departments
├── DepartmentManagementPage.java  # UI view for managing departments
├── DepartmentValidation.java      # Validation rules for department data
├── FileHandler.java               # Flat-file I/O persistence (employees.txt, departments.txt)
└── LAB7.html                      # Interactive UML class diagram (draw.io viewer)
```

## Prerequisites

* **Java Development Kit (JDK):** JDK 8 or higher.
* **IDE (Optional):** IntelliJ IDEA, Eclipse, NetBeans, or VS Code with Java extensions.

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/Omar-Sherif06/Employee-Management-System.git
cd Employee-Management-System
```

### 2. Compile & Run

Because all source files belong to the `GUI` package, compile them into a build directory and run `GUI.Main`:

```bash
mkdir -p bin
javac -d bin *.java
java -cp bin GUI.Main
```

### 3. Default Login Credentials

* **Username:** `admin`
* **Password:** `admin123`

## Architecture Overview

The codebase is organized under the `GUI` package with clear separation of responsibilities:

* **Models (`Employee`, `Fulltime`, `Parttime`, `Departments`):** Encapsulate entity attributes and polymorphic salary calculations (`calcSalary()`).
* **Managers (`EmployeeManager`, `DepartmentManager`):** Coordinate in-memory collections, search/filter queries, and persistence triggers.
* **Validation (`EmployeeValidation`, `DepartmentValidation`):** Enforce ID uniqueness, non-empty fields, and valid numeric ranges.
* **Persistence (`FileHandler`):** Reads and writes pipe-delimited (`|`) records sorted by ID to `employees.txt` and `departments.txt`.
* **UI (`LoginPage`, `DashboardFrame`, `EmployeeFormPanel`, `DepartmentManagementPage`):** Java Swing views using `CardLayout` for seamless single-window navigation.

## Contributors

* **Omar Sherif** — [GitHub](https://github.com/Omar-Sherif06)
* **Zieneldin Ahmed** — [GitHub](https://github.com/zieneldinahmed)