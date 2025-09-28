package tracker;

//Enum for categories with user-friendly names
public enum Category 
{
    HOUSING_UTILITIES("Housing & Utilities"),
    FOOD_GROCERIES("Food & Groceries"),
    TRANSPORTATION("Transportation"),
    PERSONAL_HEALTH("Personal & Health"),
    LIFESTYLE_LEISURE("Lifestyle & Leisure");

    private final String displayName;

    // Constructor
    Category(String displayName) 
    {
        this.displayName = displayName;
    }

    @Override
    public String toString() 
    {
        return displayName;
    }
    
}