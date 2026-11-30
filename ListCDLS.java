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

// Please note that this code is slightly different from the textbook code
//to reflect the fact that the Node class is implemented using data encapsulation


// ****************************************************
// Reference-based implementation of ADT list.
// ****************************************************
import java.lang.StringBuilder;

public class ListCDLS<T> implements ListInterface<T>
{
    // reference to linked list of items
    private CNode<T> head;
    private int numItems; // number of items in list

    public ListCDLS()
    {
        numItems = 0;
        head = null;
    }  // end default constructor

    public boolean isEmpty()
    {
        return numItems == 0;
    }  // end isEmpty

    public int size()
    {
        return numItems;
    }  // end size

    private CNode<T> find(int index)
    {
        // --------------------------------------------------
        // Locates a specified node in a linked list.
        // Precondition: index is the number of the desired
        // node. Assumes that 0 <= index <= numItems
        // Postcondition: Returns a reference to the desired
        // node.
        // --------------------------------------------------

        CNode<T> curr = head;
        //If index is in the first half of the list
        if(index < numItems>>1) {
            for (int i = 0; i < index; i++)
            {
                curr = curr.getNext();
            } // end for
        }
        else {
            for (int i = numItems; i > index; i--)
            {
                curr = curr.getBack();
            }
        }
        return curr;

    } // end find

    public T get(int index)
    throws ListIndexOutOfBoundsException
    {
        if (index >= 0 && index < numItems)
        {
            // get reference to node, then data in node
            CNode<T> curr = find(index);
            T dataItem = curr.getItem();
            return dataItem;
        }
        else
        {
            throw new ListIndexOutOfBoundsException(
                "List index out of bounds exception on get");
        } // end if
    } // end get

    public void add(int index, T item)
    throws ListIndexOutOfBoundsException
    {
        if (index >= 0 && index < numItems+1)
        {
            CNode<T> newNode;
            if(numItems == 0) {
                //Sets next and back references in the constructor.
                newNode = new CNode(item);
            }
            else {
                CNode<T> curr = find(index);
                CNode<T> prev = curr.getBack();
                // insert the new node containing item after
                newNode = new CNode(item, curr, prev);
                prev.setNext(newNode);
                curr.setBack(newNode);
            }

            if(index == 0) {
                head = newNode;
            }
            numItems++;
        }
        else
        {
            throw new ListIndexOutOfBoundsException(
                "List index out of bounds exception on add");
        } // end if
    }  // end add

    public T remove(int index)
    throws ListIndexOutOfBoundsException
    {   T result;
        if (index >= 0 && index < numItems)
        {
            if (index == 0)
            {
                // delete the first node from the list
                result = head.getItem();
                CNode<T> prev = head.getBack();
                head = head.getNext();
                head.setBack(prev);
            }
            else
            {
                CNode<T> curr = find(index);
                // delete the node after the node that prev
                // references, save reference to node
                result = curr.getItem();
                CNode<T> prev = curr.getBack();
                CNode<T> next = curr.getNext();
                prev.setNext(next);
                next.setBack(prev);
            } // end if
            numItems--;
        } // end if
        else
        {
            throw new ListIndexOutOfBoundsException(
                "List index out of bounds exception on remove");
        } // end if
        return result;
    }   // end remove

    public void removeAll()
    {
        // setting head to null causes list to be
        // unreachable and thus marked for garbage
        // collection
        head = null;
        numItems = 0;
    } // end removeAll

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        CNode<T> curr = head;
        for(int i = 0; i < numItems; i++) {
            sb.append(curr.getItem().toString()).append(" ");
            curr = curr.getNext();
        }

        return sb.toString();
    }

    public String toStringI()
    {
        StringBuilder sb = new StringBuilder();
        CNode<T> curr = head;
        for(int i = 0; i < numItems; i++) {
            curr = curr.getBack();
            sb.append(curr.getItem().toString()).append("\n");
        }

        return sb.toString();
    }

} // end ListReferenceBased
