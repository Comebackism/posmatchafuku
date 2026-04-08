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
    //ปัดเลข
    // private double round(double value) {
    //     return (value);
    // }

    public Receipt(ArrayList<OrderItem> items, double total,
                   double received, double change, String customerId) {

        this.items = items;
        this.total = total;
        this.received = received;
        this.change = change;
        this.customerId = customerId;

        // วันที่ปัจจุบัน
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.date = LocalDateTime.now().format(formatter);

        // คำนวณ VAT 7%
        this.vat = Math.round(total * 0.07) ;
        this.netTotal = total + vat;
    }

    public String getCustomerId() {
         return customerId; 
    }

    public String getDate() { 
        return date; 
    }

    public double getTotal() {
         return total;
    }

    public double getVat() { 
        return vat; 
    }
    public double getNetTotal() {
         return netTotal; 
    }

    // แสดงใบเสร็จ
    public void printReceipt() {

        System.out.println("\n===== RECEIPT =====");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Date: " + date);

        System.out.println("----------------");

        for (OrderItem item : items) {
            System.out.println(item);
        }

        System.out.println("----------------");
        System.out.println("Subtotal: " + total);
        System.out.println("VAT: " + vat);
        System.out.println("Net: " + netTotal);
        System.out.println("Received: " + received);
        System.out.println("Change: " + change);
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }
}