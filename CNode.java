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

public class CNode<T>
{
    private T item;
    private CNode next;
    private CNode back;

    public CNode(T newItem)
    {
        item = newItem;
        next = this;
        back = this;
    } // end constructor

    public CNode(T newItem, CNode<T> nextNode, CNode<T> backNode)
    {
        item = newItem;
        next = nextNode;
        back = backNode;
    } // end constructor

    public void setItem(T newItem)
    {
        item = newItem;
    } // end setItem

    public T getItem()
    {
        return item;
    } // end getItem

    public void setNext(CNode<T> nextNode)
    {
        next = nextNode;
    } // end setNext

    public CNode<T> getNext()
    {
        return next;
    } // end getNext

    public void setBack(CNode<T> backNode)
    {
        back = backNode;
    } // end setBack

    public CNode<T> getBack()
    {
        return back;
    } // end getBack

    public String toString()
    {
        return item.toString()+" ";
    } //end toString
} // end class Node
