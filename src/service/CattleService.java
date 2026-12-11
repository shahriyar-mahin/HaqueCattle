

package service;

import java.util.ArrayList;

import data.FarmData;
import model.Cattle;

public class CattleService {

    // Add Cattle
    public void addCattle(Cattle cattle) {

        FarmData.cattleList.add(cattle);
    }

    // Get All Cattle
    public ArrayList<Cattle> getAllCattle() {

        return FarmData.cattleList;
    }

    // Search Cattle
    public Cattle searchCattle(int id) {

        for (Cattle c : FarmData.cattleList) {

            if (c.getId() == id) {
                return c;
            }
        }

        return null;
    }

    // Delete Cattle
    public boolean deleteCattle(int id) {

        Cattle cattle = searchCattle(id);

        if (cattle != null) {

            FarmData.cattleList.remove(cattle);
            return true;
        }

        return false;
    }

    // Update Cattle
    public boolean updateCattle(
            int id, String breed,
            int quantity, double cost,
            String category, String supplier) {

        Cattle c = searchCattle(id);

        if (c != null) {

            c.setBreed(breed);
            c.setQuantity(quantity);
            c.setTotalPurchaseCost(cost);
            c.setCategory(category);
            c.setSupplierName(supplier);

            return true;
        }

        return false;
    }

    // Total Cattle Quantity
    public int getTotalQuantity() {

        int total = 0;

        for (Cattle c : FarmData.cattleList) {
            total += c.getQuantity();
        }

        return total;
    }

    // Total Purchase Cost
    public double getTotalPurchaseCost() {

        double total = 0;

        for (Cattle c : FarmData.cattleList) {
            total += c.getTotalPurchaseCost();
        }

        return total;
    }
}
