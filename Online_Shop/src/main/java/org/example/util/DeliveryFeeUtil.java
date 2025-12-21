package org.example.util;

import java.util.HashMap;
import java.util.Map;

public class DeliveryFeeUtil {

    private static final Map<String, Integer> deliveryFees = new HashMap<>();

    static {
        // inisialisasi data biaya pengiriman
        deliveryFees.put("malang", 10000);
        deliveryFees.put("surabaya", 12000);
        deliveryFees.put("kediri", 15000);
        deliveryFees.put("jawa timur", 20000);
    }

    public static int calculate(String address) {
        if (address == null || address.isEmpty()) return 0;

        String a = address.toLowerCase();
        for (Map.Entry<String, Integer> entry : deliveryFees.entrySet()) {
            if (a.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        // default fee jika alamat tidak cocok
        return 30000;
    }
}
