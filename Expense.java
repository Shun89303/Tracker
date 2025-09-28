package tracker;

public class Expense 
{
	private static int idCounter = 1;  // auto-increment id
    private int id;
    private Category category;
    private double amount;

    // Constructor
    public Expense(Category category, double amount) 
    {
        this.id = idCounter++;
        this.category = category;
        this.amount = amount;
    }

    // Getters and setters
    public int getId() 
    {
        return id;
    }

    public Category getCategory() 
    {
        return category;
    }

    public void setCategory(Category category) 
    {
        this.category = category;
    }

    public double getAmount() 
    {
        return amount;
    }

    public void setAmount(double amount) 
    {
        this.amount = amount;
    }

    // toString with friendly formatting
    @Override
    public String toString() 
    {
        return String.format("%d. %-20s $%,.2f", id, category, amount);
        // %-20s → left-align category in 20-character width
        // $%,.2f → format with commas and 2 decimal places
    }
    
}