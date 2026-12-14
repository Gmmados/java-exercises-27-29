import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final int secretNumber = 7;
        int guess;

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Guess the secret number: ");
            guess = input.nextInt();

            while (guess != secretNumber) {
                if (guess > secretNumber) {
                    System.out.println("Too high. Try again.");
                } else {
                    System.out.println("Too low. Try again.");
                }

                System.out.print("Guess the secret number: ");
                guess = input.nextInt();
            }
        }

        System.out.println("Correct! You guessed the number.");
    }
}
