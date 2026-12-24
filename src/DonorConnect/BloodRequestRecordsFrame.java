
package DonorConnect;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.io.*;

public class BloodRequestRecordsFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    RequestQueue queue = new RequestQueue();

    Color burgundy = new Color(112, 25, 55);
    Color darkBurgundy = new Color(82, 15, 39);
    Color babyPink = new Color(250, 220, 230);
    Color lightPink = new Color(255, 241, 245);

    Font font = new Font("Times New Roman", Font.PLAIN, 16);

    public BloodRequestRecordsFrame() {

        setTitle("Donor Connect - Blood Request Records");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(lightPink);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(burgundy);
        header.setPreferredSize(new Dimension(1000, 100));

        JLabel title = new JLabel(
            "BLOOD REQUEST RECORDS", SwingConstants.CENTER
        );
        title.setFont(new Font("Times New Roman", Font.BOLD, 30));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "View and Manage Blood Requests",
            SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Times New Roman", Font.PLAIN, 17));
        subtitle.setForeground(babyPink);

        header.add(title);
        header.add(subtitle);
setExtendedState(JFrame.MAXIMIZED_BOTH);
        // Content Panel
        JPanel panel = new JPanel(new BorderLayout(10, 20));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel heading = new JLabel(
            "Request Information", SwingConstants.CENTER
        );
        heading.setFont(new Font("Times New Roman", Font.BOLD, 23));
        heading.setForeground(burgundy);

        String columns[] = {
            "Patient", "Phone", "Hospital",
            "City", "Blood Group", "Units", "Remove"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return column == 6;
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

        table.getColumnModel().getColumn(6).setCellRenderer(
            new ButtonRenderer()
        );

        table.getColumnModel().getColumn(6).setCellEditor(
            new ButtonEditor(new JCheckBox())
        );

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(babyPink, 2));

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        JButton processButton = new JButton("PROCESS NEXT");
        JButton refreshButton = new JButton("REFRESH");
        JButton backButton = new JButton("BACK");

        styleButton(processButton);
        styleButton(refreshButton);
        styleButton(backButton);

        processButton.setPreferredSize(new Dimension(160, 40));

        buttonPanel.add(processButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        processButton.addActionListener(e -> processNextRequest());

        refreshButton.addActionListener(e -> loadRequests());

        backButton.addActionListener(e -> {
            dispose();
            new DashboardFrame().setVisible(true);
        });

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(panel, BorderLayout.CENTER);

        add(mainPanel);

        loadRequests();

        setVisible(true);
    }

    // Load requests into Queue
    void loadRequests() {

        model.setRowCount(0);
        queue = new RequestQueue();

        try (BufferedReader br =
            new BufferedReader(new FileReader("requests.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String data[] = line.split(",", -1);

                if (data.length == 6) {
                    queue.enqueue(line);
                }
            }

            // Display Queue in table
            for (int i = 0; i < queue.size(); i++) {

                String data[] = queue.getRequest(i).split(",", -1);

                model.addRow(new Object[]{
                    data[0], data[1], data[2],
                    data[3], data[4], data[5], "−"
                });
            }

        } catch (FileNotFoundException e) {

            JOptionPane.showMessageDialog(this,
                "No blood requests found!");

        } catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                "Error reading requests!");
        }
    }

    // Process oldest request using Queue
    void processNextRequest() {

        if (queue.size() == 0) {

            JOptionPane.showMessageDialog(this,
                "No pending blood requests!");

            return;
        }

        String request = queue.dequeue();

        try {
            saveQueueToFile();

            model.removeRow(0);

            String data[] = request.split(",", -1);

            JOptionPane.showMessageDialog(this,
                "Blood Request Processed Successfully!\n\n" +
                "Patient: " + data[0] +
                "\nHospital: " + data[2] +
                "\nBlood Group: " + data[4],
                "Request Processed",
                JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException e) {

            loadRequests();

            JOptionPane.showMessageDialog(this,
                "Error updating request file!");
        }
    }

    // Delete selected request
    void removeRequest(int row) {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to remove this request?",
            "Remove Request",
            JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        if (row < 0 || row >= queue.size()) {

            JOptionPane.showMessageDialog(this,
                "Request not found!");

            loadRequests();
            return;
        }

        // Remove request from Queue
        queue.removeAt(row);

        try {

            saveQueueToFile();

            model.removeRow(row);

            JOptionPane.showMessageDialog(this,
                "Blood request removed successfully!");

        } catch (IOException e) {

            loadRequests();

            JOptionPane.showMessageDialog(this,
                "Error removing request!");
        }
    }

    // Save remaining Queue requests into file
    void saveQueueToFile() throws IOException {

        try (BufferedWriter bw =
            new BufferedWriter(new FileWriter("requests.txt"))) {

            for (int i = 0; i < queue.size(); i++) {

                bw.write(queue.getRequest(i));
                bw.newLine();
            }
        }
    }

    // Button styling
    void styleButton(JButton button) {

        button.setFont(new Font("Times New Roman", Font.BOLD, 16));
        button.setBackground(burgundy);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(darkBurgundy, 1, true));
        button.setPreferredSize(new Dimension(130, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // Minus button design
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

    // Minus button action
    class ButtonEditor extends DefaultCellEditor {

        JButton button;
        int row;

        public ButtonEditor(JCheckBox checkBox) {

            super(checkBox);

            button = new JButton("−");
            button.setBackground(babyPink);
            button.setForeground(burgundy);
            button.setFont(
                new Font("Times New Roman", Font.BOLD, 22)
            );
            button.setFocusPainted(false);

            button.addActionListener(e -> {

                int selectedRow = row;

                fireEditingStopped();

                SwingUtilities.invokeLater(() -> {
                    removeRequest(selectedRow);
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
}
