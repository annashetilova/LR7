package client;

import compute.ComputeTask;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PiTask implements ComputeTask<BigDecimal> {
    private static final long serialVersionUID = 101L;
    private final int precision;

    public PiTask(int precision) {
        this.precision = precision;
    }

    @Override
    public BigDecimal calculate() {
        // Додаємо кілька запасних розрядів для уникнення помилок округлення
        int calcScale = precision + 5;

        BigDecimal term1 = arctan(5, calcScale).multiply(BigDecimal.valueOf(16));
        BigDecimal term2 = arctan(239, calcScale).multiply(BigDecimal.valueOf(4));

        BigDecimal pi = term1.subtract(term2);
        return pi.setScale(precision, RoundingMode.HALF_UP);
    }

    // Обчислення арктангенса за допомогою ряду Тейлора
    private BigDecimal arctan(int inverseX, int scale) {
        BigDecimal result, numerator, term;
        BigDecimal invX = BigDecimal.valueOf(inverseX);
        BigDecimal invX2 = BigDecimal.valueOf((long) inverseX * inverseX);

        numerator = BigDecimal.ONE.divide(invX, scale, RoundingMode.HALF_EVEN);
        result = numerator;
        int i = 1;

        do {
            numerator = numerator.divide(invX2, scale, RoundingMode.HALF_EVEN);
            int denominator = 2 * i + 1;
            term = numerator.divide(BigDecimal.valueOf(denominator), scale, RoundingMode.HALF_EVEN);

            if ((i % 2) != 0) {
                result = result.subtract(term);
            } else {
                result = result.add(term);
            }
            i++;
        } while (term.compareTo(BigDecimal.ZERO) != 0);

        return result;
    }
}