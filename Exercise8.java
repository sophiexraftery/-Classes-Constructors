import java.util.Scanner;
public class Exercise8
{
    public static void main(String[] args)
    {
        // Create the first four customer objects
        Customer c1 = new Customer("Ada Lovelace");
        Customer c2 = new Customer("Margaret Hamilton", "123 Main Street, Dublin", 555465);
        Customer c3 = new Customer("James Gosling", 456789);
        Customer c4 = new Customer("Scott Free", "Shop Street, Galway");

        // Output the first four
        printCustomer(c1);
        printCustomer(c2);
        printCustomer(c3);
        printCustomer(c4);

        // Create a fifth customer using Scanner input
        Scanner keyboard = new Scanner(System.in);

        System.out.print("\nEnter name for customer 5: ");
        String name5 = keyboard.nextLine();

        System.out.print("Enter address for customer 5: ");
        String address5 = keyboard.nextLine();

        System.out.print("Enter phone for customer 5: ");
        long phone5 = keyboard.nextLong();

        Customer c5 = new Customer(name5, address5, phone5);

        // Output the fifth customer
        printCustomer(c5);
    }

    // =============================
    // Helper method to print customer details
    // =============================
    public static void printCustomer(Customer c)
    {
        System.out.println("\nCUSTOMER DETAILS");
        System.out.println("Name: " + c.getName());
        System.out.println("Address: " + c.getAddress());
        System.out.println("Phone Number: " + c.getPhoneNumber());
    }
}
