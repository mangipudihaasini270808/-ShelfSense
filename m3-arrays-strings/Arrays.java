import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Arrays {

    // 1. TWO POINTER TECHNIQUE
    // Finds common book IDs in two sorted arrays.
    public static List<Integer> findIssuedBooksInCatalog(
            int[] catalogBookIds, int[] issuedBookIds) {

        List<Integer> matchedBooks = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < catalogBookIds.length && j < issuedBookIds.length) {

            if (catalogBookIds[i] == issuedBookIds[j]) {
                matchedBooks.add(catalogBookIds[i]);
                i++;
                j++;

            } else if (catalogBookIds[i] < issuedBookIds[j]) {
                i++;

            } else {
                j++;
            }
        }

        return matchedBooks;
    }

    // 2. SLIDING WINDOW TECHNIQUE
    // Finds the maximum books issued over k consecutive days.
    public static int maxBooksIssued(int[] dailyIssues, int k) {

        if (dailyIssues == null || k <= 0 || k > dailyIssues.length) {
            return -1;
        }

        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += dailyIssues[i];
        }

        int maxSum = windowSum;

        for (int i = k; i < dailyIssues.length; i++) {

            windowSum += dailyIssues[i];
            windowSum -= dailyIssues[i - k];

            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    // 3. PREFIX SUM
    // Builds prefix sums for daily book issues.
    public static int[] buildPrefixSum(int[] dailyIssues) {

        int[] prefix = new int[dailyIssues.length + 1];

        for (int i = 0; i < dailyIssues.length; i++) {
            prefix[i + 1] = prefix[i] + dailyIssues[i];
        }

        return prefix;
    }

    // Gets the total number of books issued between two days.
    // startDay and endDay are zero-based indices.
    public static int getTotalIssued(
            int[] prefix, int startDay, int endDay) {

        if (prefix == null || startDay < 0 ||
                endDay < startDay || endDay >= prefix.length - 1) {
            return -1;
        }

        return prefix[endDay + 1] - prefix[startDay];
    }

    // 4. HASHMAP + ARRAY
    // Counts how many times each book was borrowed.
    public static Map<Integer, Integer> countBorrowedBooks(
            int[] borrowingHistory) {

        Map<Integer, Integer> bookFrequency = new HashMap<>();

        for (int bookId : borrowingHistory) {

            bookFrequency.put(
                    bookId,
                    bookFrequency.getOrDefault(bookId, 0) + 1
            );
        }

        return bookFrequency;
    }

    // Finds the most frequently borrowed book.
    public static int findMostBorrowedBook(
            Map<Integer, Integer> bookFrequency) {

        int mostBorrowedBook = -1;
        int highestCount = 0;

        for (Map.Entry<Integer, Integer> entry : bookFrequency.entrySet()) {

            if (entry.getValue() > highestCount) {
                highestCount = entry.getValue();
                mostBorrowedBook = entry.getKey();
            }
        }

        return mostBorrowedBook;
    }

    // Compares the borrowing frequency of two books.
    public static boolean hasSameBorrowingFrequency(
            int[] borrowingHistory, int bookId1, int bookId2) {

        int count1 = 0;
        int count2 = 0;

        for (int bookId : borrowingHistory) {

            if (bookId == bookId1) {
                count1++;
            }

            if (bookId == bookId2) {
                count2++;
            }
        }

        return count1 == count2;
    }

    // 5. DIFFERENCE ARRAY
    // Applies multiple range updates efficiently.
    // Each update contains {startIndex, endIndex, change}.
    public static int[] applyRangeUpdates(
            int[] dailyIssues, int[][] updates) {

        int n = dailyIssues.length;

        int[] difference = new int[n + 1];

        // Record the changes at the start and end of each range.
        for (int[] update : updates) {

            int start = update[0];
            int end = update[1];
            int change = update[2];

            difference[start] += change;
            difference[end + 1] -= change;
        }

        // Apply the accumulated changes to the original array.
        int[] result = new int[n];

        int changeSoFar = 0;

        for (int i = 0; i < n; i++) {

            changeSoFar += difference[i];

            result[i] = dailyIssues[i] + changeSoFar;
        }

        return result;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        // 1. TWO POINTERS
        int[] catalogBookIds = {101, 102, 103, 104, 105, 106};
        int[] issuedBookIds = {102, 104, 106, 108};

        System.out.println("1. TWO POINTERS");

        System.out.println("Issued books found in catalogue: "
                + findIssuedBooksInCatalog(
                        catalogBookIds, issuedBookIds));


        // 2. SLIDING WINDOW
        int[] dailyIssues = {5, 8, 3, 10, 6, 7, 4};
        int k = 3;

        System.out.println("\n2. SLIDING WINDOW");

        System.out.println("Maximum books issued in " + k
                + " consecutive days: "
                + maxBooksIssued(dailyIssues, k));


        // 3. PREFIX SUM
        int[] prefix = buildPrefixSum(dailyIssues);

        System.out.println("\n3. PREFIX SUMS");

        System.out.println("Total books issued from day 2 to day 5: "
                + getTotalIssued(prefix, 1, 4));


        // 4. HASHMAP + ARRAY
        int[] borrowingHistory = {
                101, 102, 103, 101, 104, 102, 101, 105, 102
        };

        System.out.println("\n4. HASHMAP + ARRAY");

        Map<Integer, Integer> bookFrequency =
                countBorrowedBooks(borrowingHistory);

        System.out.println("Borrowing frequency: " + bookFrequency);

        System.out.println("Most borrowed book ID: "
                + findMostBorrowedBook(bookFrequency));


        // 5. PATTERN SELECTION
        System.out.println("\n5. PATTERN SELECTION AND OPTIMIZATION");

        System.out.println("Books 101 and 102 have same borrowing frequency: "
                + hasSameBorrowingFrequency(
                        borrowingHistory, 101, 102));


        // 6. DIFFERENCE ARRAY
        int[] initialIssues = {5, 8, 3, 10, 6};

        int[][] updates = {
                {1, 3, 2},
                {0, 2, 1}
        };

        System.out.println("\n6. DIFFERENCE ARRAY");

        System.out.println("Updated daily issues: "
                + java.util.Arrays.toString(
                        applyRangeUpdates(initialIssues, updates)));
    }
}
