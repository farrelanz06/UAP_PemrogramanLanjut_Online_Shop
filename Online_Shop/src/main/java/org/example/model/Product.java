package org.example.model;

public class Product {

    private String name;
    private String description;
    private int price;
    private int stock;
    private String store;
    private String image;

    public Product(String name, String description, int price,
                   int stock, String store, String image) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.store = store;
        this.image = image;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getPrice() { return price; }
    public int getStock() { return stock; }
    public String getStore() { return store; }
    public String getImage() { return image; }


    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(int price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
    public void setStore(String store) { this.store = store; }
}
