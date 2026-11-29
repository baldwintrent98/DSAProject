public class Store
{
   // D.F.s
    private int restockLevel;
    private int time;

   // ADTS
    private ListRA<Item> items;
   // Shopper
    private ListCDLS<Customer> shoppers;
   // Checkout Lanes
    private QueueSLS<Customer> expressLane;
    private QueueSLS<Customer> regularLane1;
    private QueueSLS<Customer> regularLane2;

    public Store(ListRA<Item> items, int restockLevel){
        this.items = items;
        this.restockLevel = restockLevel;
    }

    public String toString()
    {
        return "Customers currently shopping: " + shoppers.size() + "\nCustomers in the express checkout lane: " + expressLane.size() +"\nCustomers in the first regular checkout lane: " + regularLane1.size() + "Customers in the second regular lane: " + regularLane2.size();
    }
}
