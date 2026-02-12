public class Bike
{
    // Fields
    private double price;
    private String colour;

    // Constructor
    public Bike(double price, String colour)
    {
        this.price = price;
        this.colour = colour;
    }

    // Getter methods
    public double getPrice()
    {
        return price;
    }

    public String getColour()
    {
        return colour;
    }

    // Optional: Setter methods (if you want to change later)
    public void setPrice(double p)
    {
        price = p;
    }

    public void setColour(String c)
    {
        colour = c;
    }
}



