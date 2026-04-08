public class OrderItem {

    private Drink drink;
    private int quantity;

    public OrderItem(Drink drink, int quantity) {
        this.drink = drink;
        this.quantity = quantity;
    }

    // คำนวณราคารายการนี้
    public double getTotal() {
        return drink.calculatePrice() * quantity;
    }

    @Override
    public String toString() {

        Drink d = this.drink;
        String result = "";
        result += d.getName() + " x" + quantity + " = " + getTotal();
        result += "\n  Size: " + d.getSize();
        result += "\n  Sweet: " + d.getSweetness();
        result += "\n  Ice: " + d.getIce();

        if (!d.getToppings().isEmpty()) {
            result += "\n  Topping: " + d.getToppings();
        }

        return result;
    }

    public Drink getDrink() {
        return drink;
    }

    public int getQuantity() {
        return quantity;
    }
}