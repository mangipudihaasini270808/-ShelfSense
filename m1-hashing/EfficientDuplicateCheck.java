import java.util.HashSet;
import java.util.Set;

public class EfficientDuplicateCheck {

    public static Set<Integer> findDuplicates(int[] bookIds) {

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int id : bookIds) {

            if (!seen.add(id)) {
                duplicates.add(id);
            }
        }

        return duplicates;
    }

    public static void main(String[] args) {

        int[] bookIds = {101, 102, 103, 104, 102, 105};

        System.out.println("ShelfSense - Efficient Duplicate Detection");
        System.out.println("-------------------------------------------");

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