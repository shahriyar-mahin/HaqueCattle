
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Animal;
import model.Cattle;
import model.Goat;
import model.Duck;
import model.Sale;

public class SaleService {

    // Find animal by type and ID
    private Animal findAnimal(String animalType, int animalId) {

        if (animalType.equals("Cattle")) {

            for (Cattle a : FarmData.cattleList) {
                if (a.getId() == animalId) {
                    return a;
                }
            }
        }

        else if (animalType.equals("Goat")) {

            for (Goat a : FarmData.goatList) {
                if (a.getId() == animalId) {
                    return a;
                }
            }
        }

        else if (animalType.equals("Duck")) {

            for (Duck a : FarmData.duckList) {
                if (a.getId() == animalId) {
                    return a;
                }
            }
        }

        return null;
    }

    // Add sale and calculate COGS
    public boolean addSale(Sale sale) {

        if (sale == null ||
            sale.getSaleId() <= 0 ||
            sale.getAnimalId() <= 0 ||
            sale.getQuantity() <= 0 ||
            sale.getUnitPrice() <= 0) {

            return false;
        }

        // Check duplicate Sale ID
        for (Sale s : FarmData.saleList) {

            if (s.getSaleId() == sale.getSaleId()) {
                return false;
            }
        }

        // Find animal batch
        Animal animal = findAnimal(
            sale.getAnimalType(),
            sale.getAnimalId()
        );

        if (animal == null) {
            return false;
        }

        int oldQuantity = animal.getQuantity();

        double oldCost = animal.getTotalPurchaseCost();

        // Check available stock
        if (sale.getQuantity() > oldQuantity ||
            oldQuantity <= 0) {

            return false;
        }

        // Calculate cost per animal
        double costPerAnimal = oldCost / oldQuantity;

        // Calculate COGS for this sale
        double cogs = costPerAnimal * sale.getQuantity();

        // Calculate remaining stock
        int newQuantity = oldQuantity - sale.getQuantity();

        double newCost = oldCost - cogs;

        // Save COGS in Sale record
        sale.setCostOfGoodsSold(cogs);

        // Update remaining animal stock and cost
        animal.setQuantity(newQuantity);
        animal.setTotalPurchaseCost(newCost);

        // Save sale record
        FarmData.saleList.add(sale);

        return true;
    }

    public ArrayList<Sale> getAllSales() {
        return FarmData.saleList;
    }

    public Sale searchSale(int id) {

        for (Sale s : FarmData.saleList) {

            if (s.getSaleId() == id) {
                return s;
            }
        }

        return null;
    }

    public double getTotalSalesAmount() {

        double total = 0;

        for (Sale s : FarmData.saleList) {
            total += s.getTotalAmount();
        }

        return total;
    }

    public double getTotalCOGS() {

        double total = 0;

        for (Sale s : FarmData.saleList) {
            total += s.getCostOfGoodsSold();
        }

        return total;
    }

    public int getTotalSoldQuantity() {

        int total = 0;

        for (Sale s : FarmData.saleList) {
            total += s.getQuantity();
        }

        return total;
    }
}
