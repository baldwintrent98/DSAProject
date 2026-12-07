/**
 * Purpose: This is a supporting class to simulate information about a customer with a cart of items which is uniquely identified by their name.
 *
 * @version 12/1/2026
 * @author Trent Baldwin
 */
public class Customer
{
    private String name;
    private ListRA<Item> cart;
    private int time; // their duration of time spent in the store.

    /**
     * Constructs a new Customer object with an empty cart
     * @param name The name of the customer
     */
    public Customer(String name) {
        this.name = name;
        this.cart = new ListRA<Item>();
        this.time = 0;
    }

    /**
     * Acceses the name field.
     * @return The name of the customer.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Mutates the name field.
     * @param name The new name of the customer.
     */
    public void setName(String name)
    {
        this.name = name;
    }

    /**
     * Calls search( String key ) - to find a specific item in the customers cart.
     *
     * @param itemName - The item to get
     * @throws Exception if the specied item does not exist in the shoppers cart
     * @return Item result - Item object if found, throws exception otherwise
     * @author Trent Baldwin
     * @version 12/1/2026
     */
    public Item getItem(String itemName) throws Exception
    {
        Item result;
        int itemIndex = search(itemName);

        if (itemIndex >= 0)
        {
            result = cart.get(itemIndex);
        } else
        {
            // item was not found. the insertion position lies in itemIndex.
            throw new Exception("The item does not exist in this list.");
        }
        return result;

    }

    /**
     * Helper method to get the index of items in a cart
     *
     * @param key the string you want to find
     *
     * @return an int value | returns an encoded negative integer when no match is found.
     * This value includes the position to insert the key when decoded.
     * To decode: return value = n; (n*-1) -1;
     * When return value is positive it is simply the index of the matched key.
     * @author Trent Baldwin
     * @version 11/30/2026
     *
     */
    private int search(String key)
    {
        if (cart.size() == 0)
        {
            return -1;
        }

        int low = 0;
        int high = cart.size() - 1;
        int mid = (low + high)/2;
        String current = "";

        while( low < high )
        {   // get the item from the cart, then get the name of the item to compare.
            current = (String) cart.get(mid).getName();

            if ( current.compareTo(key) < 0 )
            {
                low = mid + 1;
            }
            else
            {
                high = mid;
            }
            mid = (low + high)/2;
        }
        // encode value
        if ( ( (String) cart.get(low).getName()).compareTo(key) == 0 )
        {
            return low;
        }

        if ( ( (String) cart.get(low).getName()).compareTo(key) < 0 )
        {
            return -(low + 2);
        }

        return -(low + 1);
    }

    /**
     * removes an item from the customers cart, or lowers the quantity of the item in their cart.
     * @param quantity the integer amount of that item to remove from the cart.
     * @param itemName the item intended to remove.
     * @return Returns the specified item by the user if the shopper has it. Otherwise an exception is thrown
     * @throws Exception if the item specified does not exist.
     * @author Trent Baldwin
     * @version 11/20/2026
     */
    public Item removeItem(int quantity, String itemName) throws Exception
    {
        Item result;

        int itemIndex = search(itemName);

        if (itemIndex >= 0)
        {
            Item item = cart.get(itemIndex);
            if (item.getQuantity() > quantity) // if we are removing only some, then lower the quantity. else remove it entirely
            {
                item.setQuantity( item.getQuantity() - quantity );
            } else {
                cart.remove(itemIndex);
            }
            result = item;
        } else
        {
            throw new Exception("The item " + itemName + " does not exist in this customers cart.");
        }
        return result;
    }

    /**
     * Removes the last item in the list of this shopper.
     * @throws Exception if there are no items in the cart
     * @author Andre Tenney
     */
    public void removeItem() throws Exception {
        if(cart.size() == 0) {
            throw new Exception("There are no items to remove!");
        }
        else {
            cart.remove(cart.size() - 1);
        }
    }

    /**
     * Removes all items from this customer's shopping cart.
     * @author Andre Tenney
     */
    public void emptyCart()
    {
        cart.removeAll();
    }

    /**
     * Puts an item into the customers cart, if it exists already, increases the quantity.
     * @param item - the item to be added
     * @author Trent Baldwin
     * @version 12/1/2026
     */
    public void addItem(Item item)
    {
        int insertIndex = search( item.getName() );

        if (insertIndex < 0)
        {   //item does not exist yet (no match found from search)
            insertIndex = (insertIndex * -1) - 1;

            cart.add(insertIndex, item);
        } else
        {   //item already exists.
            Item existingItem = cart.get(insertIndex);
            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
        }
    }

    /**
     * Increases the customers time spent in the Store.
     *
     * @author Trent Baldwin
     */
    public void incrementTime()
    {
        this.time += 1;
    }

    /**
     * Gets the summed quantity of all items in the customers cart.
     * @return int result - the amount of all items.
     * @author Trent Baldwin
     * @version 12/1/2026
     */
    public int getNumItemQuantites()
    {
        int result = 0;
        int size = cart.size();

        for (int i = 0; i < size; i++)
        {
            result += cart.get(i).getQuantity();
        }// this gets the total quantity of items in the cart.

        return result;
    }

    /**
     * Returns the number of items separatly added to a customer's cart.
     * @return the number of Item objects in a customer's cart.
     * @author Andre Tenney
     */
    public int getNumItems() {
        return cart.size();
    }

    /**
     * toString representation of the Customer.
     * @return String the string representation of the Customer.
     * @author Trent Baldwin
     */
    @Override
    public String toString()
    {
        return "Customer: " + name + " has a cart with " + cart.size() + " items, they have been here for " + time + " minutes.\n" + cart;
    }
}
