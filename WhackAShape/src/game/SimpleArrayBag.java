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
import student.TestableRandom;

// -------------------------------------------------------------------------
/**
 * A bag implementation using an array and stores items with the max capacity
 * being at 18.
 * 
 * @author etsub habtewold (etsubh)
 * @version 2025-9-30
 * @param <T>
 *            the type of items in the bag
 */
public class SimpleArrayBag<T>
    implements SimpleBagInterface<T>
{
    private T[] bag;
    private static final int MAX = 18;
    private int numberOfEntries;

    /**
     * Creates an empty bag.
     */
    @SuppressWarnings("unchecked")
    public SimpleArrayBag()
    {
        T[] tempbag = (T[])new Object[MAX];
        bag = tempbag;
        numberOfEntries = 0;
    }


    /**
     * Adds an item to the bag.
     * 
     * @param anEntry
     *            The object to be added
     * @return True if the addition was successful and false if not
     */
    @Override
    public boolean add(T anEntry)
    {
        if (anEntry == null || numberOfEntries >= MAX)
        {
            return false;
        }
        bag[numberOfEntries] = anEntry;
        numberOfEntries++;
        return true;
    }


    /**
     * Gets the current number of items in the bag.
     * 
     * @return The number of items currently in the bag
     */
    @Override
    public int getCurrentSize()
    {
        return numberOfEntries;
    }


    /**
     * Checks if this bag is empty.
     * 
     * @return True if the bag is empty, false if not
     */
    @Override
    public boolean isEmpty()
    {
        return numberOfEntries == 0;
    }


    /**
     * Randomly selects and returns an item from this bag without removing it.
     * 
     * @return A random item, or null if empty.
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
        return bag[index];
    }


    /**
     * Removes one item from this bag.
     * 
     * @param anEntry
     *            The item to removed
     * @return True if removed, false if not found
     */
    @Override
    public boolean remove(T anEntry)
    {
        int index = getIndexOf(anEntry);
        if (index == -1)
        {
            return false;
        }

        bag[index] = bag[numberOfEntries - 1];
        bag[numberOfEntries - 1] = null;
        numberOfEntries--;
        return true;
    }


    /**
     * Finds the index of an item in the bag.
     * 
     * @param anEntry
     *            The item to find
     * @return The index, or -1 if not found
     */
    private int getIndexOf(T anEntry)
    {
        for (int i = 0; i < numberOfEntries; i++)
        {
            if (bag[i].equals(anEntry))
            {
                return i;
            }
        }
        return -1;
    }
}
