import java.util.ArrayList;

public class Inventory {
    private ArrayList<Item> items;

   
    public Inventory() {
        items = new ArrayList<>();
    }

   
    public void addItem(Item item) {
        items.add(item);
        System.out.println("Item added successfully!");
    }

   
    public void removeItem(String itemId) {
        for (Item item : items) {
            if (item.getItemId().equals(itemId)) {
                items.remove(item);
                System.out.println("Item removed!");
                return;
            }
        }
        System.out.println("Item not found!");
    }

 
    public void updateQuantity(String itemId, int quantity) {
        for (Item item : items) {
            if (item.getItemId().equals(itemId)) {
                item.setQuantity(quantity);
                System.out.println("Quantity updated!");
                return;
            }
        }
        System.out.println("Item not found!");
    }

    
    public void searchById(String itemId) {
        for (Item item : items) {
            if (item.getItemId().equals(itemId)) {
                System.out.println(item);
                return;
            }
        }
        System.out.println("Item not found!");
    }

    // Search by name
    public void searchByName(String name) {
        for (Item item : items) {
            if (item.getItemName().equalsIgnoreCase(name)) {
                System.out.println(item);
                return;
            }
        }
        System.out.println("Item not found!");
    }

    
    public void displayAll() {
        if (items.isEmpty()) {
            System.out.println("Inventory is empty!");
        } else {
            for (Item item : items) {
                System.out.println(item);
            }
        }
	}
}