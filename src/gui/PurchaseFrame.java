
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import model.Purchase;
import service.PurchaseService;
import javax.swing.plaf.basic.BasicButtonUI;
public class PurchaseFrame extends JFrame {

    private JTextField idField;
    private JTextField categoryField;
    private JTextField breedField;
    private JTextField quantityField;
    private JTextField costField;
    private JTextField dateField;
    private JTextField supplierField;

    private JComboBox<String> animalTypeBox;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel quantityLabel;

    private PurchaseService service = new PurchaseService();

    private final Color green = new Color(37, 115, 65);
    private final Color background = new Color(247, 250, 247);

    public PurchaseFrame() {

        setTitle("HAQUE CATTLE - Purchase Management");

        setSize(1150, 750);
        setMinimumSize(new Dimension(1000, 650));

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(background);

        // ================= HEADER =================

        JLabel heading = new JLabel("PURCHASE MANAGEMENT");

        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(green);

        heading.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 15, 10)
        );

        add(heading, BorderLayout.NORTH);

        // ================= MAIN PANEL =================

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBackground(background);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 15, 15, 15)
        );

        // ================= FORM PANEL =================

        JPanel formPanel = new JPanel(new GridLayout(4, 4, 12, 12));

        formPanel.setBackground(Color.WHITE);

        formPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Purchase Information"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            )
        );

        formPanel.setPreferredSize(new Dimension(1000, 185));

        idField = new JTextField();

        animalTypeBox = new JComboBox<>(
            new String[]{"Cattle", "Goat", "Duck"}
        );

        categoryField = new JTextField();
        breedField = new JTextField();
        quantityField = new JTextField();
        costField = new JTextField();
        dateField = new JTextField();
        supplierField = new JTextField();

        // Row 1
        formPanel.add(new JLabel("Purchase ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Animal Type:"));
        formPanel.add(animalTypeBox);

        // Row 2
        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);

        formPanel.add(new JLabel("Breed:"));
        formPanel.add(breedField);

        // Row 3
        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantityField);

        formPanel.add(new JLabel("Total Cost (৳):"));
        formPanel.add(costField);

        // Row 4
        formPanel.add(new JLabel("Purchase Date:"));
        formPanel.add(dateField);

        formPanel.add(new JLabel("Supplier Name:"));
        formPanel.add(supplierField);

        // ================= BUTTON PANEL =================

        JButton addButton = new JButton("Add Purchase");
        JButton searchButton = new JButton("Search");
        JButton showButton = new JButton("Show All");
        JButton clearButton = new JButton("Clear");

        JButton[] buttons = {
            addButton, searchButton, showButton, clearButton
        };


for (JButton button : buttons) {

    button.setUI(new BasicButtonUI());

    button.setBackground(green);
    button.setForeground(Color.WHITE);

    button.setOpaque(true);
    button.setContentAreaFilled(true);
    button.setBorderPainted(false);

    button.setFont(
        new Font("Arial", Font.BOLD, 13)
    );

    button.setFocusPainted(false);

    button.setPreferredSize(
        new Dimension(150, 40)
    );

    button.setCursor(
        new Cursor(Cursor.HAND_CURSOR)
    );
}


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        buttonPanel.setBackground(background);

        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        // ================= TOP PANEL =================

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        topPanel.setBackground(background);

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        topPanel.setPreferredSize(new Dimension(1000, 245));

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // ================= TABLE =================

        String[] columns = {
            "Purchase ID",
            "Animal",
            "Category",
            "Breed",
            "Quantity",
            "Total Cost",
            "Date",
            "Supplier"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        table.setRowHeight(28);

        table.setFont(new Font("Arial", Font.PLAIN, 13));

        table.getTableHeader().setBackground(green);

        table.getTableHeader().setForeground(Color.WHITE);

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        table.setSelectionBackground(
            new Color(210, 235, 215)
        );

        table.setSelectionForeground(Color.BLACK);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Purchase History")
        );

        // ================= SUMMARY =================

        totalLabel = new JLabel("Total Purchase: ৳0.00");

        quantityLabel = new JLabel("Total Quantity: 0");

        totalLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        quantityLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        totalLabel.setForeground(green);

        quantityLabel.setForeground(green);

        JPanel summaryPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 40, 12)
        );

        summaryPanel.setBackground(Color.WHITE);

        summaryPanel.add(quantityLabel);

        summaryPanel.add(totalLabel);

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

        bottomPanel.setBackground(background);

        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        bottomPanel.add(summaryPanel, BorderLayout.SOUTH);

        // Table will take the remaining available space
        mainPanel.add(bottomPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // ================= BUTTON ACTIONS =================

        addButton.addActionListener(e -> addPurchase());

        searchButton.addActionListener(e -> searchPurchase());

        showButton.addActionListener(e -> loadTable());

        clearButton.addActionListener(e -> clearFields());

        // Initial Data
        loadTable();

        setVisible(true);
    }

    // ================= ADD PURCHASE =================

    private void addPurchase() {

        try {

            int id = Integer.parseInt(
                idField.getText().trim()
            );

            String animalType =
                animalTypeBox.getSelectedItem().toString();

            String category = categoryField.getText().trim();

            String breed = breedField.getText().trim();

            int quantity = Integer.parseInt(
                quantityField.getText().trim()
            );

            double cost = Double.parseDouble(
                costField.getText().trim()
            );

            String date = dateField.getText().trim();

            String supplier = supplierField.getText().trim();

            if (id <= 0 || quantity <= 0 || cost <= 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "ID, Quantity and Cost must be positive!"
                );

                return;
            }

            if (category.isEmpty() ||
                breed.isEmpty() ||
                supplier.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all information!"
                );

                return;
            }

            LocalDate.parse(date);

            Purchase purchase = new Purchase(
                id,
                animalType,
                category,
                breed,
                quantity,
                cost,
                date,
                supplier
            );

            boolean success = service.addPurchase(purchase);

            if (success) {

                JOptionPane.showMessageDialog(
                    this,
                    "Purchase Added Successfully!\n"
                    + animalType
                    + " added to Animal Management."
                );

                loadTable();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Duplicate Purchase ID or Invalid Animal Type!"
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid numeric values!"
            );

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Date format must be YYYY-MM-DD!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Error: " + ex.getMessage()
            );
        }
    }

    // ================= LOAD TABLE =================

    private void loadTable() {

        tableModel.setRowCount(0);

        for (Purchase p : service.getAllPurchases()) {

            Object[] row = {

                p.getPurchaseId(),

                p.getAnimalType(),

                p.getCategory(),

                p.getBreed(),

                p.getQuantity(),

                String.format("%.2f", p.getTotalCost()),

                p.getPurchaseDate(),

                p.getSupplierName()
            };

            tableModel.addRow(row);
        }

        updateSummary();
    }

    // ================= UPDATE SUMMARY =================

    private void updateSummary() {

        totalLabel.setText(
            "Total Purchase: ৳"
            + String.format(
                "%.2f",
                service.getTotalPurchaseAmount()
            )
        );

        quantityLabel.setText(
            "Total Quantity: "
            + service.getTotalPurchasedQuantity()
        );
    }

    // ================= SEARCH PURCHASE =================

    private void searchPurchase() {

        try {

            int id = Integer.parseInt(
                idField.getText().trim()
            );

            Purchase p = service.searchPurchase(id);

            if (p == null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Purchase Not Found!"
                );

                return;
            }

            tableModel.setRowCount(0);

            Object[] row = {

                p.getPurchaseId(),

                p.getAnimalType(),

                p.getCategory(),

                p.getBreed(),

                p.getQuantity(),

                String.format("%.2f", p.getTotalCost()),

                p.getPurchaseDate(),

                p.getSupplierName()
            };

            tableModel.addRow(row);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Enter a valid Purchase ID!"
            );
        }
    }

    // ================= CLEAR FIELDS =================

    private void clearFields() {

        idField.setText("");

        categoryField.setText("");

        breedField.setText("");

        quantityField.setText("");

        costField.setText("");

        dateField.setText("");

        supplierField.setText("");

        animalTypeBox.setSelectedIndex(0);

        table.clearSelection();
    }
}
