
package service;

import java.util.ArrayList;

import data.FarmData;
import model.Cattle;
import model.Goat;
import model.Duck;
import model.Sale;
import util.FileHandler;

public class SaleService {

    private Object findAnimal(String type, int id) {

        if (type.equalsIgnoreCase("Cattle")) {
            for (Cattle c : FarmData.cattleList) {
                if (c.getId() == id) return c;
            }
        }

        else if (type.equalsIgnoreCase("Goat")) {
            for (Goat g : FarmData.goatList) {
                if (g.getId() == id) return g;
            }
        }

        else if (type.equalsIgnoreCase("Duck")) {
            for (Duck d : FarmData.duckList) {
                if (d.getId() == id) return d;
            }
        }

        return null;
    }

    public boolean addSale(Sale sale) {

        if (sale == null ||
                sale.getQuantity() <= 0 ||
                sale.getUnitPrice() <= 0) {
            return false;
        }

        for (Sale s : FarmData.saleList) {
            if (s.getSaleId() == sale.getSaleId()) {
                return false;
            }
        }

        Object animal = findAnimal(
                sale.getAnimalType(), sale.getAnimalId());

        if (animal == null) return false;

        int oldQuantity;
        double oldCost;

        if (animal instanceof Cattle) {
            Cattle c = (Cattle) animal;
            oldQuantity = c.getQuantity();
            oldCost = c.getTotalPurchaseCost();
        }

        else if (animal instanceof Goat) {
            Goat g = (Goat) animal;
            oldQuantity = g.getQuantity();
            oldCost = g.getTotalPurchaseCost();
        }

        else {
            Duck d = (Duck) animal;
            oldQuantity = d.getQuantity();
            oldCost = d.getTotalPurchaseCost();
        }

        if (oldQuantity < sale.getQuantity() ||
                oldQuantity <= 0) {
            return false;
        }

        double costPerAnimal = oldCost / oldQuantity;

        double cogs = costPerAnimal * sale.getQuantity();

        int remainingQuantity =
                oldQuantity - sale.getQuantity();

        double remainingCost = oldCost - cogs;

        if (animal instanceof Cattle) {
            Cattle c = (Cattle) animal;
            c.setQuantity(remainingQuantity);
            c.setTotalPurchaseCost(remainingCost);
        }

        else if (animal instanceof Goat) {
            Goat g = (Goat) animal;
            g.setQuantity(remainingQuantity);
            g.setTotalPurchaseCost(remainingCost);
        }

        else {
            Duck d = (Duck) animal;
            d.setQuantity(remainingQuantity);
            d.setTotalPurchaseCost(remainingCost);
        }

        sale.setCostOfGoodsSold(cogs);

        FarmData.saleList.add(sale);

        FileHandler.saveData();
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
