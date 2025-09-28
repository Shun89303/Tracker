package tracker;

import java.util.*;

public class AmountComparator implements Comparator<Expense>
{
	
	@Override
    public int compare(Expense e1, Expense e2) 
	{
        // Double comparison
        return Double.compare(e1.getAmount(), e2.getAmount());
    }
	
}