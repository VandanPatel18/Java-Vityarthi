# CCRM: Campus Course & Records Manager

## Project Overview

The Campus Course & Records Manager (CCRM) is a command-line application built in Java to simulate the core functions of a university record-keeping system. It handles the management of students, instructors, courses, enrollment, and grading.

| Feature | Implementation Highlights |
| :--- | :--- |
| **Core CRUD** | Add/Update/Deactivate Students, Instructors, and Courses. |
| **Enrollment** | Enroll students and **Unenroll students** from courses. |
| **Grading** | Record marks, calculate, and print student transcripts (GPA). |
| **Data Access** | **Search & Filter Courses** by instructor, department, and semester using the **Java Stream API** and **Predicates**. |
| **Persistence** | Import/Export data from CSV files using **Java NIO.2** and supports data backup. |

---

## How to Run the Project

### Prerequisites
* **Required JDK Version:** Java 24.0.2

### Commands

1.  **Compile the Project:**
    (The `-d bin` flag specifies the output directory for compiled classes.)

    ```
    mkdir -p bin
    javac -d bin src/edu/ccrm/cli/Main.java src/edu/ccrm/domain/*.java src/edu/ccrm/service/*.java src/edu/ccrm/util/*.java src/edu/ccrm/io/*.java src/edu/ccrm/config/*.java
    ```

2.  **Run the Application:**
    (The `-cp bin` flag sets the classpath to find the compiled files.)

    ```
    java -cp bin edu.ccrm.cli.Main
    ```

---

## Java Runtime Environment (JDK / JRE / JVM)

| Component | Full Name | Primary Role | CCRM Relevance |
| :--- | :--- | :--- | :--- |
| **JDK** | **Java Development Kit** | Provides the tools (javac) to **compile** the source code. | Required for **building** the CCRM project. |
| **JRE** | **Java Runtime Environment** | Provides the runtime environment and libraries needed to execute Java programs. | Required for **running** the compiled CCRM application. |
| **JVM** | **Java Virtual Machine** | The engine that interprets and executes the bytecode (.class files), enabling the "Write Once, Run Anywhere" principle. | The engine that **executes** the CCRM code. |

---

## Evolution of Java & Editions

### Key Milestones (Short Bullets)
* **Java 5 (2004):** Introduced **Generics**, **Enums**, and **Autoboxing**, fundamentally improving code safety and readability.
* **Java 8 (2014):** Introduced **Lambda Expressions** and the **Stream API**, enabling efficient functional programming techniques (used extensively for filtering in CCRM).
* **Java 9 (2017):** Introduced the **Module System (JPMS)** to support large-scale modular application development.
* **Java 11/17 (LTS):** Modern Long-Term Support releases, providing performance improvements and cleaner APIs.

### Java Editions Comparison
| Edition | Focus Area | Target Environment |
| :--- | :--- | :--- |
| **Java SE** | **Standard Edition** (Base Platform) | Desktop, Console applications (CCRM itself), simple servers. |
| **Java EE** | **Enterprise Edition** (Large-scale, Distributed) | Web services, transaction systems, enterprise web portals. |
| **Java ME** | **Micro Edition** (Resource-constrained) | Embedded systems, IoT devices, older mobile phones. |

---

## Syllabus Topic Mapping (Key Demonstrations)

| Syllabus Topic | File/Class/Method Where Demonstrated | Java Concept Demonstrated |
| :--- | :--- | :--- |
| **OOP: Inheritance** | `Student.java` and `Instructor.java` $\rightarrow$ `extends Person` | Reusing common fields/methods from the `Person` abstract class. |
| **Builder Pattern** | `Course.java` (Inner `Builder` class) | Creating complex, immutable objects safely. |
| **Collections (`Map`)** | `CourseService.java`, `EnrollmentService.java` | Refactoring data storage to use `Map<String, ...>` for **O(1)** keyed lookup. |
| **Stream API / Predicates** | `CourseService.searchAndFilterCourses()`, `CoursePredicates.java` | Efficiently filtering data using the functional programming paradigm. |
| **Exception Handling** | `EnrollmentService.enrollStudent()` | Throwing and catching **Custom Exceptions** (`MaxCreditLimitExceededException`). |
| **Optional Class** | `StudentService.findByRegNo()`, `Main.java` CLI logic | Handling potentially absent results gracefully to prevent `NullPointerException`. |
| **File I/O / NIO.2** | `ImportExportService.java`, `BackupService.java` | Modern file handling, stream-based file reading, and directory traversal. |

---

## Notes on Enabling Assertions

Assertions are used for checking internal program assumptions (**invariants**), especially during development. They are disabled by default.

### Usage in CCRM
The `Course.Builder.build()` method uses assertions to ensure that a course object always has a non-null code and positive credits before it is constructed.

### Sample Command
To activate assertions at runtime, use the `-ea` (enable assertions) flag:

```
java -ea -cp bin edu.ccrm.cli.Main
```