
package digitalinventory;


class Item {
    private String name;
    private int quantity;
    private String category;
    private String expirationDate;
    

    public Item(String name, int quantity, String category, String expirationDate) {
        this.name = name;
        this.quantity = quantity;
        this.category = category;
        this.expirationDate = expirationDate;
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

    public String getCategory() {
        return category;
    }
    public String getExpirationDate() {
        return expirationDate; 
    }

    
}
