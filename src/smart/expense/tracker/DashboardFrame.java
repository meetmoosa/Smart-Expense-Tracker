
package smart.expense.tracker;

import java.awt.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class DashboardFrame extends JFrame
{
    double income = 0;
    double expense = 0;
    double balance = 0;

    JLabel incomeValue;
    JLabel expenseValue;
    JLabel balanceValue;

    DefaultTableModel model;
    JTable transactionTable;

    private String username;

    private ArrayList<Transaction> activeTransactions =
        new ArrayList<>();

    MonthlyExpenseArray monthlyExpenses =
        new MonthlyExpenseArray();

    TransactionQueue transactionQueue =
        new TransactionQueue(100);

    int nextTransactionId = 1;

    TransactionStack deletedStack =
        new TransactionStack(100);

    JButton dashboardButton;
    JButton incomeButton;
    JButton expenseButton;
    JButton budgetButton;
    JButton logoutButton;

    JButton deleteButton;
    JButton undoButton;

    private final DecimalFormat moneyFormat =
        new DecimalFormat("#,##0.00");

    public DashboardFrame()
    {
        this("");
    }

    public DashboardFrame(String username)
    {
        this.username = username;

        setTitle("Smart Expense Tracker - Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(AppTheme.BACKGROUND);

        dashboardButton = navButton("Dashboard", true);
        incomeButton = navButton("Add Income", false);
        expenseButton = navButton("Add Expense", false);
        budgetButton = navButton("Budget", false);
        logoutButton = navButton("Logout", false);

        JPanel sidebar = createSidebar();

        JPanel content = new JPanel(new BorderLayout(0, 25));
        content.setBackground(AppTheme.BACKGROUND);
        content.setBorder(new EmptyBorder(35, 35, 30, 35));

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(AppTheme.BACKGROUND);

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 34));
        heading.setForeground(AppTheme.NAVY);

        JLabel subtitle = new JLabel(
            "Welcome to your Smart Expense Tracker");
        subtitle.setFont(AppTheme.NORMAL);
        subtitle.setForeground(AppTheme.TEXT);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 0));
        cards.setBackground(AppTheme.BACKGROUND);

        balanceValue = new JLabel("Rs. 0.00");
        incomeValue = new JLabel("Rs. 0.00");
        expenseValue = new JLabel("Rs. 0.00");

        cards.add(createCard(
            "TOTAL BALANCE", balanceValue,
            AppTheme.NAVY, AppTheme.GREEN));

        cards.add(createCard(
            "TOTAL INCOME", incomeValue,
            AppTheme.WHITE, AppTheme.GREEN));

        cards.add(createCard(
            "TOTAL EXPENSE", expenseValue,
            AppTheme.WHITE, AppTheme.RED));

        cards.setPreferredSize(new Dimension(700, 145));

        JPanel upper = new JPanel(new BorderLayout(0, 25));
        upper.setBackground(AppTheme.BACKGROUND);

        upper.add(headingPanel, BorderLayout.NORTH);
        upper.add(cards, BorderLayout.CENTER);

        String[] columns = {
            "TYPE", "DESCRIPTION", "CATEGORY", "AMOUNT"
        };

        model = new DefaultTableModel(columns, 0)
        {
            @Override
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }
        };

        transactionTable = new JTable(model);
        transactionTable.setRowHeight(42);
        transactionTable.setFont(
            new Font("Arial", Font.PLAIN, 14));
        transactionTable.setBackground(AppTheme.WHITE);
        transactionTable.setForeground(AppTheme.TEXT);
        transactionTable.setGridColor(AppTheme.GREY);
        transactionTable.setSelectionBackground(
            new Color(225, 241, 237));
        transactionTable.setSelectionForeground(AppTheme.NAVY);
        transactionTable.setShowVerticalLines(false);
        transactionTable.setFillsViewportHeight(true);

        transactionTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION);

        JTableHeader tableHeader =
            transactionTable.getTableHeader();

        tableHeader.setBackground(AppTheme.NAVY);
        tableHeader.setForeground(AppTheme.WHITE);
        tableHeader.setFont(
            new Font("Arial", Font.BOLD, 14));
        tableHeader.setPreferredSize(
            new Dimension(100, 45));

        JScrollPane scrollPane =
            new JScrollPane(transactionTable);

        scrollPane.getViewport().setBackground(AppTheme.WHITE);
        scrollPane.setBorder(new LineBorder(AppTheme.GREY));

        JPanel tablePanel = new JPanel(
            new BorderLayout(0, 15));
        tablePanel.setBackground(AppTheme.BACKGROUND);

        JLabel recent = new JLabel("Recent Transactions");
        recent.setFont(new Font("Arial", Font.BOLD, 21));
        recent.setForeground(AppTheme.NAVY);

        JLabel tableSubtitle = new JLabel(
            "Your income and expenses");
        tableSubtitle.setFont(AppTheme.NORMAL);
        tableSubtitle.setForeground(AppTheme.TEXT);

        JPanel tableHeading = new JPanel();
        tableHeading.setLayout(
            new BoxLayout(tableHeading, BoxLayout.Y_AXIS));
        tableHeading.setBackground(AppTheme.BACKGROUND);

        tableHeading.add(recent);
        tableHeading.add(Box.createVerticalStrut(5));
        tableHeading.add(tableSubtitle);

        tablePanel.add(tableHeading, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT));
        actionPanel.setBackground(AppTheme.BACKGROUND);

        deleteButton = new JButton("Delete Transaction");
        undoButton = new JButton("Undo Delete");

        deleteButton.setBackground(AppTheme.RED);
        deleteButton.setForeground(AppTheme.WHITE);
        undoButton.setBackground(AppTheme.GREEN);
        undoButton.setForeground(AppTheme.WHITE);

        deleteButton.setFocusPainted(false);
        undoButton.setFocusPainted(false);

        actionPanel.add(deleteButton);
        actionPanel.add(undoButton);

        tablePanel.add(actionPanel, BorderLayout.SOUTH);

        content.add(upper, BorderLayout.NORTH);
        content.add(tablePanel, BorderLayout.CENTER);

        incomeButton.addActionListener(e -> addIncome());
        expenseButton.addActionListener(e -> addExpense());

        dashboardButton.addActionListener(e ->
        {
            JOptionPane.showMessageDialog(
                this, "You are already on Dashboard.");
        });

        budgetButton.addActionListener(e ->
        {
            BudgetFrame budget = new BudgetFrame(expense);
            budget.setVisible(true);
        });

        logoutButton.addActionListener(e ->
        {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION);

            if(choice == JOptionPane.YES_OPTION)
            {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });

        deleteButton.addActionListener(e -> deleteTransaction());
        undoButton.addActionListener(e -> undoDelete());

        main.add(sidebar, BorderLayout.WEST);
        main.add(content, BorderLayout.CENTER);

        add(main);

        loadSavedTransactions();
    }

    // SIDEBAR
    private JPanel createSidebar()
    {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(255, 0));
        sidebar.setBackground(AppTheme.NAVY);

        sidebar.setLayout(
            new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        sidebar.setBorder(
            new EmptyBorder(30, 18, 25, 18));

        JLabel logo = new JLabel(
            "<html>SMART<br>EXPENSE TRACKER</html>");

        logo.setFont(new Font("Arial", Font.BOLD, 23));
        logo.setForeground(AppTheme.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel small = new JLabel("PERSONAL FINANCE");
        small.setFont(new Font("Arial", Font.BOLD, 11));
        small.setForeground(AppTheme.GREEN);
        small.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(small);
        sidebar.add(Box.createVerticalStrut(45));

        sidebar.add(dashboardButton);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(incomeButton);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(expenseButton);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(budgetButton);

        sidebar.add(Box.createVerticalGlue());

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(85, 105, 120));

        sidebar.add(separator);
        sidebar.add(Box.createVerticalStrut(18));
        sidebar.add(logoutButton);

        return sidebar;
    }

    // SIDEBAR BUTTON
    private JButton navButton(String name, boolean active)
    {
        JButton button = new JButton(name);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(AppTheme.WHITE);
        button.setBackground(
            active ? AppTheme.GREEN : AppTheme.NAVY);

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(220, 48));
        button.setPreferredSize(new Dimension(220, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        return button;
    }

    // SUMMARY CARD
    private JPanel createCard(
        String title, JLabel value,
        Color background, Color accent)
    {
        JPanel card = new JPanel(
            new BorderLayout(0, 20));

        card.setBackground(background);

        card.setBorder(
            new CompoundBorder(
                new LineBorder(AppTheme.GREY),
                new EmptyBorder(22, 22, 22, 22)));

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 13));

        name.setForeground(
            background.equals(AppTheme.NAVY)
                ? AppTheme.WHITE : AppTheme.TEXT);

        value.setFont(new Font("Arial", Font.BOLD, 25));
        value.setForeground(accent);

        card.add(name, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // LOAD SAVED TRANSACTIONS
    private void loadSavedTransactions()
    {
        ArrayList<String[]> saved =
            FileManager.loadTransactions(username);

        for(String[] data : saved)
        {
            try
            {
                int id = Integer.parseInt(data[0]);
                double amount = Double.parseDouble(data[3]);

                Transaction transaction = new Transaction(
                    id, data[1], data[2],
                    amount, data[4], data[5]);

                if(!transactionQueue.enqueue(transaction))
                {
                    JOptionPane.showMessageDialog(
                        this, "Transaction Queue is full.");
                    break;
                }

                activeTransactions.add(transaction);

                if(transaction.getType().equals("Income"))
                {
                    income += amount;
                }
                else
                {
                    expense += amount;

                    int month = LocalDate.parse(
                        transaction.getDate()
                    ).getMonthValue() - 1;

                    monthlyExpenses.addExpense(month, amount);
                }

                nextTransactionId = Math.max(
                    nextTransactionId, id + 1);

                model.addRow(new Object[] {
                    transaction.getType(),
                    transaction.getDescription(),
                    transaction.getCategory(),
                    "Rs. " + moneyFormat.format(amount)
                });
            }
            catch(Exception e)
            {
                System.out.println(
                    "Invalid saved transaction: " + e.getMessage());
            }
        }

        balance = income - expense;
        updateCards();

        monthlyExpenses.display();
    }

    // SAVE TRANSACTIONS
    private void saveCurrentTransactions()
    {
        FileManager.saveTransactions(
            username, activeTransactions);
    }

    // ADD INCOME
    private void addIncome()
    {
        addTransaction("Income");
    }

    // ADD EXPENSE
    private void addExpense()
    {
        addTransaction("Expense");
    }

    // ADD TRANSACTION
    private void addTransaction(String type)
    {
        String[] incomeCategories = {
            "Salary", "Freelance", "Business",
            "Scholarship", "Pocket Money", "Other"
        };

        String[] expenseCategories = {
            "Food", "Transport", "Education",
            "Shopping", "Bills", "Entertainment",
            "Health", "Other"
        };

        String[] categories = type.equals("Income")
            ? incomeCategories : expenseCategories;

        TransactionDialog dialog =
            new TransactionDialog(this, type, categories);

        dialog.setVisible(true);

        if(!dialog.isSaved())
            return;

        String description = dialog.getDescription();
        String category = dialog.getCategory();
        double amount = dialog.getAmount();

        if(transactionQueue.isFull())
        {
            JOptionPane.showMessageDialog(
                this, "Transaction Queue is full.");
            return;
        }

        Transaction transaction = new Transaction(
            nextTransactionId,
            description,
            category,
            amount,
            type);

        if(!transactionQueue.enqueue(transaction))
            return;

        nextTransactionId++;

        activeTransactions.add(transaction);

        if(type.equals("Income"))
        {
            income += amount;
        }
        else
        {
            expense += amount;

            int month = LocalDate.now().getMonthValue() - 1;
            monthlyExpenses.addExpense(month, amount);
        }

        balance = income - expense;

        model.addRow(new Object[] {
            type,
            description,
            category,
            "Rs. " + moneyFormat.format(amount)
        });

        updateCards();
        saveCurrentTransactions();

        transactionQueue.display();
        monthlyExpenses.display();
    }

    // DELETE TRANSACTION
    private void deleteTransaction()
    {
        int selectedRow = transactionTable.getSelectedRow();

        if(selectedRow == -1)
        {
            JOptionPane.showMessageDialog(
                this, "Please select a transaction first.");
            return;
        }

        int choice = JOptionPane.showOptionDialog(
            this,
            "Are you sure you want to delete this transaction?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            new Object[]{"Yes", "No"},
            "No, Cancel"
        );

        System.out.println("Selected choice: " + choice);

        if(choice != 0)
        {
            System.out.println("Deletion cancelled.");
            return;
        }

        // Get the selected transaction
        Transaction transaction =
            activeTransactions.get(selectedRow);

        // Save transaction in Stack
        deletedStack.push(transaction);

        // Remove transaction
        transactionQueue.removeAt(selectedRow);
        activeTransactions.remove(selectedRow);
        model.removeRow(selectedRow);

        // Update income or expense
        if(transaction.getType().equals("Income"))
        {
            income -= transaction.getAmount();
        }
        else
        {
            expense -= transaction.getAmount();

            int month = LocalDate.parse(
                transaction.getDate()
            ).getMonthValue() - 1;

            monthlyExpenses.addExpense(
                month, -transaction.getAmount());
        }

        balance = income - expense;

        updateCards();
        saveCurrentTransactions();

        // Display updated DSA structures
        transactionQueue.display();
        monthlyExpenses.display();

        JOptionPane.showMessageDialog(
            this, "Transaction deleted successfully!");
    }

    // UNDO DELETE
    private void undoDelete()
    {
        if(deletedStack.isEmpty())
        {
            JOptionPane.showMessageDialog(
                this, "No deleted transaction to restore.");
            return;
        }

        if(transactionQueue.isFull())
        {
            JOptionPane.showMessageDialog(
                this, "Transaction Queue is full.");
            return;
        }

        Transaction transaction = deletedStack.pop();

        if(transaction == null)
            return;

        transactionQueue.enqueue(transaction);

        activeTransactions.add(transaction);

        if(transaction.getType().equals("Income"))
        {
            income += transaction.getAmount();
        }
        else
        {
            expense += transaction.getAmount();

            int month = LocalDate.parse(
                transaction.getDate()
            ).getMonthValue() - 1;

            monthlyExpenses.addExpense(
                month, transaction.getAmount());
        }

        balance = income - expense;

        model.addRow(new Object[] {
            transaction.getType(),
            transaction.getDescription(),
            transaction.getCategory(),
            "Rs. " + moneyFormat.format(
                transaction.getAmount())
        });

        updateCards();
        saveCurrentTransactions();

        transactionQueue.display();
        monthlyExpenses.display();

        JOptionPane.showMessageDialog(
            this, "Transaction restored successfully!");
    }

    // UPDATE SUMMARY CARDS
    private void updateCards()
    {
        balanceValue.setText(
            "Rs. " + moneyFormat.format(balance));

        incomeValue.setText(
            "Rs. " + moneyFormat.format(income));

        expenseValue.setText(
            "Rs. " + moneyFormat.format(expense));
    }
}
