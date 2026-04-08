import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReportService{

    private final String FILE = "data/receipts.json";

    // โหลดข้อมูลทั้งหมด
    public ArrayList<JSONObject> loadReceipts() {
        ArrayList<JSONObject> list = new ArrayList<>();

        try {
            JSONParser parser = new JSONParser();
            JSONArray arr = (JSONArray) parser.parse(new FileReader(FILE));

            for (Object o : arr) {
                list.add((JSONObject) o);
            }

        } catch (Exception e) {
            System.out.println("❌ ไม่มีข้อมูลใบเสร็จ");
        }

        return list;
    }

    // 📜 ดูทั้งหมด
    public void showAll() 
    {
        ArrayList<JSONObject> list = loadReceipts();

        System.out.println("===== ALL RECEIPTS =====");

        for (JSONObject obj : list) {

            System.out.println("\nCustomer: " + obj.get("customerId"));
            System.out.println("Date: " + obj.get("date"));

            // 🔥 ดึง items
            JSONArray items = (JSONArray) obj.get("items");

            if (items != null) {
                for (Object i : items) {
                    JSONObject item = (JSONObject) i;

                    String name = (String) item.get("name");
                    String size = (String) item.get("size");
                    String sweet = (String) item.get("sweetness");
                    String ice = (String) item.get("ice");

                    Number qtyNum = (Number) item.get("quantity");
                    int qty = qtyNum.intValue();

                    System.out.println("- " + name + " x" + qty +
                            " (" + size + ", " + sweet + "%, " + ice + "%)");

                    // 🔥 topping
                    JSONArray tops = (JSONArray) item.get("toppings");

                    if (tops != null && !tops.isEmpty()) {
                        System.out.print("  Topping: ");
                        for (int t = 0; t < tops.size(); t++) {
                            System.out.print(tops.get(t));
                            if (t < tops.size() - 1) System.out.print(", ");
                        }
                        System.out.println();
                    }
                }
            }

            System.out.println("Net Total: " + obj.get("netTotal"));
            System.out.println("----------------------");
        }
    }

    // 💰 ยอดขายรวม
    public void totalSales() {
        ArrayList<JSONObject> list = loadReceipts();
        double sum = 0;

        for (JSONObject obj : list) {
            Number n = (Number) obj.get("netTotal");
            sum += n.doubleValue();
        }

        System.out.println("💰 TOTAL SALES: " + sum + " บาท");
    }

    // 📅 ยอดขายวันนี้
    public void todaySales()
    {
        ArrayList<JSONObject> list = loadReceipts();
        double sum = 0;

        String today = LocalDate.now().toString(); // yyyy-MM-dd

        for (JSONObject obj : list) {
            String date = (String) obj.get("date");

            if (date.contains(today)) {
                Number n = (Number) obj.get("netTotal");
                sum += n.doubleValue();
            }
        }

        System.out.println("📅 TODAY SALES: " + sum + " บาท");
    }

    public void topTopping() 
    {
        java.util.ArrayList<org.json.simple.JSONObject> list = loadReceipts();

        java.util.HashMap<String, Integer> map = new java.util.HashMap<>();

        for (org.json.simple.JSONObject obj : list) {
            org.json.simple.JSONArray items = (org.json.simple.JSONArray) obj.get("items");

            if (items == null) continue;

            for (Object i : items) {
                org.json.simple.JSONObject item = (org.json.simple.JSONObject) i;

                org.json.simple.JSONArray tops = (org.json.simple.JSONArray) item.get("toppings");

                if (tops == null) continue;

                for (Object t : tops) {
                    String top = (String) t;
                    map.put(top, map.getOrDefault(top, 0) + 1);
                }
            }
        }

        String topTopping = null;
        int max = 0;

        for (String key : map.keySet()) {
            if (map.get(key) > max) {
                max = map.get(key);
                topTopping = key;
            }
        }

        System.out.println("🧋 TOP TOPPING: " + topTopping + " (" + max + " times)");
        
    }
    public void topSellingMenu() 
    {
        ArrayList<JSONObject> list = loadReceipts();

        java.util.HashMap<String, Integer> map = new java.util.HashMap<>();

        for (JSONObject obj : list) {
            JSONArray items = (JSONArray) obj.get("items");

            if (items == null) continue;

            for (Object i : items) {
                JSONObject item = (JSONObject) i;

                String name = (String) item.get("name");

                Number qtyNum = (Number) item.get("quantity");
                int qty = qtyNum.intValue();

                map.put(name, map.getOrDefault(name, 0) + qty);
            }
        }

        String topMenu = null;
        int max = 0;

        for (String key : map.keySet()) {
            if (map.get(key) > max) {
                max = map.get(key);
                topMenu = key;
            }
        }

        System.out.println("🥇 TOP SELLING MENU: " + topMenu + " (" + max + " cups)");
    }

    public void monthlySales() 
    {
        ArrayList<JSONObject> list = loadReceipts();
        double sum = 0;

        String currentMonth = java.time.LocalDate.now().toString().substring(0, 7); // yyyy-MM

        for (JSONObject obj : list) {
            String date = (String) obj.get("date");

            if (date.startsWith(currentMonth)) {
                Number n = (Number) obj.get("netTotal");
                sum += n.doubleValue();
            }
        }

        System.out.println("📅 MONTHLY SALES: " + sum + " บาท");
    }

    public void yearlySales() 
    {
        ArrayList<JSONObject> list = loadReceipts();
        double sum = 0;

        String currentYear = java.time.LocalDate.now().toString().substring(0, 4); // yyyy

        for (JSONObject obj : list) {
            String date = (String) obj.get("date");

            if (date.startsWith(currentYear)) {
                Number n = (Number) obj.get("netTotal");
                sum += n.doubleValue();
            }
        }

        System.out.println("📆 YEARLY SALES: " + sum + " บาท");
    }

    public void summaryProfit()
    {

        ArrayList<JSONObject> list = loadReceipts();
        IngredientService ingService = new IngredientService();

        double totalRevenue = 0;
        double totalCost = 0;

        for (JSONObject obj : list) {

            Number net = (Number) obj.get("netTotal");
            totalRevenue += net.doubleValue();

            JSONArray items = (JSONArray) obj.get("items");

            for (Object i : items) {
                JSONObject item = (JSONObject) i;

                String name = (String) item.get("name");
                Number qtyNum = (Number) item.get("quantity");
                int qty = qtyNum.intValue();

                // 🔥 หา product
                MenuService menuService = new MenuService();
                Product p = null;

                for (int x = 0; x < 10; x++) {
                    try {
                        Product temp = menuService.getProduct(x);
                        if (temp.getName().equalsIgnoreCase(name)) {
                            p = temp;
                            break;
                        }
                    } catch (Exception e) {
                        break;
                    }
                }

                if (p != null) {
                    for (RecipeItem r : p.getRecipe()) {
                        int use = r.getQty() * qty;
                        totalCost += ingService.calculateCost(r.getIngredientName(), use);
                    }
                }
            }
        }

        double profit = totalRevenue - totalCost;

        System.out.println("===== BUSINESS SUMMARY =====");
        System.out.println("💰 Revenue: " + totalRevenue);
        System.out.println("📦 Cost: " + totalCost);
        System.out.println("🔥 Profit: " + profit);
    }

    public double calculateMenuCost(Product p) {

        IngredientService ingService = new IngredientService();
        double cost = 0;

        for (RecipeItem r : p.getRecipe()) {
            cost += ingService.calculateCost(r.getIngredientName(), r.getQty());
        }

        return cost;
    }

    public void profitPerMenu() 
    {

        ArrayList<JSONObject> list = loadReceipts();
        IngredientService ingService = new IngredientService();
        MenuService menuService = new MenuService();

        java.util.HashMap<String, Double> revenueMap = new java.util.HashMap<>();
        java.util.HashMap<String, Double> costMap = new java.util.HashMap<>();
        java.util.HashMap<String, Integer> qtyMap = new java.util.HashMap<>();

        for (JSONObject obj : list) {

            JSONArray items = (JSONArray) obj.get("items");

            for (Object i : items) {

                JSONObject item = (JSONObject) i;

                String name = (String) item.get("name");
                int qty = ((Number) item.get("quantity")).intValue();
                double price = ((Number) item.get("price")).doubleValue();

                revenueMap.put(name, revenueMap.getOrDefault(name, 0.0) + price);
                qtyMap.put(name, qtyMap.getOrDefault(name, 0) + qty);

                Product p = null;

                for (int x = 0; x < 100; x++) {
                    try {
                        Product temp = menuService.getProduct(x);
                        if (temp.getName().equalsIgnoreCase(name)) {
                            p = temp;
                            break;
                        }
                    } catch (Exception e) {
                        break;
                    }
                }

                double cost = 0;

                if (p != null) {
                    for (RecipeItem r : p.getRecipe()) {
                        int use = r.getQty() * qty;
                        cost += ingService.calculateCost(r.getIngredientName(), use);
                    }
                }

                costMap.put(name, costMap.getOrDefault(name, 0.0) + cost);
            }
        }

        System.out.println("===== PROFIT PER MENU =====");

        for (String name : revenueMap.keySet()) {

            double revenue = revenueMap.get(name);
            double cost = costMap.getOrDefault(name, 0.0);
            double profit = revenue - cost;
            int qty = qtyMap.get(name);

            System.out.println("🧋 " + name);
            System.out.println("   Sold: " + qty);
            System.out.println("   Revenue: " + revenue);
            System.out.println("   Cost: " + cost);
            System.out.println("   Profit: " + profit);
            System.out.println("------------------------");
        }
    }


}