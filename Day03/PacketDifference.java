import java.util.Arrays;

public class PacketDifference {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 20, 35, 40};

        int result = firstDiffIndex(primary, replica);

        System.out.println("First difference index: " + result);

        byte[] identical = {10, 20, 30, 40};

        System.out.println(
                "Identical arrays: " +
                (firstDiffIndex(primary, identical) == -1)
        );

        byte[] shorter = {10, 20};

        System.out.println(
                "Prefix comparison: " +
                firstDiffIndex(primary, shorter)
        );
    }
}