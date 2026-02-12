public class Student
{
    // Fields
    private String firstname;
    private String surname;
    private int age;

    // Constructor 1: Accepts first name only
    public Student(String firstname)
    {
        this.firstname = firstname;
        this.surname = null;  // Surname is not provided
        this.age = 0;         // Default age
    }

    // Constructor 2: Accepts first name and surname
    public Student(String firstname, String surname)
    {
        this.firstname = firstname;
        this.surname = surname;
        this.age = 0;         // Default age
    }

    // Constructor 3: No arguments
    public Student()
    {
        this.firstname = "No name provided";
        this.surname = "No name provided";
        this.age = 0;
    }

    // Getter methods
    public String getFirstname()
    {
        return firstname;
    }

    public String getSurname()
    {
        return surname;
    }

    public int getAge()
    {
        return age;
    }

    // Setter methods
    public void setFirstname(String firstname)
    {
        this.firstname = firstname;
    }

    public void setSurname(String surname)
    {
        this.surname = surname;
    }

    public void setAge(int age)
    {
        this.age = age;
    }
}


