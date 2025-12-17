import java.util.Random;
import java.util.Scanner;

public class RockPaperScissorsAdvanced {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        boolean playAgain = true;

        System.out.println("🎮 Welcome to Rock Paper Scissors (Best of 5)");

        while (playAgain) {

            int userScore = 0;
            int computerScore = 0;
            int round = 1;

            while (userScore < 3 && computerScore < 3) {

                System.out.println("\nRound " + round);
                System.out.print("Enter rock, paper, or scissors: ");
                String userChoice = sc.nextLine().toLowerCase();

                if (!userChoice.equals("rock") &&
                    !userChoice.equals("paper") &&
                    !userChoice.equals("scissors")) {

                    System.out.println("❌ Invalid choice! Try again.");
                    continue;
                }

                String computerChoice = choices[random.nextInt(3)];
                System.out.println("Computer chose: " + computerChoice);

                if (userChoice.equals(computerChoice)) {
                    System.out.println("🤝 It's a tie!");
                }
                else if (
                        (userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                        (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                        (userChoice.equals("scissors") && computerChoice.equals("paper"))
                ) {
                    System.out.println("🎉 You win this round!");
                    userScore++;
                }
                else {
                    System.out.println("💻 Computer wins this round!");
                    computerScore++;
                }

                System.out.println("Score → You: " + userScore + " | Computer: " + computerScore);
                round++;
            }

            // Final Result
            System.out.println("\n🏆 FINAL RESULT");
            if (userScore == 3) {
                System.out.println("🎉 Congratulations! You won Best of 5!");
            } else {
                System.out.println("💻 Computer won Best of 5!");
            }

            // Play Again?
            System.out.print("\nDo you want to play again? (yes/no): ");
            String answer = sc.nextLine().toLowerCase();
            playAgain = answer.equals("yes");
        }

        System.out.println("\n👋 Thanks for playing!");
        sc.close();
    }
}

Output :
󎮠Welcome to Rock Paper Scissors (Best of 5)
Round 1
Enter rock, paper, or scissors: rock 
Computer chose: scissors
󎉠You win this round!
Score → You: 1 | Computer: 0 
Round 2
Enter rock, paper, or scissors: paper
Computer chose: scissors 
󒻠Computer wins this round! 
Score → You: 1 | Computer: 1
Round 3
Enter rock, paper, or scissors: scissors 
Computer chose: scissors It's a tie! 󤝠
Score → You: 1 | Computer: 1
Round 4 
Enter rock, paper, or scissors: rock
Computer chose: scissors
󎉠You win this round! 
Score → You: 2 | Computer: 1 
Round 5 Enter rock, paper, or scissors: paper 
Computer chose: rock 󎉠You win this round!
Score → You: 3 | Computer: 1 
󏆠FINAL RESULT 󎉠Congratulations! You won Best of 5!
Do you want to play again? (yes/no): no 
󑋠Thanks for playing!
