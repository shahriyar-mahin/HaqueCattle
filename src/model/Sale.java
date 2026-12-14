
package model;
import java.io.Serializable;
public class Sale implements Serializable {

    private static final long serialVersionUID = 1L;
    private int saleId;
    private String animalType;
    private int animalId;
    private int quantity;
    private double unitPrice;
    private double totalAmount;
    private double costOfGoodsSold;
    private String saleDate;
    private String buyerName;

    public Sale(int saleId, String animalType, int animalId,
                int quantity, double unitPrice,
                String saleDate, String buyerName) {

        this.saleId = saleId;
        this.animalType = animalType;
        this.animalId = animalId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = quantity * unitPrice;
        this.saleDate = saleDate;
        this.buyerName = buyerName;
        this.costOfGoodsSold = 0;
    }

    public int getSaleId() {
        return saleId;
    }

    public String getAnimalType() {
        return animalType;
    }

    public int getAnimalId() {
        return animalId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getCostOfGoodsSold() {
        return costOfGoodsSold;
    }

    public void setCostOfGoodsSold(double costOfGoodsSold) {
        this.costOfGoodsSold = costOfGoodsSold;
    }

    public String getSaleDate() {
        return saleDate;
    }

    public String getBuyerName() {
        return buyerName;
    }
}
