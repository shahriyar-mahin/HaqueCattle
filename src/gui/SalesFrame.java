
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.plaf.basic.BasicButtonUI;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import model.Sale;
import service.SaleService;

public class SalesFrame extends JFrame {

    private JTextField saleIdField;
    private JTextField animalIdField;
    private JTextField quantityField;
    private JTextField priceField;
    private JTextField dateField;
    private JTextField buyerField;

    private JComboBox<String> animalTypeBox;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel quantityLabel;

    private SaleService service = new SaleService();

    private final Color green = new Color(37, 115, 65);
    private final Color background = new Color(247, 250, 247);

    public SalesFrame() {

        setTitle("HAQUE CATTLE - Sales Management");
        setSize(1150, 750);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(background);

        // HEADER
        JLabel heading = new JLabel("SALES MANAGEMENT");

        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(green);
        heading.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 15, 10)
        );

        add(heading, BorderLayout.NORTH);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(background);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 15, 15, 15)
        );

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridLayout(3, 4, 12, 12));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Sales Information"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            )
        );

        formPanel.setPreferredSize(new Dimension(1000, 150));

        saleIdField = new JTextField();
        animalIdField = new JTextField();
        quantityField = new JTextField();
        priceField = new JTextField();
        dateField = new JTextField();
        buyerField = new JTextField();

        animalTypeBox = new JComboBox<>(
            new String[]{"Cattle", "Goat", "Duck"}
        );

        // Row 1
        formPanel.add(new JLabel("Sale ID:"));
        formPanel.add(saleIdField);

        formPanel.add(new JLabel("Animal Type:"));
        formPanel.add(animalTypeBox);

        // Row 2
        formPanel.add(new JLabel("Animal ID:"));
        formPanel.add(animalIdField);

        formPanel.add(new JLabel("Quantity Sold:"));
        formPanel.add(quantityField);

        // Row 3
        formPanel.add(new JLabel("Unit Sale Price (৳):"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Sale Date:"));
        formPanel.add(dateField);

        // BUYER FIELD
        JPanel buyerPanel = new JPanel(new BorderLayout(10, 5));
        buyerPanel.setBackground(Color.WHITE);
        buyerPanel.add(new JLabel("Buyer Name:"), BorderLayout.WEST);
        buyerPanel.add(buyerField, BorderLayout.CENTER);

        // BUTTONS
        JButton addButton = new JButton("Add Sale");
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
            button.setFont(new Font("Arial", Font.BOLD, 13));
            button.setFocusPainted(false);
            button.setPreferredSize(new Dimension(150, 40));
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        buttonPanel.setBackground(background);

        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        // TOP PANEL
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBackground(background);

        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buyerPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        topPanel.setPreferredSize(new Dimension(1000, 235));

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // TABLE
        String[] columns = {
            "Sale ID",
            "Animal",
            "Animal ID",
            "Quantity",
            "Unit Price",
            "Total Amount",
            "Sale Date",
            "Buyer"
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

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Sales History")
        );

        // SUMMARY
        totalLabel = new JLabel("Total Sales: ৳0.00");
        quantityLabel = new JLabel("Total Sold: 0");

        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        quantityLabel.setFont(new Font("Arial", Font.BOLD, 16));

        totalLabel.setForeground(green);
        quantityLabel.setForeground(green);

        JPanel summaryPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 40, 12)
        );

        summaryPanel.setBackground(Color.WHITE);
        summaryPanel.add(quantityLabel);
        summaryPanel.add(totalLabel);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
        bottomPanel.setBackground(background);

        bottomPanel.add(scrollPane, BorderLayout.CENTER);
        bottomPanel.add(summaryPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // BUTTON ACTIONS
        addButton.addActionListener(e -> addSale());
        searchButton.addActionListener(e -> searchSale());
        showButton.addActionListener(e -> loadTable());
        clearButton.addActionListener(e -> clearFields());

        loadTable();

        setVisible(true);
    }

    // ADD SALE
    private void addSale() {

        try {

            int saleId = Integer.parseInt(
                saleIdField.getText().trim()
            );

            String animalType =
                animalTypeBox.getSelectedItem().toString();

            int animalId = Integer.parseInt(
                animalIdField.getText().trim()
            );

            int quantity = Integer.parseInt(
                quantityField.getText().trim()
            );

            double unitPrice = Double.parseDouble(
                priceField.getText().trim()
            );

            String date = dateField.getText().trim();
            String buyer = buyerField.getText().trim();

            if (saleId <= 0 || animalId <= 0 ||
                quantity <= 0 || unitPrice <= 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "IDs, quantity and price must be positive!"
                );

                return;
            }

            if (buyer.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter buyer name!"
                );

                return;
            }

            LocalDate.parse(date);

            Sale sale = new Sale(
                saleId,
                animalType,
                animalId,
                quantity,
                unitPrice,
                date,
                buyer
            );

            boolean success = service.addSale(sale);

            if (success) {

                JOptionPane.showMessageDialog(
                    this,
                    "Sale Added Successfully!\n"
                    + "Animal stock has been reduced.\n"
                    + "Total Amount: ৳"
                    + String.format("%.2f", sale.getTotalAmount())
                );

                loadTable();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Sale failed!\n"
                    + "Check Animal ID, available stock, "
                    + "or duplicate Sale ID."
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Enter valid numeric values!"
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

    // LOAD TABLE
    private void loadTable() {

        tableModel.setRowCount(0);

        for (Sale s : service.getAllSales()) {

            Object[] row = {
                s.getSaleId(),
                s.getAnimalType(),
                s.getAnimalId(),
                s.getQuantity(),
                String.format("%.2f", s.getUnitPrice()),
                String.format("%.2f", s.getTotalAmount()),
                s.getSaleDate(),
                s.getBuyerName()
            };

            tableModel.addRow(row);
        }

        updateSummary();
    }

    // UPDATE SUMMARY
    private void updateSummary() {

        totalLabel.setText(
            "Total Sales: ৳"
            + String.format("%.2f", service.getTotalSalesAmount())
        );

        quantityLabel.setText(
            "Total Sold: " + service.getTotalSoldQuantity()
        );
    }

    // SEARCH SALE
    private void searchSale() {

        try {

            int id = Integer.parseInt(
                saleIdField.getText().trim()
            );

            Sale s = service.searchSale(id);

            if (s == null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Sale Not Found!"
                );

                return;
            }

            tableModel.setRowCount(0);

            tableModel.addRow(new Object[]{
                s.getSaleId(),
                s.getAnimalType(),
                s.getAnimalId(),
                s.getQuantity(),
                String.format("%.2f", s.getUnitPrice()),
                String.format("%.2f", s.getTotalAmount()),
                s.getSaleDate(),
                s.getBuyerName()
            });

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Enter a valid Sale ID!"
            );
        }
    }

    // CLEAR FIELDS
    private void clearFields() {

        saleIdField.setText("");
        animalIdField.setText("");
        quantityField.setText("");
        priceField.setText("");
        dateField.setText("");
        buyerField.setText("");

        animalTypeBox.setSelectedIndex(0);

        table.clearSelection();
    }
}
