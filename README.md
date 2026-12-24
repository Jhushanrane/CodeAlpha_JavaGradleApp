# Student Management System using Java and Gradle

## Project Overview

The Student Management System is a terminal-based Java application developed as part of the **CodeAlpha DevOps Internship – Task 3**.

This application allows users to manage student records through a simple menu-driven interface. Users can add, display, search and delete student information.

Gradle is used for build automation, and JUnit is used for automated testing.

## Technologies Used

- Java
- Gradle
- JUnit
- Git
- GitHub
- Visual Studio Code

## Features

1. **Add Student:** Add student ID, name, course and marks.
2. **Display Students:** Display all available student records.
3. **Search Student:** Search for a student using their ID.
4. **Delete Student:** Remove a student record using their ID.
5. **Exit:** Terminate the application.

## Project Structure

```text
CodeAlpha_JavaGradleApp/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   └── java/org/example/
│   │   │       ├── App.java
│   │   │       └── Student.java
│   │   │
│   │   └── test/
│   │       └── java/org/example/
│   │           └── AppTest.java
│   │
│   └── build.gradle
│
├── gradle/
├── gradlew
├── gradlew.bat
├── settings.gradle
├── gradle.properties
├── .gitignore
└── README.md
```

## How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/Jhushanrane/CodeAlpha_JavaGradleApp.git
```

### 2. Open the Project

Open the downloaded project folder in Visual Studio Code.

### 3. Run the Application

For Windows, execute:

```powershell
.\gradlew.bat run
```

### 4. Run Unit Tests

```powershell
.\gradlew.bat test
```

### 5. Build the Project

```powershell
.\gradlew.bat build
```

## Java Concepts Used

- Classes and Objects
- Encapsulation
- Constructors
- Getter Methods
- ArrayList
- Scanner
- Switch Statements
- Loops
- Methods
- Lambda Expressions

## Importance of Gradle

Gradle is used to automate the software build process. It helps with:

- Project building
- Dependency management
- Automated testing
- Application execution
- Build automation

## Testing

JUnit is used to perform automated unit testing and verify that student information is stored and retrieved correctly.

The project was successfully tested and built using Gradle.

## Learning Outcomes

Through this project, I learned:

- Java application development.
- Object-Oriented Programming concepts.
- Gradle build automation.
- Dependency management.
- JUnit unit testing.
- Git and GitHub version control.

## Internship Details

**Internship:** CodeAlpha DevOps Internship

**Task:** Task 3 – Java Application Using Gradle

**Project Name:** Student Management System

**IDE:** Visual Studio Code

## Author

**Jhushan Rane**