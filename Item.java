/**
 * Purpose: Stores a name for an item and a quantity for that item.
 * @author: Andre Tenney, Trent Baldwin
 * @version: 2026.11.30
 */

public class Item {
    private String name;
    private int quantity;

    /**
     * Constructs a new Item.
     * @param name The name of the item.
     * @param quantity The amount of the item.
     */
    public Item(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    /**
     * Returns the name of this Item.
     * @return The name of this Item.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the amount of this kind of item something may have.
     * @return the amount of this item.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Reassigns the name of this Item.
     * @param name The new name for this Item.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Reassigns the amount of this item that something may have.
     * @param quantity The new amount of this Item.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**    (non-Javadoc)
     * Returns a String representation containing the details about this Item object.
     * This includes the name and quantity.
     * @return a String representation of this Item.
     */
    public String toString() {
        return "Item: " + name + ", Quantity: " + quantity;
    }
}
