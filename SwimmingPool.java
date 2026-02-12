public class SwimmingPool
{
    // Fields
    private double length;
    private double width;
    private double depth;

    // Constructor
    public SwimmingPool(double l, double w, double d)
    {
        length = l;
        width = w;
        depth = d;
    }

    // Getter methods
    public double getLength()
    {
        return length;
    }

    public double getWidth()
    {
        return width;
    }

    public double getDepth()
    {
        return depth;
    }

    // Method to calculate water capacity in litres
    public double calculateCapacity()
    {
        return length * width * depth * 1000; // litres
    }
}
