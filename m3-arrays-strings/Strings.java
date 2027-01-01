package m3;

import java.util.ArrayList;
import java.util.List;

public class Strings {

    // 1. CASE-INSENSITIVE TITLE SEARCH
    // Find books whose titles contain the given keyword.

    public static List<String> searchBooksByTitle(
            String[] bookTitles, String keyword) {

        List<String> results = new ArrayList<>();

        if (bookTitles == null || keyword == null ||
                keyword.trim().isEmpty()) {
            return results;
        }

        String search = keyword.toLowerCase().trim();

        for (String title : bookTitles) {
            if (title != null &&
                    title.toLowerCase().contains(search)) {
                results.add(title);
            }
        }

        return results;
    }

    // 2. EXACT TITLE MATCHING
    // Check whether a title exists in the catalogue.
    // Ignores uppercase and lowercase differences.

    public static boolean bookExists(
            String[] bookTitles, String searchTitle) {

        if (bookTitles == null || searchTitle == null) {
            return false;
        }

        for (String title : bookTitles) {
            if (title != null &&
                    title.equalsIgnoreCase(searchTitle.trim())) {
                return true;
            }
        }

        return false;
    }

    // 3. TWO-POINTER STRING PATTERN
    // Check whether a string is a palindrome.
    // Ignores spaces, punctuation and letter case.

    public static boolean isPalindrome(String text) {

        if (text == null) {
            return false;
        }

        String cleaned = text.replaceAll(
                "[^a-zA-Z0-9]", "").toLowerCase();

        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {

            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    // 4. CHARACTER FREQUENCY
    // Count how many times each character appears in a title.

    public static int countCharacter(
            String title, char target) {

        if (title == null) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i < title.length(); i++) {
            if (Character.toLowerCase(title.charAt(i)) ==
                    Character.toLowerCase(target)) {
                count++;
            }
        }

        return count;
    }

    // MAIN METHOD: TEST ALL STRING PATTERNS

    public static void main(String[] args) {

        String[] bookTitles = {
            "Data Structures and Algorithms",
            "Introduction to Java",
            "Computer Networks",
            "Java Programming",
            "Database Management Systems",
            "Operating Systems"
        };

        // 1. Case-insensitive title search
        System.out.println("1. TITLE KEYWORD SEARCH");

        System.out.println("Books containing 'Java': "
                + searchBooksByTitle(bookTitles, "Java"));

        // 2. Exact title matching
        System.out.println("\n2. EXACT TITLE MATCHING");

        System.out.println("Is 'Introduction to Java' available? "
                + bookExists(bookTitles, "Introduction to Java"));

        // 3. Two-pointer palindrome
        System.out.println("\n3. PALINDROME CHECK");

        System.out.println("'Madam' is a palindrome: "
                + isPalindrome("Madam"));

        // 4. Character frequency
        System.out.println("\n4. CHARACTER FREQUENCY");

        System.out.println("Occurrences of 'a' in "
                + "'Data Structures': "
                + countCharacter("Data Structures", 'a'));
    }
}