import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class MenuService {

    private ArrayList<Product> menu = new ArrayList<>();

    public MenuService() {
        loadMenu();
    }

    @SuppressWarnings("unchecked")
    private void loadMenu() 
    {
        try {
            JSONParser parser = new JSONParser();
            JSONArray arr = (JSONArray) parser.parse(new FileReader("data/menu.json"));

            for (Object o : arr) {
                JSONObject obj = (JSONObject) o;

                String id = (String) obj.get("id");
                String name = (String) obj.get("name");
                double price = ((Number) obj.get("price")).doubleValue();

                Product p = new Product(id, name, price);

                // 🔥 อ่าน recipe
                JSONArray recipeArr = (JSONArray) obj.get("recipe");

                if (recipeArr != null) {
                    for (Object r : recipeArr) {
                        JSONObject rec = (JSONObject) r;

                        String ingName = (String) rec.get("name");
                        int qty = ((Number) rec.get("qty")).intValue();

                        p.addIngredient(ingName, qty);
                    }
                }

                menu.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showMenu() {
        System.out.println("===== MENU =====");
        for (int i = 0; i < menu.size(); i++) {
            Product p = menu.get(i);
            System.out.println((i + 1) + ". " + p.getName() + " - " + p.getPrice());
        }
    }

    public Product getProduct(int index) {
        return menu.get(index);
    }

    @SuppressWarnings("unchecked")
    public void saveMenu() 
    {
        try {
            JSONArray arr = new JSONArray();

            for (Product p : menu) {
                JSONObject obj = new JSONObject();
                obj.put("id", p.id);
                obj.put("name", p.getName());
                obj.put("price", p.getPrice());

                JSONArray recipeArr = new JSONArray();

                for (RecipeItem r : p.getRecipe()) {
                    JSONObject rec = new JSONObject();
                    rec.put("name", r.getIngredientName());
                    rec.put("qty", r.getQty());
                    recipeArr.add(rec);
                }

                obj.put("recipe", recipeArr);
                arr.add(obj);
            }

            FileWriter file = new FileWriter("data/menu.json");
            file.write(arr.toJSONString());
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addMenu(Scanner sc) 
    {

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        Product p = new Product(id, name, price);

        while (true) {
            System.out.print("Ingredient (or exit): ");
            String ing = sc.nextLine();

            if (ing.equalsIgnoreCase("exit")) break;

            System.out.print("Qty: ");
            int qty = sc.nextInt();
            sc.nextLine();

            p.addIngredient(ing, qty);
        }

        menu.add(p);
        saveMenu();

        System.out.println("Menu added");
    }

    public void updateMenu(Scanner sc) 
    {

        showMenu();

        System.out.print("Select menu: ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();

        System.out.print("New price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        menu.get(idx).price = price;

        saveMenu();
        System.out.println("✅ Updated");
    }

    public void deleteMenu(Scanner sc) 
    {

        showMenu();

        System.out.print("Select menu to delete: ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();

        menu.remove(idx);

        saveMenu();
        System.out.println("❌ Deleted");
    }
    
}