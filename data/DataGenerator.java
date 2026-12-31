import java.util.Random;

public class DataGenerator {

    public static int[] generateBookIds(int size, long seed) {

        Random random = new Random(seed);

        int[] bookIds = new int[size];

        for (int i = 0; i < size; i++) {
            bookIds[i] = 1000 + random.nextInt(size / 2 + 1);
        }

        return bookIds;
    }

    public static void main(String[] args) {

        int size = 10;
        long seed = 42;

        int[] bookIds = generateBookIds(size, seed);

        System.out.println("ShelfSense - Data Generator");
        System.out.println("Seed: " + seed);
        System.out.println("Number of records: " + size);

        System.out.print("Generated Book IDs: ");

        for (int id : bookIds) {
            System.out.print(id + " ");
        }

        System.out.println();
    }
}