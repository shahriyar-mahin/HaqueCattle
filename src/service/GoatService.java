
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Goat;

public class GoatService {

    // Add Goat
    public void addGoat(Goat goat) {
        FarmData.goatList.add(goat);
    }

    // Get All Goats
    public ArrayList<Goat> getAllGoats() {
        return FarmData.goatList;
    }

    // Search Goat
    public Goat searchGoat(int id) {

        for (Goat g : FarmData.goatList) {

            if (g.getId() == id) {
                return g;
            }
        }

        return null;
    }

    // Delete Goat
    public boolean deleteGoat(int id) {

        Goat goat = searchGoat(id);

        if (goat != null) {
            FarmData.goatList.remove(goat);
            return true;
        }

        return false;
    }

    // Update Goat
    public boolean updateGoat(
            int id, String breed,
            int quantity, double cost,
            String category, String supplier) {

        Goat g = searchGoat(id);

        if (g != null) {

            g.setBreed(breed);
            g.setQuantity(quantity);
            g.setTotalPurchaseCost(cost);
            g.setCategory(category);
            g.setSupplierName(supplier);

            return true;
        }

        return false;
    }

    // Total Goat Quantity
    public int getTotalQuantity() {

        int total = 0;

        for (Goat g : FarmData.goatList) {
            total += g.getQuantity();
        }

        return total;
    }

    // Total Purchase Cost
    public double getTotalPurchaseCost() {

        double total = 0;

        for (Goat g : FarmData.goatList) {
            total += g.getTotalPurchaseCost();
        }

        return total;
    }
}
