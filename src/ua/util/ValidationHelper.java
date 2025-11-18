package ua.util;

// package-private клас
class ValidationHelper {

    // package-private метод
    static boolean isStringNotNullOrEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
}