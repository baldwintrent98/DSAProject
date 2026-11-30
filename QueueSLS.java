/*
 * Purpose: Data Structure and Algorithms Lab 6 Problem 0
 * Status:  Complete and thoroughly tested
 * Last update: 10/04/26
 * Submitted:  10/04/26
 * Comment: test suite and sample run attached
 * Comment: I declare that this is entirely my own work
 * @author: Andre Tenney
 * @version: 2026.10.04
 */
import java.lang.StringBuilder;

public class QueueSLS<T> implements QueueInterface<T>
{
    private Node<T> front;
    private Node<T> end;

    public QueueSLS()
    {
        front = null;
        end = null;
    }

    public boolean isEmpty()
    {
        return front == null;
    }

    public void enqueue(T newItem) throws QueueException
    {
        Node<T> item = new Node<T>(newItem);
        if(end == null) {
            front = item;
            end = item;
        }
        else {
            end.setNext(item);
            end = item;
        }
    }

    public T dequeue() throws QueueException
    {
        if(front == null) {
            throw new QueueException("Cannot dequeue since the queue is empty!");
        }
        T result = front.getItem();
        front = front.getNext();
        return result;
    }

    public void dequeueAll()
    {
        front = null;
        end = null;
    }

    public T peek() throws QueueException
    {
        if(front == null) {
            throw new QueueException("Cannot peek since the queue is empty!");
        }
        return front.getItem();
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        Node<T> curr = front;
        while(curr != null) {
            sb.append(curr.getItem().toString()).append(" ");
            curr = curr.getNext();
        }

        return sb.toString();
    }
}
