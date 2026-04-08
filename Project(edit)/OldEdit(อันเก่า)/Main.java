import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LoginService loginService = new LoginService();

        while (true) {
            System.out.println("===== FUKU MATCHA SYSTEM =====");
            System.out.print("Enter Employee ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            Employee emp = loginService.login(id, pass);

            if (emp == null) {
                System.out.println("❌ Login Failed\n");
            } else {
                System.out.println("Welcome " + emp.getName());

                // polymorphism
                if (emp instanceof Cashier) {
                    ((Cashier) emp).menu();
                } else if (emp instanceof Manager) {
                    ((Manager) emp).menu();
                }
                break;
            }
        }
    }
}