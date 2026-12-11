package gui;




import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.Cattle;
import service.CattleService;

public class CattleFrame extends JFrame {

    private JTextField idField;
    private JTextField breedField;
    private JTextField quantityField;
    private JTextField costField;
    private JTextField dateField;
    private JTextField supplierField;
    private JTextField searchField;

    private JComboBox<String> categoryBox;

    private JTable cattleTable;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel costLabel;

    private CattleService service = new CattleService();

    private final Color GREEN = new Color(37, 115, 65);
    private final Color BG = new Color(247, 250, 247);

    public CattleFrame() {

        setTitle("HAQUE CATTLE - Cattle Management");

        setSize(1100, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(BG);

        add(createHeader(), BorderLayout.NORTH);

        add(createMainPanel(), BorderLayout.CENTER);

        add(createFooter(), BorderLayout.SOUTH);

        refreshTable();

        setVisible(true);
    }

    // HEADER
    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(GREEN);
        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel("CATTLE MANAGEMENT");

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        panel.add(title, BorderLayout.WEST);

        return panel;
    }

    // MAIN PANEL
    private JPanel createMainPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBackground(BG);

        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        panel.add(createForm(), BorderLayout.WEST);

        panel.add(createTablePanel(), BorderLayout.CENTER);

        return panel;
    }

    // INPUT FORM
    private JPanel createForm() {

        JPanel form = new JPanel(new GridLayout(0, 1, 8, 8));

        form.setPreferredSize(new Dimension(280, 0));
        form.setBackground(Color.WHITE);

        form.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 230, 220)
                ),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
            )
        );

        JLabel heading = new JLabel("Add / Update Cattle");

        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setForeground(GREEN);

        idField = new JTextField();
        breedField = new JTextField();
        quantityField = new JTextField();
        costField = new JTextField();
        dateField = new JTextField();
        supplierField = new JTextField();

        categoryBox = new JComboBox<>(
            new String[]{"Cow", "Bull", "Calf", "Heifer"}
        );

        addField(form, heading);
        addField(form, new JLabel("Cattle ID"));
        addField(form, idField);

        addField(form, new JLabel("Category"));
        addField(form, categoryBox);

        addField(form, new JLabel("Breed"));
        addField(form, breedField);

        addField(form, new JLabel("Quantity"));
        addField(form, quantityField);

        addField(form, new JLabel("Total Purchase Cost (৳)"));
        addField(form, costField);

        addField(form, new JLabel("Purchase Date (YYYY-MM-DD)"));
        addField(form, dateField);

        addField(form, new JLabel("Supplier Name"));
        addField(form, supplierField);

        JButton addButton = createButton("Add Cattle");
        JButton updateButton = createButton("Update Cattle");
        JButton deleteButton = createButton("Delete Cattle");
        JButton clearButton = createButton("Clear Form");

        addButton.addActionListener(e -> addCattle());

        updateButton.addActionListener(e -> updateCattle());

        deleteButton.addActionListener(e -> deleteCattle());

        clearButton.addActionListener(e -> clearForm());

        addField(form, addButton);
        addField(form, updateButton);
        addField(form, deleteButton);
        addField(form, clearButton);

        return form;
    }

    private void addField(JPanel panel, Component component) {

        panel.add(component);
    }

    // TABLE PANEL
    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBackground(BG);

        String[] columns = {
            "ID", "Category", "Breed",
            "Quantity", "Total Cost",
            "Date", "Supplier"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        cattleTable = new JTable(tableModel);

        cattleTable.setRowHeight(28);

        cattleTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        cattleTable.getTableHeader().setBackground(GREEN);
        cattleTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(cattleTable);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        searchPanel.setBackground(BG);

        searchField = new JTextField(12);

        JButton searchButton = createButton("Search ID");
        JButton refreshButton = createButton("Show All");

        searchButton.addActionListener(e -> searchCattle());

        refreshButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        searchPanel.add(new JLabel("Search Cattle ID:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        cattleTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                loadSelectedCattle();
            }
        });

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    // FOOTER
    private JPanel createFooter() {

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 15));

        footer.setBackground(Color.WHITE);

        totalLabel = new JLabel("Total Cattle: 0");

        costLabel = new JLabel("Total Purchase Cost: ৳0");

        totalLabel.setFont(new Font("Arial", Font.BOLD, 15));
        costLabel.setFont(new Font("Arial", Font.BOLD, 15));

        totalLabel.setForeground(GREEN);
        costLabel.setForeground(GREEN);

        footer.add(totalLabel);
        footer.add(costLabel);

        return footer;
    }

    // BUTTON DESIGN
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(GREEN);
        button.setForeground(Color.WHITE);

        button.setFont(new Font("Arial", Font.BOLD, 12));

        button.setFocusPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // ADD CATTLE
    private void addCattle() {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String category = categoryBox.getSelectedItem().toString();

            String breed = breedField.getText().trim();

            int quantity = Integer.parseInt(
                quantityField.getText().trim()
            );

            double cost = Double.parseDouble(
                costField.getText().trim()
            );

            String date = dateField.getText().trim();

            String supplier = supplierField.getText().trim();

            if (breed.isEmpty() || supplier.isEmpty()) {
                throw new IllegalArgumentException(
                    "Breed and Supplier are required."
                );
            }

            LocalDate.parse(date);

            if (id <= 0 || quantity <= 0 || cost <= 0) {
                throw new IllegalArgumentException(
                    "ID, Quantity and Cost must be positive."
                );
            }

            if (service.searchCattle(id) != null) {

                JOptionPane.showMessageDialog(
                    this, "This ID already exists!"
                );

                return;
            }

            Cattle cattle = new Cattle(
                id, breed, quantity, cost,
                date, category, supplier
            );

            service.addCattle(cattle);

            refreshTable();
            clearForm();

            JOptionPane.showMessageDialog(
                this, "Cattle Added Successfully!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter valid ID, Quantity and Cost."
            );

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                this, "Date format must be YYYY-MM-DD."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this, ex.getMessage()
            );
        }
    }

    // UPDATE CATTLE
    private void updateCattle() {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String breed = breedField.getText().trim();

            int quantity = Integer.parseInt(
                quantityField.getText().trim()
            );

            double cost = Double.parseDouble(
                costField.getText().trim()
            );

            String category = categoryBox.getSelectedItem().toString();

            String supplier = supplierField.getText().trim();

            if (breed.isEmpty() || supplier.isEmpty()) {
                throw new IllegalArgumentException(
                    "Breed and Supplier are required."
                );
            }

            if (quantity <= 0 || cost <= 0) {
                throw new IllegalArgumentException(
                    "Quantity and Cost must be positive."
                );
            }

            boolean updated = service.updateCattle(
                id, breed, quantity, cost, category, supplier
            );

            if (updated) {

                refreshTable();
                clearForm();

                JOptionPane.showMessageDialog(
                    this, "Cattle Updated Successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                    this, "Cattle ID Not Found!"
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter valid information."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this, ex.getMessage()
            );
        }
    }

    // DELETE CATTLE
    private void deleteCattle() {

        try {

            int id = Integer.parseInt(idField.getText().trim());

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this record?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                if (service.deleteCattle(id)) {

                    refreshTable();
                    clearForm();

                    JOptionPane.showMessageDialog(
                        this, "Cattle Deleted Successfully!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        this, "Cattle ID Not Found!"
                    );
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter a valid Cattle ID."
            );
        }
    }

    // SEARCH CATTLE
    private void searchCattle() {

        try {

            int id = Integer.parseInt(
                searchField.getText().trim()
            );

            Cattle cattle = service.searchCattle(id);

            tableModel.setRowCount(0);

            if (cattle != null) {

                addRow(cattle);

            } else {

                JOptionPane.showMessageDialog(
                    this, "Cattle Not Found!"
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Enter a valid Cattle ID."
            );
        }
    }

    // LOAD SELECTED ROW
    private void loadSelectedCattle() {

        int row = cattleTable.getSelectedRow();

        if (row >= 0) {

            idField.setText(
                tableModel.getValueAt(row, 0).toString()
            );

            categoryBox.setSelectedItem(
                tableModel.getValueAt(row, 1).toString()
            );

            breedField.setText(
                tableModel.getValueAt(row, 2).toString()
            );

            quantityField.setText(
                tableModel.getValueAt(row, 3).toString()
            );

            costField.setText(
                tableModel.getValueAt(row, 4).toString()
            );

            dateField.setText(
                tableModel.getValueAt(row, 5).toString()
            );

            supplierField.setText(
                tableModel.getValueAt(row, 6).toString()
            );
        }
    }

    // REFRESH TABLE
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Cattle cattle : service.getAllCattle()) {

            addRow(cattle);
        }

        totalLabel.setText(
            "Total Cattle: " + service.getTotalQuantity()
        );

        costLabel.setText(
            String.format(
                "Total Purchase Cost: ৳%.2f",
                service.getTotalPurchaseCost()
            )
        );
    }

    private void addRow(Cattle cattle) {

        tableModel.addRow(new Object[]{

            cattle.getId(),
            cattle.getCategory(),
            cattle.getBreed(),
            cattle.getQuantity(),
            cattle.getTotalPurchaseCost(),
            cattle.getPurchaseDate(),
            cattle.getSupplierName()

        });
    }

    // CLEAR FORM
    private void clearForm() {

        idField.setText("");
        breedField.setText("");
        quantityField.setText("");
        costField.setText("");
        dateField.setText("");
        supplierField.setText("");

        categoryBox.setSelectedIndex(0);

        cattleTable.clearSelection();
    }
}
