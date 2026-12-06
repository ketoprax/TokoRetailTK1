import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// Kelas untuk merepresentasikan transaksi penjualan dan mencetak struk belanja
public class Transaction {
    private String transactionId;
    private ArrayList<TransactionItem> items;
    private double subtotal;
    private double discount;
    private double total;
    private String paymentMethod;
    private double amountPaid;
    private LocalDateTime dateTime;

    public Transaction(String transactionId, ArrayList<TransactionItem> items,
                       double subtotal, double discount, String paymentMethod, double amountPaid) {
        this.transactionId = transactionId;
        this.items = new ArrayList<>(items);
        this.subtotal = subtotal;
        this.discount = discount;
        this.total = subtotal - discount;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
        this.dateTime = LocalDateTime.now();
    }

    public double getTotal() { return total; }
    public LocalDateTime getDateTime() { return dateTime; }

    // Mencetak struk transaksi secara rapi ke layar konsol
    public void printReceipt() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("\n================================================");
        System.out.println("              TOKO RETAIL BANDUNG               ");
        System.out.println("================================================");
        System.out.println("No. Transaksi : " + transactionId);
        System.out.println("Waktu         : " + dateTime.format(formatter));
        System.out.println("------------------------------------------------");

        for (TransactionItem item : items) {
            System.out.printf("%-20s %2dx Rp%,9.0f = Rp%,10.0f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getPrice(),
                    item.getSubtotal());
        }

        System.out.println("------------------------------------------------");
        System.out.printf("Subtotal      : Rp%,.0f%n", subtotal);
        System.out.printf("Diskon (5%%)   : Rp%,.0f%n", discount);
        System.out.printf("Total Bayar   : Rp%,.0f%n", total);
        System.out.println("Metode Bayar  : " + paymentMethod);
        System.out.printf("Uang Dibayar  : Rp%,.0f%n", amountPaid);
        System.out.printf("Kembalian     : Rp%,.0f%n", (amountPaid - total));
        System.out.println("================================================");
        System.out.println("     Terima Kasih Telah Berbelanja di TR!       ");
        System.out.println("================================================\n");
    }
}
