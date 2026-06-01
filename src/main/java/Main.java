import java.util.Scanner;

// FIX 1: Class name must be capitalized to match the standard (Main, not main)
public class Main {

    // FIX 2: String must be capitalized (String[] args, not string[] args)
    public static void main(String[] args) {
        Inventory myInventory = new Inventory();
        Scanner scanner = new Scanner(System.in);
        int itemCounter = 1;
        boolean running = true;

        while (running) {
            System.out.println("\n1. Add Item | 2. View Inventory | 3. Update Quantity | 4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter item name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter quantity: ");
                    int qty = scanner.nextInt();

                    Item newItem = new Item(itemCounter++, name, qty);
                    myInventory.addItem(newItem);
                    break;
                case 2:
                    myInventory.viewInventory();
                    break;
                case 3:
                    System.out.print("Enter Item ID to update: ");
                    int id = scanner.nextInt();
                    System.out.print("Enter new quantity: ");
                    int newQty = scanner.nextInt();

                    myInventory.updateQuantity(id, newQty);
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    } // Closes main method
} // Closes Main class

// FIX 3: Removed the 4 extra trailing closing brackets that were down here!