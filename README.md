# ShelfSense – Library Management System

## 1. Project Overview

ShelfSense is a Java-based library management project that applies Data Structures and Algorithms to solve common library management problems.

The project focuses on efficient book identification, recursive book counting, array and string processing, and searching techniques.

## 2. Team Details

| Role | Name | Roll Number |
|---|---|---|
| Team Member 1 | Mangipudi Haasini | Add roll number |
| Team Member 2 | Sri Vyshnavi | Add roll number |

## 3. Project Modules

### Module 1 – Counting and Hashing
- Duplicate book detection using brute force.
- Efficient duplicate detection using HashSet.
- Performance comparison between both approaches.
- Test cases for different input scenarios.

### Module 2 – Recursion and Memoisation
- Recursive library book counting.
- Fibonacci calculation using normal recursion.
- Optimised Fibonacci calculation using memoisation.
- Comparison of recursive approaches.

### Module 3 – Arrays and Strings
- Array-based operations.
- String-processing operations.
- Implementations and documentation.

### Module 4 – Searching
- Linear search.
- Binary search.
- Searching algorithm implementations and documentation.

## 4. Repository Structure

```text
-ShelfSense/
│
├── README.md
├── .gitignore
│
├── data/
│   └── DataGenerator.java
│
├── m1-hashing/
│   ├── DuplicateCheckBruteForce.java
│   ├── EfficientDuplicateCheck.java
│   ├── DuplicateCheckTest.java
│   ├── PerformanceBenchmark.java
│   └── NOTES.md
│
├── m2-recursion/
│   ├── LibraryRecursion.java
│   ├── LibraryRecursionTest.java
│   ├── FibonacciBenchmark.java
│   ├── FibonacciTest.java
│   └── NOTES.md
│
├── m3-arrays-strings/
│
├── m4-searching/
│
└── models/
```

## 5. Technologies Used

- Programming Language: Java
- Version Control: Git
- Repository Hosting: GitHub
- Development Environment: Visual Studio Code
- Data Structures: Arrays, HashSet
- Algorithms: Hashing, Recursion, Memoisation, Linear Search, Binary Search

## 6. How to Compile and Run

### Module 1

Compile:

```bash
javac m1-hashing/*.java
```

Run tests:

```bash
java -cp m1-hashing DuplicateCheckTest
```

Run benchmark:

```bash
java -cp m1-hashing PerformanceBenchmark
```

### Module 2

Compile:

```bash
javac m2-recursion/*.java
```

Run library counting:

```bash
java -cp m2-recursion LibraryRecursion
```

Run tests:

```bash
java -cp m2-recursion LibraryRecursionTest
java -cp m2-recursion FibonacciTest
```

Run benchmark:

```bash
java -cp m2-recursion FibonacciBenchmark
```

## 7. Development Workflow

The project uses Git and GitHub for version control.

- Each module is developed in a separate feature branch.
- Changes are committed with meaningful commit messages.
- Feature branches are pushed to GitHub.
- Pull Requests are created for merging changes into main.
- Team members contribute through their respective branches.

## 8. Project Status

| Module | Status |
|---|---|
| Module 1 – Hashing | Completed |
| Module 2 – Recursion | Completed |
| Module 3 – Arrays and Strings | Completed |
| Module 4 – Searching | Completed |

## 9. Conclusion

ShelfSense demonstrates how Data Structures and Algorithms can be applied to library management operations. The project compares different algorithmic approaches and highlights the importance of selecting efficient solutions.