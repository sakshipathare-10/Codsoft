import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int maxAttempts = 5;
        int round = 1;
        int totalScore = 0;

        System.out.println("🎮 Welcome to the Number Guessing Game!");

        boolean playAgain;
        do {
            int numberToGuess = random.nextInt(100) + 1;  
            int attemptsLeft = maxAttempts;
            boolean guessedCorrectly = false;

            System.out.println("\n🎯 Round " + round + " - Guess a number between 1 and 100");
            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int userGuess = scanner.nextInt();
                attemptsLeft--;

                if (userGuess == numberToGuess) {
                    System.out.println("✅ Correct! You guessed the number!");
                    guessedCorrectly = true;
                    totalScore += (maxAttempts - attemptsLeft); 
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("📉 Too low! Attempts left: " + attemptsLeft);
                } else {
                    System.out.println("📈 Too high! Attempts left: " + attemptsLeft);
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ You've run out of attempts! The number was: " + numberToGuess);
            }

            System.out.print("🔁 Do you want to play another round? (yes/no): ");
            String response = scanner.next().toLowerCase();
            playAgain = response.equals("yes");

            round++;

        } while (playAgain);

        System.out.println("\n🏁 Game Over! Total Rounds Played: " + (round - 1));
        System.out.println("⭐ Your Total Score (lower is better): " + totalScore);

        scanner.close();
    }
}
