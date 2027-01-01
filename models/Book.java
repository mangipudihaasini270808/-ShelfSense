
package models;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;

    // Constructor
    public Book(int bookId, String title, String author,
                int totalCopies, int availableCopies) {

        if (bookId <= 0) {
            throw new IllegalArgumentException("Book ID must be positive.");
        }

        if (totalCopies < 0 || availableCopies < 0 ||
                availableCopies > totalCopies) {
            throw new IllegalArgumentException("Invalid copy count.");
        }

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    // Check book availability
    public boolean isAvailable() {
        return availableCopies > 0;
    }

    // Issue a book
    public boolean issueBook() {
        if (!isAvailable()) {
            return false;
        }

        availableCopies--;
        return true;
    }

    // Return a book
    public boolean returnBook() {
        if (availableCopies >= totalCopies) {
            return false;
        }

        availableCopies++;
        return true;
    }

    // Display book details
    @Override
    public String toString() {
        return "Book ID: " + bookId +
                "\nTitle: " + title +
                "\nAuthor: " + author +
                "\nTotal Copies: " + totalCopies +
                "\nAvailable Copies: " + availableCopies;
    }
}
