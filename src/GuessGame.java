import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // secret number
        int secret = random.nextInt(11);
        int tries = 0;

        System.out.println("I picked a number from 0 to 10. Can you guess it?");

        while (true) {
            System.out.print("Your guess (0-10): ");

            // safety check
            if (!sc.hasNextInt()) {
                System.out.println("Please type a whole number.");
                sc.next(); 
                continue;
            }

            int guess = sc.nextInt();
            tries++;

            // compare
            if (guess == secret) {
                System.out.println("Correct! You needed " + tries + " attempts.");
                break; 
            } else if (guess > secret) {
                System.out.println("Try a smaller number.");
            } else { 
                System.out.println("Try a bigger number.");
            }
        }
        sc.close();
    }
}
