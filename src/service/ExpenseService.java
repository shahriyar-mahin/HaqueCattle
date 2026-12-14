
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Expense;
import util.FileHandler;

public class ExpenseService {

    public boolean addExpense(Expense expense) {

        if (expense == null ||
                expense.getExpenseId() <= 0 ||
                expense.getAmount() <= 0) {
            return false;
        }

        for (Expense e : FarmData.expenseList) {
            if (e.getExpenseId() == expense.getExpenseId()) {
                return false;
            }
        }

        FarmData.expenseList.add(expense);

        FileHandler.saveData();
        return true;
    }

    public ArrayList<Expense> getAllExpenses() {
        return FarmData.expenseList;
    }

    public Expense searchExpense(int id) {

        for (Expense e : FarmData.expenseList) {
            if (e.getExpenseId() == id) {
                return e;
            }
        }

        return null;
    }

    public double getTotalExpenses() {

        double total = 0;

        for (Expense e : FarmData.expenseList) {
            total += e.getAmount();
        }

        return total;
    }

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
