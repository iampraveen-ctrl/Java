
import java.util.Scanner;

public class PowerSeries {

    PowerSeries() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int p = 1;

        for (int i = 1; i <= n; i++) {
            p = p * x;
            System.out.print(p + " ");
        }
    }

    public static void main(String[] args) {
        new PowerSeries();
    }
}
