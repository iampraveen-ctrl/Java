class SafeMath {

    static long add(int a, int b) {

        return (long) a + b;
    }

    static long multiply(int a, int b) {

        return (long) a * b;
    }

    static byte toByte(int value) {

        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException(
                "Overflow: Value cannot fit in byte"
            );
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        // Test 1: Addition overflow
        int a = Integer.MAX_VALUE;
        int b = 1;

        System.out.println("Addition: " + add(a, b));

        // Test 2: Multiplication overflow
        System.out.println("Multiplication: " +
                           multiply(100000, 100000));

        // Test 3: Byte conversion
        try {
            System.out.println("Byte Value: " + toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}