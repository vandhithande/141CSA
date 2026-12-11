/*
* Problem 1: Escape Room
*
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/

// DESCRIPTION:
// Purpose of program: Play an escape room game where the player moves across a board
// we are doing this by reading commands from the user and moving the player with if / else if statements
// along with keeping a running score that goes up for each move and down for hitting a wall or the edge
// Program will print the score after every move
// Program is meant to demonstrate Strings with .equals(), compound Boolean expressions, and calling GameGUI methods


import java.util.Scanner;

public class EscapeRoom {

    public static void main(String[] args) {

        // welcome message- Vandhith
        System.out.println("Welcome to EscapeRoom!");
        System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
        System.out.println("pick up all the prizes.\n");

        // creating the game board
        GameGUI game = new GameGUI();
        game.createBoard();

        // size of one move
        int m = 60;
        // starting score
        int score = 0;

        // list of valid commands
        Scanner in = new Scanner(System.in);
        String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
        "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
        "pickup", "p", "quit", "q", "replay", "help", "?"};


        // Command loop- Vandhith
        boolean play = true;
        while (play) {

            // getting a valid command from the user
            System.out.print("Enter command: ");
            String input = UserInput.getValidInput(validCommands);

            // distance to move this turn (stays 0 if the command is not a move)
            int dx = 0;
            int dy = 0;

            // setting the distance based on the command
            if (input.equals("right") || input.equals("r")) {
                dx = m;
            } else if (input.equals("left") || input.equals("l")) {
                dx = -m;
            } else if (input.equals("up") || input.equals("u")) {
                dy = -m;
            } else if (input.equals("down") || input.equals("d")) {
                dy = m;


            // Jump- Fyeha
            // jumping over 1 space, so the distance is 2 moves
            } else if (input.equals("jump") || input.equals("jr")) {
                dx = 2 * m;
            } else if (input.equals("jumpleft") || input.equals("jl")) {
                dx = -2 * m;
            } else if (input.equals("jumpup") || input.equals("ju")) {
                dy = -2 * m;
            } else if (input.equals("jumpdown") || input.equals("jd")) {
                dy = 2 * m;


            // Pickup- Vandhith
            // picking up a prize, pickupPrize returns points or a penalty
            } else if (input.equals("pickup") || input.equals("p")) {
                score += game.pickupPrize();


            // Help- Vandhith
            // showing all valid commands without changing the score
            } else if (input.equals("help") || input.equals("?")) {
                System.out.println("Commands: right(r) left(l) up(u) down(d)");
                System.out.println("jump(jr) jumpleft(jl) jumpup(ju) jumpdown(jd)");
                System.out.println("pickup(p) replay quit(q) help(?)");


            // Replay- Fyeha
            // showing the steps and score, then resetting the board
            } else if (input.equals("replay")) {
                System.out.print("Steps: ");
                System.out.println(game.getSteps());
                score += game.replay();
                System.out.print("Score: ");
                System.out.println(score);


            // Quit- Vandhith
            // ending the loop when the user quits
            } else if (input.equals("quit") || input.equals("q")) {
                play = false;


            // Invalid input- Fyeha
            // taking a point off for a command that is not recognized
            } else {
                score -= 1;
            }


            // Movement and score- Vandhith
            // checking that the command was a move
            if (dx != 0 || dy != 0) {
                // Trap- Vandhith
                // springing a trap if one is where the player will land
                if (game.isTrap(dx, dy)) {
                    score += game.springTrap(dx, dy);
                }

                // moving the player, movePlayer returns a penalty if a wall or edge is hit
                score += game.movePlayer(dx, dy);
                // adding 1 point for the move
                score++;

                // Wall and edge test- Fyeha
                // printing the score after the move to show any penalty
                System.out.print("Score: ");
                System.out.println(score);
            }
        }


        // ending the game and adding the end score
        score += game.endGame();

        // printing the final score and steps
        System.out.print("\nFinal score: ");
        System.out.println(score);
        System.out.print("Steps: ");
        System.out.println(game.getSteps());
    }
}
