public class Exercise7
{
    public static void main(String[] args)
    {
        // Create 5 sandwich objects using different constructors
        Sandwich s1 = new Sandwich("Tuna", "Wheat", 4.99);  // 3-arg constructor
        Sandwich s2 = new Sandwich("Tuna", "Brown", 2.99);  // 3-arg constructor
        Sandwich s3 = new Sandwich("Cheese");               // 1-arg main ingredient
        Sandwich s4 = new Sandwich(3.99);                   // 1-arg price constructor
        Sandwich s5 = new Sandwich();                       // no-args constructor

        // Output results exactly as required
        System.out.println("Sandwich 1: You have ordered a " + s1.getMainIngredient()
            + " sandwich on " + s1.getBreadType() + " bread, and the price is " + s1.getPrice());

        System.out.println("Sandwich 2: You have ordered a " + s2.getMainIngredient()
            + " sandwich on " + s2.getBreadType() + " bread, and the price is " + s2.getPrice());

        System.out.println("Sandwich 3: You have ordered a " + s3.getMainIngredient()
            + " sandwich on " + s3.getBreadType() + " bread, and the price is " + s3.getPrice());

        System.out.println("Sandwich 4: You have ordered a " + s4.getMainIngredient()
            + " sandwich on " + s4.getBreadType() + " bread, and the price is " + s4.getPrice());

        System.out.println("Sandwich 5: You have ordered a " + s5.getMainIngredient()
            + " sandwich on " + s5.getBreadType() + " bread, and the price is " + s5.getPrice());
    }
}
