
# M3 - Arrays, Strings and Core Patterns

## Overview

Module 3 focuses on solving problems using arrays, strings and common data structure patterns.

In ShelfSense, these techniques help manage book records, analyse borrowing history, search book titles and process library activity efficiently.

## 1. Two-Pointer Technique

**Purpose:** Find common book IDs between two sorted arrays.

**Implementation:** `findIssuedBooksInCatalog()`

**Working:**
- Uses two pointers, one for each array.
- Compares the elements at both pointer positions.
- If they match, the book ID is added to the result.
- Otherwise, the pointer pointing to the smaller value moves forward.

**Complexity:**
- Time: O(n + m)
- Space: O(k) for the matching results.

**ShelfSense application:** Identifies issued books that are present in the library catalogue.

**Note:** Both input arrays must be sorted.

## 2. Sliding-Window Technique

**Purpose:** Find the maximum number of books issued over a fixed number of consecutive days.

**Implementation:** `maxBooksIssued()`

**Working:**
- Calculates the sum of the first window.
- Slides the window one position at a time.
- Adds the new element and removes the element leaving the window.
- Tracks the maximum window sum.

**Complexity:**
- Time: O(n)
- Space: O(1)

**ShelfSense application:** Analyses daily book-issuing activity over consecutive days.

## 3. Prefix Sum

**Purpose:** Calculate the total number of books issued within a selected range of days.

**Implementations:**
- `buildPrefixSum()`
- `getTotalIssued()`

**Working:**
- Creates a prefix array containing cumulative sums.
- Uses prefix differences to calculate the total for a selected range.
- Avoids repeatedly adding all values in the requested range.

**Complexity:**
- Building prefix sums: O(n) time.
- Range query: O(1) time.
- Space: O(n).

**ShelfSense application:** Retrieves the total number of books issued during a selected period.

## 4. Difference Array

**Purpose:** Apply multiple range updates efficiently to daily issuing records.

**Implementation:** `applyRangeUpdates()`

**Working:**
- Records an increment at the beginning of each update range.
- Records a decrement immediately after the end of the range.
- Uses a running sum to calculate the accumulated changes.
- Applies these changes to the original array.

**Complexity:**
- Time: O(n + q), where q is the number of updates.
- Space: O(n).

**ShelfSense application:** Updates daily issuing statistics across multiple date ranges efficiently.

## 5. HashMap Combined with Arrays

**Purpose:** Count how frequently each book is borrowed.

**Implementations:**
- `countBorrowedBooks()`
- `findMostBorrowedBook()`
- `hasSameBorrowingFrequency()`

**Working:**
- Uses a HashMap to store book IDs and their borrowing counts.
- Updates the count whenever a book appears in the borrowing history.
- Identifies the most frequently borrowed book.
- Compares borrowing frequencies of two books.

**Complexity:**
- Frequency counting: O(n) average time.
- Finding the most borrowed book: O(u), where u is the number of unique book IDs.
- Space: O(u).

**ShelfSense application:** Maintains borrowing statistics and identifies popular books.

## 6. String Problem-Solving Patterns

**Implementations:**
- `searchBooksByTitle()`
- `bookExists()`
- `isPalindrome()`
- `countCharacter()`

**Working:**
- Performs case-insensitive keyword searches.
- Checks whether an exact book title exists.
- Checks whether a string is a palindrome.
- Counts occurrences of a specified character.

**Complexity:**
- Title search: O(n × L) in the general case.
- Exact title matching: O(n × L).
- Palindrome checking: O(L).
- Character counting: O(L).

Here, n represents the number of book titles and L represents the relevant string length.

**ShelfSense application:** Supports book-title searches and basic string processing.

## 7. Pattern Selection and Optimization

The project demonstrates choosing suitable patterns based on the problem:

| Problem | Selected Technique |
|---|---|
| Finding common book IDs | Two Pointers |
| Maximum issues over consecutive days | Sliding Window |
| Range total calculation | Prefix Sum |
| Multiple range updates | Difference Array |
| Borrowing frequency | HashMap |
| Book-title processing | String Patterns |

Selecting an appropriate technique helps reduce unnecessary operations and improves efficiency.

## Conclusion

M3 demonstrates how arrays, strings, two pointers, sliding windows, prefix sums, difference arrays and HashMaps can be applied to practical library-management problems in ShelfSense.
