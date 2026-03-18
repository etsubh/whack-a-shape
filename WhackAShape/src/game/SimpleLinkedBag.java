// Project 2 Fall 2025
// Virginia Tech Honor Code Pledge:

//

// As a Hokie, I will conduct myself with honor and integrity at all times.

// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.

// -- Your name (etsubh)
// LLM Statement:

//

// During the preparation of this assignment, I, Etsub Habtewold used ChatGPT
// throughout the WhackAShape project
// to help me better understand the code in terms of layout and structure as
// well as improving my codes/debugging.
// After using this tool, I reviewed and edited the content as needed to ensure
// its
// accuracy and take full responsibility for the content in relation to grading.
// I understand
// that I am responsible for being able to complete this work without the use of
// assistance.
package game;

import bag.SimpleBagInterface;
import bag.Node;
import student.TestableRandom;

// -------------------------------------------------------------------------
/**
 * A bag implementation using a linked chain of nodes. The items are stored in a
 * linked list structure.
 * 
 * @author etsub habtewold (etsubh)
 * @version 2025-9-30
 * @param <T>
 *            the type of items in the bag
 */
public class SimpleLinkedBag<T>
    implements SimpleBagInterface<T>
{
    private Node<T> firstNode;
    private int numberOfEntries;

    /**
     * Creates an empty bag.
     */
    public SimpleLinkedBag()
    {
        firstNode = null;
        numberOfEntries = 0;
    }


    /**
     * Adds a new entry to this bag.
     * 
     * @param anEntry
     *            The item to be added
     * @return True if added, false if null
     */
    @Override
    public boolean add(T anEntry)
    {
        if (anEntry == null)
        {
            return false;
        }
        Node<T> newNode = new Node<>(anEntry);
        newNode.setNext(firstNode);
        firstNode = newNode;
        numberOfEntries++;
        return true;
    }


    /**
     * Gets the number of items in the bag.
     * 
     * @return The number of items currently in the bag
     */
    @Override
    public int getCurrentSize()
    {
        return numberOfEntries;
    }


    /**
     * Checks if the bag is empty.
     * 
     * @return True if the bag is empty
     */
    @Override
    public boolean isEmpty()
    {
        return numberOfEntries == 0;
    }


    /**
     * Randomly selects and returns an entry from this bag without removing it.
     * 
     * @return A randomly selected entry, or null if the bag is empty
     */
    @Override
    public T pick()
    {
        if (isEmpty())
        {
            return null;
        }
        TestableRandom generator = new TestableRandom();
        int index = generator.nextInt(numberOfEntries);

        Node<T> currentNode = firstNode;
        for (int i = 0; i < index; i++)
        {
            currentNode = currentNode.getNext();
        }
        return currentNode.getData();
    }


    /**
     * Removes one item of a given entry from this bag.
     * 
     * @param anEntry
     *            The entry to remove
     * @return True if removed, false if not found
     */
    @Override
    public boolean remove(T anEntry)
    {
        Node<T> nodeToRemove = getReferenceTo(anEntry);
        if (nodeToRemove == null)
        {
            return false;
        }
        nodeToRemove.setData(firstNode.getData());

        firstNode = firstNode.getNext();
        numberOfEntries--;
        return true;
    }


    /**
     * Finds the node containing an item.
     * 
     * @param anEntry
     *            The item to find
     * @return The node with the item, or null if not found
     */
    private Node<T> getReferenceTo(T anEntry)
    {
        boolean found = false;
        Node<T> currentNode = firstNode;

        while (!found && currentNode != null)
        {
            if (anEntry.equals(currentNode.getData()))
            {
                found = true;
            }
            else
            {
                currentNode = currentNode.getNext();
            }
        }

        return currentNode;
    }
}
