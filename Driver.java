//import java.lang.BufferedReader;
import java.io.*;

public class Driver
{
	static BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException
	{
        Store store = initializeStore();
        
		System.out.print("Select from the following menu:" +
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


        int input = Integer.parseInt(stdin.readLine().trim());
        System.out.println(input);

        while(input != 0) {
            switch(input) {
            case 1:
                break;
            case 2:
                break;
            case 3:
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
				break;
            }

            System.out.print("\nMake your menu selection now: ");
            input = Integer.parseInt(stdin.readLine().trim());
            System.out.println(input);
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
        System.out.print("What is the restock level for all items: ");
        int restockAmount = Integer.parseInt(stdin.readLine().trim());
        System.out.println(restockAmount);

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

        return new Store(items, restockAmount);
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
        Customer customer = store.getLongestShoppingCustomer();
        store.enqueueCustomer(customer);
        System.out.printf("Customer %s enters a checkout line.%n", customer.getName());
    }

    /**
     * Checkouts the next customer in the next checkout line.
     * If the customer desires, they can re-enter the store.
     * @param store The store that will check out a customer.
     * @author Andre Tenney
     */
    public static void checkoutCustomer(Store store) throws IOException
    {
        Customer customer = store.checkoutCustomer();
        if(customer == null) {
            System.out.println("There are no customers to checkout!");
        }
        else {
            System.out.printf("Checked out customer %s! Would you like to shop again? (y/n): ");
            if(stdin.readLine().trim().toLowerCase().equals("y")) {
                //Maybe add time check to see if the store is still open and accepting customers?
                System.out.printf("Customer %s re-enters the store!%n", customer.getName());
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
}