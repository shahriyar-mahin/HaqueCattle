
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Goat;
import util.FileHandler;

public class GoatService {

    public boolean addGoat(Goat goat) {

        if (goat == null) return false;

        for (Goat g : FarmData.goatList) {
            if (g.getId() == goat.getId()) {
                return false;
            }
        }

        FarmData.goatList.add(goat);
        FileHandler.saveData();
        return true;
    }

    public ArrayList<Goat> getAllGoats() {
        return FarmData.goatList;
    }

    public Goat searchGoat(int id) {

        for (Goat g : FarmData.goatList) {
            if (g.getId() == id) {
                return g;
            }
        }

        return null;
    }

    public boolean deleteGoat(int id) {

        for (int i = 0; i < FarmData.goatList.size(); i++) {

            if (FarmData.goatList.get(i).getId() == id) {

                FarmData.goatList.remove(i);
                FileHandler.saveData();
                return true;
            }
        }

        return false;
    }

    public boolean updateGoat(int id, String breed,
            int quantity, double cost,
            String category, String supplier) {

        Goat goat = searchGoat(id);

        if (goat == null) return false;

        goat.setBreed(breed);
        goat.setQuantity(quantity);
        goat.setTotalPurchaseCost(cost);
        goat.setCategory(category);
        goat.setSupplierName(supplier);

        FileHandler.saveData();
        return true;
    }

    public int getTotalQuantity() {

        int total = 0;

        for (Goat g : FarmData.goatList) {
            total += g.getQuantity();
        }

        return total;
    }

    public double getTotalPurchaseCost() {

        double total = 0;

        for (Goat g : FarmData.goatList) {
            total += g.getTotalPurchaseCost();
        }

        return total;
    }
}
