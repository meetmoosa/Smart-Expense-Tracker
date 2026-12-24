
package smart.expense.tracker;

import javax.swing.*;

public class Main
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(new Runnable()
        {
            public void run()
            {
                if (FileManager.accountExists())
                {
                    new LoginFrame().setVisible(true);
                }
                else
                {
                    new RegisterFrame().setVisible(true);
                }
            }
        });
    }
}
