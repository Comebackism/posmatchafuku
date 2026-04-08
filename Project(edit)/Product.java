import java.util.ArrayList;

public class Product {

    protected String id;
    protected String name;
    protected double price;

    // เก็บสูตรวัตถุดิบ
    private ArrayList<RecipeItem> recipe = new ArrayList<>();

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { 
        return id; 
    }
    public String getName() {
         return name; 
    }
    public double getPrice() {
         return price; 
    }

    // เพิ่ม ingredient เข้า recipe
    public void addIngredient(String name, int qty) {
        recipe.add(new RecipeItem(name, qty));
    }

    public ArrayList<RecipeItem> getRecipe() {
        return recipe;
    }
}