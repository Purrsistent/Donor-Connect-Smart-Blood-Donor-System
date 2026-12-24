
package DonorConnect;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;

public class DonorRecordsFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    Color burgundy = new Color(112, 25, 55);
    Color darkBurgundy = new Color(82, 15, 39);
    Color babyPink = new Color(250, 220, 230);
    Color lightPink = new Color(255, 241, 245);

    Font font = new Font("Times New Roman", Font.PLAIN, 16);

    public DonorRecordsFrame() {

        setTitle("Donor Connect - Donor Records");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
setExtendedState(JFrame.MAXIMIZED_BOTH);
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightPink);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(burgundy);
        header.setPreferredSize(new Dimension(950, 100));

        JLabel title = new JLabel(
            "REGISTERED DONORS", SwingConstants.CENTER
        );
        title.setFont(new Font("Times New Roman", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "View and Manage Donor Records",
            SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        subtitle.setForeground(babyPink);

        header.add(title);
        header.add(subtitle);

        // Main content
        JPanel panel = new JPanel(new BorderLayout(10, 20));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(30, 35, 30, 35));

        JLabel heading = new JLabel(
            "Donor Information", SwingConstants.CENTER
        );
        heading.setFont(new Font("Times New Roman", Font.BOLD, 23));
        heading.setForeground(burgundy);

        String columns[] = {
            "Name", "Age", "Phone", "City", "Blood Group", "Remove"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return column == 5;
            }
        };

        table = new JTable(model);
        table.setFont(font);
        table.setRowHeight(35);
        table.setSelectionBackground(babyPink);
        table.setSelectionForeground(darkBurgundy);
        table.setGridColor(babyPink);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(
            new Font("Times New Roman", Font.BOLD, 17)
        );
        tableHeader.setBackground(burgundy);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(100, 40));

        table.getColumnModel().getColumn(5).setCellRenderer(
            new ButtonRenderer()
        );

        table.getColumnModel().getColumn(5).setCellEditor(
            new ButtonEditor(new JCheckBox())
        );

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(babyPink, 2));

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        JButton refreshButton = new JButton("REFRESH");
        JButton backButton = new JButton("BACK");

        styleButton(refreshButton);
        styleButton(backButton);

        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadDonors());

        backButton.addActionListener(e -> {
            dispose();
            new DashboardFrame().setVisible(true);
        });

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(panel, BorderLayout.CENTER);

        add(mainPanel);

        loadDonors();

        setVisible(true);
    }

    // Load donors using Linked List
    void loadDonors() {

        model.setRowCount(0);

        DonorLinkedList donors = new DonorLinkedList();

        try (BufferedReader br =
            new BufferedReader(new FileReader("donors.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String data[] = line.split(",", -1);

                if (data.length == 5) {
                    donors.addDonor(line);
                }
            }

            // Display linked list records in table
            for (int i = 0; i < donors.size(); i++) {

                String data[] = donors.getDonor(i).split(",", -1);

                model.addRow(new Object[]{
                    data[0], data[1], data[2],
                    data[3], data[4], "−"
                });
            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this,
                "No donor records found!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Error reading donor records!");
        }
    }

    // Remove donor using Linked List
    void removeDonor(int row) {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to remove this donor?",
            "Remove Donor",
            JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        DonorLinkedList donors = new DonorLinkedList();

        // Read file records into linked list
        try (BufferedReader br =
            new BufferedReader(new FileReader("donors.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String data[] = line.split(",", -1);

                if (data.length == 5) {
                    donors.addDonor(line);
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Error reading donor file!");
            return;
        }

        if (row < 0 || row >= donors.size()) {
            JOptionPane.showMessageDialog(this,
                "Donor not found!");
            loadDonors();
            return;
        }

        // Delete donor from linked list
        donors.deleteDonor(row);

        // Update donors.txt file
        try (BufferedWriter bw =
            new BufferedWriter(new FileWriter("donors.txt"))) {

            for (int i = 0; i < donors.size(); i++) {
                bw.write(donors.getDonor(i));
                bw.newLine();
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                "Error removing donor!");
            return;
        }

        model.removeRow(row);

        JOptionPane.showMessageDialog(this,
            "Donor removed successfully!");
    }

    void styleButton(JButton button) {

        button.setFont(new Font("Times New Roman", Font.BOLD, 16));
        button.setBackground(burgundy);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(darkBurgundy, 1, true));
        button.setPreferredSize(new Dimension(130, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    class ButtonRenderer extends JButton
        implements TableCellRenderer {

        public ButtonRenderer() {
            setText("−");
            setBackground(babyPink);
            setForeground(burgundy);
            setFont(new Font("Times New Roman", Font.BOLD, 22));
            setFocusPainted(false);
        }

        public Component getTableCellRendererComponent(
            JTable table, Object value, boolean selected,
            boolean focus, int row, int column) {

            return this;
        }
    }

    class ButtonEditor extends DefaultCellEditor {

        JButton button;
        int row;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);

            button = new JButton("−");
            button.setBackground(babyPink);
            button.setForeground(burgundy);
            button.setFont(new Font("Times New Roman", Font.BOLD, 22));
            button.setFocusPainted(false);

            button.addActionListener(e -> {

                int selectedRow = row;

                fireEditingStopped();

                SwingUtilities.invokeLater(() -> {
                    removeDonor(selectedRow);
                });
            });
        }

        public Component getTableCellEditorComponent(
            JTable table, Object value, boolean selected,
            int row, int column) {

            this.row = table.convertRowIndexToModel(row);
            return button;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DonorRecordsFrame();
        });
    }
}
