import java.util.ArrayList;

public class Order {

    private ArrayList<OrderItem> items = new ArrayList<>();

    // เพิ่มสินค้า
    public void addItem(OrderItem item) {
        items.add(item);
    }

    // รวมราคา
    public double getTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotal();
        }
        return sum;
    }

    // ปัดเศษ
    private double round(double value) {
        return Math.round(value);
    }

    // VAT
    public double getVat() {
        return round(getTotal() * 0.07);
    }

    // NetTotal
    public double getNetTotal() {
        return getTotal() + getVat();
    }

    public void printOrder() {
        System.out.println("===== ORDER =====");
        for (OrderItem item : items) {
            System.out.println(item);
        }
        System.out.println("----------------");
        System.out.println("TOTAL: " + getTotal());
        System.out.println("VAT: " + getVat());
        System.out.println("NetTotal: " + getNetTotal());
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void showItems() {
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
    }
}