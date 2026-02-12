import java.util.Random;
public class DiceBlackjack
{
    private int userTotal;
    private int computerTotal;
    private Random rand;

    // No-arg constructor
    public DiceBlackjack()
    {
        userTotal = 0;
        rand = new Random();
        // Generate hidden total for computer
        computerTotal = rollTwoDice();
    }

    // Method to roll one 6-sided die
    public int roll()
    {
        return rand.nextInt(6) + 1; // returns 1 to 6
    }

    // Method to roll two dice and return sum
    public int rollTwoDice()
    {
        return roll() + roll();
    }

    // Method to add points to user's total
    public void addUserPoints(int points)
    {
        userTotal += points;
    }

    // Getter methods
    public int getUserTotal()
    {
        return userTotal;
    }

    public int getComputerTotal()
    {
        return computerTotal;
    }

    // Check if user has busted
    public boolean isUserBust()
    {
        return userTotal > 21;
    }
}
