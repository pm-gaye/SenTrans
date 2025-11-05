package com.sentrans.utils;

import java.security.SecureRandom;

public class PasswordGenerator {
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*_.-+=";
    private static final String ALL = UPPER + LOWER + DIGITS + SYMBOLS;
    private static final SecureRandom rnd = new SecureRandom();

    public static String generatePassword(int length) {
        if (length < 3) {
            throw new IllegalArgumentException("Length must be >= 3 to include required char types");
        }

        // 1) garantir au moins une majuscule, un chiffre et un symbole
        char[] password = new char[length];
        password[0] = UPPER.charAt(rnd.nextInt(UPPER.length()));
        password[1] = DIGITS.charAt(rnd.nextInt(DIGITS.length()));
        password[2] = SYMBOLS.charAt(rnd.nextInt(SYMBOLS.length()));

        // 2) remplir le reste avec des caractères choisis dans l'ensemble complet
        for (int i = 3; i < length; i++) {
            password[i] = ALL.charAt(rnd.nextInt(ALL.length()));
        }

        // 3) mélanger (Fisher–Yates) pour randomiser les positions
        for (int i = password.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            char tmp = password[i];
            password[i] = password[j];
            password[j] = tmp;
        }

        return new String(password);
    }

    public static void main(String[] args) {
        // Exemple : mot de passe de 8 caractères
        String pwd = generatePassword(8);
        System.out.println("Mot de passe généré : " + pwd);
    }
}
