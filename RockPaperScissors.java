import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    private static final String[] CHOICES = {"rock", "paper", "scissors"};

    public static void main(String[] args) {
        Random random = new Random();
        int playerScore = 0;
        int computerScore = 0;

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Rock Paper Scissors");
            System.out.println("Type rock, paper, scissors, or quit.");

            while (true) {
                System.out.print("\nYour move: ");
                String playerChoice = scanner.nextLine().trim().toLowerCase();

                if (playerChoice.equals("quit")) {
                    break;
                }

                if (!isValidChoice(playerChoice)) {
                    System.out.println("Please enter rock, paper, scissors, or quit.");
                    continue;
                }

                String computerChoice = CHOICES[random.nextInt(CHOICES.length)];
                System.out.println("Computer chose: " + computerChoice);

                if (playerChoice.equals(computerChoice)) {
                    System.out.println("It's a draw!");
                } else if (playerWins(playerChoice, computerChoice)) {
                    playerScore++;
                    System.out.println("You win this round!");
                } else {
                    computerScore++;
                    System.out.println("Computer wins this round!");
                }

                System.out.println("Score — You: " + playerScore + ", Computer: " + computerScore);
            }
        }

        System.out.println("\nFinal score — You: " + playerScore + ", Computer: " + computerScore);
        System.out.println("Thanks for playing!");
    }

    private static boolean isValidChoice(String choice) {
        for (String validChoice : CHOICES) {
            if (validChoice.equals(choice)) {
                return true;
            }
        }
        return false;
    }

    private static boolean playerWins(String player, String computer) {
        return (player.equals("rock") && computer.equals("scissors"))
                || (player.equals("paper") && computer.equals("rock"))
                || (player.equals("scissors") && computer.equals("paper"));
    }
}
