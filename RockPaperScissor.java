import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {
    public static final String ROCK = "rock";
    public static final String PAPER = "paper";
    public static final String SCISSORS = "scissors";

    public static void main(String[] args) {
        String[] choices = { ROCK, PAPER, SCISSORS };

        System.out.println("Welcome to Rock, Paper, Scissors!");
        System.out.println("Type 'rock', 'paper', or 'scissors'. Type 'exit' to quit.");

        try (Scanner scanner = new Scanner(System.in)) {
            Random random = new Random();

            while (true) {
                System.out.print("\nYour choice: ");
                String playerMove = scanner.nextLine().toLowerCase();

                if (playerMove.equals("exit")) {
                    System.out.println("Thanks for playing!");
                    break;
                }

                if (!playerMove.equals(ROCK) && !playerMove.equals(PAPER) && !playerMove.equals(SCISSORS)) {
                    System.out.println("Invalid input! Please choose rock, paper, or scissors.");
                    continue;
                }

                String computerMove = choices[random.nextInt(choices.length)];
                System.out.println("Computer chose: " + computerMove);

                if (computerMove.equals(playerMove)) {
                    System.out.println("It's a tie!");
                } else if ((computerMove.equals(ROCK) && playerMove.equals(PAPER)) ||
                        (computerMove.equals(SCISSORS) && playerMove.equals(ROCK)) ||
                        (computerMove.equals(PAPER) && playerMove.equals(SCISSORS))) {
                    System.out.println("You win!");
                } else {
                    System.out.println("Computer wins!");
                }
            }

        }
    }
}
