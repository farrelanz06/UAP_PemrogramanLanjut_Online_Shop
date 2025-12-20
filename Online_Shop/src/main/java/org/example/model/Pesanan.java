package org.example.model;

public class Pesanan {
    public String namaProduk;
    public int harga;
    public int jumlah;
    public int total;
    public String alamat;
    public String tanggalBeli;
    public String estimasiTiba;

    public Pesanan(String namaProduk, int harga, int jumlah, String alamat, String tanggalBeli, String estimasiTiba) {
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.jumlah = jumlah;
        this.total = harga * jumlah;
        this.alamat = alamat;
        this.tanggalBeli = tanggalBeli;
        this.estimasiTiba = estimasiTiba;
    }
}

