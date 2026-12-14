/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.finance;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ruecosta
 */
class TaxCalculatorTest {

    @Test
    void extractsSubtotalAndTaxFromInclusiveAmount() {
        TaxCalculator.TaxBreakdown breakdown = TaxCalculator.extractFromInclusive(
                new BigDecimal("1150.00"),
                new BigDecimal("0.15")
        );

        assertEquals(0, new BigDecimal("1000.00").compareTo(breakdown.subTotal()));
        assertEquals(0, new BigDecimal("150.00").compareTo(breakdown.taxAmount()));
        assertEquals(0, new BigDecimal("1150.00").compareTo(breakdown.totalAmount()));
    }

    @Test
    void handlesZeroTaxRate() {
        TaxCalculator.TaxBreakdown breakdown = TaxCalculator.extractFromInclusive(
                new BigDecimal("250.00"),
                BigDecimal.ZERO
        );

        assertEquals(0, new BigDecimal("250.00").compareTo(breakdown.subTotal()));
        assertEquals(0, BigDecimal.ZERO.compareTo(breakdown.taxAmount()));
        assertEquals(0, new BigDecimal("250.00").compareTo(breakdown.totalAmount()));
    }

    @Test
    void calculatesBreakdownFromUnitInclusive() {
        TaxCalculator.TaxBreakdown breakdown = TaxCalculator.fromUnitInclusive(
                new BigDecimal("2"),
                new BigDecimal("575.00"),
                new BigDecimal("0.15")
        );

        assertEquals(0, new BigDecimal("1150.00").compareTo(breakdown.totalAmount()));
        assertEquals(0, new BigDecimal("1000.00").compareTo(breakdown.subTotal()));
        assertEquals(0, new BigDecimal("150.00").compareTo(breakdown.taxAmount()));
    }

    @Test
    void throwsIllegalArgumentExceptionOnNullOrNegativeInputs() {
        assertThrows(IllegalArgumentException.class, () ->
                TaxCalculator.extractFromInclusive(null, new BigDecimal("0.15"))
        );
        assertThrows(IllegalArgumentException.class, () ->
                TaxCalculator.extractFromInclusive(new BigDecimal("100.00"), null)
        );
        assertThrows(IllegalArgumentException.class, () ->
                TaxCalculator.extractFromInclusive(new BigDecimal("100.00"), new BigDecimal("-0.15"))
        );
        assertThrows(IllegalArgumentException.class, () ->
                TaxCalculator.fromUnitInclusive(null, new BigDecimal("10.00"), new BigDecimal("0.15"))
        );
        assertThrows(IllegalArgumentException.class, () ->
                TaxCalculator.fromUnitInclusive(new BigDecimal("2"), null, new BigDecimal("0.15"))
        );
    }
}
