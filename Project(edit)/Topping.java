public class Topping {

    private String name;
    private double price;
    private int stock;

    public Topping(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {
         return name; 
    }
    public double getPrice() {
         return price; 
    }
    public int getStock() {
         return stock; 
    }

    public void reduceStock(int qty) {
        stock -= qty;
    }

    public void addStock(int qty) {
        stock += qty;
    }

    public String toString() {
        return name + " (" + price + ")";
    }
}