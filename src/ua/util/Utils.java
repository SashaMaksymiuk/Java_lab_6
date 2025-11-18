package ua.util;

public class Utils {

    public static String formatName(String name) {
        if (!ValidationHelper.isStringNotNullOrEmpty(name)) {
            return "Невідомий";
        }
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }
}