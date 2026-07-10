# Java OOP & Problem Solving for QA Test Automation

Welcome! This repository is designed to help you prepare for a **Software Tester / QA Automation Engineer** interview. It covers core Object-Oriented Programming (OOP) concepts with concrete analogies to modern automation frameworks (like Selenium/Playwright) and implements common problem-solving coding questions.

---

## 📚 Study Plan & Syllabus

### Part 1: Object-Oriented Programming (OOP)
OOP is the backbone of robust, scalable, and maintainable test automation frameworks (e.g., Page Object Model, Driver Wrappers).

| OOP Pillar | Real-World Automation Analogy | Code Directory |
| :--- | :--- | :--- |
| **1. Abstraction** | The `WebDriver` interface. Different browsers (`ChromeDriver`, `FirefoxDriver`) implement it differently, but the tests use the same abstract commands (`get`, `findElement`, `click`). | [`/oop/abstraction`](file:///c:/Mohamed_WS/OOP_PS_Java/oop/abstraction) |
| **2. Encapsulation** | Page Object Model (POM). Keeping locators (`By`) `private` and exposing interaction logic via `public` methods. Protects elements from external modification. | [`/oop/encapsulation`](file:///c:/Mohamed_WS/OOP_PS_Java/oop/encapsulation) |
| **3. Inheritance** | `BaseTest` and `BasePage`. Having a parent class handle standard WebDriver setup/teardown or common element actions that child tests/pages inherit automatically. | [`/oop/inheritance`](file:///c:/Mohamed_WS/OOP_PS_Java/oop/inheritance) |
| **4. Polymorphism** | Method Overloading (e.g., custom wait helpers with different parameters like timeout, locator, or polling interval). Method Overriding (e.g., custom actions). | [`/oop/polymorphism`](file:///c:/Mohamed_WS/OOP_PS_Java/oop/polymorphism) |

---

### Part 2: Problem Solving (Coding Interviews)
QA interviews regularly test your algorithmic logic, mostly focusing on String processing, Array manipulation, and Collection lookups (e.g., finding test anomalies, parsing log files).

* **Strings:**
  * Reversing a String (and reversing words in a sentence)
  * Palindrome check
  * Anagram check
* **Arrays & Collections:**
  * Find duplicate elements in an array or list
  * Find maximum & minimum elements
  * Two Sum problem (using HashMap for $O(N)$ efficiency)
* **Logic/Math:**
  * FizzBuzz (the classic logic starter)
  * Fibonacci Sequence (recursion vs iteration)

---

## 🚀 How to Study This Project
1. **Browse OOP Examples:** Go to the `oop` folder and check the classes. Each folder includes a demo explaining *why* we use that design and *how* it helps build a better automation framework.
2. **Solve Coding Questions:** In `problem_solving`, you will find template files with `TODO` comments. Try to implement them, then run the solution validator to test your code.
3. **Run Demos & Tests:** Execute commands in the terminal to compile and run OOP demo files and verify coding solutions.

Let's get started! Choose a section or follow along with the guide.
