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

    public Item getItem(String itemName)
    {
        //implement with binary search?
    }

    public Item removeItem(String itemName)
    {
        //implement with binary search?
    }

    public void addItem(Item item)
    {
        cart.add(item);
    }
    
    public int getNumItems()
    {
        //Returns the sum of the quatities of all items in a shopper's cart
    }

    @Override
    public String toString()
    {
        return "Customer: " + name + "has a cart with " + cart.size() + " items\n" + cart;
    }
}
