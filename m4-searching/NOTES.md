
# M4 - Searching and Binary Search

## Overview

This folder contains Java implementations of searching algorithms developed for the ShelfSense Smart Library Management System.

The implementations demonstrate how different searching techniques can be used to locate books and process organised library records.

## Files

### 1. LinearSearch.java

Implements linear searching techniques.

Methods:
- `searchBookById()` - Searches for a book using its ID.
- `searchBookByTitle()` - Searches for a book using its title.

### 2. BinarySearch.java

Implements binary searching techniques.

Methods:
- `binarySearch()` - Iterative binary search.
- `recursiveBinarySearch()` - Recursive binary search.
- `firstOccurrence()` - Finds the first occurrence of a target.
- `lastOccurrence()` - Finds the last occurrence of a target.
- `lowerBound()` - Finds the first element greater than or equal to the target.
- `upperBound()` - Finds the first element greater than the target.
- `searchRotatedArray()` - Searches in a rotated sorted array.
- `minimumCapacity()` - Finds the minimum feasible capacity.
- `searchMatrix()` - Searches in a sorted matrix.
- `minimumProcessingSpeed()` - Finds the minimum feasible processing speed.

## Requirements

- Java Development Kit (JDK)
- Java-compatible IDE or terminal
- Basic understanding of arrays and searching algorithms

## Running the Programs

From the project root directory, compile the files:

```bash
mkdir -p out

javac -d out \
models/Book.java \
src/m4/LinearSearch.java \
src/m4/BinarySearch.java
```

Run Linear Search:

```bash
java -cp out m4.LinearSearch
```

Run Binary Search:

```bash
java -cp out m4.BinarySearch
```

## Important Notes

- Linear Search works with both sorted and unsorted arrays.
- Binary Search requires sorted input.
- The rotated-array implementation assumes distinct elements.
- Structured matrix searching assumes rows and columns are sorted.
- Binary Search on the Answer uses feasibility checks to identify an optimal value.

## Conclusion

The M4 implementations demonstrate how searching algorithms can improve the efficiency of locating and processing information in ShelfSense.
