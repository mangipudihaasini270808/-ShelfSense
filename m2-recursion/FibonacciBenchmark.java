public class FibonacciBenchmark {

    public static long fibonacciRecursive(int n) {
        if (n <= 1) return n;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static long fibonacciMemo(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != -1) return memo[n];

        memo[n] = fibonacciMemo(n - 1, memo)
                + fibonacciMemo(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {
        int n = 35;

        long start = System.nanoTime();
        long normal = fibonacciRecursive(n);
        long normalTime = System.nanoTime() - start;

        long[] memo = new long[n + 1];
        java.util.Arrays.fill(memo, -1);

        start = System.nanoTime();
        long efficient = fibonacciMemo(n, memo);
        long efficientTime = System.nanoTime() - start;

        System.out.println("ShelfSense - Fibonacci Performance");
        System.out.println("Normal Recursion: " + normal);
        System.out.println("Memoisation: " + efficient);
        System.out.printf("Normal Time: %.3f ms%n", normalTime / 1_000_000.0);
        System.out.printf("Memoisation Time: %.3f ms%n", efficientTime / 1_000_000.0);
    }
}
