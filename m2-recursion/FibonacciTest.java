import java.util.Arrays;

public class FibonacciTest {

    public static void main(String[] args) {

        test(0, 0);
        test(1, 1);
        test(2, 1);
        test(5, 5);
        test(10, 55);
        test(20, 6765);

        System.out.println("\nAll Fibonacci tests passed!");
    }

    public static void test(int n, long expected) {

        long normal = FibonacciBenchmark.fibonacciRecursive(n);

        long[] memo = new long[n + 1];
        Arrays.fill(memo, -1);

        long efficient = FibonacciBenchmark.fibonacciMemo(n, memo);

        if (normal != expected || efficient != expected) {
            throw new AssertionError("Test failed for n = " + n);
        }

        System.out.println("Fibonacci(" + n + "): PASSED");
    }
}