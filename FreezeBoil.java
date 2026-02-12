import java.util.Scanner;

public class FreezeBoil
{
    // Field
    private double temperature;

    // Constructor
    public FreezeBoil(double t)
    {
        temperature = t;
    }

    // Setter
    public void setTemperature(double t)
    {
        temperature = t;
    }

    // Getter
    public double getTemperature()
    {
        return temperature;
    }

    // Check if water freezes
    public boolean isWaterFreezing()
    {
        if(temperature <= 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    // Check if water boils
    public boolean isWaterBoiling()
    {
        if(temperature >= 100)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    // Check if ethyl alcohol freezes
    public boolean isEthylFreezing()
    {
        if(temperature <= -113)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    // Check if ethyl alcohol boils
    public boolean isEthylBoiling()
    {
        if(temperature >= 78)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    // Check if oxygen freezes
    public boolean isOxygenFreezing()
    {
        if(temperature <= -219)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    // Check if oxygen boils
    public boolean isOxygenBoiling()
    {
        if(temperature >= -188)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    // Main method to test
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a temperature: ");
        double temp = keyboard.nextDouble();

        FreezeBoil fb = new FreezeBoil(temp);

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

