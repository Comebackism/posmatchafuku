import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    private ArrayList<OrderItem> items;
    private double total;
    private double vat;
    private double netTotal;
    private double received;
    private double change;
    private String customerId;
    private String date;

    public Receipt(){
        
    }
    public Receipt(ArrayList<OrderItem> items, double total, double received, double change, String customerId) {
        this.items = items;
        this.total = total;
        this.received = received;
        this.change = change;
        this.customerId = customerId;

        // 📅 วันที่
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.date = LocalDateTime.now().format(formatter);

        // 💰 VAT 7%
        this.vat = total * 0.07;
        this.netTotal = total + vat;
    }
    public String getCustomerId() { return customerId; }
    public String getDate() { return date; }
    public double getTotal() { return total; }
    public double getVat() { return vat; }
    public double getNetTotal() { return netTotal; }

    public void printReceipt() {
        System.out.println("\n===== FUKU MATCHA RECEIPT =====");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Date: " + date);
        System.out.println("------------------------------");

        for (OrderItem item : items) {
            System.out.println(item);
        }

        System.out.println("------------------------------");
        System.out.println("Subtotal: " + total + " บาท");
        System.out.println("VAT 7%: " + vat + " บาท");
        System.out.println("Net Total: " + netTotal + " บาท");
        System.out.println("Received: " + received + " บาท");
        System.out.println("Change: " + change + " บาท");
        System.out.println("===== THANK YOU =====");
    }

        public java.util.ArrayList<OrderItem> getItems() {
        return items;
    }
}