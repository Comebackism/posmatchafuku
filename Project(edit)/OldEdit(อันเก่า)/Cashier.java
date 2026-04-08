import java.util.Scanner;

public class Cashier extends Employee {

    // 🔥 ใช้ตัวเดียวทั้ง class
    private IngredientService ingService = new IngredientService();

    public Cashier(String empId, String name, String phone) {
        super(empId, name, phone);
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

                
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    createDrink(sc, menuService, toppingService, order);

                } else if (choice == 2) {
                    order.showItems();
                    System.out.print("Select item to remove: ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();

                    order.removeItem(idx);
                    System.out.println("❌ ลบเมนูแล้ว");

                } else if (choice == 3) {

                    if (order.getItems().isEmpty()) {
                        System.out.println("❌ No items to checkout");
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
                        System.out.print("Enter money received: ");
                        double money = sc.nextDouble();
                        sc.nextLine();

                        if (payment.processPayment(money)) {
                            System.out.println("💰 Change: " + payment.getChange() + " บาท");
                            break;
                        } else {
                            System.out.println("❌ เงินไม่พอ กรุณาใส่ใหม่");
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

                    System.out.println("\n✅ Order Complete! Next customer...\n");

                    break;

                } else if (choice == 4) {
                    System.out.println("👋 Exit system");
                    return;
                }
            }
        }
    }

    public void createDrink(Scanner sc, MenuService menuService, ToppingService toppingService, Order order) {

        menuService.showMenu();
        System.out.print("Select menu: ");
        int choice = sc.nextInt() - 1;

        Product p = menuService.getProduct(choice);
        Drink d = new Drink(p.id, p.name, p.price);

        sc.nextLine();

        System.out.print("Size (M/L): ");
        d.setSize(sc.nextLine());

        System.out.print("Sweetness (0/50/100): ");
        d.setSweetness(sc.nextLine());

        System.out.print("Ice (0/50/100): ");
        d.setIce(sc.nextLine());

        // รับจำนวนแก้วก่อน
        System.out.print("Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        // ตรวจ stock ก่อน
        for (RecipeItem r : p.getRecipe()) {

            int totalUse = r.getQty() * qty;

            if (!ingService.checkIngredient(r.getIngredientName(), totalUse)) {
                System.out.println("❌ วัตถุดิบไม่พอ: " + r.getIngredientName());
                return; //หยุดเลย ไม่สร้าง order
            }
        }

        // // 🔥 คำนวณ cost ต่อ order
        // double totalCost = 0;

        // for (RecipeItem r : p.getRecipe()) {
        //     int totalUse = r.getQty() * qty;
        //     totalCost += ingService.calculateCost(r.getIngredientName(), totalUse);
        // }

        // System.out.println("📦 Cost (วัตถุดิบ): " + totalCost + " บาท");

        // 🔥 หัก stock ตาม recipe × จำนวนแก้ว
        for (RecipeItem r : p.getRecipe()) {
            int totalUse = r.getQty() * qty;
            ingService.useIngredientByName(r.getIngredientName(), totalUse);
        }

        // 🧋 topping menu
        while (true) {
            System.out.println("1. Add Topping");
            System.out.println("2. Remove Topping");
            System.out.println("3. Done");

            int tChoice = sc.nextInt();
            sc.nextLine();

            if (tChoice == 1) {
                toppingService.showToppings();
                System.out.print("Select topping: ");
                int topIndex = sc.nextInt() - 1;
                sc.nextLine();

                if (toppingService.useTopping(topIndex)) {
                    d.addTopping(toppingService.get(topIndex));
                }

            } else if (tChoice == 2) {
                d.showToppings();
                System.out.print("Select topping to remove: ");
                int removeIndex = sc.nextInt() - 1;
                sc.nextLine();

                if (removeIndex >= 0 && removeIndex < d.getToppings().size()) {

                    Topping removed = d.getToppings().get(removeIndex);

                    toppingService.returnToppingByObject(removed);
                    d.removeTopping(removeIndex);
                }

            } else {
                break;
            }
        }

        order.addItem(new OrderItem(d, qty));
    }
}