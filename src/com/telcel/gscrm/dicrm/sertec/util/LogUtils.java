package com.telcel.gscrm.dicrm.sertec.util;

public class LogUtils {

    private LogUtils() {
        // Evitar instanciación
    }

    public static Object[] sanitizeAll(Object... inputs) {
        Object[] sanitized = new Object[inputs.length];
        for (int i = 0; i < inputs.length; i++) {
            sanitized[i] = sanitize(inputs[i]);
        }
        return sanitized;
    }

    public static String sanitize(Object input) {
        if (input == null) return "null";
        String value = input.toString();

        // importante: explícito
        value = value.replace("\n", "_");
        value = value.replace("\r", "_");

        return value;
    }
}
