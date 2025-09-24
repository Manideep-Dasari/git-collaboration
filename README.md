# Java Developer Internship – Git & Collaboration

## 🎯 Objective
Practice version control by pushing all internship tasks to GitHub with proper documentation and commit history

---

## 🚀 Steps Followed
### 1. Create a GitHub Repository
- A new repository was created to maintain all tasks.
### 2. Initialize Git in Local Project Folder
```bash
git init
```
### 3. Add All Files & Make First Commit
```bash
git add .
git commit -m "Day 1 completed"
```
### 4. Connect Remote Repository & Push Code
```bash
git remote add origin <https://github.com/Manideep-Dasari/student-management-system>
git branch -M main
git push origin main
```
### 5. Repeat Commits for Each Day’s Task
- For every new task completed, changes were staged, committed with a meaningful message, and pushed.
Example:
```bash
git add .
git commit -m "Day 5 completed - File I/O with Exception Handling"
git push origin main
```
### 6. Add README.md with Project Overview & Steps to Run
- A README file documents the **purpose of the tasks, how to run them, and commit history.**

---

## 📂 Repository Structure
```bash
Task_1/
Task_2/
Task_3/
Task_4/
Task_5/
Task_6/
Task_7/
Task_8/
Task_9/
Task_10/
README.md
```

---

## 📜 Commit History
```bash
| Day | Commit Message                                       | Description                                                               |
| --- | ---------------------------------------------------- | ------------------------------------------------------------------------- |
| 1   | `Day 1 completed - Student Management with OOP`      | Created a simple program to manage students using Java OOP concepts       |
| 2   | `Day 2 completed - String Operations`                | Implemented string reverse, character count, and palindrome check         |
| 3   | `Day 3 completed - Collections and Sorting`          | Used Java Collections with Comparator for sorting                         |
| 4   | `Day 4 completed - File I/O`                         | Read data from a file, processed it, and wrote results to another file    |
| 5   | `Day 5 completed - File I/O with Exception Handling` | Enhanced File I/O with robust exception handling                          |
| 6   | `Day 6 completed - Database CRUD`                    | Connected Java application to database and performed CRUD operations      |
| 7   | `Day 7 completed - REST API with CRUD`               | Built a Spring Boot REST API for task management with JSON data exchange  |
| 8   | `Day 8 completed - Web Page with API Integration`    | Created a simple web page interacting with the Spring Boot REST API       |
| 9   | `Day 9 completed - Unit Testing for REST API`        | Wrote unit tests for the REST API to ensure reliability and functionality |
| 10  | `Day 10 completed - Git & Collaboration`             | Pushed all tasks to GitHub with commit history and documentation          |
```

---

## ▶️ Steps to Run a Task (Example: Spring Boot Project)
### 1. Navigate to the desired task folder:
```bash
cd Task_7
```
### 2. Run using Maven:
```bash
mvn spring-boot:run
```
### 3. Or build and run jar:
```bash
mvn clean install
java -jar target/*.jar
```

---

✅ All internship tasks (Day 1 – Day 10) are version-controlled and pushed to GitHub with **clear commit history, structured documentation, and collaboration-ready setup.**
