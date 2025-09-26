import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        String[] handsigns = {"rock", "paper", "scissor"};
        int score = 0;
        int rounds = 0;
        boolean continueGame = true;

        System.out.println("Welcome to Rock-Paper-Scissors!");
        System.out.println("Choices: rock, paper, scissor");

        while (continueGame) {
            int computerChoiceIndex = random.nextInt(3);
            String computerChoice = handsigns[computerChoiceIndex];

            System.out.print("\nEnter your choice: ");
            String playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissor")) {
                System.out.println("Invalid choice. Please choose rock, paper, or scissor.");
                continue;
            }

            System.out.println("Computer chose: " + computerChoice);

            if (playerChoice.equals(computerChoice)) {
                System.out.println("It's a draw!");
            } else if (
                    (playerChoice.equals("rock") && computerChoice.equals("scissor")) ||
                            (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                            (playerChoice.equals("scissor") && computerChoice.equals("paper"))
            ) {
                System.out.println("You win!");
                score++;
            } else {
                System.out.println("You lose!");
            }

            rounds++;
            if (rounds == 5) {
                System.out.println("\nGame over! You've played 5 rounds.");
                continueGame = false;
            } else {
                System.out.print("Do you want to continue (y/n)? ");
                String response = scanner.nextLine().toLowerCase();
                if (response.equals("n")) {
                    continueGame = false;
                }
            }
        }

        System.out.println("\nYour final score is: " + score + " out of " + rounds);
        System.out.println("Thanks for playing!");
    }
}