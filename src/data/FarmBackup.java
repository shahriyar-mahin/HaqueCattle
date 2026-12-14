
package data;

import java.io.Serializable;
import java.util.ArrayList;

import model.Cattle;
import model.Goat;
import model.Duck;
import model.Purchase;
import model.Sale;
import model.Expense;

public class FarmBackup implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Cattle> cattleList;
    private ArrayList<Goat> goatList;
    private ArrayList<Duck> duckList;

    private ArrayList<Purchase> purchaseList;
    private ArrayList<Sale> saleList;
    private ArrayList<Expense> expenseList;

    public FarmBackup() {

        cattleList = new ArrayList<>(FarmData.cattleList);
        goatList = new ArrayList<>(FarmData.goatList);
        duckList = new ArrayList<>(FarmData.duckList);

        purchaseList = new ArrayList<>(FarmData.purchaseList);
        saleList = new ArrayList<>(FarmData.saleList);
        expenseList = new ArrayList<>(FarmData.expenseList);
    }

    public void restoreData() {

        FarmData.cattleList = new ArrayList<>(cattleList);
        FarmData.goatList = new ArrayList<>(goatList);
        FarmData.duckList = new ArrayList<>(duckList);

        FarmData.purchaseList = new ArrayList<>(purchaseList);
        FarmData.saleList = new ArrayList<>(saleList);
        FarmData.expenseList = new ArrayList<>(expenseList);
    }
}
