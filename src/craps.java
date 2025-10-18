import java.util.Random;
import java.util.Scanner;

public class craps {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        int userRoll1;
        int userRoll2;
        int userSum;
        String userChoice;

        do {
            int initialRoll1 = rand.nextInt(1,7);
            int initialRoll2 = rand.nextInt(1,7);
            int initialSum = initialRoll1 + initialRoll2;

            System.out.println("\nYou rolled a " + initialRoll1 + " and " + initialRoll2 + " (" + initialSum + ")");

            if (initialSum == 2 || initialSum == 3 || initialSum == 12){
                System.out.println("You crapped out! You lose!");
            }
            else if (initialSum == 7 || initialSum == 11) {
                System.out.println("You won with a natural!");
            }
            else {
                System.out.println(initialSum + " is the point.");

                do {
                    System.out.println("Trying for point! (" + initialSum + ")");

                    userRoll1 = rand.nextInt(1,7);
                    userRoll2 = rand.nextInt(1,7);
                    userSum = userRoll1 + userRoll2;

                    System.out.println("You rolled a " + userSum);

                    if (userSum == 7) {
                        System.out.println("Got a seven and lost.");
                    }

                    else if (userSum == initialSum) {
                        System.out.println("Made point and won!");
                    }

                } while (userSum != 7 && userSum != initialSum);
            }
            System.out.print("Play again? Y/N: ");
            userChoice = in.next();
        } while (!userChoice.equalsIgnoreCase("N"));
    }
}