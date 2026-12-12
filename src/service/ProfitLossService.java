
package service;

public class ProfitLossService {

    private SaleService saleService = new SaleService();
    private ExpenseService expenseService = new ExpenseService();

    // Total Sales Revenue
    public double getSalesRevenue() {
        return saleService.getTotalSalesAmount();
    }

    // Cost of Goods Sold
    public double getCOGS() {
        return saleService.getTotalCOGS();
    }

    // Gross Profit
    public double getGrossProfit() {
        return getSalesRevenue() - getCOGS();
    }

    // Operating Expenses
    public double getOperatingExpenses() {
        return expenseService.getTotalExpenses();
    }

    // Net Profit or Loss
    public double getNetProfit() {
        return getGrossProfit() - getOperatingExpenses();
    }

    public String getFinancialStatus() {

        double profit = getNetProfit();

        if (profit > 0) {
            return "PROFIT";
        }

        else if (profit < 0) {
            return "LOSS";
        }

        return "BREAK EVEN";
    }
}
