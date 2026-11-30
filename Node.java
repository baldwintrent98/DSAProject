/*
 * Purpose: Data Structure and Algorithms Lab 5 Problem 3
 * Status:  Complete and thoroughly tested
 * Last update: 10/01/26
 * Submitted:  10/01/26
 * Comment: test suite and sample run attached
 * Comment: I declare that this is entirely my own work
 * @author: Andre Tenney
 * @version: 2026.10.01
 */

//please note that this code is different from the textbook code, because the data is encapsulated!

public class Node<T>
{
    private T item;
    private Node next;

    public Node(T newItem)
    {
        item = newItem;
        next = null;
    } // end constructor

    public Node(T newItem, Node nextNode)
    {
        item = newItem;
        next = nextNode;
    } // end constructor

    public void setItem(T newItem)
    {
        item = newItem;
    } // end setItem

    public T getItem()
    {
        return item;
    } // end getItem

    public void setNext(Node nextNode)
    {
        next = nextNode;
    } // end setNext

    public Node getNext()
    {
        return next;
    } // end getNext

    public String toString()
    {
        return item+" ";
    } //end toString
} // end class Node
