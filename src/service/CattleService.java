
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Cattle;
import util.FileHandler;

public class CattleService {

    // ADD CATTLE
    public boolean addCattle(Cattle cattle) {

        if (cattle == null) {
            return false;
        }

        // Check duplicate ID
        for (Cattle c : FarmData.cattleList) {

            if (c.getId() == cattle.getId()) {
                return false;
            }
        }

        FarmData.cattleList.add(cattle);

        FileHandler.saveData();

        return true;
    }

    // GET ALL CATTLE
    public ArrayList<Cattle> getAllCattle() {

        return FarmData.cattleList;
    }

    // SEARCH CATTLE
    public Cattle searchCattle(int id) {

        for (Cattle c : FarmData.cattleList) {

            if (c.getId() == id) {
                return c;
            }
        }

        return null;
    }

    // DELETE CATTLE
    public boolean deleteCattle(int id) {

        for (Cattle c : FarmData.cattleList) {

            if (c.getId() == id) {

                FarmData.cattleList.remove(c);

                FileHandler.saveData();

                return true;
            }
        }

        return false;
    }

    // UPDATE CATTLE
    public boolean updateCattle(
            int id,
            String breed,
            int quantity,
            double cost,
            String category,
            String supplier) {

        Cattle cattle = searchCattle(id);

        if (cattle == null) {
            return false;
        }

        if (quantity < 0 || cost < 0) {
            return false;
        }

        cattle.setBreed(breed);
        cattle.setQuantity(quantity);
        cattle.setTotalPurchaseCost(cost);
        cattle.setCategory(category);
        cattle.setSupplierName(supplier);

        FileHandler.saveData();

        return true;
    }

    // TOTAL QUANTITY
    public int getTotalQuantity() {

        int total = 0;

        for (Cattle c : FarmData.cattleList) {
            total += c.getQuantity();
        }

        return total;
    }

    // TOTAL PURCHASE COST
    public double getTotalPurchaseCost() {

        double total = 0;

        for (Cattle c : FarmData.cattleList) {
            total += c.getTotalPurchaseCost();
        }

        return total;
    }
}
