
package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import data.FarmData;
import model.Cattle;
import model.Goat;
import model.Duck;
import model.Expense;
import model.Sale;

public class DashboardFrame extends JFrame {

    private final Color GREEN = new Color(37, 115, 65);
    private final Color LIGHT_GREEN = new Color(232, 244, 235);
    private final Color DARK = new Color(40, 50, 43);
    private final Color BG = new Color(247, 250, 247);

    private JLabel[] values = new JLabel[7];

    public DashboardFrame() {

        setTitle("HAQUE CATTLE - Farm Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(BG);

        JPanel sidebar = createSidebar();
        JPanel content = createDashboardContent();

        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        refreshDashboard();

        // Refresh dashboard when this window becomes active
        addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
                refreshDashboard();
            }
        });

        setVisible(true);
    }

    // ================= SIDEBAR =================

    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(GREEN);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("HAQUE CATTLE");
        logo.setFont(new Font("Arial", Font.BOLD, 22));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("FARM MANAGEMENT");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setForeground(new Color(220, 240, 225));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(40));

        String[] menu = {
            "Dashboard",
            "Cattle Management",
            "Goat Management",
            "Duck Management",
            "Chicken Management",
            "Bird Management",
            "Purchase Management",
            "Sales Management",
            "Expense Management",
            "Farm Valuation",
            "Profit & Loss",
            "Yearly Earnings",
            "Reports"
        };

        for (String item : menu) {

            JButton button = new JButton(item);

            button.setMaximumSize(new Dimension(205, 42));
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.setHorizontalAlignment(SwingConstants.LEFT);

            button.setFont(new Font("Arial", Font.PLAIN, 13));
            button.setForeground(Color.WHITE);
            button.setBackground(GREEN);

            button.setBorder(new EmptyBorder(10, 12, 10, 5));
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            button.addActionListener(e -> {

                if (item.equals("Dashboard")) {
                    refreshDashboard();
                }
                else if (item.equals("Cattle Management")) {
                    new CattleFrame();
                }
                else if (item.equals("Goat Management")) {
                    new GoatFrame();
                }
                else if (item.equals("Duck Management")) {
                    new DuckFrame();
                }
                else if (item.equals("Purchase Management")) {
                    new PurchaseFrame();
                }
                else if (item.equals("Sales Management")) {
                    new SalesFrame();
                }
                else if (item.equals("Expense Management")) {
                    new ExpenseFrame();
                }
                else if (item.equals("Farm Valuation")) {
                    new FarmValuationFrame();
                }
                else if (item.equals("Profit & Loss")) {
                    new ProfitLossFrame();
                }
                else {
                    JOptionPane.showMessageDialog(
                        this,
                        item + " module will be developed next."
                    );
                }
            });

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(5));
        }

        return sidebar;
    }

    // ================= DASHBOARD CONTENT =================

    private JPanel createDashboardContent() {

        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Header

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel headerText = new JPanel();
        headerText.setOpaque(false);
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Farm Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(DARK);

        JLabel welcome = new JLabel("Welcome to HAQUE CATTLE");
        welcome.setFont(new Font("Arial", Font.PLAIN, 14));
        welcome.setForeground(Color.GRAY);

        headerText.add(title);
        headerText.add(Box.createVerticalStrut(7));
        headerText.add(welcome);

        JButton refreshButton = new JButton("Refresh Data");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 13));
        refreshButton.setBackground(GREEN);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        refreshButton.addActionListener(e -> refreshDashboard());

        header.add(headerText, BorderLayout.WEST);
        header.add(refreshButton, BorderLayout.EAST);

        // Animal Cards

        JPanel cards = new JPanel(new GridLayout(2, 2, 18, 18));
        cards.setOpaque(false);

        cards.add(createCard("Total Cattle", "Number of cattle", 0));
        cards.add(createCard("Total Goats", "Number of goats", 1));
        cards.add(createCard("Total Ducks", "Number of ducks", 2));
        cards.add(createCard("Total Animals", "All available animals", 3));

        // Financial Cards

        JPanel finance = new JPanel(new GridLayout(1, 3, 18, 18));
        finance.setOpaque(false);

        finance.add(createCard("Farm Value", "Remaining stock purchase cost", 4));
        finance.add(createCard("Total Expenses", "All recorded expenses", 5));
        finance.add(createCard("Sales Revenue", "Total sales amount", 6));

        // Center Panel

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel animalTitle = new JLabel("Animal Overview");
        animalTitle.setFont(new Font("Arial", Font.BOLD, 19));
        animalTitle.setForeground(DARK);

        JLabel financeTitle = new JLabel("Financial Overview");
        financeTitle.setFont(new Font("Arial", Font.BOLD, 19));
        financeTitle.setForeground(DARK);

        center.add(animalTitle);
        center.add(Box.createVerticalStrut(15));
        center.add(cards);
        center.add(Box.createVerticalStrut(30));
        center.add(financeTitle);
        center.add(Box.createVerticalStrut(15));
        center.add(finance);

        content.add(header, BorderLayout.NORTH);
        content.add(center, BorderLayout.CENTER);

        return content;
    }

    // ================= DASHBOARD CARD =================

    private JPanel createCard(String name, String description, int index) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(225, 235, 226)
            ),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel title = new JLabel(name);
        title.setFont(new Font("Arial", Font.BOLD, 14));
        title.setForeground(Color.GRAY);

        values[index] = new JLabel("0");
        values[index].setFont(new Font("Arial", Font.BOLD, 29));
        values[index].setForeground(GREEN);

        JLabel info = new JLabel(description);
        info.setFont(new Font("Arial", Font.PLAIN, 12));
        info.setForeground(Color.GRAY);

        card.add(title);
        card.add(Box.createVerticalStrut(15));
        card.add(values[index]);
        card.add(Box.createVerticalStrut(8));
        card.add(info);

        return card;
    }

    // ================= REFRESH DASHBOARD =================

    private void refreshDashboard() {

        int cattleCount = 0;
        int goatCount = 0;
        int duckCount = 0;

        double farmValue = 0;
        double totalExpenses = 0;
        double salesRevenue = 0;

        // Cattle

        for (Cattle c : FarmData.cattleList) {
            cattleCount += c.getQuantity();
            farmValue += c.getTotalPurchaseCost();
        }

        // Goats

        for (Goat g : FarmData.goatList) {
            goatCount += g.getQuantity();
            farmValue += g.getTotalPurchaseCost();
        }

        // Ducks

        for (Duck d : FarmData.duckList) {
            duckCount += d.getQuantity();
            farmValue += d.getTotalPurchaseCost();
        }

        // Expenses

        for (Expense e : FarmData.expenseList) {
            totalExpenses += e.getAmount();
        }

        // Sales Revenue

        for (Sale s : FarmData.saleList) {
            salesRevenue += s.getTotalAmount();
        }

        int totalAnimals = cattleCount + goatCount + duckCount;

        // Update Dashboard Cards

        values[0].setText(String.valueOf(cattleCount));
        values[1].setText(String.valueOf(goatCount));
        values[2].setText(String.valueOf(duckCount));
        values[3].setText(String.valueOf(totalAnimals));

        values[4].setText("৳ " + String.format("%,.2f", farmValue));
        values[5].setText("৳ " + String.format("%,.2f", totalExpenses));
        values[6].setText("৳ " + String.format("%,.2f", salesRevenue));
    }
}
