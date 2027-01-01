public class LinearSearch {

    // 1. LINEAR SEARCH
    // Search for a book ID in the catalogue.

    public static int searchBookById(int[] bookIds, int targetId) {

        if (bookIds == null) {
            return -1;
        }

        for (int i = 0; i < bookIds.length; i++) {

            if (bookIds[i] == targetId) {
                return i;
            }
        }

        return -1;
    }

    // 2. SEARCH FOR A BOOK BY TITLE

    public static int searchBookByTitle(
            String[] bookTitles, String targetTitle) {

        if (bookTitles == null || targetTitle == null) {
            return -1;
        }

        for (int i = 0; i < bookTitles.length; i++) {

            if (bookTitles[i] != null &&
                    bookTitles[i].equalsIgnoreCase(targetTitle)) {
                return i;
            }
        }

        return -1;
    }

    // MAIN METHOD

    public static void main(String[] args) {

        int[] bookIds = {
            101, 102, 103, 104, 105, 106
        };

        String[] bookTitles = {
            "Data Structures",
            "Java Programming",
            "Computer Networks",
            "Database Systems",
            "Operating Systems",
            "Discrete Mathematics"
        };

        int targetId = 104;

        System.out.println("LINEAR SEARCH");

        int idResult = searchBookById(bookIds, targetId);

        if (idResult != -1) {
            System.out.println("Book ID " + targetId
                    + " found at index: " + idResult);
        } else {
            System.out.println("Book not found.");
        }

        String targetTitle = "Java Programming";

        int titleResult =
                searchBookByTitle(bookTitles, targetTitle);

        if (titleResult != -1) {
            System.out.println("Book '" + targetTitle
                    + "' found at index: " + titleResult);
        } else {
            System.out.println("Book title not found.");
        }
    }
}