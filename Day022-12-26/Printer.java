class Printer {

    void print(int value) {
        System.out.println("int: " + value);
    }

    void print(long value) {
        System.out.println("long: " + value);
    }

    void print(double value) {
        System.out.println("double: " + value);
    }

    void print(char value) {
        System.out.println("char: " + value);
    }

    void print(String value) {
        System.out.println("String: " + value);
    }

    void print(int[] values) {
        System.out.print("int array: ");

        for (int n : values) {
            System.out.print(n + " ");
        }

        System.out.println();
    }

    void print(Object value) {
        System.out.println("Object: " + value);
    }

    void print(String... values) {
        System.out.print("String varargs: ");

        for (String s : values) {
            System.out.print(s + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Printer p = new Printer();

        p.print(10);
        p.print(100000L);
        p.print(10.5);
        p.print('A');
        p.print("Hello");
        p.print(new int[]{1, 2, 3});

        // Widening
        short s = 10;
        byte b = 20;
        float f = 12.5f;

        p.print(s);
        p.print(b);
        p.print(f);

        // Boxing
        Integer i = 100;
        Character ch = 'B';

        p.print(i);
        p.print(ch);

        // Null selects the more specific String overload
        p.print((String) null);

        // Multiple String arguments select varargs
        p.print("a", "b");

        // String array selects String varargs
        p.print(new String[]{"a", "b"});
    }
}