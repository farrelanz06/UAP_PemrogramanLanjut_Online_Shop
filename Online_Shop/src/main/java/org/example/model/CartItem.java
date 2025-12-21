package org.example.model;

public class CartItem {

    private String userNim;
    private String productName;
    private String store;
    private int price;
    private int quantity;
    private String image;

    // ✅ CLEAN & LOGICAL CONSTRUCTOR ORDER
    public CartItem(String userNim,
                    String productName,
                    String store,
                    int price,
                    int quantity,
                    String image) {

        this.userNim = userNim;
        this.productName = productName;
        this.store = store;
        this.price = price;
        this.quantity = quantity;
        this.image = image;
    }

    // ================= GETTERS =================
    public String getUserNim() {
        return userNim;
    }

    public String getProductName() {
        return productName;
    }

    public String getStore() {
        return store;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getImage() {
        return image;
    }

    // ================= SETTERS =================
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // ================= HELPERS =================
    public void increaseQty() {
        this.quantity++;
    }

    public int getSubtotal() {
        return price * quantity;
    }
}
