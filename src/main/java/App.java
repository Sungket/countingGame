import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Boolean wantsToPlay = true;

        while (wantsToPlay) {

            int i = 0;

            while (i < 3) {
                int score = i;
                System.out.println("Your current score is: " + score);

                int randomNum = 1 + (int) (Math.random() * 48);
                System.out.println(randomNum);

                boolean hasWon = false;

                while (!hasWon) {
                    Scanner input = new Scanner(System.in);
                    System.out.print("Enter a number: ");

                    int number = input.nextInt();
                    System.out.println(number);

                    if (number == randomNum) {
                        hasWon = true;

                    } else if (number > randomNum) {
                        System.out.println("The number is greater than the random number");
                    } else if (number < randomNum) {
                        System.out.println("The number is less than the random number");
                    }
                }
                i++;
            }
            System.out.println("You won! Want to play again?");
            Scanner response = new Scanner(System.in);

            if (response.nextLine().equalsIgnoreCase("yes")) {
                wantsToPlay = true;
            } else {
                wantsToPlay = false;
            }
        }
        System.out.println("Thanks for playing!");
    }
}
