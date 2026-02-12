public class Exercise10
{
    public static void main(String[] args)
    {
        // Create a Coin object
        Coin myCoin = new Coin();

        // Display the initial side facing up
        System.out.println("The side initially facing up: " + myCoin.getSideUp());

        System.out.println("Now I will flip the coin 20 times.");

        // Counters for heads and tails
        int headsCount = 0;
        int tailsCount = 0;

        // Loop to toss the coin 20 times
        for(int i = 1; i <= 20; i++)
        {
            myCoin.toss();  // Toss the coin
            System.out.println("Toss: " + myCoin.getSideUp());
		}
	}
}
