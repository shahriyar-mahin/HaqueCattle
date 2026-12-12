
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Duck;

public class DuckService {

    // Add Duck
    public void addDuck(Duck duck) {
        FarmData.duckList.add(duck);
    }

    // Get All Ducks
    public ArrayList<Duck> getAllDucks() {
        return FarmData.duckList;
    }

    // Search Duck
    public Duck searchDuck(int id) {

        for (Duck d : FarmData.duckList) {

            if (d.getId() == id) {
                return d;
            }
        }

        return null;
    }

    // Delete Duck
    public boolean deleteDuck(int id) {

        Duck duck = searchDuck(id);

        if (duck != null) {

            FarmData.duckList.remove(duck);
            return true;
        }

        return false;
    }

    // Update Duck
    public boolean updateDuck(
            int id, String breed,
            int quantity, double cost,
            String category, String supplier) {

        Duck d = searchDuck(id);

        if (d != null) {

            d.setBreed(breed);
            d.setQuantity(quantity);
            d.setTotalPurchaseCost(cost);
            d.setCategory(category);
            d.setSupplierName(supplier);

            return true;
        }

        return false;
    }

    // Total Duck Quantity
    public int getTotalQuantity() {

        int total = 0;

        for (Duck d : FarmData.duckList) {
            total += d.getQuantity();
        }

        return total;
    }

    // Total Purchase Cost
    public double getTotalPurchaseCost() {

        double total = 0;

        for (Duck d : FarmData.duckList) {
            total += d.getTotalPurchaseCost();
        }

        return total;
    }
}
