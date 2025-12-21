package org.example.util;

public class DeliveryFeeUtil {

    public static int calculate(String address) {

        String a = address.toLowerCase();

        if (a.contains("malang")) {
            return 10000;
        }
        if (a.contains("jawa timur") || a.contains("east java")) {
            return 20000;
        }
        return 30000;
    }
}
