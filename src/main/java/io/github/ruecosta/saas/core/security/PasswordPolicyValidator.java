/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.security;

import java.util.regex.Pattern;

/**
 *
 * @author ruecosta
 */
public final class PasswordPolicyValidator {

    private static final Pattern STRONG_PATTERN =
            Pattern.compile("^(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d]).{8,}$");

    private PasswordPolicyValidator() {
    }

    public static boolean isValid(String password) {
        return password != null && STRONG_PATTERN.matcher(password).matches();
    }

    public static boolean matches(String password, String confirmPassword) {
        return password != null && password.equals(confirmPassword);
    }
}