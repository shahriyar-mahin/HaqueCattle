
package gui;

import javax.swing.*;
import java.awt.*;
import service.FarmValuationService;

public class FarmValuationFrame extends JFrame {

    private final Color green = new Color(37, 115, 65);
    private final Color background = new Color(247, 250, 247);

    private JLabel cattleValueLabel;
    private JLabel goatValueLabel;
    private JLabel duckValueLabel;
    private JLabel otherAssetsLabel;
    private JLabel totalValueLabel;
    private JLabel quantityLabel;

    private FarmValuationService service =
        new FarmValuationService();

    public FarmValuationFrame() {

        setTitle("HAQUE CATTLE - Farm Valuation");
        setSize(950, 650);
        setMinimumSize(new Dimension(800, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(background);

        // HEADER
        JLabel heading = new JLabel("FARM VALUATION");

        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(green);
        heading.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 15, 25)
        );

        add(heading, BorderLayout.NORTH);

        // VALUE CARDS
        JPanel cardsPanel = new JPanel(new GridLayout(2, 2, 18, 18));

        cardsPanel.setBackground(background);
        cardsPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 25, 15, 25)
        );

        cattleValueLabel = new JLabel();
        goatValueLabel = new JLabel();
        duckValueLabel = new JLabel();
        otherAssetsLabel = new JLabel();

        cardsPanel.add(createCard("CATTLE VALUE", cattleValueLabel));
        cardsPanel.add(createCard("GOAT VALUE", goatValueLabel));
        cardsPanel.add(createCard("DUCK VALUE", duckValueLabel));
        cardsPanel.add(createCard("OTHER ASSETS", otherAssetsLabel));

        add(cardsPanel, BorderLayout.CENTER);

        // SUMMARY PANEL
        JPanel summaryPanel = new JPanel(new GridLayout(2, 1, 8, 8));

        summaryPanel.setBackground(Color.WHITE);
        summaryPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(green, 2),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
            )
        );

        totalValueLabel = new JLabel();
        quantityLabel = new JLabel();

        totalValueLabel.setFont(
            new Font("Arial", Font.BOLD, 24)
        );

        totalValueLabel.setForeground(green);

        quantityLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        summaryPanel.add(totalValueLabel);
        summaryPanel.add(quantityLabel);

        // REFRESH BUTTON
        JButton refreshButton = new JButton("Refresh Valuation");

        refreshButton.setBackground(green);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        bottomPanel.setBackground(background);
        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 25, 25, 25)
        );

        bottomPanel.add(summaryPanel, BorderLayout.CENTER);
        bottomPanel.add(refreshButton, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> updateValuation());

        updateValuation();

        setVisible(true);
    }

    private JPanel createCard(String title, JLabel valueLabel) {

        JPanel card = new JPanel(new BorderLayout(10, 10));

        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(220, 230, 220)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        titleLabel.setForeground(green);

        valueLabel.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        valueLabel.setForeground(Color.DARK_GRAY);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void updateValuation() {

        cattleValueLabel.setText(
            formatMoney(service.getCattleValue())
        );

        goatValueLabel.setText(
            formatMoney(service.getGoatValue())
        );

        duckValueLabel.setText(
            formatMoney(service.getDuckValue())
        );

        otherAssetsLabel.setText(
            formatMoney(service.getOtherAssetsValue())
        );

        totalValueLabel.setText(
            "TOTAL FARM VALUE: " +
            formatMoney(service.getTotalFarmValue())
        );

        quantityLabel.setText(
            "Total Animals in Farm: " +
            service.getTotalAnimalQuantity()
        );
    }

    private String formatMoney(double amount) {

        return "৳" + String.format("%,.2f", amount);
    }
}
