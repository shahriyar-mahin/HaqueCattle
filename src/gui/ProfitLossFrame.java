
package gui;

import javax.swing.*;
import java.awt.*;

import service.ProfitLossService;

public class ProfitLossFrame extends JFrame {

    private final Color green = new Color(37, 115, 65);
    private final Color background = new Color(247, 250, 247);

    private JLabel revenueLabel;
    private JLabel cogsLabel;
    private JLabel grossProfitLabel;
    private JLabel expenseLabel;
    private JLabel netProfitLabel;
    private JLabel statusLabel;

    private ProfitLossService service =
        new ProfitLossService();

    public ProfitLossFrame() {

        setTitle("HAQUE CATTLE - Profit & Loss");
        setSize(850, 650);
        setMinimumSize(new Dimension(750, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(background);

        // HEADER
        JLabel heading = new JLabel("PROFIT & LOSS REPORT");

        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(green);
        heading.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 15, 25)
        );

        add(heading, BorderLayout.NORTH);

        // REPORT PANEL
        JPanel reportPanel = new JPanel(new GridLayout(6, 1, 12, 12));

        reportPanel.setBackground(background);

        reportPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        );

        revenueLabel = createReportLabel();
        cogsLabel = createReportLabel();
        grossProfitLabel = createReportLabel();
        expenseLabel = createReportLabel();
        netProfitLabel = createReportLabel();
        statusLabel = createReportLabel();

        reportPanel.add(createRow("Total Sales Revenue", revenueLabel));
        reportPanel.add(createRow("Cost of Goods Sold (COGS)", cogsLabel));
        reportPanel.add(createRow("Gross Profit", grossProfitLabel));
        reportPanel.add(createRow("Operating Expenses", expenseLabel));
        reportPanel.add(createRow("Net Profit / Loss", netProfitLabel));
        reportPanel.add(createRow("Financial Status", statusLabel));

        add(reportPanel, BorderLayout.CENTER);

        // REFRESH BUTTON
        JButton refreshButton = new JButton("Refresh Report");

        refreshButton.setBackground(green);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 14));
        refreshButton.setFocusPainted(false);
        refreshButton.setPreferredSize(new Dimension(180, 42));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(background);
        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 20, 25, 20)
        );

        bottomPanel.add(refreshButton);

        add(bottomPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> updateReport());

        updateReport();

        setVisible(true);
    }

    private JLabel createReportLabel() {

        JLabel label = new JLabel("৳0.00");

        label.setFont(new Font("Arial", Font.BOLD, 17));
        label.setForeground(green);

        return label;
    }

    private JPanel createRow(String title, JLabel value) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBackground(Color.WHITE);

        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 230, 220)
                ),
                BorderFactory.createEmptyBorder(15, 18, 15, 18)
            )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 15));

        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(value, BorderLayout.EAST);

        return panel;
    }

    private String formatMoney(double amount) {

        return "৳" + String.format("%,.2f", amount);
    }

    private void updateReport() {

        double revenue = service.getSalesRevenue();
        double cogs = service.getCOGS();
        double grossProfit = service.getGrossProfit();
        double expenses = service.getOperatingExpenses();
        double netProfit = service.getNetProfit();

        revenueLabel.setText(formatMoney(revenue));
        cogsLabel.setText(formatMoney(cogs));
        grossProfitLabel.setText(formatMoney(grossProfit));
        expenseLabel.setText(formatMoney(expenses));
        netProfitLabel.setText(formatMoney(netProfit));

        statusLabel.setText(service.getFinancialStatus());

        if (netProfit > 0) {
            netProfitLabel.setForeground(green);
            statusLabel.setForeground(green);
        }

        else if (netProfit < 0) {
            netProfitLabel.setForeground(Color.RED);
            statusLabel.setForeground(Color.RED);
        }

        else {
            netProfitLabel.setForeground(Color.DARK_GRAY);
            statusLabel.setForeground(Color.DARK_GRAY);
        }
    }
}
