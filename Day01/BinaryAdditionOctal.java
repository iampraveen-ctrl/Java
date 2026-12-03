
import java.util.Scanner;

public class BinaryAdditionOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        long b1 = sc.nextLong();

        System.out.print("Enter second binary number: ");
        long b2 = sc.nextLong();

        long d1 = 0, d2 = 0, p = 1;

        while (b1 > 0) {
            d1 += (b1 % 10) * p;
            p *= 2;
            b1 /= 10;
        }

        p = 1;

        while (b2 > 0) {
            d2 += (b2 % 10) * p;
            p *= 2;
            b2 /= 10;
        }

        long sum = d1 + d2;
        long oct = 0, place = 1;

        while (sum > 0) {
            oct += (sum % 8) * place;
            place *= 10;
            sum /= 8;
        }

        System.out.println("Octal Addition = " + oct);
    }
}
