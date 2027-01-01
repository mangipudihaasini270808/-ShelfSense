public class LibraryRecursionTest {

    public static void main(String[] args) {

        test("Normal case", new int[]{10, 15, 20, 12, 8}, 65);
        test("Empty shelves", new int[]{}, 0);
        test("Single shelf", new int[]{25}, 25);
        test("Zero books", new int[]{0, 0, 0}, 0);
        test("One empty shelf", new int[]{10, 0, 20}, 30);

        System.out.println("\nAll recursion tests completed successfully!");
    }

    public static void test(String testName, int[] shelves, int expected) {

        int actual = LibraryRecursion.countBooks(shelves, 0);

        if (actual != expected) {
            throw new AssertionError(
                testName + " failed. Expected: " + expected + ", Actual: " + actual
            );
        }

        System.out.println(testName + ": PASSED");
    }
}