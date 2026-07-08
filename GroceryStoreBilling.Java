import java.util.Scanner;

public class GroceryStoreBilling {

static Scanner sc = new Scanner(System.in);

static String[] itemNames = {
        "Rice",
        "Sugar",
        "Oil",
        "Milk",
        "Bread",
        "Eggs",
        "Soap",
        "Shampoo",
        "Tea Powder",
        "Coffee"
};

static double[] prices = {
        60,
        45,
        150,
        30,
        40,
        7,
        35,
        120,
        180,
        220
};

static int[] quantity = new int[10];

static String username = "admin";
static String password = "1234";

public static void main(String[] args) {

    System.out.println("====================================");
    System.out.println("   GROCERY STORE BILLING SYSTEM");
    System.out.println("====================================");

    login();

    int choice;

    do {
        System.out.println("\n--------- MAIN MENU ---------");
        System.out.println("1. Display Grocery Items");
        System.out.println("2. Add Item to Cart");
        System.out.println("3. View Cart");
        System.out.println("4. Generate Bill");
        System.out.println("5. Clear Cart");
        System.out.println("6. Store Information");
        System.out.println("7. Exit");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                displayItems();
                break;

            case 2:
                addItem();
                break;

            case 3:
                viewCart();
                break;

            case 4:
                generateBill();
                break;

            case 5:
                clearCart();
                break;

            case 6:
                storeInfo();
                break;

            case 7:
                System.out.println("Thank you for visiting!");
                break;

            default:
                System.out.println("Invalid choice! Please enter a number from 1 to 7.");
        }

    } while (choice != 7);

    sc.close();
}

static void login() {

    String user;
    String pass;

    while (true) {
        System.out.print("Enter Username: ");
        user = sc.next();

        System.out.print("Enter Password: ");
        pass = sc.next();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("\nLogin Successful!");
            break;
        } else {
            System.out.println("Invalid Username or Password. Try again.\n");
        }
    }
}

static void displayItems() {

    System.out.println("\n----------- ITEM LIST -----------");
    System.out.printf("%-5s %-20s %-10s%n", "No", "Item", "Price");

    for (int i = 0; i < itemNames.length; i++) {
        System.out.printf("%-5d %-20s Rs. %.2f%n",
                (i + 1),
                itemNames[i],
                prices[i]);
    }
}

static void addItem() {

    displayItems();

    while (true) {
        System.out.print("\nEnter Item Number (1-10): ");
        int item = sc.nextInt();

        if (item < 1 || item > itemNames.length) {
            System.out.println("Invalid Item Number!");
            continue;
        }

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        if (qty <= 0) {
            System.out.println("Quantity must be greater than 0.");
            continue;
        }

        quantity[item - 1] += qty;

        System.out.println(qty + " " + itemNames[item - 1] + "(s) added to cart.");

        System.out.print("Do you want to add another item? (Y/N): ");
        char ch = sc.next().charAt(0);

        if (ch == 'N' || ch == 'n') {
            break;
        }
    }
}

static void viewCart() {

    System.out.println("\n============= YOUR CART =============");
    System.out.printf("%-20s %-10s %-10s %-10s%n",
            "Item", "Qty", "Price", "Total");

    double cartTotal = 0;
    boolean empty = true;

    for (int i = 0; i < itemNames.length; i++) {
        if (quantity[i] > 0) {

            double amount = quantity[i] * prices[i];

            System.out.printf("%-20s %-10d %-10.2f %-10.2f%n",
                    itemNames[i],
                    quantity[i],
                    prices[i],
                    amount);

            cartTotal += amount;
            empty = false;
        }
    }

    if (empty) {
        System.out.println("Your cart is empty.");
    } else {
        System.out.println("-------------------------------------------");
        System.out.printf("Current Total: Rs. %.2f%n", cartTotal);
    }
}

static void generateBill() {

    double subtotal = 0;
    boolean empty = true;

    System.out.println("\n====================================");
    System.out.println("          GROCERY STORE BILL");
    System.out.println("====================================");
    System.out.printf("%-20s %-8s %-10s %-10s%n",
            "Item", "Qty", "Price", "Total");
    System.out.println("------------------------------------");

    for (int i = 0; i < itemNames.length; i++) {
        if (quantity[i] > 0) {

            double itemTotal = quantity[i] * prices[i];

            System.out.printf("%-20s %-8d %-10.2f %-10.2f%n",
                    itemNames[i],
                    quantity[i],
                    prices[i],
                    itemTotal);

            subtotal += itemTotal;
            empty = false;
        }
    }

    if (empty) {
        System.out.println("Your cart is empty. Add items before generating the bill.");
        return;
    }

    double discount = 0;

    if (subtotal >= 1000) {
        discount = subtotal * 0.10;
    }

    double finalAmount = subtotal - discount;

    System.out.println("------------------------------------");
    System.out.printf("Subtotal:       Rs. %.2f%n", subtotal);
    System.out.printf("Discount:       Rs. %.2f%n", discount);
    System.out.printf("Final Amount:   Rs. %.2f%n", finalAmount);
    System.out.println("====================================");
    System.out.println("       THANK YOU! VISIT AGAIN");
    System.out.println("====================================");
}

static void clearCart() {

    for (int i = 0; i < quantity.length; i++) {
        quantity[i] = 0;
    }

    System.out.println("\nCart has been cleared successfully!");
}

static void storeInfo() {

    System.out.println("\n====================================");
    System.out.println("        ABC GROCERY STORE");
    System.out.println("      Welcome to Our Store");
    System.out.println(" Address: Main Road, Your City");
    System.out.println(" Contact: 9876543210");
    System.out.println("====================================");
}

}
