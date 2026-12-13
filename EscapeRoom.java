/*
 * Problem 1: Escape Room
 * 
 * V1.0
 * 10/10/2019
 * Copyright(c) 2019 PLTW to present. All rights reserved
 */
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * around walls and invisible traps and pick up all the prizes.
 */
public class EscapeRoom {
  public static void main(String[] args) {
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    System.out.println("Type in 'help' or '?' for controls.");
    GameGUI game = new GameGUI();
    game.createBoard();
    int m = 60;
    int px = 0;
    int py = 0;
    int score = 0;
    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
      "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
      "pickup", "p", "quit", "q", "replay", "help", "?"};
    boolean play = true;
    while (play) {
      System.out.println("Enter command:");
      String input = UserInput.getValidInput(validCommands);
      if (input.equals("right") || input.equals("r")) {
        if (game.isTrap(m, 0)) {
          score += game.springTrap(m, 0);
        }
        px = px + m;
        score += game.movePlayer(m, 0);
      } else if (input.equals("left") || input.equals("l")) {
        if (game.isTrap(-m, 0)) {
          score += game.springTrap(-m, 0);
        }
        px = px - m;
        score += game.movePlayer(-m, 0);
      } else if (input.equals("up") || input.equals("u")) {
        if (game.isTrap(0, -m)) {
          score += game.springTrap(0, -m);
        }
        py = py - m;
        score += game.movePlayer(0, -m);
      } else if (input.equals("down") || input.equals("d")) {
        if (game.isTrap(0, m)) {
          score += game.springTrap(0, m);
        }
        py = py + m;
        score += game.movePlayer(0, m);
      } else if (input.equals("jump") || input.equals("jr")) {
        px = px + 2 * m;
        score += game.movePlayer(2 * m, 0);
      } else if (input.equals("jumpleft") || input.equals("jl")) {
        px = px - 2 * m;
        score += game.movePlayer(-2 * m, 0);
      } else if (input.equals("jumpup") || input.equals("ju")) {
        py = py - 2 * m;
        score += game.movePlayer(0, -2 * m);
      } else if (input.equals("jumpdown") || input.equals("jd")) {
        py = py + 2 * m;
        score += game.movePlayer(0, 2 * m);
      } else if (input.equals("pickup") || input.equals("p")) {
        score += game.pickupPrize();
      } else if (input.equals("quit") || input.equals("q")) {
        play = false;
      } else if (input.equals("replay")) {
        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());
        score += game.replay();
        px = 0;
        py = 0;
      } else if (input.equals("help") || input.equals("?")) {
        System.out.println("Commands: Type right or r to go right");
        System.out.println("          left or l to go left ");
        System.out.println("          up or u to go up ");
        System.out.println("          down or d to go down ");
        System.out.println("          jumpup or ju to go up 2 spaces ");
        System.out.println("          jumpright or jr to go right 2 spaces ");
        System.out.println("          jumpleft or jl to go left 2 spaces ");
        System.out.println("          jumpdown or jd to go down 2 spaces ");
        System.out.println("          quit or q to end game ");
        System.out.println("          replay to restart the game ");
      }
    }
    score += game.endGame();
    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
    in.close();
  }
}
