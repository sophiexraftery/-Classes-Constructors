public class Exercise11
{
    public static void main(String[] args)
    {
        // Create three Circle objects
        Circle a = new Circle(); // default radius = 1
        Circle b = new Circle(); // will assign large radius
        Circle c = new Circle(); // will keep default radius

        // Assign different radius values using setRadius
        a.setRadius(1.5);    // small radius
        b.setRadius(1500.0); // large radius
        // c keeps default radius 1

        // Display values for all circles
        System.out.println("The area of a is " + a.getArea());
        System.out.println("The diameter of a is " + a.getDiameter());

        System.out.println("The area of b is " + b.getArea());
        System.out.println("The diameter of b is " + b.getDiameter());

        System.out.println("The area of c is " + c.getArea());
        System.out.println("The diameter of c is " + c.getDiameter());
    }
}
