public class LibraryRecursion {

    // Recursively counts the total number of books
    public static int countBooks(int[] shelfCounts, int index) {

        // Base case: all shelves have been processed
        if (index == shelfCounts.length) {
            return 0;
        }

        // Recursive case: current shelf + remaining shelves
        return shelfCounts[index] + countBooks(shelfCounts, index + 1);
    }

    public static void main(String[] args) {

        int[] shelfCounts = {10, 15, 20, 12, 8};

        int totalBooks = countBooks(shelfCounts, 0);

        System.out.println("ShelfSense - Recursive Book Counter");
        System.out.println("-----------------------------------");
        System.out.println("Books on each shelf:");

        for (int i = 0; i < shelfCounts.length; i++) {
            System.out.println("Shelf " + (i + 1) + ": " + shelfCounts[i]);
        }

        System.out.println("Total books: " + totalBooks);
    }
}