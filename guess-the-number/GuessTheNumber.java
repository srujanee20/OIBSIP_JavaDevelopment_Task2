import java.util.Scanner;
import java.util.Random;

class GuessTheNumber {
    public static void main(String[] args) {

        Random random = new Random();

        try (Scanner sc = new Scanner(System.in)) {

            boolean keepPlaying = true;    
            int totalPoint = 0;
            int totalRoundPlayed = 0;
            int winningRoundCount = 0;

            System.out.println("=============================================");
            System.out.println("    WELCOME TO THE GUESS THE NUMBER GAME!    ");
            System.out.println("=============================================");

            while (keepPlaying) {
                totalRoundPlayed++;

                int point = runSingleRound(sc, random);
                if (point > 0) {
                    winningRoundCount++;
                }

                totalPoint += point;

                // CURRENT SCORE
                System.out.println(String.format("Point Scored in the current round: %d", point));
                
                // KEEP PLAYING
                System.out.println("Do you want to continue playing ? (yes/no)");
                String response = sc.next();
                keepPlaying = response.trim().equalsIgnoreCase("yes") ? true : false;
            }

            // SCOREBOARD;

            System.out.println("=============================================");
            System.out.println("                  SCOREBOARD                 ");
            System.out.println("=============================================");
            System.out.println(String.format("Total Round Played: %d | Total Round Won: %d", totalRoundPlayed, winningRoundCount));
            System.out.println(String.format("Total Point Scored: %d", totalPoint));
            System.out.println("Thank you for playing! Goodbye!");
            System.out.println("=============================================");
        
        }
        
    }

    private static int runSingleRound(Scanner sc, Random random) {
        System.out.println("I'm thinking of a number between 1 and 100");
        System.out.println(String.format("You have %d attempts per round. Let's see how well you do!", 7));

        int currentRoundPoint = 0;
        int attempt = 7;
        int guess;
        int randomTarget = random.nextInt(100) + 1;

        // GUESSING LOOP
        do {
            System.out.println(String.format("Enter Your Guess (Attempt %d)", 8 - attempt));
            guess = sc.nextInt();
            if (guess == randomTarget) {
                System.out.println("YOU GOT ME !!!");
                break;
            } else {
                higherOrLowerThanTarget(guess, randomTarget, attempt);
            }
            attempt--;
        } while (attempt != 0);
        
        currentRoundPoint = attempt * 10;
        return currentRoundPoint;
    }

    private static void higherOrLowerThanTarget(int guess, int randomTarget, int attempt) {
        if (attempt == 1)
            System.out.println("OPPS! Out Of Attempts!");
        else if (guess > randomTarget) {
            System.out.println("Too HIGH! Try a lower number.");
        } else {
            System.out.println("Too LOW! Try a higher number.");
        }
    }
}