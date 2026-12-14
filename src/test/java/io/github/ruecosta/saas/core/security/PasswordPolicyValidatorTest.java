/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.ruecosta.saas.core.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author ruecosta
 */
class PasswordPolicyValidatorTest {

    @Test
    void acceptsPasswordMeetingLengthUppercaseDigitAndSpecialChar() {
        assertTrue(PasswordPolicyValidator.isValid("Secure@2026"));
    }

    @Test
    void rejectsShortOrIncompletePasswords() {
        assertFalse(PasswordPolicyValidator.isValid("Sec@1a"));
        assertFalse(PasswordPolicyValidator.isValid("secure@2026"));
        assertFalse(PasswordPolicyValidator.isValid("Secure@abcd"));
        assertFalse(PasswordPolicyValidator.isValid("Secure2026aa"));
    }

    @Test
    void rejectsNullOrBlankPasswords() {
        assertFalse(PasswordPolicyValidator.isValid(null));
        assertFalse(PasswordPolicyValidator.isValid(""));
        assertFalse(PasswordPolicyValidator.isValid("   "));
    }

    @Test
    void validatesPasswordConfirmationMatch() {
        assertTrue(PasswordPolicyValidator.matches("Secure@2026", "Secure@2026"));
        assertFalse(PasswordPolicyValidator.matches("Secure@2026", "Different@2026"));
        assertFalse(PasswordPolicyValidator.matches("Secure@2026", null));
        assertFalse(PasswordPolicyValidator.matches(null, "Secure@2026"));
    }
}