package org.example.model;

public class CartItem {

    private String buyerNim;
    private String productName;
    private int price;
    private String store;
    private String image;
    private int quantity;

    public CartItem(String buyerNim, String productName, int price,
                    String store, String image, int quantity) {
        this.buyerNim = buyerNim;
        this.productName = productName;
        this.price = price;
        this.store = store;
        this.image = image;
        this.quantity = quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUserNim() { return buyerNim; }
    public String getProductName() { return productName; }
    public int getPrice() { return price; }
    public String getStore() { return store; }
    public String getImage() { return image; }
    public int getQuantity() { return quantity; }

    public int getSubtotal() {
        return price * quantity;
    }

    public void increaseQty() {
        this.quantity++;
    }
}
