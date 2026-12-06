import java.time.LocalDate;
import java.util.ArrayList;

// Kelas pengelola utama yang menyimpan daftar produk dan riwayat transaksi
public class RetailStore {
    private ArrayList<Product> products;
    private ArrayList<Transaction> transactions;

    public RetailStore() {
        products = new ArrayList<>();
        transactions = new ArrayList<>();

        // Data awal produk agar aplikasi dapat langsung diuji
        products.add(new Product("P001", "Beras 5 kg", "Makanan", 75000, 20));
        products.add(new Product("P002", "Air Mineral", "Minuman", 5000, 8));
        products.add(new Product("P003", "Sabun Mandi", "Kebersihan", 4500, 30));
        products.add(new Product("P004", "Minyak Goreng", "Makanan", 18000, 15));
        products.add(new Product("P005", "Lampu LED", "Elektronik", 25000, 5));
    }

    public ArrayList<Product> getProducts() { return products; }
    public ArrayList<Transaction> getTransactions() { return transactions; }

    // Mencari produk berdasarkan ID; melempar ProductNotFoundException jika tidak ada
    public Product findProductById(String id) throws ProductNotFoundException {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                return product;
            }
        }
        throw new ProductNotFoundException("Produk dengan ID '" + id + "' tidak ditemukan.");
    }

    // Menambahkan produk baru dengan validasi keunikan ID
    public void addProduct(Product product) {
        for (Product existing : products) {
            if (existing.getId().equalsIgnoreCase(product.getId())) {
                throw new IllegalArgumentException("ID produk sudah digunakan.");
            }
        }
        products.add(product);
    }

    // Mencari produk berdasarkan kata kunci nama atau kategori
    public ArrayList<Product> searchProducts(String keyword) {
        ArrayList<Product> results = new ArrayList<>();
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(keyword.toLowerCase())
                    || product.getCategory().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(product);
            }
        }
        return results;
    }

    // Menyimpan transaksi yang berhasil ke dalam ArrayList
    public void recordTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    // Fitur Analitik 1: Menampilkan ringkasan penjualan harian
    public void showDailyReport() {
        LocalDate today = LocalDate.now();
        double revenue = 0;
        int count = 0;

        for (Transaction transaction : transactions) {
            if (transaction.getDateTime().toLocalDate().equals(today)) {
                revenue += transaction.getTotal();
                count++;
            }
        }

        System.out.println("\n========== LAPORAN PENJUALAN HARIAN ==========");
        System.out.println("Tanggal          : " + today);
        System.out.println("Jumlah transaksi : " + count);
        System.out.printf("Total pendapatan : Rp%,.0f%n", revenue);
        System.out.println("==============================================\n");
    }

    // Fitur Analitik 2: Menampilkan produk dengan stok menipis (< 10 unit)
    public void showLowStock() {
        System.out.println("\n========== PRODUK DENGAN STOK MENIPIS ==========");
        boolean found = false;
        for (Product product : products) {
            if (product.getStock() < 10) {
                System.out.println(product);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Tidak ada produk dengan stok di bawah 10.");
        }
        System.out.println("================================================\n");
    }

    // Fitur Analitik 3: Mengurutkan dan menampilkan 3 produk terlaris
    public void showTopThreeProducts() {
        ArrayList<Product> sorted = new ArrayList<>(products);

        // Algoritma Bubble Sort menurun berdasarkan jumlah unit terjual (quantitySold)
        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - 1 - i; j++) {
                if (sorted.get(j).getQuantitySold() < sorted.get(j + 1).getQuantitySold()) {
                    Product temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n========== 3 PRODUK TERLARIS ==========");
        int limit = Math.min(3, sorted.size());
        for (int i = 0; i < limit; i++) {
            Product p = sorted.get(i);
            System.out.printf("%d. %-22s Terjual: %d unit%n",
                    i + 1, p.getName(), p.getQuantitySold());
        }
        System.out.println("=======================================\n");
    }
}
