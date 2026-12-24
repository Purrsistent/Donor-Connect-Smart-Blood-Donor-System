
package DonorConnect;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardFrame extends JFrame {

    Color burgundy = new Color(112, 25, 55);
    Color darkBurgundy = new Color(82, 15, 39);
    Color babyPink = new Color(250, 220, 230);
    Color lightPink = new Color(255, 241, 245);
    Color white = Color.WHITE;

    public DashboardFrame() {

        setTitle("Donor Connect - Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(burgundy);
        header.setBorder(new EmptyBorder(25, 45, 25, 45));

        JLabel heading = new JLabel("DONOR CONNECT");
        heading.setFont(new Font("Times New Roman", Font.BOLD, 36));
        heading.setForeground(white);

        JLabel subtitle = new JLabel(
            "Connecting Donors. Saving Lives."
        );
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 19));
        subtitle.setForeground(babyPink);

        JPanel titlePanel = new JPanel(
            new GridLayout(2, 1, 0, 5)
        );
        titlePanel.setOpaque(false);
        titlePanel.add(heading);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(15, 25));
        main.setBackground(lightPink);
        main.setBorder(new EmptyBorder(35, 55, 35, 55));

        // WELCOME SECTION
        JLabel welcome = new JLabel("Welcome to Your Dashboard");
        welcome.setFont(new Font("Times New Roman", Font.BOLD, 30));
        welcome.setForeground(darkBurgundy);

        JLabel info = new JLabel("Choose an option to continue");
        info.setFont(new Font("Times New Roman", Font.PLAIN, 19));
        info.setForeground(burgundy);

        JPanel intro = new JPanel(
            new GridLayout(2, 1, 0, 6)
        );
        intro.setOpaque(false);
        intro.add(welcome);
        intro.add(info);

        main.add(intro, BorderLayout.NORTH);

        // DASHBOARD CARDS
        JPanel cards = new JPanel(
            new GridLayout(2, 3, 25, 25)
        );
        cards.setOpaque(false);

        cards.add(createCard(
            "Register Donor",
            "Add your details to become a blood donor.",
            "REGISTER",
            () -> {
                dispose();
                new DonorRegistrationFrame().setVisible(true);
            }
        ));

        cards.add(createCard(
            "Find Donors",
            "Search for donors by blood group and city.",
            "FIND DONORS",
            () -> {
                dispose();
                new FindDonorsFrame().setVisible(true);
            }
        ));

        cards.add(createCard(
            "Donor Records",
            "View and manage all registered donor details.",
            "VIEW RECORDS",
            () -> {
                dispose();
                new DonorRecordsFrame().setVisible(true);
            }
        ));

        cards.add(createCard(
            "Blood Request",
            "Submit a request for the blood you need.",
            "SUBMIT REQUEST",
            () -> {
                dispose();
                new BloodRequestFrame().setVisible(true);
            }
        ));

        cards.add(createCard(
            "Blood Requests",
            "View and manage all submitted blood requests.",
            "VIEW REQUESTS",
            () -> {
                dispose();
                new BloodRequestRecordsFrame().setVisible(true);
            }
        ));

        cards.add(createCard(
            "Logout",
            "Log out and return to the login screen.",
            "LOGOUT",
            () -> {
                dispose();
                new LoginFrame().setVisible(true);
            }
        ));

        main.add(cards, BorderLayout.CENTER);
        add(main, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
            "DONOR CONNECT  |  EVERY DROP COUNTS"
        );

        footer.setFont(new Font("Times New Roman", Font.BOLD, 15));
        footer.setForeground(burgundy);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(12, 10, 15, 10));
        footer.setBackground(babyPink);
        footer.setOpaque(true);

        add(footer, BorderLayout.SOUTH);
    }

    // CARD DESIGN
    private JPanel createCard(
        String title,
        String description,
        String buttonText,
        Runnable action
    ) {

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(white);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(babyPink, 2),
            new EmptyBorder(20, 15, 20, 15)
        ));

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(
            new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        // CARD TITLE
        JLabel cardTitle = new JLabel(title);
        cardTitle.setFont(
            new Font("Times New Roman", Font.BOLD, 28)
        );
        cardTitle.setForeground(burgundy);
        cardTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // DESCRIPTION UNDER TITLE
        JLabel descriptionLabel = new JLabel(
            "<html><div style='text-align:center; width:300px;'>"
            + description +
            "</div></html>"
        );

        descriptionLabel.setFont(
            new Font("Times New Roman", Font.PLAIN, 18)
        );
        descriptionLabel.setForeground(darkBurgundy);
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descriptionLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // CARD BUTTON
        JButton button = new JButton(buttonText);
        button.setFont(
            new Font("Times New Roman", Font.BOLD, 18)
        );
        button.setBackground(burgundy);
        button.setForeground(white);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(300, 60));
        button.setPreferredSize(new Dimension(300, 60));
        button.setMinimumSize(new Dimension(200, 60));

        button.addActionListener(e -> action.run());

        // ADD COMPONENTS IN CORRECT ORDER
        content.add(cardTitle);
        content.add(Box.createVerticalStrut(12));
        content.add(descriptionLabel);
        content.add(Box.createVerticalStrut(25));
        content.add(button);

        card.add(content);

        return card;
    }
}
