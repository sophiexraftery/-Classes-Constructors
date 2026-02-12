public class Car
{
    // Fields
    private String make;
    private String model;
    private double engineSize;
    private int year;
    private String colour;

    // No-argument constructor
    public Car()
    {
        make = null;
        model = null;
        engineSize = 0.0;
        year = 0;
        colour = null;
    }

    // 3-argument constructor
    public Car(String make, String model, String colour)
    {
        this.make = make;
        this.model = model;
        this.colour = colour;
        engineSize = 0.0;
        year = 0;
    }

    // 5-argument constructor
    public Car(String make, String model, double engineSize, int year, String colour)
    {
        this.make = make;
        this.model = model;
        this.engineSize = engineSize;
        this.year = year;
        this.colour = colour;
    }

    // Getters
    public String getMake() { return make; }
    public String getModel() { return model; }
    public double getEngineSize() { return engineSize; }
    public int getYear() { return year; }
    public String getColour() { return colour; }

    // Setters
    public void setMake(String make) { this.make = make; }
    public void setModel(String model) { this.model = model; }
    public void setEngineSize(double engineSize) { this.engineSize = engineSize; }
    public void setYear(int year) { this.year = year; }
    public void setColour(String colour) { this.colour = colour; }
}

