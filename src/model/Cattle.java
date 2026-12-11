
package model;

public class Cattle extends Animal {

    private String category;
    private String supplierName;

    public Cattle(int id, String breed, int quantity,
                  double cost, String date,
                  String category, String supplierName) {

        super(id, breed, quantity, cost, date);

        this.category = category;
        this.supplierName = supplierName;
    }

    @Override
    public String getAnimalType() {
        return "Cattle";
    }

    @Override
    public void displayDetails() {

        System.out.println("Animal Type: " + getAnimalType());
        System.out.println("ID: " + getId());
        System.out.println("Category: " + category);
        System.out.println("Breed: " + getBreed());
        System.out.println("Quantity: " + getQuantity());
        System.out.println("Purchase Cost: " + getTotalPurchaseCost());
        System.out.println("Purchase Date: " + getPurchaseDate());
        System.out.println("Supplier: " + supplierName);
    }

    public String getCategory() {
        return category;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }
}
