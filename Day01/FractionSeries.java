
import java.util.Scanner;

public class FractionSeries {

    FractionSeries(int x, int n) {
        double p = 1;

        for (int i = 0; i <= n; i++) {
            System.out.print(p + " ");

            p = p / x;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        if (x == 0) {
            System.out.println("x cannot be zero");
        } else {
            new FractionSeries(x, n);
        }
    }
}
