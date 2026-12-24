
package smart.expense.tracker;

public class MonthlyExpenseArray
{
    double expenses[] = new double[12];

    String months[] = {
        "January", "February", "March",
        "April", "May", "June",
        "July", "August", "September",
        "October", "November", "December"
    };

    // ADD OR SUBTRACT MONTHLY EXPENSE
    public void addExpense(int month, double amount)
    {
        if(month >= 0 && month < 12)
        {
            expenses[month] = expenses[month] + amount;
        }
    }

    // GET MONTHLY EXPENSE
    public double getExpense(int month)
    {
        if(month >= 0 && month < 12)
        {
            return expenses[month];
        }

        return 0;
    }

    // DISPLAY ALL MONTHLY EXPENSES
    public void display()
    {
        System.out.println("\n===== MONTHLY EXPENSE ARRAY =====");

        for(int i = 0; i < 12; i++)
        {
            System.out.println(
                months[i] + ": Rs. " + expenses[i]
            );
        }

        System.out.println("=================================");
    }
}
