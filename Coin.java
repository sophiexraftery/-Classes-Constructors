import java.util.Random;
public class Coin
{
    // Field to store which side is facing up
    private String sideUp;

    // No-argument constructor - randomly sets sideUp to "heads" or "tails"
    public Coin()
    {
        toss();  // Use toss method to randomly set the side
    }

    // Method to toss the coin and randomly set sideUp
    public void toss()
    {
        Random rand = new Random();
        if(rand.nextInt(2) == 0)  // 0 or 1
        {
            sideUp = "heads";
        }
        else
        {
            sideUp = "tails";
        }
    }

    // Getter method to return the side currently facing up
    public String getSideUp()
    {
        return sideUp;
    }
}
