package org.example.util;

import java.util.Set;
import java.util.regex.Pattern;

public class PasswordStrengthValidator {

    private static final Pattern UPPER = Pattern.compile(".*[A-Z].*");
    private static final Pattern LOWER = Pattern.compile(".*[a-z].*");
    private static final Pattern DIGIT = Pattern.compile(".*\\d.*");
    private static final Pattern SPECIAL = Pattern.compile(".*[^A-Za-z0-9].*");

    private static final Set<String> COMMON_PASSWORDS = Set.of(
            "123456", "12345678", "password", "admin123", "qwerty",
            "123123", "abc123", "123456789", "admin", "contraseña"
    );

    public static void validar(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria.");
        }
        if (password.length() < 8) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres.");
        }
        if (password.contains(" ")) {
            throw new IllegalArgumentException("La contraseña no debe contener espacios.");
        }
        if (!UPPER.matcher(password).matches()) {
            throw new IllegalArgumentException("La contraseña debe contener al menos una letra mayúscula.");
        }
        if (!LOWER.matcher(password).matches()) {
            throw new IllegalArgumentException("La contraseña debe contener al menos una letra minúscula.");
        }
        if (!DIGIT.matcher(password).matches()) {
            throw new IllegalArgumentException("La contraseña debe contener al menos un número.");
        }
        if (!SPECIAL.matcher(password).matches()) {
            throw new IllegalArgumentException("La contraseña debe contener al menos un carácter especial.");
        }
        if (COMMON_PASSWORDS.contains(password.toLowerCase())) {
            throw new IllegalArgumentException("La contraseña es demasiado común.");
        }
    }
}