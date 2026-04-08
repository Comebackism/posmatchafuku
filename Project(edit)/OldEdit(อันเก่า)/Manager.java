import java.util.Scanner;

public class Manager extends Employee {

    public Manager(String empId, String name, String phone) {
        super(empId, name, phone);
    }

    public void menu() {

        Scanner sc = new Scanner(System.in);
        ReportService reportService = new ReportService();

        while (true) 
        {

            System.out.println("===== MANAGER =====");
            System.out.println("1. View All Receipts");
            System.out.println("2. Total Sales");
            System.out.println("3. Today Sales");
            System.out.println("4. Top Selling Menu");
            System.out.println("5. Top Topping");
            System.out.println("6. Monthly Sales");
            System.out.println("7. Yearly Sales");
            System.out.println("8. Summary Profit");
            System.out.println("9. Profit Per Menu");
            System.out.println("10. Manage Ingredient");
            System.out.println("11. Menu Cost");
            System.out.println("12. Manage Menu");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                reportService.showAll();

            } else if (choice == 2) {
                reportService.totalSales();

            } else if (choice == 3) {
                reportService.todaySales();

            } else if (choice == 4) {
                reportService.topSellingMenu();

            } else if (choice == 5) {
                reportService.topTopping();

            } else if (choice == 6) {
                reportService.monthlySales();

            } else if (choice == 7) {
                reportService.yearlySales();

            } else if (choice == 8) {
                reportService.summaryProfit();

            } else if (choice == 9) {
                reportService.profitPerMenu();

            } else if (choice == 10) {

                IngredientService ing = new IngredientService();

                while (true) {

                    System.out.println("===== INGREDIENT =====");
                    System.out.println("1. Add Ingredient");
                    System.out.println("2. View Stock");
                    System.out.println("3. Add Stock");
                    System.out.println("4. Use Stock");
                    System.out.println("5. Update Cost");
                    System.out.println("6. Delete Ingredient");
                    System.out.println("7. Back");

                    int c = sc.nextInt();
                    sc.nextLine();

                    if (c == 1) {
                        ing.addIngredient(sc);

                    } else if (c == 2) {
                        ing.showAll();

                    } else if (c == 3) {
                        ing.addStock(sc);

                    } else if (c == 4) {
                        ing.useStock(sc);

                    } else if (c == 5) {
                        ing.updateCost(sc);

                    } else if (c == 6) {
                        ing.deleteIngredient(sc);

                    } else if (c == 7) {
                        break;
                    }
                }

            } else if (choice == 11) {

                MenuService menuService = new MenuService();

                menuService.showMenu();
                System.out.print("Select menu: ");
                int m = sc.nextInt() - 1;
                sc.nextLine();

                Product p = menuService.getProduct(m);

                double cost = reportService.calculateMenuCost(p);

                System.out.println("📦 Cost of " + p.getName() + ": " + cost + " บาท");

            } else if (choice == 0) {
                System.out.println("👋 Exit Manager");
                break;
            } else if (choice == 12) {

                MenuService ms = new MenuService();

                while (true) {

                    System.out.println("===== MENU MANAGEMENT =====");
                    System.out.println("1. Add Menu");
                    System.out.println("2. Update Price");
                    System.out.println("3. Delete Menu");
                    System.out.println("4. Back");

                    int m = sc.nextInt();
                    sc.nextLine();

                    if (m == 1) {
                        ms.addMenu(sc);
                    } else if (m == 2) {
                        ms.updateMenu(sc);
                    } else if (m == 3) {
                        ms.deleteMenu(sc);
                    } else {
                        break;
                    }
                }
            }


        }
    }
}