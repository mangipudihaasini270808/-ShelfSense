
import models.Book;

public class BookCatalog {

    // Generate Book objects using IDs from DataGenerator
    public static Book[] generateBooks(int size, long seed) {

        int[] bookIds = DataGenerator.generateBookIds(size, seed);

        Book[] books = new Book[bookIds.length];

        for (int i = 0; i < bookIds.length; i++) {

            int id = bookIds[i];

            books[i] = new Book(
                id,
                "Book " + id,
                "Unknown Author",
                5,
                5
            );
        }

        return books;
    }

    // Display the generated catalogue
    public static void main(String[] args) {

        int size = 10;
        long seed = 42;

        Book[] books = generateBooks(size, seed);

        System.out.println("================================");
        System.out.println("       SHELFSENSE CATALOG");
        System.out.println("================================");

        System.out.println("Total records: " + books.length);
        System.out.println();

        for (Book book : books) {
            System.out.println(book);
            System.out.println("--------------------------------");
        }
    }
}
