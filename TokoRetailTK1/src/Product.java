// Kelas model untuk merepresentasikan data dan perilaku setiap produk
public class Product {
    private String id;
    private String name;
    private String category;
    private double price;
    private int stock;
    private int quantitySold;

    // Konstruktor untuk menginisialisasi objek produk baru
    public Product(String id, String name, String category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.quantitySold = 0;
    }

    // Getter dan Setter (Enkapsulasi)
    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public int getQuantitySold() { return quantitySold; }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }

    // Mengurangi stok dan menambah catatan unit terjual setelah transaksi berhasil
    public boolean reduceStock(int quantity) {
        if (quantity <= 0 || quantity > stock) return false;
        stock -= quantity;
        quantitySold += quantity;
        return true;
    }

    // Format tampilan satu baris informasi produk di konsol
    @Override
    public String toString() {
        return String.format("%-8s %-22s %-16s Rp%,10.0f %6d",
                id, name, category, price, stock);
    }
}
