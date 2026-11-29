public class Store
{
    private ListRA<Item> items;

    private ListCDLS<Customer> shoppers;

    private QueueSLS<Customer> expressLane;
    private QueueSLS<Customer> regular1;
    private QueueSLS<Customer> regular2;

    public Store(ListRA<Item> items){
        this.items = items;
    }

    public String toString()
    {
        return "Customers currently shopping: " + shoppers.size() + "\nCustomers in the express checkout lane: " + expressLane.size() +"\nCustomers in the first regular checkout lane: " + regular1.size() + "Customers in the second regular lane: " + regular2.size();
    }
}
