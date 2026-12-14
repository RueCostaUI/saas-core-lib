/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.audit;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 *
 * @author ruecosta
 */
public final class VarianceEvaluator {

    private VarianceEvaluator() {
    }

    public record VarianceResult(
            BigDecimal bookClosing,
            BigDecimal varianceAmount,
            BigDecimal varianceRatio,
            boolean critical
    ) {
    }

    /**
     * Evaluates physical vs. book stock variance against absolute and percentage thresholds.
     */
    public static VarianceResult evaluate(
            BigDecimal openingStock,
            BigDecimal additions,
            BigDecimal deductions,
            BigDecimal physicalClosing,
            BigDecimal maxAbsoluteTolerance,
            BigDecimal maxRatioTolerance
    ) {
        BigDecimal open = safe(openingStock);
        BigDecimal add = safe(additions);
        BigDecimal sub = safe(deductions);
        BigDecimal actual = safe(physicalClosing);

        BigDecimal bookClosing = open.add(add).subtract(sub).setScale(2, RoundingMode.HALF_UP);
        BigDecimal variance = actual.subtract(bookClosing).setScale(2, RoundingMode.HALF_UP);

        BigDecimal throughput = open.add(add);
        BigDecimal ratio = throughput.compareTo(BigDecimal.ZERO) > 0
                ? variance.abs().divide(throughput, 6, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        boolean exceedsAbs = maxAbsoluteTolerance != null && variance.abs().compareTo(maxAbsoluteTolerance) > 0;
        boolean exceedsRatio = maxRatioTolerance != null && ratio.compareTo(maxRatioTolerance) > 0;

        return new VarianceResult(bookClosing, variance, ratio, exceedsAbs || exceedsRatio);
    }

    private static BigDecimal safe(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
