import java.util.ArrayList;

public class Drink extends Product {

    private String size;
    private String sweetness;
    private String ice;
    private ArrayList<Topping> toppings = new ArrayList<>();

    public Drink(String id, String name, double price) {
        super(id, name, price);
    }

    public void setSize(String size) { this.size = size; }
    public void setSweetness(String sweetness) { this.sweetness = sweetness; }
    public void setIce(String ice) { this.ice = ice; }

    public void addTopping(Topping t) {
        toppings.add(t);
    }

    public double calculatePrice() {
        double total = price;

        if (size.equalsIgnoreCase("L")) {
            total += 10;
        }

        for (Topping t : toppings) {
            total += t.getPrice();
        }

        return total;
    }

    public String toString() {
        return name + " [" + size + ", " + sweetness + ", " + ice + "] " + toppings;
    }
    public void removeTopping(int index) {
        if (index >= 0 && index < toppings.size()) {
            toppings.remove(index);
        }
    }

    public void showToppings() {
        if (toppings.isEmpty()) {
            System.out.println("No topping");
            return;
        }

        for (int i = 0; i < toppings.size(); i++) {
            System.out.println((i + 1) + ". " + toppings.get(i).getName());
        }
    }

        public ArrayList<Topping> getToppings() {
        return toppings;
    }


    public String getSize() { return size; }
    public String getSweetness() { return sweetness; }
    public String getIce() { return ice; }
}