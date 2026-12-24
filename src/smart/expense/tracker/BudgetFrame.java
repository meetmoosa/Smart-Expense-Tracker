
package smart.expense.tracker;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class BudgetFrame extends JFrame
{
    JTextField budgetField;

    JLabel spentValue;
    JLabel remainingValue;
    JLabel statusValue;

    double totalExpense;

    public BudgetFrame(double expense)
    {
        totalExpense = expense;

        setTitle("Smart Expense Tracker - Budget");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(AppTheme.BACKGROUND);
        main.setBorder(new EmptyBorder(30, 35, 30, 35));

        // Heading
        JLabel heading = new JLabel("Budget Management");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(AppTheme.NAVY);

        JLabel subtitle = new JLabel(
            "Manage your monthly spending"
        );
        subtitle.setFont(AppTheme.NORMAL);
        subtitle.setForeground(AppTheme.TEXT);

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(AppTheme.BACKGROUND);

        top.add(heading);
        top.add(Box.createVerticalStrut(8));
        top.add(subtitle);

        // Budget Input
        JPanel inputPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        inputPanel.setBackground(AppTheme.WHITE);
        inputPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel budgetLabel = new JLabel("Enter Monthly Budget (Rs.)");
        budgetLabel.setFont(new Font("Arial", Font.BOLD, 15));

        budgetField = new JTextField();
        budgetField.setFont(new Font("Arial", Font.PLAIN, 16));

        inputPanel.add(budgetLabel);
        inputPanel.add(budgetField);

        // Summary
        JPanel summary = new JPanel(new GridLayout(1, 2, 15, 0));
        summary.setBackground(AppTheme.BACKGROUND);

        spentValue = new JLabel("Rs. 0.00");
        remainingValue = new JLabel("Rs. 0.00");

        summary.add(createCard("TOTAL SPENT", spentValue));
        summary.add(createCard("REMAINING", remainingValue));

        // Status
        statusValue = new JLabel("Enter your budget to get started.");
        statusValue.setFont(new Font("Arial", Font.BOLD, 15));
        statusValue.setForeground(AppTheme.NAVY);

        JButton calculateButton = new JButton("Calculate Budget");
        calculateButton.setFont(new Font("Arial", Font.BOLD, 14));
        calculateButton.setBackground(AppTheme.GREEN);
        calculateButton.setForeground(AppTheme.WHITE);
        calculateButton.setFocusPainted(false);
        calculateButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        calculateButton.addActionListener(e -> calculateBudget());

        JPanel bottom = new JPanel(new BorderLayout(10, 15));
        bottom.setBackground(AppTheme.BACKGROUND);

        bottom.add(statusValue, BorderLayout.CENTER);
        bottom.add(calculateButton, BorderLayout.SOUTH);

        // Add Sections
        JPanel center = new JPanel(new GridLayout(3, 1, 0, 18));
        center.setBackground(AppTheme.BACKGROUND);

        center.add(inputPanel);
        center.add(summary);
        center.add(bottom);

        main.add(top, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);

        add(main);
    }

    private JPanel createCard(String title, JLabel value)
    {
        JPanel card = new JPanel(new BorderLayout(10, 20));

        card.setBackground(AppTheme.WHITE);
        card.setBorder(
            new CompoundBorder(
                new LineBorder(AppTheme.GREY),
                new EmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 13));
        name.setForeground(AppTheme.TEXT);

        value.setFont(new Font("Arial", Font.BOLD, 23));
        value.setForeground(AppTheme.GREEN);

        card.add(name, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    private void calculateBudget()
    {
        try
        {
            double budget = Double.parseDouble(
                budgetField.getText()
            );

            if(budget <= 0)
            {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter a budget greater than zero."
                );
                return;
            }

            double remaining = budget - totalExpense;

            spentValue.setText(
                String.format("Rs. %.2f", totalExpense)
            );

            remainingValue.setText(
                String.format("Rs. %.2f", remaining)
            );

            if(remaining < 0)
            {
                statusValue.setText(
                    "Warning! You have exceeded your budget."
                );
                statusValue.setForeground(AppTheme.RED);
            }
            else
            {
                statusValue.setText(
                    "Good! You are within your budget."
                );
                statusValue.setForeground(AppTheme.GREEN);
            }
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid budget amount."
            );
        }
    }
}
