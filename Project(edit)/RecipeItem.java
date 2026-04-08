public class RecipeItem {

    private String ingredientName;
    private int qty;

    public RecipeItem(String ingredientName, int qty) {
        this.ingredientName = ingredientName;
        this.qty = qty;
    }

    public String getIngredientName() { 
        return ingredientName; 
    }
    public int getQty() { 
        return qty; 
    }
    
}