/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.audit;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author ruecosta
 */
class VarianceEvaluatorTest {

    @Test
    void flagsCriticalVarianceWhenExceedingAbsoluteTolerance() {
        VarianceEvaluator.VarianceResult result = VarianceEvaluator.evaluate(
                new BigDecimal("5000.00"),
                new BigDecimal("2000.00"),
                new BigDecimal("1500.00"),
                new BigDecimal("5150.00"),
                new BigDecimal("300.00"),
                new BigDecimal("0.0010")
        );

        assertEquals(0, new BigDecimal("5500.00").compareTo(result.bookClosing()));
        assertEquals(0, new BigDecimal("-350.00").compareTo(result.varianceAmount()));
        assertEquals(0, new BigDecimal("0.050000").compareTo(result.varianceRatio()));
        assertTrue(result.critical());
    }

    @Test
    void marksVarianceNonCriticalWhenWithinBothTolerances() {
        VarianceEvaluator.VarianceResult result = VarianceEvaluator.evaluate(
                new BigDecimal("10000.00"),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                new BigDecimal("9950.00"),
                new BigDecimal("100.00"),
                new BigDecimal("0.01")
        );

        assertEquals(0, new BigDecimal("10000.00").compareTo(result.bookClosing()));
        assertEquals(0, new BigDecimal("-50.00").compareTo(result.varianceAmount()));
        assertEquals(0, new BigDecimal("0.005000").compareTo(result.varianceRatio()));
        assertFalse(result.critical());
    }

    @Test
    void flagsCriticalVarianceWhenExceedingRatioTolerance() {
        VarianceEvaluator.VarianceResult result = VarianceEvaluator.evaluate(
                new BigDecimal("1000.00"),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                new BigDecimal("950.00"),
                new BigDecimal("500.00"),
                new BigDecimal("0.02")
        );

        assertEquals(0, new BigDecimal("-50.00").compareTo(result.varianceAmount()));
        assertEquals(0, new BigDecimal("0.050000").compareTo(result.varianceRatio()));
        assertTrue(result.critical());
    }

    @Test
    void treatsNullStockValuesAsZeroAndHandlesZeroThroughput() {
        VarianceEvaluator.VarianceResult result = VarianceEvaluator.evaluate(
                null,
                null,
                null,
                null,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        assertEquals(0, BigDecimal.ZERO.compareTo(result.bookClosing()));
        assertEquals(0, BigDecimal.ZERO.compareTo(result.varianceAmount()));
        assertEquals(0, BigDecimal.ZERO.compareTo(result.varianceRatio()));
        assertFalse(result.critical());
    }
}