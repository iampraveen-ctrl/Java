import java.util.Arrays;

public class UnsignedHeaderComparison {

    public static int compareUnsignedHeaders(byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] header1 = {(byte) 200};
        byte[] header2 = {(byte) 50};
        byte[] header3 = {(byte) 127};

        System.out.println(
                compareUnsignedHeaders(header1, header2) > 0
        );

        System.out.println(
                compareUnsignedHeaders(header3, header2) > 0
        );
    }
}