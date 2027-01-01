# Module 2 – Recursion and Memoisation

## 1. Problem Statement

ShelfSense manages books across multiple library shelves. The system needs to calculate the total number of books stored across all shelves.

## 2. Recursive Book Counting

The LibraryRecursion program calculates the total number of books using recursion.

### Approach
- Each recursive call processes one shelf.
- The number of books on the current shelf is added to the result of the remaining shelves.
- Recursion stops when all shelves have been processed.

### Base Case
When the index reaches the length of the array, the function returns 0.

### Recursive Case
The current shelf count is added to the recursive call for the next shelf.

### Complexity
- Time Complexity: O(n)
- Space Complexity: O(n), due to the recursion call stack.

## 3. Fibonacci Recursion and Memoisation

FibonacciBenchmark compares two approaches.

### Normal Recursion
Calculates Fibonacci numbers by calling the function recursively for the previous two values.

- Time Complexity: O(2^n)
- Space Complexity: O(n)

### Memoisation
Stores previously calculated Fibonacci values in an array to avoid repeated calculations.

- Time Complexity: O(n)
- Space Complexity: O(n)

## 4. Sample Input

Shelf counts:

10, 15, 20, 12, 8

## 5. Expected Output

Total books: 65

## 6. Test Cases

Library recursion:
- Normal case
- Empty shelves
- Single shelf
- Zero books
- One empty shelf

Fibonacci:
- Fibonacci(0)
- Fibonacci(1)
- Fibonacci(2)
- Fibonacci(5)
- Fibonacci(10)
- Fibonacci(20)

## 7. Conclusion

Recursion simplifies problems by dividing them into smaller subproblems. Memoisation improves recursive performance by storing previously calculated results.