
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Cattle;
import model.Goat;
import model.Duck;
import model.Purchase;
import util.FileHandler;

public class PurchaseService {

    public boolean addPurchase(Purchase purchase) {

        if (purchase == null) return false;

        if (purchase.getQuantity() <= 0 ||
                purchase.getTotalCost() <= 0) {
            return false;
        }

        for (Purchase p : FarmData.purchaseList) {
            if (p.getPurchaseId() == purchase.getPurchaseId()) {
                return false;
            }
        }

        int nextAnimalId = 1;

        String type = purchase.getAnimalType();

        if (type.equalsIgnoreCase("Cattle")) {

            for (Cattle c : FarmData.cattleList) {
                nextAnimalId = Math.max(nextAnimalId, c.getId() + 1);
            }

            FarmData.cattleList.add(
                new Cattle(nextAnimalId,
                    purchase.getBreed(),
                    purchase.getQuantity(),
                    purchase.getTotalCost(),
                    purchase.getPurchaseDate(),
                    purchase.getCategory(),
                    purchase.getSupplierName())
            );

        } else if (type.equalsIgnoreCase("Goat")) {

            for (Goat g : FarmData.goatList) {
                nextAnimalId = Math.max(nextAnimalId, g.getId() + 1);
            }

            FarmData.goatList.add(
                new Goat(nextAnimalId,
                    purchase.getBreed(),
                    purchase.getQuantity(),
                    purchase.getTotalCost(),
                    purchase.getPurchaseDate(),
                    purchase.getCategory(),
                    purchase.getSupplierName())
            );

        } else if (type.equalsIgnoreCase("Duck")) {

            for (Duck d : FarmData.duckList) {
                nextAnimalId = Math.max(nextAnimalId, d.getId() + 1);
            }

            FarmData.duckList.add(
                new Duck(nextAnimalId,
                    purchase.getBreed(),
                    purchase.getQuantity(),
                    purchase.getTotalCost(),
                    purchase.getPurchaseDate(),
                    purchase.getCategory(),
                    purchase.getSupplierName())
            );

        } else {
            return false;
        }

        FarmData.purchaseList.add(purchase);

        FileHandler.saveData();
        return true;
    }

    public ArrayList<Purchase> getAllPurchases() {
        return FarmData.purchaseList;
    }

    public Purchase searchPurchase(int id) {

        for (Purchase p : FarmData.purchaseList) {
            if (p.getPurchaseId() == id) {
                return p;
            }
        }

        return null;
    }

    public double getTotalPurchaseAmount() {

        double total = 0;

        for (Purchase p : FarmData.purchaseList) {
            total += p.getTotalCost();
        }

        return total;
    }

    public int getTotalPurchasedQuantity() {

        int total = 0;

        for (Purchase p : FarmData.purchaseList) {
            total += p.getQuantity();
        }

        return total;
    }
}
