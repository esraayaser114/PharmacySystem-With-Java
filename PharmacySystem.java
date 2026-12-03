import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Vector;

public class PharmacySystem extends JFrame {

    // (1) Input fields for the four medicine details
    private JTextField nameField   = new JTextField(14);
    private JTextField priceField  = new JTextField(6);
    private JTextField qtyField    = new JTextField(6);
    private JTextField expiryField = new JTextField(10);

    // (2) Table that displays the medicines
    private DefaultTableModel model;
    private JTable table;

    // (3) File name used to store the data
    private static final String FILE_NAME = "medicines.txt";

    public PharmacySystem() {
        setTitle("نظام إدارة الصيدلية");
        setSize(780, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // ---------- Medicine Table ----------
        String[] columns = {"الاسم", "السعر", "الكمية", "تاريخ الانتهاء"};
        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(24);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ---------- Input Fields ----------
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("بيانات الدواء"),
                BorderFactory.createEmptyBorder(8, 12, 12, 12)));
        inputPanel.add(new JLabel("الاسم:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("السعر:"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("الكمية:"));
        inputPanel.add(qtyField);
        inputPanel.add(new JLabel("تاريخ الانتهاء (yyyy-mm-dd):"));
        inputPanel.add(expiryField);
        add(inputPanel, BorderLayout.NORTH);

        // ---------- Buttons ----------
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton addButton    = new JButton("إضافة");
        JButton editButton   = new JButton("تعديل");
        JButton deleteButton = new JButton("حذف");
        JButton searchButton = new JButton("بحث");
        JButton sellButton   = new JButton("بيع");
        JButton clearButton  = new JButton("تفريغ الخانات");

        buttonsPanel.add(addButton);
        buttonsPanel.add(editButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(searchButton);
        buttonsPanel.add(sellButton);
        buttonsPanel.add(clearButton);
        add(buttonsPanel, BorderLayout.SOUTH);

        // ---------- Connect Buttons to Their Actions ----------
        addButton.addActionListener(e -> addMedicine());
        editButton.addActionListener(e -> editMedicine());
        deleteButton.addActionListener(e -> deleteMedicine());
        searchButton.addActionListener(e -> searchMedicine());
        sellButton.addActionListener(e -> sellMedicine());
        clearButton.addActionListener(e -> clearFields());

        // ---------- Display Row Details When a Table Row Is Selected ----------
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                nameField.setText(model.getValueAt(row, 0).toString());
                priceField.setText(model.getValueAt(row, 1).toString());
                qtyField.setText(model.getValueAt(row, 2).toString());
                expiryField.setText(model.getValueAt(row, 3).toString());
            }
        });

        // ---------- Load Previously Saved Data ----------
        loadFromFile();

        // ---------- Set the Interface Orientation to Right-to-Left for Arabic ----------
        getContentPane().applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    }

    // ================= Add a New Medicine =================
    private void addMedicine() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "اكتب اسم الدواء الأول");
            return;
        }
        double price;
        int qty;
        try {
            price = Double.parseDouble(priceField.getText().trim());
            qty   = Integer.parseInt(qtyField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "السعر لازم رقم، والكمية لازم رقم صحيح");
            return;
        }
        String expiry = expiryField.getText().trim();
        if (expiry.isEmpty()) expiry = "-";

        model.addRow(new Object[]{name, price, qty, expiry});
        clearFields();
        saveToFile();
    }

    // ================= Edit a Medicine =================
    private void editMedicine() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "اختاري الدواء من الجدول الأول");
            return;
        }
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "اكتب اسم الدواء");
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
            JOptionPane.showMessageDialog(this, "السعر لازم رقم، والكمية لازم رقم صحيح");
        }
    }

    // ================= Delete a Medicine =================
    private void deleteMedicine() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "اختاري الدواء اللي عايزة تحذفيه من الجدول");
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
                "متأكدة إنك عايزة تحذفي " + model.getValueAt(row, 0) + "؟",
                "تأكيد الحذف", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            clearFields();
            saveToFile();
        }
    }

    // ================= Search by Name =================
    private void searchMedicine() {
        String target = nameField.getText().trim();
        if (target.isEmpty()) {
            JOptionPane.showMessageDialog(this, "اكتبي اسم الدواء اللي بتدوري عليه في خانة الاسم");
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
        JOptionPane.showMessageDialog(this, "مفيش دواء بالاسم ده");
    }

    // ================= Sell a Medicine =================
    // Selling reduces the quantity. A medicine cannot be sold if its quantity is zero or less.
    private void sellMedicine() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "اختاري الدواء اللي اتباع من الجدول");
            return;
        }
        int qty = Integer.parseInt(model.getValueAt(row, 2).toString());
        if (qty <= 0) {
            JOptionPane.showMessageDialog(this, "الكمية خلصت، لازم تجيبي مخزون جديد");
            return;
        }
        int newQty = qty - 1;
        model.setValueAt(newQty, row, 2);
        qtyField.setText(String.valueOf(newQty));
        JOptionPane.showMessageDialog(this,
                "تم البيع ✅ الكمية الباقية: " + newQty);
        saveToFile();
    }

    // ================= Clear Input Fields =================
    private void clearFields() {
        nameField.setText("");
        priceField.setText("");
        qtyField.setText("");
        expiryField.setText("");
        table.clearSelection();
        nameField.requestFocus();
    }

    // ================= Save Data to a File =================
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
            JOptionPane.showMessageDialog(this, "مشكلة في حفظ الملف: " + ex.getMessage());
        }
    }

    // ================= Read Data from a File =================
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
            JOptionPane.showMessageDialog(this, "مشكلة في قراءة الملف: " + ex.getMessage());
        }
    }

    // ================= Entry Point =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PharmacySystem().setVisible(true);
        });
    }
}
