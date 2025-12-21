package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class User {

    private String nim;
    private String password;
    private String nama;
    private String role;       // BUYER or SELLER
    private String storeName;  // seller only
    private String phone;      // optional

    // ⚠️ Gson may set this to null → must be handled
    private List<Address> addresses;

    public User(String nim, String password, String nama,
                String role, String storeName, String phone) {
        this.nim = nim;
        this.password = password;
        this.nama = nama;
        this.role = role;
        this.storeName = storeName;
        this.phone = phone;
        this.addresses = new ArrayList<>();
    }

    // ================= GETTERS =================
    public String getNim() {
        return nim;
    }

    public String getPassword() {
        return password;
    }

    public String getNama() {
        return nama;
    }

    public String getRole() {
        return role;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getPhone() {
        return phone;
    }

    /**
     * IMPORTANT:
     * Gson does NOT call field initializers.
     * This guarantees addresses is NEVER null.
     */
    public List<Address> getAddresses() {
        if (addresses == null) {
            addresses = new ArrayList<>();
        }
        return addresses;
    }

    // ================= SETTERS =================
    public void setPassword(String password) {
        this.password = password;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    // ================= ADDRESS OPS =================
    public void addAddress(Address address) {
        getAddresses().add(address);
    }

    public void removeAddress(Address address) {
        getAddresses().remove(address);
    }
}
