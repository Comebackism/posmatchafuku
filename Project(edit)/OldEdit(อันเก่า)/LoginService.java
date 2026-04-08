import java.io.FileReader;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class LoginService {

    private JSONArray users;

    public LoginService() {
        loadUsers();
    }

    private void loadUsers() {
        try {
            JSONParser parser = new JSONParser();
            Object obj = parser.parse(new FileReader("data/users.json"));
            users = (JSONArray) obj;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Employee login(String empId, String password) {

        for (Object o : users) {
            JSONObject u = (JSONObject) o;

            String id = (String) u.get("empId");
            String pass = (String) u.get("password");

            if (id.equals(empId) && pass.equals(password)) {

                String role = (String) u.get("role");
                String name = (String) u.get("name");
                String phone = (String) u.get("phone");

                if (role.equalsIgnoreCase("cashier")) {
                    return new Cashier(id, name, phone);
                } else {
                    return new Manager(id, name, phone);
                }
            }
        }

        return null;
    }
}