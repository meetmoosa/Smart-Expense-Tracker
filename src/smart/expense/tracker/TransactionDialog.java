
package smart.expense.tracker;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class TransactionDialog extends JDialog
{
    private JTextField descriptionField;
    private JTextField amountField;
    private JComboBox<String> categoryBox;

    private boolean saved = false;

    public TransactionDialog(JFrame parent, String type,
                             String[] categories)
    {
        super(parent, true);

        setTitle("Add " + type);
        setSize(480, 460);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(AppTheme.BACKGROUND);

        // Heading
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.NAVY);
        header.setBorder(new EmptyBorder(22, 25, 22, 25));

        JLabel title = new JLabel("Add New " + type);
        title.setFont(AppTheme.TITLE);
        title.setForeground(AppTheme.WHITE);

        JLabel subtitle = new JLabel(
            "Enter your transaction details below"
        );
        subtitle.setFont(AppTheme.NORMAL);
        subtitle.setForeground(AppTheme.WHITE);

        JPanel heading = new JPanel();
        heading.setLayout(
            new BoxLayout(heading, BoxLayout.Y_AXIS)
        );
        heading.setOpaque(false);

        heading.add(title);
        heading.add(Box.createVerticalStrut(8));
        heading.add(subtitle);

        header.add(heading, BorderLayout.CENTER);

        // Form
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(AppTheme.WHITE);

        card.setBorder(new CompoundBorder(
            new LineBorder(AppTheme.GREY),
            new EmptyBorder(22, 25, 22, 25)
        ));

        descriptionField = AppTheme.createField();
        amountField = AppTheme.createField();

        categoryBox = new JComboBox<>(categories);
        categoryBox.setFont(AppTheme.NORMAL);
        categoryBox.setBackground(AppTheme.WHITE);

        // Fixed Field Sizes
        descriptionField.setPreferredSize(
            new Dimension(350, 38)
        );

        amountField.setPreferredSize(
            new Dimension(350, 38)
        );

        categoryBox.setPreferredSize(
            new Dimension(350, 38)
        );

        // Add Fields
        addRow(card, "Description", descriptionField, 0);
        addRow(card, "Category", categoryBox, 1);
        addRow(card, "Amount (Rs.)", amountField, 2);

        // Buttons
        JButton saveButton =
            AppTheme.createButton("Save " + type);

        JButton cancelButton = new JButton("Cancel");

        cancelButton.setFont(AppTheme.NORMAL);
        cancelButton.setBackground(AppTheme.WHITE);
        cancelButton.setForeground(AppTheme.NAVY);
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(new LineBorder(AppTheme.GREY));
        cancelButton.setPreferredSize(
            new Dimension(100, 40)
        );

        saveButton.addActionListener(e -> saveData());

        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );

        buttons.setBackground(AppTheme.BACKGROUND);
        buttons.add(cancelButton);
        buttons.add(saveButton);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(AppTheme.BACKGROUND);
        bottom.setBorder(
            new EmptyBorder(15, 20, 20, 20)
        );

        bottom.add(buttons, BorderLayout.EAST);

        // Add Main Components
        main.add(header, BorderLayout.NORTH);
        main.add(card, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        add(main);
    }

    // FIXED FORM ROWS
    private void addRow(JPanel panel, String name,
                        JComponent field, int row)
    {
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel label = AppTheme.createHeading(name);
        label.setFont(AppTheme.NORMAL);
        label.setForeground(AppTheme.NAVY);

        // Label Position
        gbc.gridx = 0;
        gbc.gridy = row * 2;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(0, 0, 7, 0);

        panel.add(label, gbc);

        // Field Position
        gbc.gridx = 0;
        gbc.gridy = row * 2 + 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 16, 0);

        panel.add(field, gbc);
    }

    // SAVE DATA
    private void saveData()
    {
        if(descriptionField.getText().trim().isEmpty() ||
           amountField.getText().trim().isEmpty())
        {
            JOptionPane.showMessageDialog(this,
                "Please fill all fields.");
            return;
        }

        try
        {
            double amount = Double.parseDouble(
                amountField.getText().trim()
            );

            if(amount <= 0)
            {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid amount.");
                return;
            }

            saved = true;
            dispose();
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid amount.");
        }
    }

    // CHECK SAVED
    public boolean isSaved()
    {
        return saved;
    }

    // GET DESCRIPTION
    public String getDescription()
    {
        return descriptionField.getText().trim();
    }

    // GET CATEGORY
    public String getCategory()
    {
        return categoryBox.getSelectedItem().toString();
    }

    // GET AMOUNT
    public double getAmount()
    {
        return Double.parseDouble(
            amountField.getText().trim()
        );
    }
}
