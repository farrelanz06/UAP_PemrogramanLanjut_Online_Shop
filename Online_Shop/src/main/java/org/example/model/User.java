package org.example.model;

public class User {

    private String nim;
    private String password;
    private String nama;
    private String role;        // BUYER / SELLER
    private String phone;       // seller only
    private String storeName;   // seller only

    public User(String nim, String password, String nama,
                String role, String phone, String storeName) {
        this.nim = nim;
        this.password = password;
        this.nama = nama;
        this.role = role;
        this.phone = phone;
        this.storeName = storeName;
    }

    public String getNim() { return nim; }
    public String getPassword() { return password; }
    public String getNama() { return nama; }
    public String getRole() { return role; }
    public String getPhone() { return phone; }
    public String getStoreName() { return storeName; }
}
