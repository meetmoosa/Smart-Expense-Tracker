
package smart.expense.tracker;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class AppTheme
{
    // Colors
    public static Color NAVY =
        new Color(36, 52, 71);

    public static Color BACKGROUND =
        new Color(244, 246, 248);

    public static Color WHITE =
        Color.WHITE;

    public static Color BLUE =
        new Color(67, 140, 133);

    public static Color TEXT =
        new Color(48, 59, 70);

    public static Color GREY =
        new Color(222, 227, 232);

    public static Color GREEN =
        new Color(67, 140, 133);

    public static Color RED =
        new Color(217, 119, 87);

    // Fonts
    public static Font TITLE =
        new Font("Arial", Font.BOLD, 26);

    public static Font HEADING =
        new Font("Arial", Font.BOLD, 17);

    public static Font NORMAL =
        new Font("Arial", Font.PLAIN, 14);

    // Primary Button
    public static JButton createButton(String name)
    {
        JButton button = new JButton(name);

        button.setBackground(BLUE);
        button.setForeground(WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
            new EmptyBorder(12, 22, 12, 22)
        );

        return button;
    }

    // Text Field
    public static JTextField createField()
    {
        JTextField field = new JTextField(18);

        field.setFont(NORMAL);
        field.setBackground(WHITE);
        field.setForeground(TEXT);
        field.setCaretColor(BLUE);

        field.setBorder(
            new CompoundBorder(
                new LineBorder(GREY),
                new EmptyBorder(10, 12, 10, 12)
            )
        );

        return field;
    }

    // Password Field
    public static JPasswordField createPasswordField()
    {
        JPasswordField field = new JPasswordField(18);

        field.setFont(NORMAL);
        field.setBackground(WHITE);
        field.setForeground(TEXT);

        field.setBorder(
            new CompoundBorder(
                new LineBorder(GREY),
                new EmptyBorder(10, 12, 10, 12)
            )
        );

        return field;
    }

    // Heading
    public static JLabel createHeading(String name)
    {
        JLabel label = new JLabel(name);

        label.setFont(HEADING);
        label.setForeground(NAVY);

        return label;
    }

    // Frame Background
    public static void setBackground(JFrame frame)
    {
        frame.getContentPane().setBackground(BACKGROUND);
    }
}
