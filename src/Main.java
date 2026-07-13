
import java.util.*;
public class Main{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String playAgaain;
        do{

        int secretNumber = random.nextInt(100) +1;


        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I have chosen a number between 1 and 100.");
        boolean guessedCorrectly = false;
        int attempts = 0;
        int maxAttempts = 7;


        while (!guessedCorrectly && attempts < maxAttempts) {

            System.out.println("Enter your guess: ");
            int guess = sc.nextInt();

            attempts++;

            if (guess > secretNumber) {
                System.out.println("Too High!.");
            } else if (guess < secretNumber) {
                System.out.println("Too Low!.");

            } else {
                System.out.println("Congratulations!! you guessed the correct number.");
                System.out.println("You guessed it in " + attempts + " attempts.");
                guessedCorrectly = true;
            }
        }

            if (!guessedCorrectly) {
                System.out.println("Game Over!");
                System.out.println("You have used all " + maxAttempts + " attempts.");
                System.out.println("The correct number was: " + secretNumber);
            }
            System.out.println("Do you want to play again? (Yes/No):");
            playAgaain = sc.next();

        }while (playAgaain.equalsIgnoreCase("Yes"));
        System.out.println("Thank you for playing!.");
        sc.close();

    }
}