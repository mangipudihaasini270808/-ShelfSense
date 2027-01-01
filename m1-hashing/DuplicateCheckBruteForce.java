import java.util.HashSet;
import java.util.Set;

public class DuplicateCheckBruteForce {

    public static Set<Integer> findDuplicates(int[] bookIds) {

        Set<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < bookIds.length; i++) {

            for (int j = i + 1; j < bookIds.length; j++) {

                if (bookIds[i] == bookIds[j]) {
                    duplicates.add(bookIds[i]);
                }
            }
        }

        return duplicates;
    }

    public static void main(String[] args) {

        int[] bookIds = {101, 102, 103, 104, 102, 105};

        System.out.println("ShelfSense - Duplicate Book Detection");
        System.out.println("--------------------------------------");

        System.out.print("Book IDs: ");

        for (int id : bookIds) {
            System.out.print(id + " ");
        }

        Set<Integer> duplicates = findDuplicates(bookIds);

        if (duplicates.isEmpty()) {
            System.out.println("\nNo duplicate books found.");
        } else {
            System.out.println("\nDuplicate Book IDs: " + duplicates);
        }
    }
}