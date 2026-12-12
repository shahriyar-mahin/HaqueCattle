
package service;

import data.FarmData;
import model.Purchase;
import model.Cattle;
import model.Goat;
import model.Duck;

public class PurchaseService {

    public boolean addPurchase(Purchase purchase) {

        // Check duplicate Purchase ID
        for (Purchase p : FarmData.purchaseList) {
            if (p.getPurchaseId() == purchase.getPurchaseId()) {
                return false;
            }
        }

        int animalId = getNextAnimalId(purchase.getAnimalType());

        // Add Cattle
        if (purchase.getAnimalType().equals("Cattle")) {

            Cattle cattle = new Cattle(
                animalId,
                purchase.getBreed(),
                purchase.getQuantity(),
                purchase.getTotalCost(),
                purchase.getPurchaseDate(),
                purchase.getCategory(),
                purchase.getSupplierName()
            );

            FarmData.cattleList.add(cattle);
        }

        // Add Goat
        else if (purchase.getAnimalType().equals("Goat")) {

            Goat goat = new Goat(
                animalId,
                purchase.getBreed(),
                purchase.getQuantity(),
                purchase.getTotalCost(),
                purchase.getPurchaseDate(),
                purchase.getCategory(),
                purchase.getSupplierName()
            );

            FarmData.goatList.add(goat);
        }

        // Add Duck
        else if (purchase.getAnimalType().equals("Duck")) {

            Duck duck = new Duck(
                animalId,
                purchase.getBreed(),
                purchase.getQuantity(),
                purchase.getTotalCost(),
                purchase.getPurchaseDate(),
                purchase.getCategory(),
                purchase.getSupplierName()
            );

            FarmData.duckList.add(duck);
        }

        else {
            return false;
        }

        FarmData.purchaseList.add(purchase);
        return true;
    }

    private int getNextAnimalId(String animalType) {

        int maxId = 0;

        if (animalType.equals("Cattle")) {
            for (Cattle a : FarmData.cattleList) {
                maxId = Math.max(maxId, a.getId());
            }
        }

        else if (animalType.equals("Goat")) {
            for (Goat a : FarmData.goatList) {
                maxId = Math.max(maxId, a.getId());
            }
        }

        else if (animalType.equals("Duck")) {
            for (Duck a : FarmData.duckList) {
                maxId = Math.max(maxId, a.getId());
            }
        }

        return maxId + 1;
    }

    public java.util.ArrayList<Purchase> getAllPurchases() {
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
