
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Expense;

public class ExpenseService {

    // Add Expense
    public boolean addExpense(Expense expense) {

        if (expense == null ||
            expense.getExpenseId() <= 0 ||
            expense.getAmount() <= 0) {

            return false;
        }

        // Check duplicate Expense ID
        for (Expense e : FarmData.expenseList) {

            if (e.getExpenseId() == expense.getExpenseId()) {
                return false;
            }
        }

        FarmData.expenseList.add(expense);

        return true;
    }

    // Get All Expenses
    public ArrayList<Expense> getAllExpenses() {
        return FarmData.expenseList;
    }

    // Search Expense
    public Expense searchExpense(int id) {

        for (Expense e : FarmData.expenseList) {

            if (e.getExpenseId() == id) {
                return e;
            }
        }

        return null;
    }

    // Calculate Total Expenses
    public double getTotalExpenses() {

        double total = 0;

        for (Expense e : FarmData.expenseList) {
            total += e.getAmount();
        }

        return total;
    }

    // Calculate Total Expenses by Category
    public double getExpensesByCategory(String category) {

        double total = 0;

        for (Expense e : FarmData.expenseList) {

            if (e.getCategory().equalsIgnoreCase(category)) {
                total += e.getAmount();
            }
        }

        return total;
    }
}
