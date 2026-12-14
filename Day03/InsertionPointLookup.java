import java.util.Arrays;

public class InsertionPointLookup {

    public static int findOrInsertionSlot(
            long[] timestamps,
            int fromIndex,
            int toIndex,
            long targetKey) {

        if (fromIndex < 0 || toIndex > timestamps.length
                || fromIndex > toIndex) {

            throw new IllegalArgumentException("Invalid search range");
        }

        int result = Arrays.binarySearch(
                timestamps,
                fromIndex,
                toIndex,
                targetKey
        );

        if (result >= 0) {
            return result;
        }

        return -result - 1;
    }

    public static void main(String[] args) {

        long[] timestamps = {100, 200, 300, 400, 500, 600};

        System.out.println(
                findOrInsertionSlot(timestamps, 1, 5, 300)
        );

        System.out.println(
                findOrInsertionSlot(timestamps, 1, 5, 350)
        );
    }
}