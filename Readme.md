# UMM E-Commerce
### UAP Pemrograman Lanjut – Java Swing Desktop Application

## Deskripsi Proyek
UMM E-Commerce adalah aplikasi desktop berbasis Java Swing yang mensimulasikan sistem e-commerce sederhana dengan dua peran pengguna, yaitu Buyer dan Seller.
Aplikasi ini mendukung fitur login dan registrasi, manajemen produk, keranjang belanja, transaksi, serta riwayat pembelian dan penjualan.
Seluruh data disimpan secara lokal menggunakan file JSON (Gson) tanpa menggunakan database server.

## Teknologi yang Digunakan
- Java JDK 17+
- Java Swing (GUI)
- Gson (JSON Serialization)
- Maven
- IntelliJ IDEA / Visual Studio Code
- Local JSON Storage
- Struktur Proyek

## Struktur Proyek
```
Online_Shop/ 
│
├── src/main/java/org/example
│   ├── model        # User, Product, CartItem, Order, Address
│   ├── persistence  # UserJson, ProductJson, CartJson, OrderJson
│   └── ui           # Login, Home, Detail, Cart, Dashboard
│
├── src/main/resources/images
│   └── Gambar produk dan logo
│
├── users.json
├── products.json
├── cart.json
├── orders.json
└── pom.xml
```
## Cara Menjalankan Program
### 1. Clone Repository
```
git clone https://github.com/farrelanz06/UAP_PemrogramanLanjut_Online_Shop.git
```
### 2. Buka Project
- Buka project menggunakan IntelliJ IDEA atau Visual Studio Code
- Pastikan Java JDK 17 atau lebih baru sudah terpasang

### 3. Jalankan Aplikasi
Jalankan file utama :
```
org.example.OnlineShopApp
```
## Role Pengguna
### Buyer
- Login dan register
- Melihat daftar produk
- Melihat detail produk
- enambahkan produk ke cart
- Mengubah quantity cart
- Menghapus item dari cart
- Checkout
- Riwayat pembelian
- Manajemen alamat (tambah, edit, hapus)
- Mengubah password

### Seller
- Login dan register sebagai seller
- Mengelola toko
- Menambah produk
- Edit dan hapus produk
- Mengubah nama toko
- Melihat stok produk
- Riwayat penjualan
- Riwayat pembelian seller

## Fitur Utama
### Autentikasi
- Login dan registrasi pengguna
- Validasi user berbasis JSON
- Role-based access (Buyer dan Seller)
### Home Page
- Menampilkan semua produk dari semua toko
- Fitur pencarian produk dan toko
- Klik kartu produk untuk membuka halaman detail produk
### Product Detail Page
- Gambar produk
- Nama produk
- Nama toko
- Harga dengan format Rupiah
- Deskripsi produk
- Tombol Add to Cart
- Seller tidak dapat membeli produknya sendiri
### Cart
- Auto refresh cart
- Tambah dan kurangi quantity
- Hapus item
- Total harga otomatis
- Checkout
### Order System
- Order tersimpan di file JSON
- Stok otomatis berkurang saat checkout
- Riwayat order buyer
- Riwayat penjualan seller
- Pembatalan order dengan rollback stok
### Seller Dashboard
- Daftar produk seller
- Stok dan harga produk
- Deskripsi produk
- Edit dan delete produk
- Mengganti nama toko
- Riwayat penjualan
### Address Management
- Multi alamat
- Tambah, edit, dan hapus alamat
- Digunakan saat checkout

## Output Program
- Login Page
- Home Page dengan grid produk
- Product Detail Page
- Cart Page
- Buyer Profile Page
- Seller Dashboard Page
- Order History Page

## Konsep OOP yang Digunakan
- Encapsulation
- Separation of Concerns
- MVC-like Structure
- Reusable UI Components
- File-based Persistence

## Catatan Penting
- Semua data disimpan secara lokal dalam file JSON
- Pastikan folder resources/images tidak terhapus
- Gunakan getResource() untuk memuat gambar agar kompatibel di semua perangkat
