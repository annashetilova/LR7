package client;

import compute.ComputeTask;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class EulerTask implements ComputeTask<BigDecimal> {
    private static final long serialVersionUID = 102L;
    private final int precision;

    public EulerTask(int precision) {
        this.precision = precision;
    }

    @Override
    public BigDecimal calculate() {
        int calcScale = precision + 5;
        BigDecimal e = BigDecimal.ONE;
        BigDecimal factorialTerm = BigDecimal.ONE;
        int n = 1;

        // Використовуємо рекурентне співвідношення для 1/n!
        while (factorialTerm.compareTo(BigDecimal.ZERO) != 0) {
            factorialTerm = factorialTerm.divide(BigDecimal.valueOf(n), calcScale, RoundingMode.HALF_EVEN);
            e = e.add(factorialTerm);
            n++;
        }

        return e.setScale(precision, RoundingMode.HALF_UP);
    }
}