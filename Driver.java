import java.io.*;

/**
 *DSA Project - Grocery Store
 *status: In Progress
 *
 *@version 12/1/2026
 *@author Andre Tenney, Trent Baldwin
 */
public class Driver
{
    static BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));

    /**
     * The main sequence of the program.
     * @param args An unused parameter
     * @author Andre Tenney, Trent baldwin
     */
    public static void main(String[] args) throws IOException
    {
        Store store = initializeStore();

        if (store == null)
        {
            System.out.println("Invalid Store Creation...");
            return;
        }

        System.out.print("Select from the following menu:\n" +
                         "\t0.  Close the Shopping Center.\n" +
                         "\t1.  Customer enters Shopping Center.\n" +
                         "\t2.  Customer picks an item and places it in the shopping cart.\n" +
                         "\t3.  Customer removes an item from the shopping cart.\n" +
                         "\t4.  Customer is done shopping.\n" +
                         "\t5.  Customer checks out.\n" +
                         "\t6.  Print info about customers who are shopping.\n" +
                         "\t7.  Print info about customers in checkout lines.\n" +
                         "\t8.  Print info about items at or below re-stocking level.\n" +
                         "\t9.  Reorder an item.\nMake your menu selection now: ");
        int input = -1;
        String userInput = "";
        userInput = stdin.readLine().trim();
        try {
            input = Integer.parseInt(userInput);
            System.out.println(input);
        }
        catch(Exception e) {
            input = -1;
            System.out.println("Invalid input of: " + userInput);
        }

        while(input != 0) {
            switch(input) {
            case 1:
                customerEntersStore(store);
                break;
            case 2:
                customerPickUpItem(store);
                break;
            case 3:
                customerRemovesItem(store);
                break;
            case 4:
                customerFinishesShopping(store);
                break;
            case 5:
                checkoutCustomer(store);
                break;
            case 6:
                displayCurrentShopperInfo(store);
                break;
            case 7:
                displayCustomersAtCheckout(store);
                break;
            case 8:
                displayLowStockItems(store);
                break;
            case 9:
                orderItem(store);
                break;
            }

            System.out.print("\nMake your menu selection now: ");
            userInput = stdin.readLine().trim();
            try {
                input = Integer.parseInt(userInput);
                System.out.println(input);
            }
            catch(Exception e) {
                input = -1;
                System.out.println("Invalid input of: " + userInput);
            }
        }
        System.out.println("Exiting program...Good Bye");

    }

    /**
     * Prompts the user for input to initalize the Store object.
     * @return A new, customized Store
     * @author Andre Tenney
     */
    private static Store initializeStore() throws IOException
    {
        System.out.print("How many items do you want in the store: ");
        int numItems = Integer.parseInt(stdin.readLine().trim());
        System.out.println(numItems);
        if (numItems < 1)
        {
            System.out.println("The store must sell at least one item.");
            return null;
        }
        System.out.print("What is the restock level for all items: ");
        int restockAmount = Integer.parseInt(stdin.readLine().trim());
        System.out.println(restockAmount);
        if (restockAmount < 0)
        {
            System.out.println("The minimum restock level is 0");
            return null;
        }

        ListRA<Item> items = new ListRA<Item>();
        for(int i = 1; i <= numItems; i++) {
            System.out.printf("What is the name of item %d: ", i);
            String name = stdin.readLine().trim();
            System.out.println(name);
            System.out.print("What is the inital stock quantity: ");
            int amount = Integer.parseInt(stdin.readLine().trim());
            System.out.println(amount);

            Item item = new Item(name, amount);
            items.add(i - 1, item);
        }

        System.out.print("Please select the checkout line that should check out customers first (regular1/regular2/express): ");
        String startLine = stdin.readLine().trim();

        return new Store(items, restockAmount, startLine);
    }

    /**
     * Prompts the user for a customer name and enters them into the store to start shopping.
     * @param store The Store that is being simulated
     * @author Trent baldwin
     * @version 12/1/2026
     */
    public static void customerEntersStore(Store store)
    {
        try {
            boolean done = false;
            String name = "";
            do {
                System.out.print("\tEnter the customers name: ");
                name = stdin.readLine().trim();
                System.out.println(name);

                if(store.getShopper(name) == null) {
                    Customer customer = new Customer(name);
                    store.addCustomer(customer);
                    done = true;
                }
                else {
                    System.out.printf("Customer %s already is in store!%n", name);
                }
            } while(!done);

            System.out.printf("Customer %s is now shopping around.%n", name);
        } catch(Exception e)
        {
            System.out.println("Error creating a customer: " + e);
        }
    }

    /**
     * Prompts the user for a customer name, item name, and quantity to put into a customers cart if quantity is greater than one.
     * Simulates a customer putting items into their cart.
     * @param store The Store that is being simulated
     * @author Trent baldwin
     * @version 12/1/2026
     */
    public static void customerPickUpItem(Store store)
    {
        if ( store.getTotalShoppers() == 0 )
        {
            System.out.println("No one is currently shopping.");
            return;
        }
        try {
            //System.out.println("These are all of the customers currently shopping:\n" + store.currentShoppersToString());
            System.out.print("\tEnter name of a customer: ");
            String name = stdin.readLine().trim();
            System.out.println(name);

            Customer customer = store.getShopper(name);
            if ( customer == null )
            {
                System.out.printf("Customer by the name of %s is not in the store.\n", name);
            } else
            {
                //System.out.println("These are all of the items to choose from.\n" + store.availableItemsToString());
                System.out.print("\tEnter name of item: ");
                String itemName = stdin.readLine().trim();
                System.out.println(itemName);

                Item item = store.getItem(itemName);
                if ( item == null )
                {
                    System.out.printf("Item by the name of %s does not exist here.\n", itemName);
                } else
                {
                    if (item.getQuantity() < 1)
                    {
                        System.out.printf("Ther are no more %s's available.%n", itemName);
                    } else if (item.getQuantity() == 1)
                    {
                        Item newItem = new Item(item.getName(), 1);
                        customer.addItem(newItem);
                        item.setQuantity(0);
                        store.increaseTime();

                        System.out.printf("The last %s was taken by %s%n", item.getName(), customer.getName());
                    } else
                    {
                        //System.out.printf("\tHow many out of %s, should go in the cart: ", item.getQuantity());
                        //int quantity = Integer.parseInt(stdin.readLine().trim());
                        //System.out.println(quantity);
                        int quantity = 1;
                        if (quantity > 0 && quantity <= item.getQuantity()) { //NOTE: a store item is never removed only set to out of stock. (0 quantity)
                            Item newItem = new Item(item.getName(), quantity); // create a new item to give a separate instance of it to the customer.
                            customer.addItem(newItem); // add to customer cart (logic handled inside customer class)
                            item.setQuantity(item.getQuantity() - quantity);// update the stores new stock amount.

                            store.increaseTime();
                            System.out.println(customer.getName() + " Now has " + customer.getNumItemQuantites() + " items in their cart.");

                        } else
                        {
                            System.out.println("Invalid Quantity selected");
                        }
                    }
                }
            }
        } catch(Exception e)
        {
            System.out.println("Error while picking up an item: " + e);
        }
    }
    /**
     * Prompts the user for a customer name, item name, and quantity to remove from a customers cart.
     * Simulates a customer putting an item back on a random shelf, making it lost in the store.
     * @param store The Store that is being simulated
     * @author Trent baldwin
     * @version 12/1/2026
     */
    public static void customerRemovesItem(Store store)
    {
        if ( store.getTotalShoppers() == 0 )
        {
            System.out.println("No one is currently shopping.");
            return;
        }
        try
        {
            //System.out.println("These are all of the customers currently shopping:\n" + store.currentShoppersToString());
            System.out.print("\tEnter name of a customer: ");
            String name = stdin.readLine().trim();
            System.out.println(name);

            Customer customer = store.getShopper(name);
            if ( customer == null )
            {
                System.out.printf("Customer by the name of %s is not in the store.\n", name);
            } else if ( customer.getNumItemQuantites() == 0 )
            {
                System.out.printf("%s has no items to remove.", name);
            } else
            {
                /*
                System.out.println(customer);
                System.out.print("\tSelect an item to remove: ");
                String itemName = stdin.readLine().trim();
                System.out.println(itemName);

                Item item = customer.getItem(itemName);

                if ( item == null )
                {
                    System.out.printf("The item %s is not in %s's cart.\n", itemName, name);
                } else
                {
                    if (item.getQuantity() == 1)
                    {
                        customer.removeItem(1, itemName);
                        System.out.printf("The only %s was removed from %s's cart\n", itemName, name);
                        customer.incrementTime();
                    } else
                    {
                        System.out.printf("\tEnter how many out of %s to remove: ", item.getQuantity());
                        int quantity = Integer.parseInt(stdin.readLine().trim());
                        System.out.println(quantity);

                        if (quantity > 0 && quantity <= item.getQuantity())
                        {
                            customer.removeItem(quantity, itemName);
                            System.out.printf("There's %s %s remaining in %s's cart\n", item.getQuantity(), item.getName(), customer.getName());
                            store.increaseTime();
                        } else
                        {
                            System.out.println("Invalid quantity selected.");
                        }
                    }
                }
                */
                try {
                    customer.removeItem();
                    store.increaseTime();
                    System.out.println("Successfully removed an item.");
                }
                catch(Exception e) {
                    System.out.println(e);
                }
            }
        } catch(Exception e)
        {
            System.out.println("Error removing an item from the cart: " + e);
        }
    }

    /**
     * Puts the customer who has been in the store the longest into the shortest checkout line.
     * If the customer has 4 or fewer items, they are put into the express checkout line as long
     * as it is not twice as long as the shortest regular checkout line.
     * @param store The store that will put a customer into a checkout line
     * @author Andre Tenney
     */
    public static void customerFinishesShopping(Store store)
    {
        if ( store.getTotalShoppers() == 0 )
        {
            System.out.println("No one is currently shopping.");
            return;
        }
        Customer customer = store.getLongestShoppingCustomer();
        store.enqueueCustomer(customer);
        System.out.printf("Customer %s enters a checkout line.%n", customer.getName());
    }

    /**
     * Checkouts the next customer in the next checkout line.
     * If the customer desires, they can re-enter the store.
     * @param store The store that will check out a customer.
     * @throws IOException if the user input fails to be handled
     * @author Andre Tenney
     */
    public static void checkoutCustomer(Store store) throws IOException
    {
        if ( store.getLineLength() == 0 ) // getLineLength gets the length for all lines and sums them.
        {
            System.out.println("No one is currently in line.");
            return;
        }
        Customer customer = store.checkoutCustomer();
        if(customer == null) {
            System.out.println("There are no customers to checkout!");
        }
        else {
            System.out.printf("Checked out customer %s! Would you like to shop again? (y/n): ", customer.getName());
            String answer = stdin.readLine().trim();
            System.out.println(answer);
            if(answer.toLowerCase().equals("y")) {
                if(store.getShopper(customer.getName()) != null) {
                    System.out.println("Sorry, there already exists a shopper with your name." +
                                       "\nIt is store policy to not let you in for this reason."
                                      );
                }
                else {
                    customer.emptyCart();
                    store.addCustomer(customer);
                    System.out.printf("Customer %s re-enters the store!%n", customer.getName());
                }
            }
        }
    }

    /**
     * Displays info about customers who are currently shopping.
     * @param store The store full of customers.
     * @author Andre Tenney
     */
    public static void displayCurrentShopperInfo(Store store)
    {
        if ( store.getTotalShoppers() == 0 )
        {
            System.out.println("No one is currently shopping.");
            return;
        }
        System.out.println("Displaying current shopper info.");
        System.out.println(store.currentShoppersToString());
    }

    /**
     * Displays info about customers in checkout lines.
     * @param store The store full of customers.
     * @author Andre Tenney
     */
    public static void displayCustomersAtCheckout(Store store)
    {
        if ( store.getLineLength() == 0 ) // getLineLength gets the length for all lines and sums them.
        {
            System.out.println("No one is currently in line.");
            return;
        }
        System.out.println("Displaying customers at checkout.");
        System.out.println(store.checkoutCustomersToString());
    }

    /**
     * Displays info about items at or below the store's desired restock level.
     * @param store The store containing items
     * @author Andre Tenney
     */
    public static void displayLowStockItems(Store store) {
        System.out.println("Displaying items at or below re-stocking level:");
        System.out.println(store.lowStockItemsToString());
    }

    /**
     * Increases the quantity of a store item
     * @param store - the store containing items.
     * @author Trent Baldwin
     */
    public static void orderItem(Store store)
    {
        try
        {
            System.out.print("\tEnter item to re-stock: ");
            String itemName = stdin.readLine().trim();
            System.out.println(itemName);

            Item item = store.getItem(itemName);
            if ( item == null )
            {
                System.out.println("This store does not carry that item.");
            } else
            {
                System.out.print("\tEnter amount to order: ");
                int quantity = Integer.parseInt(stdin.readLine().trim());
                System.out.println();

                if (quantity > 0)
                {
                    item.setQuantity(item.getQuantity() + quantity);
                    System.out.printf("Ordered %s of the %s. Stock has risen to %s.\n", quantity, item.getName(), item.getQuantity());
                } else
                {
                    System.out.println("Can not order less than 1 of any item.");
                }
            }
        } catch(Exception e)
        {
            System.out.println("Error ordering an item: " + e);
        }
    }
}
