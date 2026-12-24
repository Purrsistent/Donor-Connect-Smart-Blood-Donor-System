
package DonorConnect;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class FindDonorsFrame extends JFrame {

    JComboBox<String> bloodGroup;
    JComboBox<String> sortBox;
    JTextField cityField;
    JTextArea resultArea;

    Color burgundy = new Color(112, 25, 55);
    Color darkBurgundy = new Color(82, 15, 39);
    Color babyPink = new Color(250, 220, 230);
    Color lightPink = new Color(255, 241, 245);
    Color white = Color.WHITE;

    public FindDonorsFrame() {

        setTitle("Donor Connect - Find Donors");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(lightPink);

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 5));
        header.setBackground(burgundy);
        header.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel title = new JLabel("FIND BLOOD DONORS");
        title.setFont(new Font("Times New Roman", Font.BOLD, 30));
        title.setForeground(white);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel(
            "Find the right donor and help save a life."
        );
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        subtitle.setForeground(babyPink);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        header.add(title);
        header.add(subtitle);

        main.add(header, BorderLayout.NORTH);

        // CONTENT PANEL
        JPanel content = new JPanel(null);
        content.setBackground(white);
        content.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(babyPink, 2),
            new EmptyBorder(15, 15, 15, 15)
        ));

        content.setPreferredSize(new Dimension(620, 460));

        JLabel formTitle = new JLabel("Search Donors");
        formTitle.setFont(new Font("Times New Roman", Font.BOLD, 24));
        formTitle.setForeground(darkBurgundy);
        formTitle.setBounds(230, 15, 200, 35);
        content.add(formTitle);

        // BLOOD GROUP
        JLabel groupLabel = new JLabel("Blood Group:");
        groupLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));
        groupLabel.setForeground(burgundy);
        groupLabel.setBounds(55, 75, 160, 30);
        content.add(groupLabel);

        String groups[] = {
            "All", "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        bloodGroup = new JComboBox<>(groups);
        bloodGroup.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        bloodGroup.setBounds(220, 75, 300, 38);
        bloodGroup.setBackground(white);
        bloodGroup.setForeground(darkBurgundy);
        content.add(bloodGroup);

        // CITY
        JLabel cityLabel = new JLabel("City:");
        cityLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));
        cityLabel.setForeground(burgundy);
        cityLabel.setBounds(55, 125, 160, 30);
        content.add(cityLabel);

        cityField = new JTextField();
        cityField.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        cityField.setBounds(220, 125, 300, 38);
        cityField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(babyPink, 2),
            new EmptyBorder(5, 10, 5, 10)
        ));
        content.add(cityField);

        // SORTING
        JLabel sortLabel = new JLabel("Sort By:");
        sortLabel.setFont(new Font("Times New Roman", Font.BOLD, 18));
        sortLabel.setForeground(burgundy);
        sortLabel.setBounds(55, 175, 160, 30);
        content.add(sortLabel);

        String sortingOptions[] = {
            "No Sorting", "Name A-Z", "Name Z-A"
        };

        sortBox = new JComboBox<>(sortingOptions);
        sortBox.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        sortBox.setBounds(220, 175, 300, 38);
        sortBox.setBackground(white);
        sortBox.setForeground(darkBurgundy);
        content.add(sortBox);

        // SEARCH BUTTON
        JButton searchButton = new JButton("SEARCH DONORS");
        searchButton.setBounds(220, 225, 180, 42);
        styleButton(searchButton);
        content.add(searchButton);

        // RESULTS LABEL
        JLabel resultTitle = new JLabel("Search Results");
        resultTitle.setFont(new Font("Times New Roman", Font.BOLD, 20));
        resultTitle.setForeground(burgundy);
        resultTitle.setBounds(55, 280, 200, 30);
        content.add(resultTitle);
setExtendedState(JFrame.MAXIMIZED_BOTH);
        // RESULTS AREA
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        resultArea.setForeground(darkBurgundy);
        resultArea.setBackground(lightPink);
        resultArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(resultArea);
        scroll.setBounds(55, 315, 510, 90);
        scroll.setBorder(BorderFactory.createLineBorder(babyPink, 2));
        content.add(scroll);

        // BACK BUTTON
        JButton backButton = new JButton("BACK");
        backButton.setBounds(220, 420, 180, 40);
        styleButton(backButton);
        backButton.setBackground(babyPink);
        backButton.setForeground(darkBurgundy);
        content.add(backButton);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(lightPink);
        center.add(content);

        main.add(center, BorderLayout.CENTER);

        // SEARCH FUNCTIONALITY
        searchButton.addActionListener(e -> {

            String selectedGroup =
                bloodGroup.getSelectedItem().toString();

            String city = cityField.getText().trim();

            String sorting = sortBox.getSelectedItem().toString();

            resultArea.setText("");

            ArrayList<String[]> donors = new ArrayList<>();

            try (BufferedReader br =
                new BufferedReader(new FileReader("donors.txt"))) {

                String line;

                while ((line = br.readLine()) != null) {

                    String donor[] = line.split(",", -1);

                    if (donor.length != 5) {
                        continue;
                    }

                    String donorCity = donor[3].trim();
                    String donorGroup = donor[4].trim();

                    boolean groupMatch =
                        selectedGroup.equals("All") ||
                        donorGroup.equalsIgnoreCase(selectedGroup);

                    boolean cityMatch =
                        city.isEmpty() ||
                        donorCity.equalsIgnoreCase(city);

                    if (groupMatch && cityMatch) {
                        donors.add(donor);
                    }
                }

                // BUBBLE SORT
                if (!sorting.equals("No Sorting")) {

                    for (int i = 0; i < donors.size() - 1; i++) {

                        for (int j = 0; j < donors.size() - i - 1; j++) {

                            String name1 = donors.get(j)[0].trim();
                            String name2 = donors.get(j + 1)[0].trim();

                            int comparison =
                                name1.compareToIgnoreCase(name2);

                            boolean swap = false;

                            if (sorting.equals("Name A-Z") &&
                                comparison > 0) {
                                swap = true;
                            }

                            if (sorting.equals("Name Z-A") &&
                                comparison < 0) {
                                swap = true;
                            }

                            if (swap) {
                                String[] temp = donors.get(j);
                                donors.set(j, donors.get(j + 1));
                                donors.set(j + 1, temp);
                            }
                        }
                    }
                }

                // DISPLAY RESULTS
                if (donors.isEmpty()) {

                    resultArea.setText("No matching donors found!");

                } else {

                    for (int i = 0; i < donors.size(); i++) {

                        String donor[] = donors.get(i);

                        resultArea.append(
                            "Name: " + donor[0].trim() +
                            "\nAge: " + donor[1].trim() +
                            "\nPhone: " + donor[2].trim() +
                            "\nCity: " + donor[3].trim() +
                            "\nBlood Group: " + donor[4].trim() +
                            "\n-----------------------------\n"
                        );
                    }
                }

            } catch (FileNotFoundException ex) {

                resultArea.setText(
                    "No donor records found yet!"
                );

            } catch (IOException ex) {

                resultArea.setText(
                    "Error reading donor records!"
                );
            }
        });

        // BACK BUTTON ACTION
        backButton.addActionListener(e -> {
            dispose();
            new DashboardFrame().setVisible(true);
        });

        add(main);
        setVisible(true);
    }

    // BUTTON DESIGN
    private void styleButton(JButton button) {

        button.setFont(new Font("Times New Roman", Font.BOLD, 16));
        button.setBackground(burgundy);
        button.setForeground(white);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
