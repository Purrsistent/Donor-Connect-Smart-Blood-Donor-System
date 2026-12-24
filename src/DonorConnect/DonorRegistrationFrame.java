
package DonorConnect;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;

public class DonorRegistrationFrame extends JFrame {

    JTextField nameField, ageField, phoneField, cityField;
    JComboBox<String> bloodGroup;

    Color burgundy = new Color(112, 25, 55);
    Color darkBurgundy = new Color(82, 15, 39);
    Color babyPink = new Color(250, 220, 230);
    Color lightPink = new Color(255, 241, 245);

    Font labelFont = new Font("Times New Roman", Font.PLAIN, 18);

    public DonorRegistrationFrame() {

        setTitle("Donor Connect - Donor Registration");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightPink);

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 5));
        header.setBackground(burgundy);
        header.setBorder(new EmptyBorder(15, 10, 15, 10));

        JLabel title = new JLabel(
            "DONOR REGISTRATION", SwingConstants.CENTER
        );
        title.setFont(new Font("Times New Roman", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Become a Donor and Save Lives",
            SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        subtitle.setForeground(babyPink);

        header.add(title);
        header.add(subtitle);

        // FORM PANEL
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
            new LineBorder(babyPink, 2, true),
            new EmptyBorder(35, 45, 35, 45)
        ));

        panel.setPreferredSize(new Dimension(620, 500));

        JLabel heading = new JLabel("Enter Donor Details");
        heading.setFont(new Font("Times New Roman", Font.BOLD, 25));
        heading.setForeground(burgundy);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(heading);
        panel.add(Box.createVerticalStrut(35));

        // FULL NAME
        nameField = createField();
        panel.add(createRow("Full Name:", nameField));
        panel.add(Box.createVerticalStrut(20));

        // AGE
        ageField = createField();
        panel.add(createRow("Age:", ageField));
        panel.add(Box.createVerticalStrut(20));

        // PHONE NUMBER
        phoneField = createField();
        panel.add(createRow("Phone Number:", phoneField));
        panel.add(Box.createVerticalStrut(20));

        // CITY
        cityField = createField();
        panel.add(createRow("City:", cityField));
        panel.add(Box.createVerticalStrut(20));

        // BLOOD GROUP
        String groups[] = {
            "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        bloodGroup = new JComboBox<>(groups);
        bloodGroup.setFont(labelFont);
        bloodGroup.setBackground(Color.WHITE);
        bloodGroup.setPreferredSize(new Dimension(300, 40));
        bloodGroup.setMaximumSize(new Dimension(300, 40));

        panel.add(createRow("Blood Group:", bloodGroup));
        panel.add(Box.createVerticalStrut(35));

        // BUTTONS
        JButton registerButton = new JButton("REGISTER");
        JButton backButton = new JButton("BACK");

        styleButton(registerButton);
        styleButton(backButton);

        registerButton.setPreferredSize(new Dimension(170, 45));
        backButton.setPreferredSize(new Dimension(130, 45));

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 20, 0)
        );
        buttonPanel.setOpaque(false);

        buttonPanel.add(registerButton);
        buttonPanel.add(backButton);

        panel.add(buttonPanel);

        // CENTER THE FORM ON THE SCREEN
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(lightPink);
        centerPanel.add(panel);

        JScrollPane scrollPane = new JScrollPane(centerPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBackground(lightPink);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // REGISTER DONOR
        registerButton.addActionListener(e -> {

            String nameValue = nameField.getText().trim();
            String ageValue = ageField.getText().trim();
            String phoneValue = phoneField.getText().trim();
            String cityValue = cityField.getText().trim();

            if (nameValue.isEmpty() ||
                ageValue.isEmpty() ||
                phoneValue.isEmpty() ||
                cityValue.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
                return;
            }

            try {

                int ageNumber = Integer.parseInt(ageValue);

                if (ageNumber < 18 || ageNumber > 100) {
                    JOptionPane.showMessageDialog(this,
                        "Age must be between 18 and 100!");
                    return;
                }

                if (!phoneValue.matches("[0-9]{10,15}")) {
                    JOptionPane.showMessageDialog(this,
                        "Enter a valid phone number!");
                    return;
                }

                String groupValue =
                    bloodGroup.getSelectedItem().toString();

                try (FileWriter file =
                    new FileWriter("donors.txt", true)) {

                    file.write(nameValue + "," +
                        ageNumber + "," +
                        phoneValue + "," +
                        cityValue + "," +
                        groupValue + "\n");
                }

                JOptionPane.showMessageDialog(this,
                    "Donor Registered Successfully!");

                // CHECK EXISTING BLOOD REQUESTS
                checkMatchingRequests(
                    nameValue, phoneValue, cityValue, groupValue
                );

                nameField.setText("");
                ageField.setText("");
                phoneField.setText("");
                cityField.setText("");
                bloodGroup.setSelectedIndex(0);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(this,
                    "Please enter a valid age!");

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(this,
                    "Error saving donor information!");
            }
        });

        // BACK BUTTON
        backButton.addActionListener(e -> {
            dispose();
            new DashboardFrame().setVisible(true);
        });
    }

    // CREATE LABEL AND FIELD ROW
    private JPanel createRow(String text, JComponent field) {

        JPanel row = new JPanel(new BorderLayout(20, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(500, 42));
        row.setPreferredSize(new Dimension(500, 42));

        JLabel label = new JLabel(text);
        label.setFont(labelFont);
        label.setForeground(darkBurgundy);
        label.setPreferredSize(new Dimension(160, 40));

        field.setPreferredSize(new Dimension(300, 40));

        row.add(label, BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);

        return row;
    }

    // CREATE TEXT FIELD
    private JTextField createField() {

        JTextField field = new JTextField();
        field.setFont(labelFont);
        field.setPreferredSize(new Dimension(300, 40));

        field.setBorder(new CompoundBorder(
            new LineBorder(babyPink, 2, true),
            new EmptyBorder(3, 8, 3, 8)
        ));

        return field;
    }

    // BUTTON STYLE
    private void styleButton(JButton button) {

        button.setFont(new Font("Times New Roman", Font.BOLD, 16));
        button.setBackground(burgundy);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(darkBurgundy, 1, true));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // CHECK EXISTING BLOOD REQUESTS
    void checkMatchingRequests(
        String donorName, String donorPhone,
        String donorCity, String donorGroup) {

        boolean found = false;

        try (BufferedReader br =
            new BufferedReader(new FileReader("requests.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String data[] = line.split(",", -1);

                if (data.length == 6) {

                    String requestCity = data[3].trim();
                    String requestGroup = data[4].trim();

                    if (donorCity.equalsIgnoreCase(requestCity) &&
                        donorGroup.equalsIgnoreCase(requestGroup)) {

                        found = true;

                        JOptionPane.showMessageDialog(this,
                            "♥ MATCH FOUND! ♥\n\n" +
                            "Donor matches a blood request!\n\n" +
                            "Patient: " + data[0] +
                            "\nHospital: " + data[2] +
                            "\nBlood Group: " + requestGroup +
                            "\nCity: " + requestCity +
                            "\n\nDonor: " + donorName +
                            "\nPhone: " + donorPhone,
                            "Blood Donor Match",
                            JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }

        } catch (FileNotFoundException e) {
            // No previous blood requests
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Error checking blood requests!");
        }

        if (!found) {
            JOptionPane.showMessageDialog(this,
                "No matching blood request found at the moment.");
        }
    }
}
