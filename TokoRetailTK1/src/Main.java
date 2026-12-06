import java.util.ArrayList;
import java.util.Scanner;

// Kelas utama untuk menjalankan aplikasi konsol Sistem Manajemen Toko Retail
public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final RetailStore store = new RetailStore();
    private static int transactionCounter = 1;

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("======================================");
        System.out.println("     SISTEM MANAJEMEN TOKO RETAIL");
        System.out.println("======================================");

        // Perulangan menu utama hingga pengguna memilih keluar (0)
        while (running) {
            System.out.println("\nMENU UTAMA");
            System.out.println("1. Tampilkan semua produk");
            System.out.println("2. Cari produk");
            System.out.println("3. Tambah produk");
            System.out.println("4. Ubah stok produk");
            System.out.println("5. Buat transaksi penjualan");
            System.out.println("6. Laporan penjualan harian");
            System.out.println("7. Tampilkan produk stok menipis");
            System.out.println("8. Tampilkan 3 produk terlaris");
            System.out.println("0. Keluar");

            int choice = readInt("Pilih menu: ");

            switch (choice) {
                case 1: showProducts(); break;
                case 2: searchProduct(); break;
                case 3: addProduct(); break;
                case 4: updateStock(); break;
                case 5: createTransaction(); break;
                case 6: store.showDailyReport(); break;
                case 7: store.showLowStock(); break;
                case 8: store.showTopThreeProducts(); break;
                case 0:
                    running = false;
                    System.out.println("Terima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak tersedia.");
            }
        }
        input.close();
    }

    // Helper membaca input bilangan bulat dengan penanganan eksepsi
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat. Silakan coba lagi.");
            }
        }
    }

    // Helper membaca input desimal positif dengan penanganan eksepsi
    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(input.nextLine().trim());
                if (value < 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka positif atau nol. Silakan coba lagi.");
            }
        }
    }

    // Helper membaca input teks tidak kosong
    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Input tidak boleh kosong.");
        }
    }

    // Menampilkan seluruh daftar produk yang tersedia
    private static void showProducts() {
        System.out.println("\n==================== DAFTAR PRODUK ====================");
        System.out.printf("%-8s %-22s %-16s %-12s %6s%n",
                "ID", "Nama", "Kategori", "Harga", "Stok");
        for (Product product : store.getProducts()) {
            System.out.println(product);
        }
        System.out.println("=======================================================");
    }

    // Mencari produk berdasarkan nama atau kategori
    private static void searchProduct() {
        String keyword = readText("Masukkan nama atau kategori yang dicari: ");
        ArrayList<Product> results = store.searchProducts(keyword);
        if (results.isEmpty()) {
            System.out.println("Produk tidak ditemukan.");
        } else {
            System.out.println("\nHasil pencarian:");
            for (Product product : results) {
                System.out.println(product);
            }
        }
    }

    // Menambahkan produk baru ke dalam daftar toko
    private static void addProduct() {
        try {
            String id = readText("ID produk: ");
            String name = readText("Nama produk: ");
            String category = readText("Kategori: ");
            double price = readDouble("Harga: Rp");
            int stock = readInt("Stok awal: ");
            if (stock < 0) throw new IllegalArgumentException("Stok tidak boleh negatif.");

            store.addProduct(new Product(id, name, category, price, stock));
            System.out.println("Produk berhasil ditambahkan.");
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal menambahkan produk: " + e.getMessage());
        }
    }

    // Memperbarui stok produk tertentu
    private static void updateStock() {
        try {
            String id = readText("Masukkan ID produk: ");
            Product product = store.findProductById(id);
            int newStock = readInt("Masukkan jumlah stok baru: ");
            if (newStock < 0) {
                System.out.println("Stok tidak boleh negatif.");
            } else {
                product.setStock(newStock);
                System.out.println("Stok berhasil diperbarui.");
            }
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // Membuat transaksi penjualan baru dengan banyak item, diskon, dan metode bayar
    private static void createTransaction() {
        ArrayList<TransactionItem> cart = new ArrayList<>();
        System.out.println("\nTambah produk ke transaksi. Masukkan 0 pada ID untuk selesai.");

        while (true) {
            showProducts();
            String id = readText("ID produk (0 untuk selesai): ");
            if (id.equals("0")) break;

            try {
                Product product = store.findProductById(id);
                int quantity = readInt("Jumlah yang dibeli: ");
                if (quantity <= 0) {
                    System.out.println("Jumlah harus lebih dari 0.");
                    continue;
                }

                // Menghitung total item yang sama jika sudah ada di keranjang
                int alreadyInCart = 0;
                for (TransactionItem item : cart) {
                    if (item.getProduct().getId().equalsIgnoreCase(id)) {
                        alreadyInCart += item.getQuantity();
                    }
                }

                if (quantity + alreadyInCart > product.getStock()) {
                    throw new InsufficientStockException(
                            "Stok tidak mencukupi. Stok tersedia: " + product.getStock()
                    );
                }

                cart.add(new TransactionItem(product, quantity));
                System.out.println("Produk ditambahkan ke keranjang.");

            } catch (ProductNotFoundException | InsufficientStockException e) {
                System.out.println("Peringatan: " + e.getMessage());
            }
        }

        if (cart.isEmpty()) {
            System.out.println("Transaksi dibatalkan karena keranjang kosong.");
            return;
        }

        // Menghitung subtotal dan diskon 5% jika subtotal >= Rp500.000
        double subtotal = 0;
        for (TransactionItem item : cart) {
            subtotal += item.getSubtotal();
        }
        double discount = subtotal >= 500000 ? subtotal * 0.05 : 0;
        double total = subtotal - discount;

        System.out.printf("Subtotal : Rp%,.0f%n", subtotal);
        System.out.printf("Diskon   : Rp%,.0f%n", discount);
        System.out.printf("Total    : Rp%,.0f%n", total);

        // Memilih metode pembayaran (Tunai atau Transfer)
        System.out.println("Metode pembayaran: 1. Tunai  2. Transfer");
        int methodChoice;
        do {
            methodChoice = readInt("Pilih metode pembayaran: ");
            if (methodChoice != 1 && methodChoice != 2) {
                System.out.println("Pilih 1 atau 2.");
            }
        } while (methodChoice != 1 && methodChoice != 2);

        String method = methodChoice == 1 ? "Tunai" : "Transfer";
        double paid;
        if (methodChoice == 1) {
            do {
                paid = readDouble("Uang diterima: Rp");
                if (paid < total) {
                    System.out.println("Uang kurang dari total pembayaran.");
                }
            } while (paid < total);
        } else {
            paid = total;
            System.out.println("Pembayaran transfer dicatat sebesar total transaksi.");
        }

        // Mengurangi stok produk setelah pembayaran berhasil
        for (TransactionItem item : cart) {
            item.getProduct().reduceStock(item.getQuantity());
        }

        // Mencatat transaksi dan mencetak struk
        String transactionId = String.format("TRX%04d", transactionCounter++);
        Transaction transaction = new Transaction(
                transactionId, cart, subtotal, discount, method, paid
        );
        store.recordTransaction(transaction);
        transaction.printReceipt();
    }
}
