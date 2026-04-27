# Student Record Management System

A robust, console-based Java application designed for administrators to manage student records efficiently. This system demonstrates core Java principles including Encapsulation, Static Data Management, and Error Handling.

## Features
- **Add Students**: Create new records with unique IDs, names, ages, and grades.
- **Update Records**: Modify existing student information using their Student ID.
- **View Records**: Search and display specific student details.
- **Error Handling**: Validates numeric inputs and manages "Student Not Found" scenarios.

---

## Technical Architecture

### 1. Data Encapsulation (`Student.java`)
The system follows the **Encapsulation** principle by using:
- **Private Instance Variables**: `name`, `id`, `age`, and `grade` are hidden from direct outside access.
- **Getters & Setters**: Public methods provide controlled access to modify or retrieve data.

### 2. Management Logic (`StudentManagement.java`)
- **Static Storage**: Uses a `private static Student[]` array to persist data across the application session.
- **Logic Separation**: All business logic (adding/updating) is separated from the user interface.

### 3. Administrator Interface (`AdministratorInterface.java`)
- **Menu-Driven**: A persistent console menu built with `switch-case` logic.
- **Robustness**: Implements `try-catch` blocks to handle `NumberFormatException`, ensuring the program doesn't crash on invalid text input.

---

## Installation & Usage

### Prerequisites
- Java Development Kit (JDK) 8 or higher.
- A terminal or VS Code Terminal.

### Step 1: Compilation
Open your terminal in the project folder and run:
```bash
javac Student.java StudentManagement.java AdministratorInterface.java