import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

// ============================================================
//  Pharmacy Management System - Java practical project
//  Compile:  javac PharmacySystem.java
//  Run:      java PharmacySystem
// ============================================================
public class PharmacySystem extends JFrame {

    // (1) Input fields: the four attributes of a medicine
    private JTextField nameField   = new JTextField(14);
    private JTextField priceField  = new JTextField(6);
    private JTextField qtyField    = new JTextField(6);
    private JTextField expiryField = new JTextField(10);

    // (2) The table that displays the medicines
    private DefaultTableModel model;
    private JTable table;

    // (3) The file where the data is stored
    private static final String FILE_NAME = "medicines.txt";

    public PharmacySystem() {
        setTitle("Pharmacy Management System");
        setSize(780, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // ---------- Table ----------
        String[] columns = {"Name", "Price", "Quantity", "Expiry Date"};
        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ---------- Input fields ----------
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Medicine Details"),
                BorderFactory.createEmptyBorder(8, 12, 12, 12)));
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(qtyField);
        inputPanel.add(new JLabel("Expiry (yyyy-mm-dd):"));
        inputPanel.add(expiryField);
        add(inputPanel, BorderLayout.NORTH);

        // ---------- Buttons ----------
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton addButton    = new JButton("Add");
        JButton editButton   = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton sellButton   = new JButton("Sell");
        JButton clearButton  = new JButton("Clear");

        buttonsPanel.add(addButton);
        buttonsPanel.add(editButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(searchButton);
        buttonsPanel.add(sellButton);
        buttonsPanel.add(clearButton);
        add(buttonsPanel, BorderLayout.SOUTH);

        // ---------- Connect each button to its action ----------
        addButton.addActionListener(e -> addMedicine());
        editButton.addActionListener(e -> editMedicine());
        deleteButton.addActionListener(e -> deleteMedicine());
        searchButton.addActionListener(e -> searchMedicine());
        sellButton.addActionListener(e -> sellMedicine());
        clearButton.addActionListener(e -> clearFields());

        // ---------- Selecting a row fills the input fields ----------
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                nameField.setText(model.getValueAt(row, 0).toString());
                priceField.setText(model.getValueAt(row, 1).toString());
                qtyField.setText(model.getValueAt(row, 2).toString());
                expiryField.setText(model.getValueAt(row, 3).toString());
            }
        });

        // ---------- Load the data saved from a previous run ----------
        loadFromFile();
    }

    // ================= Add a new medicine =================
    private void addMedicine() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the medicine name first.");
            return;
        }
        double price;
        int qty;
        try {
            price = Double.parseDouble(priceField.getText().trim());
            qty   = Integer.parseInt(qtyField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Price must be a number and quantity must be a whole number.");
            return;
        }
        String expiry = expiryField.getText().trim();
        if (expiry.isEmpty()) expiry = "-";

        model.addRow(new Object[]{name, price, qty, expiry});
        clearFields();
        saveToFile();
    }

    // ================= Edit the selected medicine =================
    private void editMedicine() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a medicine from the table first.");
            return;
        }
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the medicine name.");
            return;
        }
        try {
            double price = Double.parseDouble(priceField.getText().trim());
            int qty      = Integer.parseInt(qtyField.getText().trim());
            String expiry = expiryField.getText().trim();
            if (expiry.isEmpty()) expiry = "-";

            model.setValueAt(name,   row, 0);
            model.setValueAt(price,  row, 1);
            model.setValueAt(qty,    row, 2);
            model.setValueAt(expiry, row, 3);
            saveToFile();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Price must be a number and quantity must be a whole number.");
        }
    }

    // ================= Delete the selected medicine =================
    private void deleteMedicine() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select the medicine you want to delete from the table.");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete " + model.getValueAt(row, 0) + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            clearFields();
            saveToFile();
        }
    }

    // ================= Search by name =================
    private void searchMedicine() {
        String target = nameField.getText().trim();
        if (target.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Type the medicine name you are looking for in the Name field.");
            return;
        }
        for (int i = 0; i < model.getRowCount(); i++) {
            String name = model.getValueAt(i, 0).toString();
            if (name.toLowerCase().contains(target.toLowerCase())) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "No medicine with that name.");
    }

    // ================= Sell one unit =================
    // Selling decreases the quantity by one. If the quantity is zero,
    // the sale is refused because there is no stock left.
    private void sellMedicine() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select the medicine that was sold from the table.");
            return;
        }
        int qty = Integer.parseInt(model.getValueAt(row, 2).toString());
        if (qty <= 0) {
            JOptionPane.showMessageDialog(this, "Out of stock. You need to add new stock.");
            return;
        }
        int newQty = qty - 1;
        model.setValueAt(newQty, row, 2);
        qtyField.setText(String.valueOf(newQty));
        JOptionPane.showMessageDialog(this,
                "Sale recorded. Remaining quantity: " + newQty);
        saveToFile();
    }

    // ================= Clear the input fields =================
    private void clearFields() {
        nameField.setText("");
        priceField.setText("");
        qtyField.setText("");
        expiryField.setText("");
        table.clearSelection();
        nameField.requestFocus();
    }

    // ================= Save the table to the file =================
    private void saveToFile() {
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(FILE_NAME), "UTF-8"))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                out.println(model.getValueAt(i, 0) + "\t"
                          + model.getValueAt(i, 1) + "\t"
                          + model.getValueAt(i, 2) + "\t"
                          + model.getValueAt(i, 3));
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save the file: " + ex.getMessage());
        }
    }

    // ================= Load the table from the file =================
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader in = new BufferedReader(new InputStreamReader(
                new FileInputStream(file), "UTF-8"))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] parts = line.split("\t");
                if (parts.length == 4) {
                    model.addRow(new Object[]{
                            parts[0],
                            Double.parseDouble(parts[1]),
                            Integer.parseInt(parts[2]),
                            parts[3]
                    });
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not read the file: " + ex.getMessage());
        }
    }

    // ================= Program entry point =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PharmacySystem().setVisible(true);
        });
    }
}
