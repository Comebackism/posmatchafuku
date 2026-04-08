import java.util.ArrayList;

public class Product {

    protected String id;
    protected String name;
    protected double price;

    
    private ArrayList<RecipeItem> recipe = new ArrayList<>();

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public String getId() {
        return id;
    }
    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public void addIngredient(String name, int qty) {
        recipe.add(new RecipeItem(name, qty));
    }

    public ArrayList<RecipeItem> getRecipe() {
        return recipe;
    }
}