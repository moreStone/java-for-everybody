import java.util.InputMismatchException; // Import class for handling invalid input
import java.util.Random;
import java.util.Scanner;

public class GuessGame {

    // Constants for the range of numbers
    private static final int MIN = 1;
    private static final int MAX = 100;

    public static void RunGuessGame(String[] args) {

        Scanner input = new Scanner(System.in);

        // let users select a difficulty level:
        try {
            System.out.println("Choose a difficulty level: ");
            System.out.println("1. Easy (1-50)");
            System.out.println("2. Medium (1-100)");
            System.out.println("3. Hard (1-200)");
            int difficulty = input.nextInt();

            int max = MAX;
            switch (difficulty) {
                case 1:
                    max = 50;
                    break;
                case 2:
                    max = 100;
                    break;
                case 3:
                    max = 200;
                    break;
                default:
                    System.out.println("Invalid choice. Defaulting to Medium.");
                    max = 100;
            }

            // Main game loop allowing the user to play multiple times
            while (true) {
                playGame(input, max);
                if (!playAgain(input)) {
                    return;
                }
            }
            // Note: do not close the Scanner here. It wraps System.in,
            // which is shared with the main menu.

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Runs the game where the user has to guess the number.
     * @param input the Scanner used to read user input
     * @param max   the upper bound of the number range for this round
     */
    private static void playGame(Scanner input, int max) {
        Random rand = new Random();
        int randomNumber = rand.nextInt(max - MIN + 1) + MIN; // Generate a random number in the range [MIN, max]
        int guess;
        int numGuesses = 0;
        boolean correct = false;

        System.out.print("Guess a number between " + MIN + " and " + max + ": ");

        while (!correct) {
            try {
                guess = input.nextInt(); // Read user input
                numGuesses++;

                if (guess == randomNumber) {
                    System.out.println("Congratulations! You guessed the number in " + numGuesses + " guesses.");
                    correct = true;
                } else if (guess < randomNumber) {
                    System.out.print("Too low, try again:"); // Hint if the guess is too low
                } else {
                    System.out.print("Too high, try again:"); // Hint if the guess is too high
                }

            } catch (InputMismatchException e) {
                // Handle the case where the input is not a valid number
                System.out.print("Invalid input. Please enter a valid number between " + MIN + " and " + max + ".");
                input.next(); // Clear the invalid input
            }
        }
    }

    /**
     * Asks the user if they want to play again.
     * @param input the Scanner used to read user input
     * @return true if the user wants to play again; false otherwise.
     */
    private static boolean playAgain(Scanner input) {
        while (true) {
            System.out.print("Do you want to play again? (yes/no): ");
            String response = input.next().trim().toLowerCase();
            if (response.equals("yes") || response.equals("y")) {
                return true;
            } else if (response.equals("no") || response.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid response. Please type 'yes' or 'no'.");
            }
        }
    }
}
