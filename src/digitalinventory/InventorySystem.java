package digitalinventory;

import javax.swing.JOptionPane;

public class InventorySystem {

    public static void main(String[] args) {
        Inventory inventory = new Inventory(100); // Inventory capacity of 100 items
        int choice;

        do {
            String menu = """
                          === TALA-KALAKAL Inventory System Menu ===
                          1. Add Item
                          2. View Items
                          3. Update Item Quantity
                          4. Remove Item
                          5. Exit
                          Enter your choice:""";
            String input = JOptionPane.showInputDialog(menu);

            if (input == null) break; // Exit if user cancels
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    String name = JOptionPane.showInputDialog("Enter item name:");
                    if (name == null) continue;

                    String quantityInput = JOptionPane.showInputDialog("Enter item quantity:");
                    if (quantityInput == null) continue;

                    int quantity;
                    try {
                        quantity = Integer.parseInt(quantityInput);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Invalid quantity! Please enter a valid number.");
                        continue;
                    }

                    String[] categories = inventory.getCategories();
                    String category = (String) JOptionPane.showInputDialog(
                            null,
                            "Select a category or create a new one:",
                            "Category Selection",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            categories,
                            categories[0]
                    );

                    if (category == null) continue;

                    if (category.equals("Create New Category")) {
                        category = JOptionPane.showInputDialog("Enter the new category name:");
                        if (category == null || category.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No category created. Item not added.");
                            continue;
                        }
                        inventory.addCategory(category);
                    }
                    String expirationDate = JOptionPane.showInputDialog("Enter expiration date (e.g., YYYY-MM-DD):");
                    if (inventory.addItem(name, quantity, category, expirationDate)) {
                        JOptionPane.showMessageDialog(null, "Item added successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Inventory is full. Cannot add more items.");
                    }
                }
                case 2 -> {
                    String items = inventory.viewItems();
                    JOptionPane.showMessageDialog(null, items);
                }
                case 3 -> {
                    String name = JOptionPane.showInputDialog("Enter the name of the item to update:");
                    if (name == null) continue;

                    String quantityInput = JOptionPane.showInputDialog("Enter the new quantity:");
                    if (quantityInput == null) continue;

                    try {
                        int newQuantity = Integer.parseInt(quantityInput);
                        if (inventory.updateItem(name, newQuantity)) {
                            JOptionPane.showMessageDialog(null, "Item quantity updated successfully!");
                        } else {
                            JOptionPane.showMessageDialog(null, "Item not found in the inventory.");
                        }
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Invalid quantity! Please enter a valid number.");
                    }
                }
                case 4 -> {
                    String name = JOptionPane.showInputDialog("Enter the name of the item to remove:");
                    if (name == null) continue;

                    if (inventory.removeItem(name)) {
                        JOptionPane.showMessageDialog(null, "Item removed successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Item not found in the inventory.");
                    }
                }
                case 5 -> {
                    JOptionPane.showMessageDialog(null, "Exiting the program. Goodbye!");
                    System.exit(0);
                }
                default -> JOptionPane.showMessageDialog(null, "Invalid choice. Please try again.");
            }
        } while (true);
    }
}
