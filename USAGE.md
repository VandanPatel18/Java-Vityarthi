## 📋 Usage Walkthrough: Sample Commands & Data

This section provides hands-on sequences to demonstrate the core features of the CCRM application.

### 1. Initial Setup: Data Files

The CCRM is an in-memory application but supports bulk data import/export via CSV files located in a **`data/`** directory in your project root.

| File Name | Purpose | Sample Key Data |
| :--- | :--- | :--- |
| `students.csv` | Student records | `1,S001,Savni,Savni.agrawal@ccrm.edu` |
| `instructors.csv`| Instructor records | `I101,Dr. Ankit jain,a.j@ccrm.edu` |
| `courses.csv` | Course definitions | `ENG101,Database Management System,3,I105,FALL,Humanities` |

### 2. Core Menu Interactions

#### A. Data Import Sequence (Menu 4)
Use the **File Operations** menu to load data from your CSV files into memory for use.

| Step | Menu Sequence | User Input | Action |
| :--- | :--- | :--- | :--- |
| **1.** | Main Menu | `4` | Enter File Operations menu. |
| **2.** | File Menu | `2` | Import Courses (from `data/courses.csv`). |
| **3.** | File Menu | `4` | Import Students (from `data/students.csv`). |

#### B. Enrollment and Transcript (Menu 3)
Demonstrate enrollment, grading, and transcript viewing. *(Assumes Student S001 and Course CS101 are loaded)*

| Feature | Menu Selection | Input Sequence (Example) | Action Performed |
| :--- | :--- | :--- | :--- |
| **Enroll** | `3` $\rightarrow$ `1` | `S001` (RegNo), `CS101` (Code) | Student S001 is enrolled in CS101. |
| **Grade** | `3` $\rightarrow$ `2` | `S001` (RegNo), `CS101` (Code), `92.5` (Marks) | Marks are recorded; Grade is set to 'S'. |
| **Transcript** | `3` $\rightarrow$ `3` | `S001` (RegNo) | Calculates and prints the student's GPA. |
| **Unenroll** | `3` $\rightarrow$ `4` | `S001` (RegNo), `CS101` (Code) | Removes the enrollment from the system. |

#### C. Search & Filter Courses (Menu 2)
Demonstrates the use of **Java Streams and Predicates** for complex filtering.

| Step | Menu Selection | Prompt | User Input | Resulting Filter |
| :--- | :--- | :--- | :--- | :--- |
| **1.** | `2` $\rightarrow$ `5` | Enter Dept (leave blank to skip): | `Mathematics` | Courses in the 'Mathematics' department. |
| **2.** | Next Prompt | Enter Semester (FALL/SPRING/SUMMER): | `SPRING` | Further filters the results to only those in 'SPRING' semester. |
| **3.** | Next Prompt | Enter Instructor ID: | **(Blank Enter)** | Shows all courses that satisfy both department and semester filters. |