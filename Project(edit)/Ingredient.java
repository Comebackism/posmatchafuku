public class Ingredient {

    private String name;
    private int stock;
    private double cost;

    public Ingredient(String name, int stock, double cost) {
        this.name = name;
        this.stock = stock;
        this.cost = cost;
    }

    public String getName() { 
        return name; 
    }

    public int getStock() { 
        return stock; 
    }
    
    public double getCost() { 
        return cost; 
    }

    public void addStock(int qty) {
        stock += qty;
    }

    public void useStock(int qty) {
        stock -= qty;
    }

    public String toString() {
        return name + " | Stock: " + stock + " | Cost: " + cost;
    }
}