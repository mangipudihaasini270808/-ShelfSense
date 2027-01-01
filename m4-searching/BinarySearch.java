
package m4;

public class BinarySearch {

    // 1. ITERATIVE BINARY SEARCH

    public static int binarySearch(int[] arr, int target) {
        if (arr == null) return -1;

        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }

        return -1;
    }

    // 2. RECURSIVE BINARY SEARCH

    public static int recursiveBinarySearch(
            int[] arr, int left, int right, int target) {

        if (arr == null || left > right) return -1;

        int mid = left + (right - left) / 2;

        if (arr[mid] == target) return mid;

        if (arr[mid] < target) {
            return recursiveBinarySearch(
                    arr, mid + 1, right, target);
        }

        return recursiveBinarySearch(
                arr, left, mid - 1, target);
    }

    // 3. FIRST OCCURRENCE

    public static int firstOccurrence(int[] arr, int target) {
        if (arr == null) return -1;

        int left = 0, right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                result = mid;
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    // 4. LAST OCCURRENCE

    public static int lastOccurrence(int[] arr, int target) {
        if (arr == null) return -1;

        int left = 0, right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                result = mid;
                left = mid + 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    // 5. LOWER BOUND
    // First index where arr[index] >= target.

    public static int lowerBound(int[] arr, int target) {
        if (arr == null) return -1;

        int left = 0, right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    // 6. UPPER BOUND
    // First index where arr[index] > target.

    public static int upperBound(int[] arr, int target) {
        if (arr == null) return -1;

        int left = 0, right = arr.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    // 7. SEARCH IN ROTATED SORTED ARRAY
    // Assumes distinct elements.

    public static int searchRotatedArray(int[] arr, int target) {
        if (arr == null) return -1;

        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return mid;

            if (arr[left] <= arr[mid]) {
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    // 8. BINARY SEARCH ON THE ANSWER
    // Minimum daily capacity to process ordered batches
    // within the given number of days.

    public static int minimumCapacity(int[] batches, int maxDays) {
        if (batches == null || batches.length == 0 || maxDays <= 0) {
            return -1;
        }

        int left = 0, right = 0;

        for (int value : batches) {
            if (value < 0) return -1;
            left = Math.max(left, value);
            right += value;
        }

        while (left < right) {
            int capacity = left + (right - left) / 2;
            int daysNeeded = 1;
            int currentLoad = 0;

            for (int value : batches) {
                if (currentLoad + value > capacity) {
                    daysNeeded++;
                    currentLoad = 0;
                }

                currentLoad += value;
            }

            if (daysNeeded <= maxDays) {
                right = capacity;
            } else {
                left = capacity + 1;
            }
        }

        return left;
    }

    // 9. SEARCH IN STRUCTURED DATA
    // Search a matrix sorted by rows and columns.

    public static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 ||
                matrix[0] == null || matrix[0].length == 0) {
            return false;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;

        int row = 0;
        int col = cols - 1;

        while (row < rows && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }

        return false;
    }

    // 10. INTERVIEW-STYLE SEARCHING PROBLEM
    // Minimum speed needed to process all book batches
    // within the available hours.

    public static int minimumProcessingSpeed(
            int[] batches, int hours) {

        if (batches == null || batches.length == 0 ||
                hours <= 0 || hours < batches.length) {
            return -1;
        }

        int left = 1;
        int right = 0;

        for (int value : batches) {
            if (value < 0) return -1;
            right = Math.max(right, value);
        }

        if (right == 0) return 0;

        while (left < right) {
            int speed = left + (right - left) / 2;
            int requiredHours = 0;

            for (int value : batches) {
                requiredHours += value == 0
                        ? 0 : 1 + (value - 1) / speed;
            }

            if (requiredHours <= hours) {
                right = speed;
            } else {
                left = speed + 1;
            }
        }

        return left;
    }

    // MAIN METHOD: TEST ALL TOPICS

    public static void main(String[] args) {

        int[] bookIds = {101, 103, 105, 107, 109, 111, 113};

        System.out.println("1. BINARY SEARCH");
        System.out.println("Iterative: " + binarySearch(bookIds, 107));
        System.out.println("Recursive: "
                + recursiveBinarySearch(bookIds, 0, bookIds.length - 1, 107));

        int[] repeatedIds = {101, 103, 105, 105, 105, 107, 109};

        System.out.println("\n2. SEARCH VARIANTS");
        System.out.println("First occurrence: "
                + firstOccurrence(repeatedIds, 105));
        System.out.println("Last occurrence: "
                + lastOccurrence(repeatedIds, 105));
        System.out.println("Lower bound: "
                + lowerBound(repeatedIds, 105));
        System.out.println("Upper bound: "
                + upperBound(repeatedIds, 105));

        int[] rotatedIds = {107, 109, 111, 113, 101, 103, 105};

        System.out.println("\n3. ROTATED ARRAY SEARCH");
        System.out.println("Book ID 103 index: "
                + searchRotatedArray(rotatedIds, 103));

        int[] batches = {10, 20, 30, 40};

        System.out.println("\n4. BINARY SEARCH ON ANSWER");
        System.out.println("Minimum capacity: "
                + minimumCapacity(batches, 3));

        int[][] matrix = {
            {101, 103, 105},
            {107, 109, 111},
            {113, 115, 117}
        };

        System.out.println("\n5. STRUCTURED DATA SEARCH");
        System.out.println("Book ID 109 found: "
                + searchMatrix(matrix, 109));

        int[] processingBatches = {3, 6, 7, 11};

        System.out.println("\n6. INTERVIEW-STYLE SEARCH");
        System.out.println("Minimum processing speed: "
                + minimumProcessingSpeed(processingBatches, 8));
    }
}
