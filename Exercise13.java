public class Exercise13
{
    public static void main(String[] args)
    {
        // Create swimming pool object
        SwimmingPool pool = new SwimmingPool(10.0, 5.0, 3.0);

        // Output pool data
        System.out.println("Pool data:");
        System.out.println("   Length: " + pool.getLength());
        System.out.println("   Width: " + pool.getWidth());
        System.out.println("   Depth: " + pool.getDepth());
        System.out.println("   Total pool capacity: " + pool.calculateCapacity());
    }
}
