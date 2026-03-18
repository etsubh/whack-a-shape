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

// -------------------------------------------------------------------------
/**
 * Main runner class for the WhackAShape game. This class is the entry point for
 * the application and makes the game instance based on the commands.
 * 
 * @author etsub habtewold (etsubh)
 * @version 2025-9-30
 */
public class ProjectRunner
{
    // ----------------------------------------------------------
    /**
     * Starts the game. It uses command line args if provided, otherwise creates
     * a random game.Place a description of your method here.
     * 
     * @param args
     *            Shape description like red circle
     */
    public static void main(String[] args)
    {
        if (args.length > 0)
        {
            new WhackAShape(args);
        }
        else
        {
            new WhackAShape();
        }
    }
}
