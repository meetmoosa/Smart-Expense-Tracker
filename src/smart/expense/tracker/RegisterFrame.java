
package smart.expense.tracker;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class RegisterFrame extends JFrame
{
    JTextField nameField;
    JTextField usernameField;
    JPasswordField passwordField;

    public RegisterFrame()
    {
        setTitle("Smart Expense Tracker - Register");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new GridLayout(1, 2));

        main.add(createBrandPanel());
        main.add(createRegisterPanel());

        add(main);
    }

    // LEFT PANEL
    private JPanel createBrandPanel()
    {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(new Color(231, 242, 242));
        panel.setBorder(new EmptyBorder(65, 55, 45, 55));

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Smart");
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setForeground(AppTheme.NAVY);

        JLabel title2 = new JLabel("Expense Tracker");
        title2.setFont(new Font("Arial", Font.BOLD, 39));
        title2.setForeground(AppTheme.NAVY);

        JLabel tagline = new JLabel("Track  •  Manage  •  Save");
        tagline.setFont(new Font("Arial", Font.ITALIC, 23));
        tagline.setForeground(AppTheme.GREEN);

        heading.add(title);
        heading.add(title2);
        heading.add(Box.createVerticalStrut(15));
        heading.add(tagline);

        JLabel message = new JLabel(
            "<html><center>Start managing your money"
            + "<br>the smarter way!</center></html>"
        );

        message.setFont(new Font("Arial", Font.ITALIC, 25));
        message.setForeground(AppTheme.NAVY);
        message.setHorizontalAlignment(JLabel.CENTER);

        IllustrationPanel illustration =
            new IllustrationPanel();

        panel.add(heading, BorderLayout.NORTH);
        panel.add(illustration, BorderLayout.CENTER);
        panel.add(message, BorderLayout.SOUTH);

        return panel;
    }

    // RIGHT PANEL
    private JPanel createRegisterPanel()
    {
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(AppTheme.BACKGROUND);

        JPanel card = new RoundedPanel();

        card.setLayout(new BoxLayout(
            card, BoxLayout.Y_AXIS
        ));

        card.setBorder(new EmptyBorder(35, 45, 30, 45));
        card.setPreferredSize(new Dimension(540, 650));

        // User Icon
        UserIcon userIcon = new UserIcon();
        userIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(userIcon);
        card.add(Box.createVerticalStrut(12));

        // Heading
        JLabel title = new JLabel("Create Account");

        title.setFont(new Font("Arial", Font.BOLD, 34));
        title.setForeground(AppTheme.NAVY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Register to get started"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(AppTheme.TEXT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(8));
        card.add(subtitle);

        card.add(Box.createVerticalStrut(28));

        // Name
        JLabel nameLabel =
            AppTheme.createHeading("Full Name");

        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = AppTheme.createField();

        setFieldSize(nameField);

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(nameField);

        card.add(Box.createVerticalStrut(17));

        // Username
        JLabel usernameLabel =
            AppTheme.createHeading("Username");

        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        usernameField = AppTheme.createField();

        setFieldSize(usernameField);

        card.add(usernameLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(usernameField);

        card.add(Box.createVerticalStrut(17));

        // Password
        JLabel passwordLabel =
            AppTheme.createHeading("Password");

        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        passwordField = AppTheme.createPasswordField();

        setFieldSize(passwordField);

        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(passwordField);

        // Show Password
        JCheckBox showPassword =
            new JCheckBox("Show Password");

        showPassword.setBackground(AppTheme.WHITE);
        showPassword.setForeground(AppTheme.TEXT);
        showPassword.setFont(AppTheme.NORMAL);
        showPassword.setFocusPainted(false);
        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        char defaultEcho = passwordField.getEchoChar();

        showPassword.addActionListener(e ->
        {
            if(showPassword.isSelected())
            {
                passwordField.setEchoChar((char)0);
            }
            else
            {
                passwordField.setEchoChar(defaultEcho);
            }
        });

        card.add(Box.createVerticalStrut(10));
        card.add(showPassword);

        card.add(Box.createVerticalStrut(22));

        // Register Button
        JButton registerButton =
            AppTheme.createButton("CREATE ACCOUNT  →");

        registerButton.setPreferredSize(
            new Dimension(430, 52)
        );

        registerButton.setMaximumSize(
            new Dimension(430, 52)
        );

        registerButton.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        registerButton.addActionListener(
            e -> registerUser()
        );

        card.add(registerButton);

        card.add(Box.createVerticalStrut(25));

        // Separator
        JSeparator separator = new JSeparator();

        card.add(separator);
        card.add(Box.createVerticalStrut(18));

        // Login Link
        JPanel loginPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 5, 0)
        );

        loginPanel.setBackground(AppTheme.WHITE);

        JLabel text = new JLabel("Already have an account?");
        text.setFont(AppTheme.NORMAL);
        text.setForeground(AppTheme.TEXT);

        JButton loginButton = new JButton("Login");

        loginButton.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        loginButton.setForeground(AppTheme.GREEN);
        loginButton.setBackground(AppTheme.WHITE);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        loginButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        loginButton.addActionListener(e ->
        {
            new LoginFrame().setVisible(true);
            dispose();
        });

        loginPanel.add(text);
        loginPanel.add(loginButton);

        card.add(loginPanel);

        background.add(card);

        return background;
    }

    // FIELD SIZE
    private void setFieldSize(JComponent field)
    {
        field.setPreferredSize(
            new Dimension(430, 45)
        );

        field.setMaximumSize(
            new Dimension(430, 45)
        );
    }

    // REGISTER FUNCTION
    private void registerUser()
    {
        String name = nameField.getText().trim();

        String username = usernameField.getText().trim();

        String password =
            new String(passwordField.getPassword());

        if(name.isEmpty() ||
           username.isEmpty() ||
           password.isEmpty())
        {
            JOptionPane.showMessageDialog(this,
                "Please fill all fields.");

            return;
        }

        if(password.length() < 4)
        {
            JOptionPane.showMessageDialog(this,
                "Password must contain at least 4 characters.");

            return;
        }

        FileManager.registerAccount(
            name, username, password
        );

        JOptionPane.showMessageDialog(this,
            "Account Registered Successfully!");

        new LoginFrame().setVisible(true);

        dispose();
    }

    // ROUNDED CARD
    class RoundedPanel extends JPanel
    {
        public RoundedPanel()
        {
            setOpaque(false);
        }

        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D)g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(new Color(220, 228, 232));

            g2.fillRoundRect(
                5, 7, getWidth() - 10,
                getHeight() - 10, 30, 30
            );

            g2.setColor(AppTheme.WHITE);

            g2.fillRoundRect(
                0, 0, getWidth() - 10,
                getHeight() - 12, 30, 30
            );

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // USER ICON
    class UserIcon extends JPanel
    {
        public UserIcon()
        {
            setOpaque(false);

            setPreferredSize(new Dimension(75, 75));

            setMaximumSize(new Dimension(75, 75));
        }

        protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D)g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(AppTheme.GREEN);

            g2.fillOval(0, 0, 70, 70);

            g2.setColor(Color.WHITE);

            g2.fillOval(27, 13, 16, 16);

            g2.fillRoundRect(
                17, 36, 36, 23, 18, 18
            );

            g2.dispose();
        }
    }

    // FINANCE ILLUSTRATION
    class IllustrationPanel extends JPanel
    {
        public IllustrationPanel()
        {
            setOpaque(false);
        }

        protected void paintComponent(Graphics g)
        {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D)g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();
            int height = getHeight();

            int base = height - 55;

            int[] heights = {
                90, 140, 190, 245, 290
            };

            for(int i = 0; i < heights.length; i++)
            {
                int x = 35 + (i * 75);

                g2.setColor(AppTheme.GREEN);

                g2.fillRoundRect(
                    x, base - heights[i],
                    48, heights[i],
                    12, 12
                );
            }

            // Baseline
            g2.setColor(AppTheme.NAVY);

            g2.setStroke(new BasicStroke(3));

            g2.drawLine(
                15, base, width - 15, base
            );

            // Growth Arrow
            g2.setColor(AppTheme.BLUE);

            g2.setStroke(new BasicStroke(
                5, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            int[] x = {35, 130, 230, 330};

            int[] y = {
                base - 330, base - 355,
                base - 390, base - 440
            };

            g2.drawPolyline(x, y, 4);

            g2.dispose();
        }
    }
}
