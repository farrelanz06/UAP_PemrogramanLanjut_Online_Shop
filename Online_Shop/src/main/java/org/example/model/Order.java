package org.example.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Order {

    private String id;
    private String buyerNim;
    private String productName;
    private String store;
    private int price;
    private int quantity;
    private String address;   // ✅ NEW
    private String date;
    private int deliveryFee;

    public Order(String buyerNim, String productName, String store,
                 int price, int quantity, String address, int deliveryFee) {
        this.deliveryFee = deliveryFee;

        this.id = UUID.randomUUID().toString();
        this.buyerNim = buyerNim;
        this.productName = productName;
        this.store = store;
        this.price = price;
        this.quantity = quantity;
        this.address = address;

        this.date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    // ===== GETTERS =====
    public String getId() { return id; }
    public String getBuyerNim() { return buyerNim; }
    public String getProductName() { return productName; }
    public String getStore() { return store; }
    public int getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public String getAddress() { return address; } // ✅ NEW
    public String getDate() { return date; }

    public int getDeliveryFee() {
        return deliveryFee;
    }
}
