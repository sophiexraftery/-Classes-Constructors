import java.util.Scanner;
public class Exercise9
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a temperature: ");
        double temp = keyboard.nextDouble();

        // Create FreezeBoil object with user input
        FreezeBoil fb = new FreezeBoil(temp);

        System.out.println();

        // Check each substance and output messages
        if(fb.isWaterFreezing())
        {
            System.out.println("Water will freeze.");
        }
        if(fb.isWaterBoiling())
        {
            System.out.println("Water will boil.");
        }
        if(fb.isEthylFreezing())
        {
            System.out.println("Ethyl alcohol will freeze.");
        }
        if(fb.isEthylBoiling())
        {
            System.out.println("Ethyl alcohol will boil.");
        }
        if(fb.isOxygenFreezing())
        {
            System.out.println("Oxygen will freeze.");
        }
        if(fb.isOxygenBoiling())
        {
            System.out.println("Oxygen will boil.");
        }
    }
}
