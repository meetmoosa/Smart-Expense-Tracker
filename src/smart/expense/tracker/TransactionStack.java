
package smart.expense.tracker;

public class TransactionStack
{
    Transaction stack[];
    int top;
    int size;

    public TransactionStack(int size)
    {
        this.size = size;
        stack = new Transaction[size];
        top = -1;
    }

    // Push transaction
    public void push(Transaction data)
    {
        if(top == size - 1)
        {
            System.out.println("Stack is full");
            return;
        }

        top++;
        stack[top] = data;
    }

    // Pop transaction
    public Transaction pop()
    {
        if(top == -1)
        {
            return null;
        }

        Transaction data = stack[top];
        top--;

        return data;
    }

    // Check top transaction
    public Transaction peek()
    {
        if(top == -1)
        {
            return null;
        }

        return stack[top];
    }

    // Check whether stack is empty
    public boolean isEmpty()
    {
        return top == -1;
    }
}
