import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ToppingService {

    private ArrayList<Topping> toppings = new ArrayList<>();
    private final String FILE = "data/topping.json";

    public ToppingService() {
        load();
    }

    @SuppressWarnings("unchecked")
    public void load() {
        try {
            JSONParser parser = new JSONParser();
            JSONArray arr = (JSONArray) parser.parse(new FileReader(FILE));

            toppings.clear();

            for (Object o : arr) {
                JSONObject obj = (JSONObject) o;

                String name = (String) obj.get("name");
                Number priceNum = (Number) obj.get("price");
                double price = priceNum.doubleValue();

                Number stockNum = (Number) obj.get("stock");
                int stock = stockNum.intValue();

                toppings.add(new Topping(name, price, stock));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    public void save() {
        try {
            JSONArray arr = new JSONArray();

            for (Topping t : toppings) {
                JSONObject obj = new JSONObject();
                obj.put("name", t.getName());
                obj.put("price", t.getPrice());
                obj.put("stock", t.getStock());
                arr.add(obj);
            }

            FileWriter file = new FileWriter(FILE);
            file.write(arr.toJSONString());
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showToppings() {
        System.out.println("");
        System.out.println("===== TOPPING =====");
        for (int i = 0; i < toppings.size(); i++) {
            System.out.println((i + 1) + ". " + toppings.get(i));
        }
    }

    public Topping get(int index) {
        return toppings.get(index);
    }

    public void addStock(int index, int qty) {
        toppings.get(index).addStock(qty);
        save();
    }

    public boolean useTopping(int index) {
        Topping t = toppings.get(index);

        if (t.getStock() > 0) {
            t.reduceStock(1);
            save();
            return true;
        } else {
            System.out.println("Topping หมด");
            return false;
        }
    }

    public void returnTopping(int index) {
        toppings.get(index).addStock(1);
        save();
    }
    public void returnToppingByObject(Topping topping) {
        for (Topping t : toppings) {
            if (t.getName().equals(topping.getName())) {
                t.addStock(1);
                save();
                return;
            }
        }
    }
}