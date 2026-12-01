public class Customer
{
    private String name;
    private ListRA<Item> cart;

    public Customer(String name){
        this.name = name;
        this.cart = new ListRA<Item>();
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Item getItem(String itemName) throws Exception
    {   
        Item result;
        int itemIndex = search(itemName);
        
        if (itemIndex >= 0)
        {
            result = cart.get(itemIndex);
        }else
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
        {// get the item from the cart, then get the name of the item to compare.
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
     * removeItem
     * @param quantity the integer amount of that item to remove from the cart.
     * @param itemName the item intended to remove.
     *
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
            }else{
                cart.remove(itemIndex);
            }
            result = item;
        } else
        {
            throw new Exception("The item " + itemName + " does not exist in this customers cart.");
        }
        return result;
    }

    public void addItem(Item item)
    {
        int insertIndex = search( item.getName() );
        
        if (insertIndex < 0) 
        {//item does not exist yet (no match found from search)
            insertIndex = (insertIndex * -1) - 1;

            cart.add(insertIndex, item);
        } else 
        {//item already exists.
            Item existingItem = cart.get(insertIndex);
            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
        }
       
    }
    
    public int getNumItems()
    {
        int result = 0;
        int size = cart.size();
        
        for (int i = 0; i < size; i++)
        {
            result += cart.get(i).getQuantity();
        }// this gets the total quantity of items in the cart.

        return result;
    }

    @Override
    public String toString()
    {
        return "Customer: " + name + " has a cart with " + cart.size() + " items\n" + cart;
    }
}
