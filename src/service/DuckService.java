
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Duck;
import util.FileHandler;

public class DuckService {

    public boolean addDuck(Duck duck) {

        if (duck == null) return false;

        for (Duck d : FarmData.duckList) {
            if (d.getId() == duck.getId()) {
                return false;
            }
        }

        FarmData.duckList.add(duck);
        FileHandler.saveData();
        return true;
    }

    public ArrayList<Duck> getAllDucks() {
        return FarmData.duckList;
    }

    public Duck searchDuck(int id) {

        for (Duck d : FarmData.duckList) {
            if (d.getId() == id) {
                return d;
            }
        }

        return null;
    }

    public boolean deleteDuck(int id) {

        for (int i = 0; i < FarmData.duckList.size(); i++) {

            if (FarmData.duckList.get(i).getId() == id) {

                FarmData.duckList.remove(i);
                FileHandler.saveData();
                return true;
            }
        }

        return false;
    }

    public boolean updateDuck(int id, String breed,
            int quantity, double cost,
            String category, String supplier) {

        Duck duck = searchDuck(id);

        if (duck == null) return false;

        duck.setBreed(breed);
        duck.setQuantity(quantity);
        duck.setTotalPurchaseCost(cost);
        duck.setCategory(category);
        duck.setSupplierName(supplier);

        FileHandler.saveData();
        return true;
    }

    public int getTotalQuantity() {

        int total = 0;

        for (Duck d : FarmData.duckList) {
            total += d.getQuantity();
        }

        return total;
    }

    public double getTotalPurchaseCost() {

        double total = 0;

        for (Duck d : FarmData.duckList) {
            total += d.getTotalPurchaseCost();
        }

        return total;
    }
}
