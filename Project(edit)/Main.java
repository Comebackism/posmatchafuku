import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        // โหลดก่อนเลย (ยังไม่ login)
        IngredientService ingService = new IngredientService();
        boolean loaded = ingService.load();
        

        if (!loaded) {
            System.exit(1);
        }

        //  ถ้าโหลดผ่าน ค่อย login
        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginService();

        while (true) {
            System.out.println("");
            System.out.println("===== Fuku Matcha =====");
            System.out.println("");

            System.out.println("         Login");

            System.out.print("Enter Username : ");
            String id = sc.nextLine();

            System.out.print("Enter Password : ");
            String pass = sc.nextLine();

            System.out.println("");

            Employee emp = loginService.login(id, pass);

            if (emp == null) {
                System.out.println("Login Failed\n");
            } else {
                System.out.println("Welcome " + emp.getName());
                System.out.println("");

                if (emp instanceof Cashier) {
                    ((Cashier) emp).menu();
                } else {
                    ((Manager) emp).menu();
                }
                break;
            }
        }
    }
}