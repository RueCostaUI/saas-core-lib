/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.util;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author ruecosta
 */
class CodeGeneratorTest {

    @Test
    void returnsFirstCodeWhenExistingCodesEmptyOrNull() {
        assertEquals("SUP-0001", CodeGenerator.nextSequentialCode("SUP", 4, List.of()));
        assertEquals("SUP-0001", CodeGenerator.nextSequentialCode("SUP", 4, null));
    }

    @Test
    void incrementsHighestMatchingCodeWithZeroPadding() {
        String code = CodeGenerator.nextSequentialCode(
                "SUP",
                4,
                List.of("SUP-0001", "SUP-0002", "SUP-0009")
        );

        assertEquals("SUP-0010", code);
    }

    @Test
    void normalizesCaseAndIgnoresNonMatchingOrNullEntries() {
        String code = CodeGenerator.nextSequentialCode(
                "br",
                3,
                Arrays.asList("br-0004", "SUP-0099", "INVALID", null, "BR-0012")
        );

        assertEquals("BR-013", code);
    }

    @Test
    void defaultsBlankPrefixAndClampsWidthToAtLeastOne() {
        assertEquals("CODE-1", CodeGenerator.nextSequentialCode("  ", 0, List.of()));
        assertEquals("CODE-1", CodeGenerator.nextSequentialCode(null, -2, List.of()));
    }
}
