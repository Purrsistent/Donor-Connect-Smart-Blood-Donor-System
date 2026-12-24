
package DonorConnect;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;

public class BloodRequestFrame extends JFrame {

    JTextField nameField, phoneField, hospitalField, cityField;
    JTextField unitsField;
    JComboBox<String> bloodGroup;

    Color burgundy = new Color(112, 25, 55);
    Color darkBurgundy = new Color(82, 15, 39);
    Color babyPink = new Color(250, 220, 230);
    Color lightPink = new Color(255, 241, 245);
    Color white = Color.WHITE;

    Font headingFont = new Font("Times New Roman", Font.BOLD, 30);
    Font labelFont = new Font("Times New Roman", Font.BOLD, 20);
    Font fieldFont = new Font("Times New Roman", Font.PLAIN, 18);

    public BloodRequestFrame() {

        setTitle("Blood Request");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(new BorderLayout());
        getContentPane().setBackground(lightPink);

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(burgundy);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBorder(new EmptyBorder(20, 10, 20, 10));

        JLabel title = new JLabel("BLOOD REQUEST FORM");
        title.setFont(headingFont);
        title.setForeground(white);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Request Blood and Help Save a Life");
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 18));
        subtitle.setForeground(babyPink);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        add(header, BorderLayout.NORTH);

        // WHITE FORM PANEL
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(white);
        formPanel.setPreferredSize(new Dimension(780, 650));

        // CONTENT PANEL
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(white);
        contentPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        nameField = createField();
        phoneField = createField();
        hospitalField = createField();
        cityField = createField();
        unitsField = createField();

        bloodGroup = new JComboBox<>(new String[]{
            "Select Blood Group",
            "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        });

        bloodGroup.setFont(fieldFont);
        bloodGroup.setBackground(white);
        bloodGroup.setPreferredSize(new Dimension(470, 42));
        bloodGroup.setMaximumSize(new Dimension(470, 42));

        // FORM ROWS
        contentPanel.add(createRow("Patient Name:", nameField));
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createRow("Phone Number:", phoneField));
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createRow("Hospital Name:", hospitalField));
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createRow("City:", cityField));
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createRow("Blood Group:", bloodGroup));
        contentPanel.add(Box.createVerticalStrut(15));

        contentPanel.add(createRow("Required Units:", unitsField));
        contentPanel.add(Box.createVerticalStrut(30));

        // BUTTONS
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 5));
        buttonPanel.setBackground(white);

        JButton submitButton = styleButton("SUBMIT REQUEST");
        JButton backButton = styleButton("BACK");

        submitButton.addActionListener(e -> submitRequest());

        backButton.addActionListener(e -> {
            dispose();
            new DashboardFrame().setVisible(true);
        });

        buttonPanel.add(submitButton);
        buttonPanel.add(backButton);

        contentPanel.add(buttonPanel);

        // CENTER CONTENT INSIDE WHITE PANEL
        formPanel.add(contentPanel);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(lightPink);
        centerPanel.add(formPanel);

        JScrollPane scrollPane = new JScrollPane(centerPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(15);

        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private JTextField createField() {

        JTextField field = new JTextField();
        field.setFont(fieldFont);
        field.setPreferredSize(new Dimension(470, 42));
        field.setMaximumSize(new Dimension(470, 42));

        return field;
    }

    private JPanel createRow(String labelText, JComponent field) {

        JPanel row = new JPanel(new BorderLayout(20, 5));
        row.setBackground(white);
        row.setPreferredSize(new Dimension(700, 44));
        row.setMaximumSize(new Dimension(700, 44));

        JLabel label = new JLabel(labelText);
        label.setFont(labelFont);
        label.setForeground(burgundy);
        label.setPreferredSize(new Dimension(190, 42));

        row.add(label, BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);

        return row;
    }

    private JButton styleButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Times New Roman", Font.BOLD, 18));
        button.setBackground(burgundy);
        button.setForeground(white);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(14, 25, 14, 25));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // SUBMIT REQUEST
    private void submitRequest() {

        String nameValue = nameField.getText().trim();
        String phoneValue = phoneField.getText().trim();
        String hospitalValue = hospitalField.getText().trim();
        String cityValue = cityField.getText().trim();
        String groupValue = (String) bloodGroup.getSelectedItem();
        String unitValue = unitsField.getText().trim();

        if (nameValue.isEmpty() ||
            phoneValue.isEmpty() ||
            hospitalValue.isEmpty() ||
            cityValue.isEmpty() ||
            unitValue.isEmpty() ||
            groupValue.equals("Select Blood Group")) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int unitCount;

        try {
            unitCount = Integer.parseInt(unitValue);

            if (unitCount <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Units must be greater than zero."
                );
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid number of units."
            );
            return;
        }

        // CHECK DONOR BEFORE SAVING REQUEST
        boolean donorFound = checkMatchingDonors(
            nameValue, cityValue, groupValue
        );

        // SAVE ONLY IF NO MATCHING DONOR IS FOUND
        if (!donorFound) {

            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter("requests.txt", true))) {

                writer.write(
                    nameValue + "," +
                    phoneValue + "," +
                    hospitalValue + "," +
                    cityValue + "," +
                    groupValue + "," +
                    unitCount
                );

                writer.newLine();

                JOptionPane.showMessageDialog(
                    this,
                    "No matching donor found at the moment.\n" +
                    "Your blood request has been submitted successfully."
                );

                clearFields();

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Error saving blood request."
                );
            }
        }
    }

    // CHECK MATCHING DONORS
    private boolean checkMatchingDonors(
            String patientName, String city, String group) {

        boolean found = false;

        try (BufferedReader reader = new BufferedReader(
                new FileReader("donors.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 5) {

                    String donorName = data[0].trim();
                    String donorPhone = data[2].trim();
                    String donorCity = data[3].trim();
                    String donorGroup = data[4].trim();

                    if (donorCity.equalsIgnoreCase(city) &&
                        donorGroup.equalsIgnoreCase(group)) {

                        found = true;

                        JOptionPane.showMessageDialog(
                            this,
                            "Matching Donor Found!\n\n" +
                            "Donor Name: " + donorName + "\n" +
                            "Phone: " + donorPhone + "\n" +
                            "Blood Group: " + donorGroup + "\n" +
                            "City: " + donorCity,
                            "Donor Found",
                            JOptionPane.INFORMATION_MESSAGE
                        );

                        break;
                    }
                }
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Error reading donor records."
            );
        }

        return found;
    }

    private void clearFields() {

        nameField.setText("");
        phoneField.setText("");
        hospitalField.setText("");
        cityField.setText("");
        bloodGroup.setSelectedIndex(0);
        unitsField.setText("");
    }
}
