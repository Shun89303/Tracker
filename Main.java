package tracker;

import java.util.*;

public class Main 
{

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        boolean exit = false;
        
        while (!exit) 
        {
            // Display menu with spacing
            System.out.println("\n------------------------");
            System.out.println("Expense Tracker Menu");
            System.out.println("1. Add new expense");
            System.out.println("2. View all expenses (order added)");
            System.out.println("3. View expenses by category (filter specific category)");
            System.out.println("4. View all expenses sorted by category (A–Z)");
            System.out.println("5. View all expenses sorted by amount (low → high)");
            System.out.println("6. View total spent");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = -1;
            try 
            {
                choice = scanner.nextInt();
            } 
            catch (InputMismatchException e) 
            {
                System.out.println("\nInvalid input! Please enter a number.\n");
                scanner.nextLine(); // consume invalid input
                continue;
            }
            scanner.nextLine(); // consume newline

            switch (choice) 
            {
                case 1:
                    System.out.println();
                    // Loop until valid category
                    Category category = null;
                    while (category == null) 
                    {
                        System.out.println("Choose category:");
                        for (int i = 0; i < Category.values().length; i++) 
                        {
                            System.out.println((i + 1) + ". " + Category.values()[i]);
                        }
                        System.out.print("Enter category number: ");

                        int catChoice = -1;
                        try 
                        {
                            catChoice = scanner.nextInt();
                        } 
                        catch (InputMismatchException e) 
                        {
                            System.out.println("\nInvalid input! Please enter a number.\n");
                            scanner.nextLine();
                            continue;
                        }
                        scanner.nextLine(); // consume newline

                        if (catChoice < 1 || catChoice > Category.values().length) 
                        {
                            System.out.println("\nInvalid category choice. Try again.\n");
                            continue;
                        }

                        category = Category.values()[catChoice - 1]; // valid choice
                    }

                    // Loop until valid amount
                    double amount = 0;
                    while (true) 
                    {
                        System.out.print("Enter amount: ");
                        try 
                        {
                            amount = scanner.nextDouble();
                            scanner.nextLine();
                            if (amount <= 0) 
                            {
                                System.out.println("\nAmount must be greater than 0. Try again.\n");
                                continue;
                            }
                            break; // valid positive number
                        } 
                        catch (InputMismatchException e) 
                        {
                            System.out.println("\nInvalid input! Please enter a valid number.\n");
                            scanner.nextLine();
                        }
                    }

                    Expense expense = new Expense(category, amount);
                    manager.addExpense(expense);
                    System.out.println("\nExpense added successfully!\n");
                    break;

                case 2:
                    System.out.println();
                    manager.viewAllExpenses();
                    System.out.println();
                    break;

                case 3:
                    System.out.println();
                    // Loop until valid category for filtering
                    Category filterCategory = null;
                    while (filterCategory == null) 
                    {
                        System.out.println("Choose category to filter:");
                        for (int i = 0; i < Category.values().length; i++) 
                        {
                            System.out.println((i + 1) + ". " + Category.values()[i]);
                        }
                        System.out.print("Enter category number: ");

                        int filterChoice = -1;
                        try 
                        {
                            filterChoice = scanner.nextInt();
                        } 
                        catch (InputMismatchException e) 
                        {
                            System.out.println("\nInvalid input! Please enter a number.\n");
                            scanner.nextLine();
                            continue;
                        }
                        scanner.nextLine();

                        if (filterChoice < 1 || filterChoice > Category.values().length) 
                        {
                            System.out.println("\nInvalid category choice. Try again.\n");
                            continue;
                        }

                        filterCategory = Category.values()[filterChoice - 1];
                    }

                    manager.viewExpensesByCategory(filterCategory);
                    System.out.println();
                    break;

                case 4:
                    System.out.println();
                    manager.viewExpensesSortedByCategory();
                    System.out.println();
                    break;

                case 5:
                    System.out.println();
                    manager.viewExpensesSortedByAmount();
                    System.out.println();
                    break;

                case 6:
                    System.out.println();
                    double total = manager.calculateTotal();
                    // Format total nicely
                    System.out.println("Total spent: $" + String.format("%,.2f", total));
                    System.out.println();
                    break;

                case 7:
                    exit = true;
                    System.out.println("\nExiting Expense Tracker. Goodbye!\n");
                    break;

                default:
                    System.out.println("\nInvalid option. Please try again.\n");
            }
        }

        scanner.close();
	}

}