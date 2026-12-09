package com.bda.util;

import org.mindrot.jbcrypt.BCrypt;

public final class PasswordUtil {

    private static final int COSTO = 12;

    private PasswordUtil() {
    }

    public static String hash(String password) {
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres.");
        }
        return BCrypt.hashpw(password, BCrypt.gensalt(COSTO));
    }

    public static boolean verificar(String password, String hash) {
        if (password == null || hash == null || hash.isBlank()) {
            return false;
        }
        try {
            return BCrypt.checkpw(password, hash);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }
}
