import java.lang.StringBuilder;

/**
 * Purpose: Represent a store with customers, items, time, a restock level for all items
 * and 3 checkout lines, 2 regular and 1 express.
 * @author: Andre Tenney, Trent Baldwin
 * @version: 2026.11.30
 */
public class Store
{
    // D.F.s
    private int restockLevel;

    // ADTS
    private ListRA<Item> items;
    // Shopper
    private ListRA<Customer> shoppers; //New customers are added at index 0
    // Checkout Lanes
    private QueueSLS<Customer> expressLane;
    private QueueSLS<Customer> regularLane1;
    private QueueSLS<Customer> regularLane2;
    private int nextCheckoutLine; //Which checkout line should process a customer through. 0 for express, 1 for regularLane1, 2 for regularLane2

    /**
     * Constructs a new Store object.
     * @param items The items that the store will sell.
     * @param restockLevel The restock level for all items in the store.
     * @author Andre Tenney, Trent Baldwin
     */
    public Store(ListRA<Item> items, int restockLevel, String startLine) {
        this.items = items;
        this.restockLevel = restockLevel;

        expressLane = new QueueSLS<Customer>();
        regularLane1 = new QueueSLS<Customer>();
        regularLane2 = new QueueSLS<Customer>();

        if(startLine.equals("regular1")) {
            nextCheckoutLine = 1;
        }
        else if(startLine.equals("regular2")) {
            nextCheckoutLine = 2;
        }
        else if(startLine.equals("express")) {
            nextCheckoutLine = 0;
        }

        shoppers = new ListRA<Customer>();
    }

    /**
     * Increases the time passed in the store.
     * @author Trent Baldwin
     */
    public void increaseTime()
    {
        int size = shoppers.size();
        for (int i = 0; i < size; i++)
        {
            shoppers.get(i).incrementTime();
        }
    }

    /**
     * Accesses the restock level field of this Store
     * @return The minimum amount of an item that the store wants to have in stock.
     */
    public int getRestockLevel()
    {   //getter
        return restockLevel;
    }

    /**
     * Returns the number of customers currently shopping.
     * @return The number of customers currently shopping.
     */
    public int getTotalShoppers()
    {
        return shoppers.size();
    }

    /**
     * Returns the total amount of customers in line.
     * @return The total amount of customers in line.
     */
    public int getLineLength()
    {
        int result = 0;
        result += expressLane.size();
        result += regularLane1.size();
        result += regularLane2.size();
        return result;
    }

    /**
     * Grabs the current stock of all items in the store.
     * @return int - The count of all items.
     * @author Trent Baldwin
     */
    public int currentStockTotal()
    {
        int result = 0;

        int size = items.size();
        for (int i = 0; i < size; i++)
        {
            Item item = items.get(i);
            result += item.getQuantity();
        }

        return result;
    }

    /**
     * Simulates a customer entering the store.
     * @param customer The customer to enter the store
     * @author Andre Tenney
     */
    public void addCustomer(Customer customer)
    {
        shoppers.add(0, customer);
    }

    /**
     * Searches for specific shoppers by name.
     * @param name - The name of the customer to return
     * @return Customer result - The customer object if found, null if not found
     * @author Trent baldwin
     */
    public Customer getShopper(String name)
    {
        Customer result = null;

        int size = shoppers.size();
        for (int i = 0; i < size; i++) // the shoppers ADT must be unordered so we have to sequentially search it.
        {
            Customer customer = shoppers.get(i);
            if(customer.getName().compareTo(name) == 0)
            {
                result = customer;
            }
        }
        return result;
    }

    /**
     * Searches for a specific item in the store's items ListRA.
     * @param name - The name of the item to be returned.
     * @return Item result - the item object, null if not found.
     * @author Trent Baldwin
     */
    public Item getItem(String name)
    {
        Item result = null;

        int size = items.size();
        for (int i = 0; i < size; i++)
        {
            Item current = items.get(i);
            if (current.getName().compareTo(name) == 0)
            {
                result = current;
            }
        }
        return result;
    }

    /**
     * Returns the customer who has been in the store for the longest amount of time.
     * @return The customer who has been in the store for the longest amount of time.
     * @author Andre Tenney
     */
    public Customer getLongestShoppingCustomer()
    {
        return shoppers.remove(shoppers.size() - 1);
    }

    /**
     * Places the customer into the shortest checkout line.
     * If the customer has less than 5 items in their cart and the express lane is not relatively too
     * long, the customer gets put into the express lane.
     * @param customer - The customer to be put into a checkout line.
     * @author Andre Tenney
     */
    public void enqueueCustomer(Customer customer)
    {
        int numItems = customer.getNumItems();

        QueueSLS<Customer> shortestRegularLine = regularLane1.size() > regularLane2.size() ? regularLane2 : regularLane1;

        //The expressLane.size() == 0 is so that if all lines are empty and the customer has under 5 items, the go into the express lane.
        if(numItems <= 4 && ((expressLane.size() >> 1) < shortestRegularLine.size() || expressLane.size() == 0)) {
            expressLane.enqueue(customer);
        }
        else {
            shortestRegularLine.enqueue(customer);
        }
    }

    /**
     * Returns the customer who is next to be checked out at the store.
     * @return The customer who is next to be checked out at the store.
     * @author Andre Tenney
     */
    public Customer checkoutCustomer()
    {
        Customer customer = null;
        for(int i = 0; i < 3 && customer == null; i++) {
            switch (nextCheckoutLine) {
            case 0:
                if (expressLane.size() > 0)
                {
                    customer = expressLane.dequeue();
                }
                break;
            case 1:
                if (regularLane1.size() > 0)
                {
                    customer = regularLane1.dequeue();
                }
                break;
            case 2:
                if (regularLane2.size() > 0)
                {
                    customer = regularLane2.dequeue();
                }
                break;
            }
            nextCheckoutLine = (nextCheckoutLine + 1) % 3;
        }

        return customer;
    }
    /**
     * Simulates all of the items which are available to be sold.
     * @return String result - The string representation of all of the items available for purchase(stock over 0)
     * @author Trent Baldwin
     */
    public String availableItemsToString()
    {
        StringBuilder result = new StringBuilder();
        int size = items.size();
        for (int i = 0; i < size; i++)
        {
            Item current = items.get(i);
            if (current.getQuantity() > 0)
            {
                result.append(current + " ");
            }
        }

        return result.toString();
    }

    /**
     * Returns a String representation, separated by new lines, of the list of current shoppers shopping in this store.
     * @return A String representation of the list of current shoppers shopping in this store.
     * @author Andre Tenney
     */
    public String currentShoppersToString()
    {
        return shoppers.toString().trim();
    }

    /**
     * Returns a String representation, separated by new lines, of the list of current shoppers at checkout.
     * @return A String representation of the list of current shoppers at checkout.
     * @author Andre Tenney
     */
    public String checkoutCustomersToString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Express Checkout Line Customers:\n").append(expressLane.toString());
        sb.append("Checkout Line 1 Customers:\n").append(regularLane1.toString());
        sb.append("Checkout Line 2 Customers:\n").append(regularLane2.toString());

        return sb.toString().trim();
    }

    /**
     * Returns a String representation, separated by new lines, of the list of items currently at or below
     * the store's restock level.
     * @return A string representation of items in the store currently at or below the store's restock level.
     * @author Andre Tenney
     */
    public String lowStockItemsToString()
    {
        StringBuilder sb = new StringBuilder();
        int size = items.size();
        boolean noItems = true;
        for(int i = 0; i < size; i++) {
            Item item = items.get(i);
            if(item.getQuantity() <= restockLevel) {
                sb.append(item.toString()).append("\n");
                noItems = false;
            }
        }
        if (noItems == true)
        {
            sb.append("There are no items below the restock level.\n");
        }
        return sb.toString().trim();
    }

    /**
     * A String containing details about this Store.
     * @return A String containing details about this Store.
     * @author Andre Tenney, Trent Baldwin
     */
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Restock Level: ").append(restockLevel).append("\n");
        sb.append("Stock Details:\n").append(items.toString());
        sb.append("Customers currently shopping: ").append(shoppers.size());
        sb.append("Express Checkout Line Customers:\n").append(expressLane.toString());
        sb.append("Checkout Line 1 Customers:\n").append(regularLane1.toString());
        sb.append("Checkout Line 2 Customers:\n").append(regularLane2.toString());

        return sb.toString().trim();
    }
}
