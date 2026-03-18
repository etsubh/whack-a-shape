# WhackAShape

This project builds a simple whack-a-mole style game where shapes appear on the screen and disappear when clicked. Shapes are stored in a bag, and the program randomly selects which one to display next.
The project focuses on building custom data structures and connecting them to a GUI instead of relying on built in Java collections.

## What it does

- Displays random shapes (circles and squares)  
- Removes shapes when clicked  
- Stores shapes using a bag data structure  
- Supports both array-based and linked-list implementations  
- Shows a “You Win!” message when all shapes are cleared  
- Includes a quit button to exit the program  

## Main Classes

- `WhackAShape` runs the game and handles the GUI  
- `SimpleBagInterface` defines bag behavior  
- `SimpleArrayBag` is an array-based bag implementation  
- `SimpleLinkedBag` is a linked-list-based bag implementation  
- `Node` supports the linked list structure  

## How to run

1. Open the project in Eclipse or your IDE  
2. Add the CS2 Graph Window and Data Structures libraries  
3. Make sure all files are in the `game` package  
4. Run `WhackAShape.java`  

## Why I made this

This was built for a Virginia Tech CS project to practice data structures and object oriented programming. It helped me understand how different data structures can be used in the same program and how to connect backend logic to a GUI.

## Author

Etsub Habtewold
