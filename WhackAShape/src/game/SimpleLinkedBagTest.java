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
 * Test class for the SimpleLinkedBag java class and ensures that it's methods
 * function properly. Tests the current size, remove, pick, a combination of
 * actions, and how the null is handled.
 * 
 * @author etsub habtewold (etsubh)
 * @version 2025-9-30
 */
public class SimpleLinkedBagTest
    extends student.TestCase
{

    private SimpleLinkedBag<String> bag;

    /**
     * Set up test fixtures.
     */
    public void setUp()
    {
        bag = new SimpleLinkedBag<>();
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
     * Test that add prepends to the front.
     */
    public void testAddPrepends()
    {
        bag.add("first");
        bag.add("second");
        bag.add("third");

        TestableRandom.setNextInts(0);
        assertEquals("third", bag.pick());
    }


    /**
     * Test pick method on empty bag.
     */
    public void testPickEmpty()
    {
        assertNull(bag.pick());
    }


    /**
     * Test pick method with predetermined random numbers.
     */
    public void testPick()
    {
        bag.add("apple");
        bag.add("banana");
        bag.add("cherry");

        TestableRandom.setNextInts(0, 2, 1);

        assertEquals("cherry", bag.pick());
        assertEquals(3, bag.getCurrentSize());

        assertEquals("apple", bag.pick());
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
     * Test remove method with entry not in bag.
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
     * Test remove and add operations together.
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


    /**
     * Test remove first node.
     */
    public void testRemoveFirstNode()
    {
        bag.add("first");
        bag.add("second");
        bag.add("third");

        assertTrue(bag.remove("third"));
        assertEquals(2, bag.getCurrentSize());

        TestableRandom.setNextInts(0);
        assertEquals("second", bag.pick());
    }
}
