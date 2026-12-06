# Sistem Manajemen Toko Retail (Aplikasi Konsol Java)

Aplikasi berbasis konsol (*Command Line Interface*) yang dikembangkan menggunakan bahasa pemrograman Java untuk membantu operasional bisnis **Toko Retail (TR)** di Bandung. Sistem ini menggantikan pencatatan manual menggunakan buku kas dan *spreadsheet* menjadi sistem terkomputerisasi untuk mengelola data produk, memproses transaksi penjualan, memantau ketersediaan stok, serta menghasilkan laporan penjualan harian.

> **Mata Kuliah:** COSC6047 – Introduction to Programming for Business (Tugas Kelompok 1 – Minggu 3 Sesi 4)

---

## Fitur Utama

### 1. Manajemen Produk
* **Penyimpanan Data Terstruktur:** Menyimpan informasi ID produk, nama, kategori (Makanan, Minuman, Kebersihan, Elektronik), harga, stok, dan jumlah unit terjual.
* **Tampilkan Semua Produk:** Menampilkan katalog seluruh produk beserta harga dan sisa stok dalam format tabel konsol yang rapi.
* **Pencarian Produk:** Mencari produk secara cepat berdasarkan kata kunci **nama** maupun **kategori** (*case-insensitive*).
* **Pembaruan Stok:** Memperbarui jumlah stok barang secara manual maupun pengurangan otomatis setelah transaksi penjualan berhasil.

### 2. Pemrosesan Transaksi
* **Keranjang Belanja Multi-Item:** Mendukung pembelian berbagai jenis produk sekaligus dalam satu nomor transaksi (`TRX0001`, dst.).
* **Diskon Otomatis:** Memberikan potongan harga sebesar **5%** secara otomatis apabila subtotal belanja mencapai minimal **Rp500.000**.
* **Multi-Metode Pembayaran:** Mendukung pembayaran **Tunai** (lengkap dengan validasi kecukupan uang dan perhitungan kembalian) maupun **Transfer**.
* **Cetak Struk:** Mencetak rincian nota/struk transaksi ke layar konsol lengkap dengan waktu transaksi, rincian item, diskon, total bayar, dan kembalian.

### 3. Laporan & Analitik
* **Ringkasan Penjualan Harian:** Menampilkan total pendapatan dan jumlah transaksi yang terjadi pada tanggal hari ini.
* **Pemantauan Stok Menipis:** Memfilter dan menampilkan daftar produk yang memiliki sisa stok di bawah batas aman (`stok < 10 unit`).
* **3 Produk Terlaris:** Mengurutkan produk menggunakan algoritma *Bubble Sort* untuk menampilkan 3 produk dengan jumlah unit terjual terbanyak.

---

## Arsitektur & Desain Berorientasi Objek (OOP)

Proyek ini dibangun tanpa *starter template* dengan memisahkan tanggung jawab ke dalam **5 kelas utama** dan **2 kelas *custom exception***:

| Nama Kelas | Tanggung Jawab / Fungsi Utama | Atribut (*Fields*) & Tipe Data |
| :--- | :--- | :--- |
| **`Main`** | Mengatur antarmuka konsol (`Scanner`), alur menu utama (`while` & `switch-case`), validasi input, dan pemanggilan fitur. | `input (Scanner)`, `store (RetailStore)`, `transactionCounter (int)` |
| **`Product`** | Merepresentasikan entitas produk beserta logika pengurangan stok dan pencatatan unit terjual. | `id (String)`, `name (String)`, `category (String)`, `price (double)`, `stock (int)`, `quantitySold (int)` |
| **`RetailStore`** | Mengelola koleksi produk dan riwayat transaksi menggunakan `ArrayList`, pencarian produk, serta penyusunan laporan. | `products (ArrayList<Product>)`, `transactions (ArrayList<Transaction>)` |
| **`TransactionItem`** | Menyimpan detail satu jenis produk yang dibeli di keranjang beserta kuantitas dan perhitungan subtotalnya. | `product (Product)`, `quantity (int)` |
| **`Transaction`** | Menyimpan data transaksi penjualan lengkap, diskon, metode pembayaran, dan pencetakan struk belanja. | `transactionId (String)`, `items (ArrayList<TransactionItem>)`, `subtotal (double)`, `discount (double)`, `total (double)`, `paymentMethod (String)`, `amountPaid (double)`, `dateTime (LocalDateTime)` |
| **`ProductNotFoundException`** | *Custom exception* yang dilempar apabila ID produk yang dicari atau dipilih tidak ditemukan. | Mewarisi `Exception` (`String message`) |
| **`InsufficientStockException`** | *Custom exception* yang dilempar apabila jumlah unit yang dibeli melebihi stok barang yang tersedia. | Mewarisi `Exception` (`String message`) |

---

## Struktur Direktori Proyek

```text
TokoRetailTK1/
├── src/
│   ├── Main.java
│   ├── Product.java
│   ├── RetailStore.java
│   ├── Transaction.java
│   ├── TransactionItem.java
│   ├── ProductNotFoundException.java
│   └── InsufficientStockException.java
├── .gitignore
└── README.md
```

---

## Prasyarat & Cara Menjalankan Program

### Prasyarat
* **Java Development Kit (JDK)** versi 11 atau lebih baru telah terinstal dan terkonfigurasi pada `PATH`.

### Langkah Kompilasi & Eksekusi
1. *Clone* repositori ini ke komputer lokal Anda:
   ```bash
   git clone <url-repositori-anda>
   cd TokoRetailTK1
   ```
2. Masuk ke direktori `src` dan kompilasi seluruh berkas `.java`:
   ```bash
   cd src
   javac *.java
   ```
3. Jalankan program utama:
   ```bash
   java Main
   ```
4. Pilih angka menu (`1` – `8`) sesuai operasional yang diinginkan, atau masukkan `0` untuk keluar dari aplikasi.

---

## Skenario Pengujian (*Test Cases*)

| No | Skenario Pengujian | Input Pengguna | Output yang Diharapkan | Status |
| :-: | :--- | :--- | :--- | :-: |
| 1 | Menampilkan daftar produk awal | Pilih Menu `1` | Menampilkan 5 data produk bawaan (`P001` – `P005`) lengkap dengan ID, nama, kategori, harga, dan stok. | Berhasil |
| 2 | Mencari produk berdasarkan kategori | Pilih Menu `2` → Kata kunci: `Makanan` | Menampilkan produk dengan kategori Makanan (*Beras 5 kg* dan *Minyak Goreng*). | Berhasil |
| 3 | Penanganan input tidak valid & stok kurang | Pilih Menu `5` → ID: `P999` / Jumlah beli melebihi stok | Menampilkan pesan peringatan dari `ProductNotFoundException` atau `InsufficientStockException` tanpa program berhenti paksa (*crash*). | Berhasil |
| 4 | Transaksi multi-item dengan diskon 5% | Pilih Menu `5` → Beli `P001` (`7` unit = Rp525.000) → Bayar Tunai `Rp550.000` | Diskon 5% (Rp26.250) diterapkan otomatis, total Rp498.750, kembalian Rp51.250, struk tercetak, dan stok `P001` berkurang menjadi 13. | Berhasil |
| 5 | Laporan harian, stok menipis, & 3 produk terlaris | Pilih Menu `6`, `7`, dan `8` | Menu 6 menampilkan total pendapatan & jumlah transaksi hari ini; Menu 7 menampilkan produk dengan stok < 10 (`P002`, `P005`); Menu 8 mengurutkan 3 produk terlaris. | Berhasil |
