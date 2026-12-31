## 8. Performance Benchmark

Input sizes tested:
- 1000 records
- 2000 records
- 4000 records

Both algorithms were tested using the same generated input data.

The execution time was measured using System.nanoTime().

Theoretical observations:
- Brute force: O(n²)
- Hashing: O(n) average

Actual execution times are recorded in the benchmark output.

## 9. Tools Used

- Java
- HashSet
- Random
- System.nanoTime()
- Git and GitHub

## 10. Conclusion

Hashing provides faster average duplicate detection than
the brute-force approach, particularly for larger datasets.