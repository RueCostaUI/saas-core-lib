/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.util;

import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 *
 * @author ruecosta
 */
public final class CodeGenerator {

    private CodeGenerator() {
    }

    /**
     * Generates the next sequential code (e.g., SUP-0001, SITE-0012) based on existing codes.
     */
    public static String nextSequentialCode(String prefix, int padWidth, Collection<String> existingCodes) {
        String cleanPrefix = (prefix == null || prefix.isBlank()) ? "CODE" : prefix.trim().toUpperCase();
        int width = Math.max(1, padWidth);
        int maxNumber = 0;

        if (existingCodes != null) {
            Pattern pattern = Pattern.compile("^" + Pattern.quote(cleanPrefix) + "-(\\d+)$");
            for (String code : existingCodes) {
                if (code == null) continue;
                Matcher matcher = pattern.matcher(code.trim().toUpperCase());
                if (matcher.matches()) {
                    int parsed = Integer.parseInt(matcher.group(1));
                    if (parsed > maxNumber) {
                        maxNumber = parsed;
                    }
                }
            }
        }

        return String.format("%s-%0" + width + "d", cleanPrefix, maxNumber + 1);
    }
}
