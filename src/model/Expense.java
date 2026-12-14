
package model;
import java.io.Serializable;
public class Expense implements Serializable {

    private static final long serialVersionUID = 1L;
    private int expenseId;
    private String category;
    private double amount;
    private String expenseDate;
    private String paidTo;
    private String description;

    public Expense(int expenseId, String category,
                   double amount, String expenseDate,
                   String paidTo, String description) {

        this.expenseId = expenseId;
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
        this.paidTo = paidTo;
        this.description = description;
    }

    public int getExpenseId() {
        return expenseId;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getExpenseDate() {
        return expenseDate;
    }

    public String getPaidTo() {
        return paidTo;
    }

    public String getDescription() {
        return description;
    }
}
