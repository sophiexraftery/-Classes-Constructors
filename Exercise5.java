public class Exercise5
{
    public static void main(String[] args)
    {
        // Create students using different constructors
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob", "Smith");
        Student s3 = new Student();  // No-argument constructor

        // Print student 1
        System.out.println(s1.getFirstname());
        System.out.println(s1.getSurname());
        System.out.println(s1.getAge());
        System.out.println(); // Blank line

        // Print student 2
        System.out.println(s2.getFirstname());
        System.out.println(s2.getSurname());
        System.out.println(s2.getAge());
        System.out.println(); // Blank line

        // Print student 3
        System.out.println(s3.getFirstname());
        System.out.println(s3.getSurname());
        System.out.println(s3.getAge());
    }
}
