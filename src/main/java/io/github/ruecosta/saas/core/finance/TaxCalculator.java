/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.finance;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 *
 * @author ruecosta
 */
public final class TaxCalculator {

    private TaxCalculator() {
    }

    public record TaxBreakdown(BigDecimal subTotal, BigDecimal taxAmount, BigDecimal totalAmount) {
    }

    /**
     * Extracts tax-exclusive subtotal and tax amount from a tax-inclusive total (e.g., 15% VAT = 0.15).
     */
    public static TaxBreakdown extractFromInclusive(BigDecimal totalInclusive, BigDecimal taxRate) {
        if (totalInclusive == null || taxRate == null) {
            throw new IllegalArgumentException("Total and tax rate must not be null.");
        }
        if (taxRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Tax rate cannot be negative.");
        }

        BigDecimal total = totalInclusive.setScale(2, RoundingMode.HALF_UP);
        BigDecimal divisor = BigDecimal.ONE.add(taxRate);
        BigDecimal subTotal = total.divide(divisor, 2, RoundingMode.HALF_UP);
        BigDecimal taxAmount = total.subtract(subTotal).setScale(2, RoundingMode.HALF_UP);

        return new TaxBreakdown(subTotal, taxAmount, total);
    }

    /**
     * Calculates tax-inclusive total from unit price, quantity, and tax rate.
     */
    public static TaxBreakdown fromUnitInclusive(BigDecimal quantity, BigDecimal unitPriceInclusive, BigDecimal taxRate) {
        if (quantity == null || unitPriceInclusive == null) {
            throw new IllegalArgumentException("Quantity and unit price must not be null.");
        }
        BigDecimal total = quantity.multiply(unitPriceInclusive).setScale(2, RoundingMode.HALF_UP);
        return extractFromInclusive(total, taxRate);
    }
}
