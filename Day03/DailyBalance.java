import java.util.Arrays;

public class DailyBalances {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        if (!Double.isFinite(initialCapital)) {
            throw new IllegalArgumentException("Invalid initial capital");
        }

        double[] cumulativeFactors = Arrays.copyOf(factors, factors.length);

        for (double factor : cumulativeFactors) {
            if (!Double.isFinite(factor)) {
                throw new IllegalArgumentException("Invalid factor");
            }
        }

        Arrays.parallelPrefix(
                cumulativeFactors,
                (a, b) -> a * b
        );

        double[] balances = Arrays.stream(cumulativeFactors)
                .map(factor -> initialCapital * factor)
                .toArray();

        for (double balance : balances) {
            if (!Double.isFinite(balance)) {
                throw new ArithmeticException("Balance overflow");
            }
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000.0;

        double[] factors = {1.10, 0.95, 1.05, 1.20};

        double[] balances = computeDailyBalances(
                initialCapital, factors
        );

        System.out.println(Arrays.toString(balances));
    }
}