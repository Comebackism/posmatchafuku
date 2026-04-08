import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class IngredientService {

    private ArrayList<Ingredient> list = new ArrayList<>();
    private final String FILE = "data/ingredients.json";


    public IngredientService() {
        load();
    }
    @SuppressWarnings("unchecked") void load() {
        try {
            JSONParser parser = new JSONParser();
            JSONArray arr = (JSONArray) parser.parse(new FileReader(FILE));

            list.clear();

            for (Object o : arr) {
                JSONObject obj = (JSONObject) o;

                String name = (String) obj.get("name");
                Number stockNum = (Number) obj.get("stock");
                Number costNum = (Number) obj.get("cost");

                list.add(new Ingredient(
                        name,
                        stockNum.intValue(),
                        costNum.doubleValue()
                ));
            }

        } catch (Exception e) {
            System.out.println("❌ ไม่มีข้อมูลวัตถุดิบ");
        }
    }

    @SuppressWarnings("unchecked")
    public void save() {
        try {
            JSONArray arr = new JSONArray();

            for (Ingredient i : list) {
                JSONObject obj = new JSONObject();
                obj.put("name", i.getName());
                obj.put("stock", i.getStock());
                obj.put("cost", i.getCost());
                arr.add(obj);
            }

            FileWriter file = new FileWriter(FILE);
            file.write(arr.toJSONString());
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 📦 เพิ่มวัตถุดิบ
    public void addIngredient(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Stock: ");
        int stock = sc.nextInt();

        System.out.print("Cost: ");
        double cost = sc.nextDouble();
        sc.nextLine();

        list.add(new Ingredient(name, stock, cost));
        save();

        System.out.println("✅ Added!");
    }

    //  ดู stock
    public void showAll() {
        System.out.println("===== INGREDIENT STOCK =====");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    //  เพิ่ม stock
    public void addStock(Scanner sc) {
        showAll();

        System.out.print("Select: ");
        int idx = sc.nextInt() - 1;

        System.out.print("Add qty: ");
        int qty = sc.nextInt();
        sc.nextLine();

        list.get(idx).addStock(qty);
        save();

        System.out.println("✅ Stock added");
    }

    //  เบิกของ
    public void useStock(Scanner sc) {
        showAll();

        System.out.print("Select: ");
        int idx = sc.nextInt() - 1;

        System.out.print("Use qty: ");
        int qty = sc.nextInt();
        sc.nextLine();

        if (list.get(idx).getStock() >= qty) {
            list.get(idx).useStock(qty);
            save();
            System.out.println("✅ Used");
        } else {
            System.out.println("❌ Not enough stock");
        }
    }
    // อับเดพ Cost ราคาต่อหน่วย
    public void updateCost(Scanner sc) {
        showAll();

        System.out.print("Select: ");
        int idx = sc.nextInt() - 1;

        System.out.print("New cost: ");
        double cost = sc.nextDouble();
        sc.nextLine();

        // เปลี่ยน cost
        Ingredient ing = list.get(idx);
        list.set(idx, new Ingredient(
            ing.getName(),
            ing.getStock(),
            cost
        ));

        save();
        System.out.println("✅ Cost updated");
    }
    // ลบวัตถุดิบ
    public void deleteIngredient(Scanner sc) {
        showAll();

        System.out.print("Select to delete: ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();

        list.remove(idx);
        save();

        System.out.println("❌ Deleted");
    }

    public void useIngredientByName(String name, int qty) 
    {
        for (Ingredient i : list) {

            // 🔥 เทียบชื่อ (กัน space + ตัวเล็กใหญ่)
            if (i.getName().trim().equalsIgnoreCase(name.trim())) {

                if (i.getStock() >= qty) {
                    i.useStock(qty);
                    save();
                    System.out.println("ใช้ " + name + " -" + qty);
                } else {
                    System.out.println("❌ Not enough " + name);
                }

                return;
            }
        }

        System.out.println("❌ Ingredient not found: " + name);
    }

    public boolean checkIngredient(String name, int qty) 
    {

        for (Ingredient i : list) {

            if (i.getName().trim().equalsIgnoreCase(name.trim())) {

                if (i.getStock() >= qty) {
                    return true;
                } else {
                    return false;
                }
            }
        }

        return false; // ไม่เจอวัตถุดิบ
    }

    public double calculateCost(String name, int qty) 
    {
        for (Ingredient i : list) {

            if (i.getName().trim().equalsIgnoreCase(name.trim())) {
                return i.getCost() * qty;
            }
        }

        return 0;
    }
}