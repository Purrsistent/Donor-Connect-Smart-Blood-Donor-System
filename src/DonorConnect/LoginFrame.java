
package DonorConnect;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    Color burgundy = new Color(112, 25, 55);
    Color darkBurgundy = new Color(82, 15, 39);
    Color babyPink = new Color(250, 220, 230);
    Color lightPink = new Color(255, 241, 245);
    Color white = Color.WHITE;

    public LoginFrame() {

        setTitle("Donor Connect - Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new GridLayout(1, 2));

        // LEFT PANEL
        JPanel left = new JPanel(new GridBagLayout());
        left.setBackground(burgundy);

        JPanel branding = new JPanel();
        branding.setOpaque(false);
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        JLabel drop = new JLabel(new BloodDropIcon(90, babyPink));
        drop.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("DONOR CONNECT");
        title.setFont(new Font("Times New Roman", Font.BOLD, 36));
        title.setForeground(white);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Smart Blood Donor Matching System");
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 19));
        subtitle.setForeground(babyPink);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        branding.add(drop);
        branding.add(Box.createVerticalStrut(25));
        branding.add(title);
        branding.add(Box.createVerticalStrut(15));
        branding.add(subtitle);

        left.add(branding);

        // RIGHT PANEL
        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(lightPink);

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(20, 30, 20, 30));

        // WELCOME
        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Times New Roman", Font.BOLD, 38));
        welcome.setForeground(darkBurgundy);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instruction = new JLabel("Login to your account");
        instruction.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        instruction.setForeground(new Color(130, 90, 105));
        instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(welcome);
        form.add(Box.createVerticalStrut(12));
        form.add(instruction);
        form.add(Box.createVerticalStrut(45));

        // INPUT PANEL - KEEPS ALL FIELDS ALIGNED
        JPanel inputPanel = new JPanel();
        inputPanel.setOpaque(false);
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // USERNAME
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Times New Roman", Font.BOLD, 19));
        userLabel.setForeground(burgundy);
        userLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField username = new JTextField();
        username.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        username.setMaximumSize(new Dimension(380, 48));
        username.setPreferredSize(new Dimension(380, 48));
        username.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(babyPink, 2),
            new EmptyBorder(5, 10, 5, 10)
        ));
        username.setAlignmentX(Component.LEFT_ALIGNMENT);

        inputPanel.add(userLabel);
        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(username);
        inputPanel.add(Box.createVerticalStrut(25));

        // PASSWORD
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(new Font("Times New Roman", Font.BOLD, 19));
        passLabel.setForeground(burgundy);
        passLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField password = new JPasswordField();
        password.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        password.setMaximumSize(new Dimension(380, 48));
        password.setPreferredSize(new Dimension(380, 48));
        password.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(babyPink, 2),
            new EmptyBorder(5, 10, 5, 10)
        ));
        password.setAlignmentX(Component.LEFT_ALIGNMENT);

        inputPanel.add(passLabel);
        inputPanel.add(Box.createVerticalStrut(10));
        inputPanel.add(password);
        inputPanel.add(Box.createVerticalStrut(12));

        // SHOW PASSWORD
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        showPassword.setForeground(burgundy);
        showPassword.setBackground(lightPink);
        showPassword.setFocusPainted(false);
        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        showPassword.addActionListener(e -> {
            if (showPassword.isSelected()) {
                password.setEchoChar((char) 0);
            } else {
                password.setEchoChar('\u2022');
            }
        });

        inputPanel.add(showPassword);
        inputPanel.add(Box.createVerticalStrut(30));

        // LOGIN BUTTON
        JButton login = new JButton("LOGIN");
        login.setFont(new Font("Times New Roman", Font.BOLD, 19));
        login.setBackground(burgundy);
        login.setForeground(white);
        login.setFocusPainted(false);
        login.setBorderPainted(false);
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));
        login.setAlignmentX(Component.LEFT_ALIGNMENT);
        login.setMaximumSize(new Dimension(380, 50));
        login.setPreferredSize(new Dimension(380, 50));

        inputPanel.add(login);

        // ADD INPUT PANEL TO FORM
        form.add(inputPanel);
        form.add(Box.createVerticalStrut(35));

        // FOOTER
        JPanel footerPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 7, 0)
        );
        footerPanel.setOpaque(false);
        footerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel footer = new JLabel("Every Drop Counts");
        footer.setFont(new Font("Times New Roman", Font.ITALIC, 18));
        footer.setForeground(burgundy);

        JLabel footerDrop = new JLabel(
            new BloodDropIcon(20, burgundy)
        );

        footerPanel.add(footer);
        footerPanel.add(footerDrop);

        form.add(footerPanel);

        right.add(form);

        // LOGIN FUNCTIONALITY
        login.addActionListener(e -> {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("@1234")) {

                UIManager.put("OptionPane.background", lightPink);
                UIManager.put("Panel.background", lightPink);
                UIManager.put("OptionPane.messageForeground", burgundy);

                JOptionPane.showMessageDialog(
                    this,
                    "Welcome Back!\nYou have successfully logged in."
                );

                dispose();
                new DashboardFrame().setVisible(true);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        getRootPane().setDefaultButton(login);

        main.add(left);
        main.add(right);

        add(main);
    }

    // CUSTOM BLOOD DROP ICON
    class BloodDropIcon implements Icon {

        int size;
        Color color;

        BloodDropIcon(int size, Color color) {
            this.size = size;
            this.color = color;
        }

        public int getIconWidth() {
            return size;
        }

        public int getIconHeight() {
            return size;
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setColor(color);
            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int[] xPoints = {
                x + size / 2,
                x + size / 5,
                x + size / 10,
                x + size / 5,
                x + size / 2,
                x + size * 4 / 5,
                x + size * 9 / 10,
                x + size * 4 / 5
            };

            int[] yPoints = {
                y,
                y + size / 2,
                y + size * 3 / 4,
                y + size * 9 / 10,
                y + size,
                y + size * 9 / 10,
                y + size * 3 / 4,
                y + size / 2
            };

            g2.fillPolygon(xPoints, yPoints, xPoints.length);
            g2.dispose();
        }
    }
}
