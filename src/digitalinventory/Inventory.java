
package digitalinventory;


class Inventory {
    private Item[] items;
    private String[] categories;
    private int itemCount;
    private int categoryCount;

    public Inventory(int capacity) {
        items = new Item[capacity];
        categories = new String[capacity];
        itemCount = 0;
        categoryCount = 0;
    }

    public boolean addCategory(String category) {
        if (categoryCount >= categories.length) {
            return false; // Categories array is full
        }
        for (int i = 0; i < categoryCount; i++) {
            if (categories[i].equalsIgnoreCase(category)) {
                return true; // Category already exists
            }
        }
        categories[categoryCount++] = category;
        return true;
    }

    public String[] getCategories() {
        String[] existingCategories = new String[categoryCount + 1];
        System.arraycopy(categories, 0, existingCategories, 0, categoryCount);
        existingCategories[categoryCount] = "Create New Category"; // Add option for creating a new category
        return existingCategories;
    }

    public boolean addItem(String name, int quantity, String category, String expirationDate) {
        if (itemCount >= items.length) {
            return false; // Inventory is full
        }
        items[itemCount++] = new Item(name, quantity, category, expirationDate);
        return true;
    }

    public String viewItems() {
        if (itemCount == 0) {
            return "The inventory is empty.";
        }

        StringBuilder inventoryList = new StringBuilder("=== Inventory Items ===\n");
        for (int i = 0; i < itemCount; i++) {
            inventoryList.append(String.format("%d. %s - Quantity: %d (Category: %s, Expiration Date: %s)%n",
                    i + 1, items[i].getName(), items[i].getQuantity(), items[i].getCategory(), items[i].getExpirationDate()));
        }
        return inventoryList.toString();
    }

    public boolean updateItem(String name, int newQuantity) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getName().equalsIgnoreCase(name)) {
                items[i].setQuantity(newQuantity);
                return true; // Item found and updated
            }
        }
        return false; // Item not found
    }

    public boolean removeItem(String name) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getName().equalsIgnoreCase(name)) {
                // Shift items to fill the gap
                for (int j = i; j < itemCount - 1; j++) {
                    items[j] = items[j + 1];
                }
                items[--itemCount] = null; // Clear the last item
                return true; // Item removed
            }
        }
        return false; // Item not found
    }
}