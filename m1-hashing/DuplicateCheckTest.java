import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DuplicateCheckTest {

    public static void main(String[] args) {

        test("Normal case",
                new int[]{101, 102, 103, 102, 104},
                new HashSet<>(Arrays.asList(102)));

        test("No duplicates",
                new int[]{101, 102, 103, 104},
                new HashSet<>());

        test("Multiple duplicates",
                new int[]{101, 102, 101, 103, 102, 104, 103},
                new HashSet<>(Arrays.asList(101, 102, 103)));

        test("Single element",
                new int[]{101},
                new HashSet<>());

        test("Empty array",
                new int[]{},
                new HashSet<>());

        System.out.println("\nAll tests completed successfully!");
    }

    public static void test(String testName, int[] bookIds,
                            Set<Integer> expected) {

        Set<Integer> bruteForce =
                DuplicateCheckBruteForce.findDuplicates(bookIds);

        Set<Integer> efficient =
                EfficientDuplicateCheck.findDuplicates(bookIds);

        if (!bruteForce.equals(expected)) {
            throw new AssertionError(
                    testName + " failed in brute-force implementation");
        }

        if (!efficient.equals(expected)) {
            throw new AssertionError(
                    testName + " failed in efficient implementation");
        }

        System.out.println(testName + ": PASSED");
    }
}