import java.util.ArrayList; // FIX 1: Removed java.awt.* (not needed) and kept ArrayList

// FIX 2: Capitalized the class name to match standard convention (Inventory)
public class Inventory {

    // FIX 3: Capitalized Item (Item, not item) to match your Item class definition
    private ArrayList<Item> list;

    public Inventory() {
        // FIX 4: Capitalized List in ArrayList (ArrayList, not Arraylist)
        list = new ArrayList<>();
    }

    public void addItem(Item item) {
        list.add(item);
        // FIX 5: Added a missing closing parenthesis and semicolon ');'
        System.out.println(item.getName() + " added successfully.");
    }

    public void viewInventory() {
        if (list.isEmpty()) {
            System.out.println("Inventory is empty. ");
            return;
        }
        System.out.println("\n--- Current Inventory ---");
        for (Item item : list) {
            item.displayItem();
        }
    } // FIX 6: Added this missing closing bracket to close viewInventory() properly!

    public void updateQuantity(int id, int newQty) {
        for (Item item : list) {
            // FIX 7: Capitalized the 'I' in getId() to match your Item class method name
            if (item.getId() == id) {
                item.setQuantity(newQty);
                System.out.println("Quantity updated!");
                return;
            }
        }
        System.out.println("Item ID not found.");
    }
} // Closes the Inventory class