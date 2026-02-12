public class Customer
{
    // Fields
    private String name;
    private String address;
    private long phoneNumber;

    // Constructors
    // 1-arg constructor (name only)
    public Customer(String name)
    {
        this.name = name;
        this.address = null;      // default
        this.phoneNumber = 0;     // default
    }

    // 2-arg constructor (name + address)
    public Customer(String name, String address)
    {
        this.name = name;
        this.address = address;
        this.phoneNumber = 0;     // default
    }

    // 2-arg constructor (name + phoneNumber)
    public Customer(String name, long phoneNumber)
    {
        this.name = name;
        this.address = "No known address"; // default
        this.phoneNumber = phoneNumber;
    }

    // 3-arg constructor (name + address + phoneNumber)
    public Customer(String name, String address, long phoneNumber)
    {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    // =============================
    // Getter and Setter methods
    // =============================

    public void setName(String n)
    {
        name = n;
    }

    public String getName()
    {
        return name;
    }

    public void setAddress(String a)
    {
        address = a;
    }

    public String getAddress()
    {
        return address;
    }

    public void setPhoneNumber(long p)
    {
        phoneNumber = p;
    }

    public long getPhoneNumber()
    {
        return phoneNumber;
    }
}
