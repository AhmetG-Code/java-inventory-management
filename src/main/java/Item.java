public class Item {
    private String name;
    private int id;
    private int quantity;

    public Item(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void displayItem() {
        // FIX: Added the missing semicolon at the end of this line
        System.out.println("ID " + id + " | Name: " + name + " | Qty: " + quantity);
    }
}