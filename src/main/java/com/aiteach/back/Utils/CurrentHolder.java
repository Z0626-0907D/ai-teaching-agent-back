package com.aiteach.back.Utils;

public class CurrentHolder {
    private static final ThreadLocal<String> CURRENT_LOCAL = new ThreadLocal<>();

    public static void setCurrentPhone(String phone) {
        CURRENT_LOCAL.set(phone);
    }

    public static String getCurrentPhone() {
        return CURRENT_LOCAL.get();
    }

    public static void remove() {
        CURRENT_LOCAL.remove();
    }
}
