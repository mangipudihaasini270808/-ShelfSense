import java.util.Random;

public class PerformanceBenchmark {

    public static int[] generateData(int size, long seed) {

        Random random = new Random(seed);
        int[] data = new int[size];

        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(size / 2 + 1);
        }

        return data;
    }

    public static void main(String[] args) {

        int[] sizes = {1000, 2000, 4000};

        System.out.println("ShelfSense - Performance Analysis");
        System.out.println("---------------------------------------");

        System.out.printf("%-12s %-20s %-20s%n",
                "Input Size", "Brute Force (ms)", "Hashing (ms)");

        for (int size : sizes) {

            int[] data = generateData(size, 42);

            long start = System.nanoTime();

            DuplicateCheckBruteForce.findDuplicates(data);

            long bruteTime = System.nanoTime() - start;

            start = System.nanoTime();

            EfficientDuplicateCheck.findDuplicates(data);

            long hashTime = System.nanoTime() - start;

            System.out.printf("%-12d %-20.3f %-20.3f%n",
                    size,
                    bruteTime / 1_000_000.0,
                    hashTime / 1_000_000.0);
        }
    }
}