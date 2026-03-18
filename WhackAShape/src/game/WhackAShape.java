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

import java.awt.Color;
import bag.SimpleBagInterface;
import cs2.Button;
import cs2.CircleShape;
import cs2.Shape;
import cs2.SquareShape;
import cs2.TextShape;
import cs2.Window;
import cs2.WindowSide;
import student.TestableRandom;

/**
 * The main game class for WhackAShape. Displays shapes randomly from a bag and
 * removes them when clicked.
 * 
 * @author etsub habtewold (etsubh)
 * @version 2025-9-30
 */
public class WhackAShape
{

    private SimpleBagInterface<Shape> bag;
    private Window window;
    private static final String[] STRINGS =
        { "red circle", "blue circle", "red square", "blue square" };

    /**
     * Default constructor that creates a game with random shapes.
     */
    public WhackAShape()
    {
        bag = new SimpleArrayBag<>();
        window = new Window();
        Button quitButton = new Button("Quit");
        window.addButton(quitButton, WindowSide.SOUTH);
        quitButton.onClick(this, "clickedQuit");

        TestableRandom random = new TestableRandom();
        int bagSize = random.nextInt(9) + 6; // 6 to 14 inclusive

        for (int i = 0; i < bagSize; i++)
        {
            int stringIndex = random.nextInt(STRINGS.length);
            Shape shape = buildShape(STRINGS[stringIndex]);
            bag.add(shape);
        }

        Shape firstShape = bag.pick();
        window.addShape(firstShape);
    }


    /**
     * Constructor that creates a game with specified shape strings.
     * 
     * @param inputs
     *            Array of strings that show what shapes to add
     */
    public WhackAShape(String[] inputs)
    {
        bag = new SimpleArrayBag<>();
        window = new Window();
        Button quitButton = new Button("Quit");
        window.addButton(quitButton, WindowSide.SOUTH);
        quitButton.onClick(this, "clickedQuit");

        for (String input : inputs)
        {
            try
            {
                Shape shape = buildShape(input);
                bag.add(shape);
            }
            catch (IllegalArgumentException e)
            {
                e.printStackTrace();
            }
        }

        Shape firstShape = bag.pick();
        window.addShape(firstShape);
    }


    /**
     * Builds a shape from a string description.
     * 
     * @param input
     *            String describing the shape
     * @return The created shape
     * @throws IllegalArgumentException
     *             if input is invalid
     */
    public Shape buildShape(String input)
    {
        TestableRandom random = new TestableRandom();

        int size = random.nextInt(101) + 100; // 100 to 200 inclusive
        int x = random.nextInt(window.getGraphPanelWidth() - size);
        int y = random.nextInt(window.getGraphPanelHeight() - size);

        Color color;
        if (input.contains("red"))
        {
            color = Color.RED;
        }
        else if (input.contains("blue"))
        {
            color = Color.BLUE;
        }
        else
        {
            throw new IllegalArgumentException(
                "Invalid color in input: " + input);
        }

        Shape currentShape;
        if (input.contains("circle"))
        {
            currentShape = new CircleShape(x, y, size, color);
        }
        else if (input.contains("square"))
        {
            currentShape = new SquareShape(x, y, size, color);
        }
        else
        {
            throw new IllegalArgumentException(
                "Invalid shape type in input: " + input);
        }

        currentShape.onClick(this, "clickedShape");
        return currentShape;
    }


    /**
     * Works when a shape is clicked then removes the clicked shape and displays
     * the next one.
     * 
     * @param shape
     *            The shape that was clicked
     */
    public void clickedShape(Shape shape)
    {
        window.removeShape(shape);
        bag.remove(shape);

        Shape nextShape = bag.pick();
        if (nextShape == null)
        {
            int centerX = window.getGraphPanelWidth() / 2;
            int centerY = window.getGraphPanelHeight() / 2;
            TextShape winText = new TextShape(centerX, centerY, "You Win!");
            window.addShape(winText);
        }
        else
        {
            window.addShape(nextShape);
        }
    }


    /**
     * Works when the quit button is clicked. Exits the program.
     * 
     * @param button
     *            The button that was clicked
     */
    public void clickedQuit(Button button)
    {
        System.exit(0);
    }


    /**
     * Gets the window for this game.
     * 
     * @return The window object
     */
    public Window getWindow()
    {
        return window;
    }


    /**
     * Gets the bag of shapes for this game.
     * 
     * @return The bag containing shapes
     */
    public SimpleBagInterface<Shape> getBag()
    {
        return bag;
    }
}
