import java.io.FileReader;
import java.io.FileWriter;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReceiptService {

    private final String FILE = "data/receipts.json";

    // 🆔 สร้าง customer id auto
    public String generateCustomerId() {
        try {
            JSONParser parser = new JSONParser();
            JSONArray arr = (JSONArray) parser.parse(new FileReader(FILE));

            int nextId = arr.size() + 1;
            return String.format("CUST%03d", nextId);

        } catch (Exception e) {
            return "CUST001";
        }
    }

    // 💾 save receipt
    @SuppressWarnings("unchecked")
    public void saveReceipt(Receipt r) {
        try {
            JSONParser parser = new JSONParser();
            JSONArray arr;

            try {
                arr = (JSONArray) parser.parse(new FileReader(FILE));
            } catch (Exception e) {
                arr = new JSONArray();
            }

            JSONObject obj = new JSONObject();

            obj.put("customerId", r.getCustomerId());
            obj.put("date", r.getDate());
            obj.put("total", r.getTotal());
            obj.put("vat", r.getVat());
            obj.put("netTotal", r.getNetTotal());

            JSONArray itemsArray = new JSONArray();

            for (OrderItem item : r.getItems()) {

                JSONObject itemObj = new JSONObject();
                Drink d = item.getDrink();

                itemObj.put("name", d.getName());
                itemObj.put("size", d.getSize());
                itemObj.put("sweetness", d.getSweetness());
                itemObj.put("ice", d.getIce());
                itemObj.put("quantity", item.getQuantity());
                itemObj.put("price", item.getTotal());

                JSONArray toppingArray = new JSONArray();
                for (Topping t : d.getToppings()) {
                    toppingArray.add(t.getName());
                }

                itemObj.put("toppings", toppingArray);
                itemsArray.add(itemObj);
            }

            obj.put("items", itemsArray);
            arr.add(obj);

            FileWriter file = new FileWriter(FILE);
            file.write(arr.toJSONString());
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}