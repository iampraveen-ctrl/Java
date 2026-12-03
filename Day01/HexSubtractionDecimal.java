
import java.util.Scanner;

public class HexSubtractionDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal number: ");
        String h1 = sc.nextLine();

        System.out.print("Enter second hexadecimal number: ");
        String h2 = sc.nextLine();

        long d1 = 0, d2 = 0;

        for (int i = 0; i < h1.length(); i++) {
            char ch = Character.toUpperCase(h1.charAt(i));
            int v;

            if (ch >= '0' && ch <= '9')
                v = ch - '0';
            else
                v = ch - 'A' + 10;

            d1 = d1 * 16 + v;
        }

        for (int i = 0; i < h2.length(); i++) {
            char ch = Character.toUpperCase(h2.charAt(i));
            int v;

            if (ch >= '0' && ch <= '9')
                v = ch - '0';
            else
                v = ch - 'A' + 10;

            d2 = d2 * 16 + v;
        }

        long result = d1 - d2;

        System.out.println("Decimal Subtraction = " + result);
    }
}
