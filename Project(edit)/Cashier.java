import java.util.Scanner;

public class Cashier extends Employee {

    protected IngredientService ingService = new IngredientService();

    public Cashier(String empId, String name, String phone) {
        super(empId, name, phone);
    }

    private int inputInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();

                if (value > 0) {
                    return value;
                } else {
                    System.out.println("");
                    System.out.println("Value must be greater than 0");
                }

            } else {
                System.out.println("");
                System.out.println("Please enter numbers only");
                sc.nextLine();
            }
        }
    }

    // input double ปลอดภัย
    private double inputDouble(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);

            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                sc.nextLine();

                if (value > 0) {
                    return value;
                } else {
                    System.out.println("");
                    System.out.println("Value must be greater than 0");
                }

            } else {
                System.out.println("");
                System.out.println("Please enter numbers only");
                sc.nextLine();
            }
        }
    }

    public void menu() {

        Scanner sc = new Scanner(System.in);

        MenuService menuService = new MenuService();
        ToppingService toppingService = new ToppingService();
        ReceiptService receiptService = new ReceiptService();

        while (true) {

            Order order = new Order();

            while (true) {

                System.out.println("===== CASHIER =====");
                System.out.println("1. Add Drink");
                System.out.println("2. Remove Drink");
                System.out.println("3. Checkout");
                System.out.println("4. Exit Program");

                int choice = inputInt(sc, "Select : ");
                System.out.println("");

                if (choice == 1) {

                    createDrink(sc, menuService, toppingService, order);

                } else if (choice == 2) {

                    if (order.getItems().isEmpty()) {
                        System.out.println("No items in order");
                        continue;
                    }

                    order.showItems();
                    int idx = inputInt(sc, "Select item to remove: ") - 1;

                    if (idx >= 0 && idx < order.getItems().size()) {
                        order.removeItem(idx);
                        System.out.println("Item removed");
                    } else {
                        System.out.println("Invalid index");
                    }

                } else if (choice == 3) {

                    if (order.getItems().isEmpty()) {
                        System.out.println("No items in order");
                        continue;
                    }

                    order.printOrder();

                    String customerId = receiptService.generateCustomerId();

                    Receipt temp = new Receipt(
                        order.getItems(),
                        order.getTotal(),
                        0,
                        0,
                        customerId
                    );

                    Payment payment = new Payment(temp.getNetTotal());

                    while (true) {

                        double money = inputDouble(sc, "Enter money: ");

                        if (payment.processPayment(money)) {
                            System.out.println("Change: " + payment.getChange());
                            break;
                        } else {
                            System.out.println("Insufficient amount");
                        }
                    }

                    Receipt receipt = new Receipt(
                        order.getItems(),
                        order.getTotal(),
                        payment.getReceived(),
                        payment.getChange(),
                        customerId
                    );

                    receiptService.saveReceipt(receipt);
                    receipt.printReceipt();

                    System.out.println("\nDone\n");
                    break;

                } else if (choice == 4) {
                    return;
                }
            }
        }
    }

    public void createDrink(Scanner sc, MenuService menuService,
                           ToppingService toppingService, Order order) {

        menuService.showMenu();
        int choice = inputInt(sc, "Select menu : ") - 1;
        Product p = menuService.getProduct(choice);
        Drink d = new Drink(p.getId(), p.getName(), p.getPrice());

        System.out.println("\n=> Menu " + p.getName() + "\n");

        // Size
        String size = "";
        while (true) {
            System.out.println("--- Size ---");
            System.out.println("1. M");
            System.out.println("2. L");
            System.out.println("3. XL");

            int s = inputInt(sc, "Select Size : ");

            if (s == 1) size = "M";
            else if (s == 2) size = "L";
            else if (s == 3) size = "XL";
            else {
                System.out.println("Invalid size");
                continue;
            }
            break;
        }

        System.out.println("");
        System.out.println("Size : " + size);
        d.setSize(size);

        // Sweet
        String sweet = "";
        while (true) {
            System.out.println("");
            System.out.println("--- Sweetness ---");
            System.out.println("1. 0%");
            System.out.println("2. 25%");
            System.out.println("3. 50%");
            System.out.println("4. 100%");

            int s = inputInt(sc, "Select Sweetness : ");

            if (s == 1) sweet = "0%";
            else if (s == 2) sweet = "25%";
            else if (s == 3) sweet = "50%";
            else if (s == 4) sweet = "100%";
            else {
                System.out.println("Invalid option");
                continue;
            }
            break;
        }

        System.out.println("");
        System.out.println("Sweetness : " + sweet);
        d.setSweetness(sweet);

        // Ice
        String ice = "";
        while (true) {
            System.out.println("");
            System.out.println("--- Ice ---");
            System.out.println("1. Normal");
            System.out.println("2. Ice separate");
            System.out.println("3. Less Ice");
            System.out.println("4. No Ice");

            int i = inputInt(sc, "Select Ice : ");

            if (i == 1) ice = "Normal";
            else if (i == 2) ice = "Ice separate";
            else if (i == 3) ice = "Less Ice";
            else if (i == 4) ice = "No Ice";
            else {
                System.out.println("Invalid option");
                continue;
            }
            break;
        }

        System.out.println("");
        System.out.println("Ice : " + ice);
        d.setIce(ice);

        System.out.println("");
        int qty = inputInt(sc, "Quantity : ");
        System.out.println("");

        // check ingredient
        for (RecipeItem r : p.getRecipe()) {
            int use = r.getQty() * qty;

            if (!ingService.checkIngredient(r.getIngredientName(), use)) {
                System.out.println("Not enough: " + r.getIngredientName());
                return;
            }
        }

        // use ingredient
        for (RecipeItem r : p.getRecipe()) {
            int use = r.getQty() * qty;
            ingService.useIngredientByName(r.getIngredientName(), use);
        }

        // topping
        while (true) {
            System.out.println("\n--- Topping ---");
            System.out.println("1. Add Topping");
            System.out.println("2. Remove Topping");
            System.out.println("3. Done");

            int t = inputInt(sc, "Select : ");

            if (t == 1) {

                toppingService.showToppings();
                int idx = inputInt(sc, "Select Topping : ") - 1;

                if (toppingService.useTopping(idx)) {
                    Topping tObj = toppingService.get(idx);
                    d.addTopping(tObj);
                    System.out.println("");
                    System.out.println(" + Topping: " + tObj.getName() + " (" + tObj.getPrice() + " Baht)");
                }

            } else if (t == 2) {

                if (d.getToppings().isEmpty()) {
                    System.out.println("No toppings to remove");
                    continue;
                }

                d.showToppings();
                int idx = inputInt(sc, "Select Remove : ") - 1;

                if (idx >= 0 && idx < d.getToppings().size()) {
                    Topping removed = d.getToppings().get(idx);
                    toppingService.returnToppingByObject(removed);
                    d.removeTopping(idx);
                } else {
                    System.out.println("Invalid index");
                }

            } else break;
        }

        order.addItem(new OrderItem(d, qty));
    }
}