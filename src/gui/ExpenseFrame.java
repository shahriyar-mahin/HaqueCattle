
package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.plaf.basic.BasicButtonUI;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import model.Expense;
import service.ExpenseService;

public class ExpenseFrame extends JFrame {

    private JTextField idField;
    private JTextField amountField;
    private JTextField dateField;
    private JTextField paidToField;
    private JTextField descriptionField;

    private JComboBox<String> categoryBox;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;

    private ExpenseService service = new ExpenseService();

    private final Color green = new Color(37, 115, 65);
    private final Color background = new Color(247, 250, 247);

    public ExpenseFrame() {

        setTitle("HAQUE CATTLE - Expense Management");

        setSize(1150, 750);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(background);

        // ================= HEADER =================

        JLabel heading = new JLabel("EXPENSE MANAGEMENT");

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

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 12, 12));

        formPanel.setBackground(Color.WHITE);

        formPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Expense Information"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            )
        );

        formPanel.setPreferredSize(new Dimension(1000, 150));

        idField = new JTextField();
        amountField = new JTextField();
        dateField = new JTextField();
        paidToField = new JTextField();
        descriptionField = new JTextField();

        categoryBox = new JComboBox<>(new String[]{
            "Food & Feed",
            "Medicine",
            "Labour Cost",
            "Electricity Bill",
            "Transportation",
            "Maintenance",
            "Other"
        });

        // Row 1
        formPanel.add(new JLabel("Expense ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryBox);

        // Row 2
        formPanel.add(new JLabel("Amount (৳):"));
        formPanel.add(amountField);

        formPanel.add(new JLabel("Expense Date:"));
        formPanel.add(dateField);

        // Row 3
        formPanel.add(new JLabel("Paid To / Receiver:"));
        formPanel.add(paidToField);

        formPanel.add(new JLabel("Description:"));
        formPanel.add(descriptionField);

        // ================= BUTTONS =================

        JButton addButton = new JButton("Add Expense");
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

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        buttonPanel.setBackground(background);

        for (JButton button : buttons) {
            buttonPanel.add(button);
        }

        // ================= TOP PANEL =================

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        topPanel.setBackground(background);

        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        topPanel.setPreferredSize(new Dimension(1000, 215));

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // ================= TABLE =================

        String[] columns = {
            "Expense ID",
            "Category",
            "Amount",
            "Date",
            "Paid To",
            "Description"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        table.setRowHeight(28);

        table.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );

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
            BorderFactory.createTitledBorder("Expense History")
        );

        // ================= SUMMARY =================

        totalLabel = new JLabel("Total Expenses: ৳0.00");

        totalLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        totalLabel.setForeground(green);

        JPanel summaryPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 40, 12)
        );

        summaryPanel.setBackground(Color.WHITE);

        summaryPanel.add(totalLabel);

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

        bottomPanel.setBackground(background);

        bottomPanel.add(scrollPane, BorderLayout.CENTER);
        bottomPanel.add(summaryPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // ================= BUTTON ACTIONS =================

        addButton.addActionListener(e -> addExpense());

        searchButton.addActionListener(e -> searchExpense());

        showButton.addActionListener(e -> loadTable());

        clearButton.addActionListener(e -> clearFields());

        loadTable();

        setVisible(true);
    }

    // ================= ADD EXPENSE =================

    private void addExpense() {

        try {

            int id = Integer.parseInt(
                idField.getText().trim()
            );

            String category =
                categoryBox.getSelectedItem().toString();

            double amount = Double.parseDouble(
                amountField.getText().trim()
            );

            String date = dateField.getText().trim();

            String paidTo = paidToField.getText().trim();

            String description =
                descriptionField.getText().trim();

            if (id <= 0 || amount <= 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Expense ID and Amount must be positive!"
                );

                return;
            }

            if (paidTo.isEmpty() || description.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in Paid To and Description!"
                );

                return;
            }

            LocalDate.parse(date);

            Expense expense = new Expense(
                id,
                category,
                amount,
                date,
                paidTo,
                description
            );

            boolean success = service.addExpense(expense);

            if (success) {

                JOptionPane.showMessageDialog(
                    this,
                    "Expense Added Successfully!"
                );

                loadTable();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Duplicate Expense ID or Invalid Information!"
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Enter valid numeric ID and Amount!"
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

        for (Expense e : service.getAllExpenses()) {

            Object[] row = {

                e.getExpenseId(),

                e.getCategory(),

                String.format("%.2f", e.getAmount()),

                e.getExpenseDate(),

                e.getPaidTo(),

                e.getDescription()
            };

            tableModel.addRow(row);
        }

        updateSummary();
    }

    // ================= UPDATE SUMMARY =================

    private void updateSummary() {

        totalLabel.setText(
            "Total Expenses: ৳"
            + String.format("%.2f", service.getTotalExpenses())
        );
    }

    // ================= SEARCH EXPENSE =================

    private void searchExpense() {

        try {

            int id = Integer.parseInt(
                idField.getText().trim()
            );

            Expense e = service.searchExpense(id);

            if (e == null) {

                JOptionPane.showMessageDialog(
                    this,
                    "Expense Not Found!"
                );

                return;
            }

            tableModel.setRowCount(0);

            tableModel.addRow(new Object[]{

                e.getExpenseId(),

                e.getCategory(),

                String.format("%.2f", e.getAmount()),

                e.getExpenseDate(),

                e.getPaidTo(),

                e.getDescription()
            });

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Enter a valid Expense ID!"
            );
        }
    }

    // ================= CLEAR FIELDS =================

    private void clearFields() {

        idField.setText("");
        amountField.setText("");
        dateField.setText("");
        paidToField.setText("");
        descriptionField.setText("");

        categoryBox.setSelectedIndex(0);

        table.clearSelection();
    }
}
