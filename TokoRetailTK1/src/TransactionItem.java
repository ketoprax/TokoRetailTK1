// Kelas untuk menyimpan satu item produk beserta jumlah yang dibeli dalam keranjang
public class TransactionItem {
    private Product product;
    private int quantity;

    public TransactionItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    // Menghitung subtotal harga untuk item ini (harga satuan x jumlah beli)
    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}
