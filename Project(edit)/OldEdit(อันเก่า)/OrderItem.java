public class OrderItem {

    private Drink drink;
    private int quantity;

    public OrderItem(Drink drink, int quantity) {
        this.drink = drink;
        this.quantity = quantity;
    }

    public double getTotal() {
        return drink.calculatePrice() * quantity;
    }

    public String toString() {
        return drink.toString() + " x" + quantity + " = " + getTotal() + " บาท";
    }

    public Drink getDrink() {
    return drink;
    }

    public int getQuantity() {
        return quantity;
    }
}