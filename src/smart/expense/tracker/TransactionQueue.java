
package smart.expense.tracker;

public class TransactionQueue
{
    Transaction queue[];
    int count;
    int size;

    public TransactionQueue(int size)
    {
        this.size = size;
        queue = new Transaction[size];
        count = 0;
    }

    // Add transaction to Queue
    public boolean enqueue(Transaction data)
    {
        if(count == size)
        {
            System.out.println("Queue is full");
            return false;
        }

        queue[count] = data;
        count++;

        return true;
    }

    // Remove oldest transaction
    public Transaction dequeue()
    {
        if(count == 0)
        {
            return null;
        }

        Transaction data = queue[0];

        for(int i = 0; i < count - 1; i++)
        {
            queue[i] = queue[i + 1];
        }

        count--;
        queue[count] = null;

        return data;
    }

    // Get transaction at a particular position
    public Transaction getAt(int index)
    {
        if(index < 0 || index >= count)
        {
            return null;
        }

        return queue[index];
    }

    // Remove transaction at a particular position
    public Transaction removeAt(int index)
    {
        if(index < 0 || index >= count)
        {
            return null;
        }

        Transaction data = queue[index];

        for(int i = index; i < count - 1; i++)
        {
            queue[i] = queue[i + 1];
        }

        count--;
        queue[count] = null;

        return data;
    }

    // Display Queue
// Display Queue
public void display()
{
    for(int i = 0; i < count; i++)
    {
        System.out.println(
            "Description: " +
            queue[i].getDescription()
        );

        System.out.println(
            "Amount: Rs. " +
            queue[i].getAmount()
        );
    }
}

    // Check whether Queue is empty
    public boolean isEmpty()
    {
        return count == 0;
    }

    // Check whether Queue is full
    public boolean isFull()
    {
        return count == size;
    }
}
