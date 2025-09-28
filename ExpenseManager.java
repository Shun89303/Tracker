package tracker;

import java.util.*;

public class ExpenseManager 
{
	private List<Expense> expenses;  // stores all Expense objects
	
	// Constructor
    public ExpenseManager() 
    {
        expenses = new ArrayList<>();
    }
    
    // 1. Add expense
    public void addExpense(Expense expense) {
        expenses.add(expense);
        System.out.println("Expense added: " + expense);
    }
	
    // 2. View all expenses
    public void viewAllExpenses() 
    {
        if (expenses.isEmpty()) 
        {
            System.out.println("No expenses recorded.");
            return;
        }
        System.out.println("All Expenses:");
        for (Expense e : expenses) 
        {
            System.out.println(e);
        }
    }
    
    // 3. View expenses by a specific category (filter only)
    public void viewExpensesByCategory(Category category) 
    {
        boolean found = false;
        System.out.println("\nExpenses in category: " + category);
        for (Expense e : expenses) 
        {
            if (e.getCategory() == category) 
            {
                System.out.println(e);
                found = true;
            }
        }
        if (!found) 
        {
            System.out.println("No expenses found in this category.");
        }
    }
    
    // 4. View expenses sorted by category (A–Z)
    public void viewExpensesSortedByCategory() 
    {
        if (expenses.isEmpty()) 
        {
            System.out.println("No expenses recorded.");
            return;
        }
        List<Expense> sortedList = new ArrayList<>(expenses); // copy list
        Collections.sort(sortedList, new CategoryComparator()); // use comparator

        System.out.println("Expenses sorted by category (A–Z):");
        for (Expense e : sortedList) 
        {
            System.out.println(e);
        }
    }
    
    // 5. View expenses sorted by amount (low → high)
    public void viewExpensesSortedByAmount() 
    {
        if (expenses.isEmpty()) 
        {
            System.out.println("No expenses recorded.");
            return;
        }
        List<Expense> sortedList = new ArrayList<>(expenses); // copy list
        Collections.sort(sortedList, new AmountComparator()); // use comparator

        System.out.println("Expenses sorted by amount (low → high):");
        for (Expense e : sortedList) 
        {
            System.out.println(e);
        }
    }
    
    // 6. Calculate total expenses
    public double calculateTotal() 
    {
        double total = 0;
        for (Expense e : expenses) 
        {
            total += e.getAmount();
        }
        return total;
    }
}