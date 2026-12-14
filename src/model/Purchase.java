
package model;
import java.io.Serializable;
public class Purchase implements Serializable {

    private static final long serialVersionUID = 1L;
    private int purchaseId;
    private String animalType;
    private String category;
    private String breed;
    private int quantity;
    private double totalCost;
    private String purchaseDate;
    private String supplierName;

    public Purchase(int purchaseId, String animalType,
            String category, String breed, int quantity,
            double totalCost, String purchaseDate,
            String supplierName) {

        this.purchaseId = purchaseId;
        this.animalType = animalType;
        this.category = category;
        this.breed = breed;
        this.quantity = quantity;
        this.totalCost = totalCost;
        this.purchaseDate = purchaseDate;
        this.supplierName = supplierName;
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public String getAnimalType() {
        return animalType;
    }

    public String getCategory() {
        return category;
    }

    public String getBreed() {
        return breed;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public String getSupplierName() {
        return supplierName;
    }
}
