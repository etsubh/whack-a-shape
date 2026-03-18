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

import student.TestableRandom;

// -------------------------------------------------------------------------
/**
 * Test class for the SimpleArrayBag java class and ensures that it's methods
 * function properly Tests the current size, add, pick, and how the null is
 * handled.
 * 
 * @author etsub habtewold (etsubh)
 * @version 2025-9-30
 */
public class SimpleArrayBagTest
    extends student.TestCase
{
    private SimpleArrayBag<String> bag;

    /**
     * Set up test test cases.
     */
    public void setUp()
    {
        bag = new SimpleArrayBag<>();
    }


    /**
     * Test the constructor and initial state.
     */
    public void testConstructor()
    {
        assertEquals(0, bag.getCurrentSize());
        assertTrue(bag.isEmpty());
    }


    /**
     * Test getCurrentSize method.
     */
    public void testGetCurrentSize()
    {
        assertEquals(0, bag.getCurrentSize());
        bag.add("apple");
        assertEquals(1, bag.getCurrentSize());
        bag.add("banana");
        assertEquals(2, bag.getCurrentSize());
    }


    /**
     * Test isEmpty method.
     */
    public void testIsEmpty()
    {
        assertTrue(bag.isEmpty());
        bag.add("apple");
        assertFalse(bag.isEmpty());
        bag.remove("apple");
        assertTrue(bag.isEmpty());
    }


    /**
     * Test add method with valid entries.
     */
    public void testAdd()
    {
        assertTrue(bag.add("apple"));
        assertEquals(1, bag.getCurrentSize());
        assertTrue(bag.add("banana"));
        assertEquals(2, bag.getCurrentSize());
    }


    /**
     * Test add method with null entry.
     */
    public void testAddNull()
    {
        assertFalse(bag.add(null));
        assertEquals(0, bag.getCurrentSize());
    }


    /**
     * Test add method when bag is full.
     */
    public void testAddWhenFull()
    {
        for (int i = 0; i < 18; i++)
        {
            assertTrue(bag.add("item" + i));
        }
        assertEquals(18, bag.getCurrentSize());
        assertFalse(bag.add("overflow"));
        assertEquals(18, bag.getCurrentSize());
    }


    /**
     * Test pick method on empty bag.
     */
    public void testPickEmpty()
    {
        assertNull(bag.pick());
    }


    /**
     * Test pick method with a set of random numbers.
     */
    public void testPick()
    {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        TestableRandom.setNextInts(0, 2, 1);

        assertEquals("apple", bag.pick());
        assertEquals(3, bag.getCurrentSize());

        assertEquals("cherry", bag.pick());
        assertEquals(3, bag.getCurrentSize());

        assertEquals("banana", bag.pick());
        assertEquals(3, bag.getCurrentSize());
    }


    /**
     * Test remove method with valid entry.
     */
    public void testRemove()
    {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        assertTrue(bag.remove("banana"));
        assertEquals(2, bag.getCurrentSize());
        assertFalse(bag.isEmpty());
    }


    /**
     * Test remove method with item not in bag.
     */
    public void testRemoveNotFound()
    {
        bag.add("apple");
        bag.add("banana");

        assertFalse(bag.remove("cherry"));
        assertEquals(2, bag.getCurrentSize());
    }


    /**
     * Test remove on empty bag.
     */
    public void testRemoveEmpty()
    {
        assertFalse(bag.remove("apple"));
        assertTrue(bag.isEmpty());
    }


    /**
     * Test remove and add working together.
     */
    public void testRemoveAndAdd()
    {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        assertTrue(bag.remove("apple"));
        assertEquals(2, bag.getCurrentSize());

        bag.add("date");
        assertEquals(3, bag.getCurrentSize());

        assertTrue(bag.remove("cherry"));
        assertTrue(bag.remove("banana"));
        assertTrue(bag.remove("date"));
        assertTrue(bag.isEmpty());
    }
}
