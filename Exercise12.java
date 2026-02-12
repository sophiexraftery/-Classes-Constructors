import java.util.Scanner;

public class Exercise12
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        // Create DiceBlackjack object
        DiceBlackjack game = new DiceBlackjack();

        String roll;

        // Loop: keep rolling for user as long as they want and total <= 21
        do
        {
            System.out.print("Roll the dice (y/n): ");
            roll = keyboard.nextLine();

            if(roll.equalsIgnoreCase("y"))
            {
                int roundPoints = game.rollTwoDice();
                game.addUserPoints(roundPoints);

                System.out.println("Points this round: " + roundPoints);
                System.out.println("Total points: " + game.getUserTotal());

                if(game.isUserBust())
                {
                    System.out.println("You went over 21!");
                    break;
                }
            }
            else if(roll.equalsIgnoreCase("n"))
            {
                break;
            }
            else
            {
                System.out.println("Please enter 'y' or 'n'.");
            }

        } while(!game.isUserBust());

        System.out.println("\nGame Over");
        System.out.println("User's Points: " + game.getUserTotal());
        System.out.println("Computer's Points: " + game.getComputerTotal());

        // Determine winner
        if(game.isUserBust())
        {
            System.out.println("Computer wins!");
        }
        else if(game.getComputerTotal() > 21 || game.getUserTotal() > game.getComputerTotal())
        {
            System.out.println("The user wins!");
        }
        else if(game.getComputerTotal() > game.getUserTotal())
        {
            System.out.println("The computer wins!");
        }
        else
        {
            System.out.println("It's a tie!");
        }
    }
}

