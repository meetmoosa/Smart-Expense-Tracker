
package smart.expense.tracker;

import java.time.LocalDate;

public class Transaction
{
    private int id;
    private String description;
    private String category;
    private double amount;
    private String type;
    private String date;

    // New transaction constructor
    public Transaction(
        int id,
        String description,
        String category,
        double amount,
        String type)
    {
        this(id, description, category, amount,
             type, LocalDate.now().toString());
    }

    // Constructor for previously saved transactions
    public Transaction(
        int id,
        String description,
        String category,
        double amount,
        String type,
        String date)
    {
        this.id = id;
        this.description = description;
        this.category = category;
        this.amount = amount;
        this.type = type;
        this.date = date;
    }

    public int getId()
    {
        return id;
    }

    public String getDescription()
    {
        return description;
    }

    public String getCategory()
    {
        return category;
    }

    public double getAmount()
    {
        return amount;
    }

    public String getType()
    {
        return type;
    }

    public String getDate()
    {
        return date;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }

    public void setCategory(String category)
    {
        this.category = category;
    }

    public void setAmount(double amount)
    {
        this.amount = amount;
    }

    public void setDate(String date)
    {
        this.date = date;
    }
}
