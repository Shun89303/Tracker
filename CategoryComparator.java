package tracker;

import java.util.*;

public class CategoryComparator implements Comparator<Expense>
{
	
	@Override
    public int compare(Expense e1, Expense e2) 
	{
        // Compare the string representation of category
        return e1.getCategory().toString().compareTo(e2.getCategory().toString());
    }
	
}