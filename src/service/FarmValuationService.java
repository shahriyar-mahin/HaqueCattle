
package service;

import data.FarmData;
import model.Cattle;
import model.Goat;
import model.Duck;

public class FarmValuationService {

    public double getCattleValue() {

        double total = 0;

        for (Cattle a : FarmData.cattleList) {
            total += a.getTotalPurchaseCost();
        }

        return total;
    }

    public double getGoatValue() {

        double total = 0;

        for (Goat a : FarmData.goatList) {
            total += a.getTotalPurchaseCost();
        }

        return total;
    }

    public double getDuckValue() {

        double total = 0;

        for (Duck a : FarmData.duckList) {
            total += a.getTotalPurchaseCost();
        }

        return total;
    }

    public double getOtherAssetsValue() {
        return 0;
    }

    public double getTotalFarmValue() {

        return getCattleValue()
             + getGoatValue()
             + getDuckValue()
             + getOtherAssetsValue();
    }

    public int getTotalAnimalQuantity() {

        int total = 0;

        for (Cattle a : FarmData.cattleList) {
            total += a.getQuantity();
        }

        for (Goat a : FarmData.goatList) {
            total += a.getQuantity();
        }

        for (Duck a : FarmData.duckList) {
            total += a.getQuantity();
        }

        return total;
    }
}
