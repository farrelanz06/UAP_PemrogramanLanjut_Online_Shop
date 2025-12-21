package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class User {

    private String nim;
    private String password;
    private String nama;
    private String role;       // BUYER or SELLER
    private String storeName;  // only for seller
    private String phone;      // optional

    public User(String nim, String password, String nama,
                String role, String storeName, String phone) {
        this.nim = nim;
        this.password = password;
        this.nama = nama;
        this.role = role;
        this.storeName = storeName;
        this.phone = phone;
    }

    // ===== GETTERS =====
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

    // ===== SETTERS =====
    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    private List<Address> addresses = new ArrayList<>();

    public List<Address> getAddresses() {
        return addresses;
    }

    public void addAddress(Address address) {
        addresses.add(address);
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void removeAddress(Address address) {
        addresses.remove(address);
    }

}
