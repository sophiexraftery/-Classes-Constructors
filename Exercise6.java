public class Exercise6
{
    public static void main(String[] args)
    {
        // Create 5 Car objects as described
        Car car1 = new Car();
        Car car2 = new Car("Toyota", "Corolla", 1.4, 2019, "Red");
        Car car3 = new Car("Skoda", "Octavia", 1.9, 2019, "Gold");
        Car car4 = new Car("Toyota", "Avensis", "Green");
        Car car5 = new Car("Nissan", "Qashqai", 1.6, 2012, "Black");

        // Output details of each car
        printCar(car1, "CAR 1");
        printCar(car2, "CAR 2");
        printCar(car3, "CAR 3");
        printCar(car4, "CAR 4");
        printCar(car5, "CAR 5");
    }

    // Helper method to print car details
    public static void printCar(Car car, String title)
    {
        System.out.println("----------- " + title + " --------------");
        System.out.println("Make: " + car.getMake());
        System.out.println("Model: " + car.getModel());
        System.out.println("Colour: " + car.getColour());
        System.out.println("Engine Size: " + car.getEngineSize());
        System.out.println("Year: " + car.getYear());
        System.out.println();
    }
}
