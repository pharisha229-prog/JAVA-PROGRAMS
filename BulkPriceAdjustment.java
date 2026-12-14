
import java.util.Arrays;

public class BulkPriceAdjustment {

    public static double[] computeDailyBalances(double initialCapital, double[] factors) {

        // Validate initial capital
        if (!Double.isFinite(initialCapital)) {
            throw new IllegalArgumentException("Initial capital must be finite");
        }

        // Validate factors using Arrays.stream()
        if (!Arrays.stream(factors).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException("Factors must be finite");
        }

        // Create a copy of factors
        double[] balances = factors.clone();

        // Calculate cumulative product using parallelPrefix
        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        // Multiply cumulative products by initial capital
        Arrays.setAll(balances, i -> balances[i] * initialCapital);

        // Validate final balances
        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new ArithmeticException("Balance overflow occurred");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000.0;

        double[] factors = {1.01, 0.99, 1.02};

        double[] balances = computeDailyBalances(initialCapital, factors);

        System.out.println("Daily Balances:");

        Arrays.stream(balances)
              .forEach(balance ->
                  System.out.printf("%.2f%n", balance));
    }
}
