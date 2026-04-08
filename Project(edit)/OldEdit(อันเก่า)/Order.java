import java.util.ArrayList;

public class Order {

    private ArrayList<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotal();
        }
        return sum;
    }

    public void printOrder() {
        System.out.println("===== ORDER =====");
        for (OrderItem item : items) {
            System.out.println(item);
        }
        System.out.println("TOTAL: " + getTotal() + " บาท");
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public void showItems() {
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
    }

    public java.util.ArrayList<OrderItem> getItems() {
        return items;
    }
}