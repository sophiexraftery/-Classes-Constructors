public class Exercise3
{
    public static void main(String[] args)
    {
        // Create 4 Employee objects
        Employee emp1 = new Employee("Donald", 45);
        Employee emp2 = new Employee("Alice", 30);
        Employee emp3 = new Employee("Bob", 25);
        Employee emp4 = new Employee("Charlie", 35);

        // Print details of each employee using getter methods
        System.out.println("Employee 1: " + emp1.getName() + ", Age: " + emp1.getAge());
        System.out.println("Employee 2: " + emp2.getName() + ", Age: " + emp2.getAge());
        System.out.println("Employee 3: " + emp3.getName() + ", Age: " + emp3.getAge());
        System.out.println("Employee 4: " + emp4.getName() + ", Age: " + emp4.getAge());
    }
}