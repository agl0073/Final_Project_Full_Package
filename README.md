### Refactoring Code Smells with Selenium Validation

---

## 📌 Project Overview

This project demonstrates the identification, implementation, and professional refactoring of common **code smells** using best practices in software engineering.

The main objective is to improve code quality, maintainability, and scalability while ensuring that all functionality remains intact through **automated testing with Selenium WebDriver**.

The project follows a structured cycle:

> **Introduce Code Smells → Validate Behavior → Refactor → Re-test**

---

## 🛠️ Technical Stack

* **Language:** Java
* **IDE:** IntelliJ IDEA (refactoring tools & shortcuts)
* **Testing:** Selenium WebDriver
* **Version Control:** Git & GitHub

---

## 🧪 Code Smells Identified

The project includes at least **10 different code smells**, grouped by category:

| #  | Code Smell             | Category         | Description                                                 |
| -- | ---------------------- | ---------------- | ----------------------------------------------------------- |
| 1  | Long Method            | Bloater          | Methods with excessive length and multiple responsibilities |
| 2  | Large Class            | Bloater          | Classes handling too many responsibilities                  |
| 3  | Switch Statements      | OO Abuser        | Conditional logic replacing proper polymorphism             |
| 4  | Temporary Fields       | OO Abuser        | Fields used only in specific scenarios                      |
| 5  | Divergent Change       | Change Preventer | One class modified for multiple unrelated reasons           |
| 6  | Shotgun Surgery        | Change Preventer | A single change requiring multiple file edits               |
| 7  | Duplicate Code         | Dispensable      | Repeated logic across multiple classes                      |
| 8  | Dead Code              | Dispensable      | Unused methods or variables                                 |
| 9  | Feature Envy           | Coupler          | A class overly dependent on another class                   |
| 10 | Inappropriate Intimacy | Coupler          | Classes accessing each other's internal details             |

---

## 🔧 Refactoring Techniques Applied

Each code smell was resolved using professional refactoring techniques:

| Code Smell             | Refactoring Technique             | Result                              |
| ---------------------- | --------------------------------- | ----------------------------------- |
| Long Method            | Extract Method                    | Improved readability and modularity |
| Large Class            | Extract Class                     | Better separation of concerns       |
| Switch Statements      | Replace with Polymorphism         | Improved extensibility              |
| Temporary Fields       | Encapsulate Field / Extract Class | Reduced unnecessary state           |
| Divergent Change       | Single Responsibility Principle   | Isolated responsibilities           |
| Shotgun Surgery        | Move Method / Centralization      | Reduced duplication of changes      |
| Duplicate Code         | Extract Method / Utility Class    | Reusability improved                |
| Dead Code              | Remove Unused Code                | Cleaner codebase                    |
| Feature Envy           | Move Method                       | Better ownership of logic           |
| Inappropriate Intimacy | Encapsulation                     | Reduced coupling                    |

---

## 🔍 Before vs After (Example)

### ❌ Before Refactoring

```java
public void processOrder() {
    validateUser();
    calculateTotal();
    applyDiscount();
    saveOrder();
    sendEmail();
}
```

### ✅ After Refactoring

```java
public void processOrder() {
    validate();
    processPayment();
    finalizeOrder();
}
```

✔ Responsibilities are now clearly separated
✔ Code is easier to maintain and extend

---

## 🤖 Selenium Test Suite

Automated tests were implemented using **Selenium WebDriver** to ensure that all functionality remains stable after refactoring.

### ✔ Test Coverage Includes:

* User login flow
* Form submission
* Navigation between pages
* Error handling scenarios

### 🎯 Objective:

Ensure that:

> **Refactoring does not introduce regressions**

All tests pass successfully before and after refactoring.

---

## 📂 Project Structure

```
/project-root
 ├── /before-refactor
 ├── /after-refactor
 ├── /tests
 ├── README.md
 └── /slides
```

---

## 🔄 Git Workflow

The repository follows a **clean and professional commit history**, with atomic commits representing incremental improvements.

### Example:

```
feat: initial implementation with code smells
test: add selenium login test
refactor: extract method from OrderService
refactor: replace switch with polymorphism
refactor: remove duplicate code
fix: update tests after refactoring
docs: update README
```

---

## ▶️ How to Run the Project

### 1. Clone the repository

```
git clone https://github.com/your-repo-url
```

### 2. Install dependencies

```
mvn install
```

### 3. Run tests

```
mvn test
```

---

## 📊 Presentation

The project includes a slide deck with:

* Visual comparison (before vs after code)
* Explanation of each code smell
* Refactoring techniques applied
* Selenium validation results

---

## 💡 Lessons Learned

* Small refactoring steps are safer and easier to validate
* Automated testing is essential for maintaining system stability
* Clean code significantly improves readability and collaboration
* Proper design reduces long-term maintenance costs

---

## ✅ Conclusion

This project demonstrates how systematic refactoring, supported by automated testing, can transform poorly structured code into a clean, maintainable, and scalable system.

---

## 👨‍💻 Authors

* Student Name 1
* Student Name 2

---
