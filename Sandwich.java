public class Sandwich
{
    // Fields
    private String mainIngredient;
    private String breadType;
    private double price;

    // No-arguments constructor
    public Sandwich()
    {
        mainIngredient = "Cheese";
        breadType = "Sliced White";
        price = 3.50;
    }

    // 3-arguments constructor
    public Sandwich(String ingredient, String bread, double p)
    {
        mainIngredient = ingredient;
        breadType = bread;
        price = p;
    }

    // 1-argument constructor for mainIngredient
    public Sandwich(String ingredient)
    {
        mainIngredient = ingredient;
        breadType = null; // default
        price = 0.0;      // default
    }

    // 1-argument constructor for price
    public Sandwich(double p)
    {
        mainIngredient = null; // default
        breadType = null;      // default
        price = p;
    }

    // Setter and Getter methods
    public void setMainIngredient(String ingredient)
    {
        mainIngredient = ingredient;
    }

    public String getMainIngredient()
    {
        return mainIngredient;
    }

    public void setBreadType(String bread)
    {
        breadType = bread;
    }

    public String getBreadType()
    {
        return breadType;
    }

    public void setPrice(double p)
    {
        price = p;
    }

    public double getPrice()
    {
        return price;
    }
}
