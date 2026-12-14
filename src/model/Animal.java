package model;
import java.io.Serializable;

public abstract class Animal implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String breed;
    private int quantity;
    private double totalPurchaseCost;
    private String purchaseDate;

    public Animal(int id, String breed, int quantity,
                  double totalPurchaseCost, String purchaseDate) {

        this.id = id;
        this.breed = breed;
        this.quantity = quantity;
        this.totalPurchaseCost = totalPurchaseCost;
        this.purchaseDate = purchaseDate;
    }

    // Abstraction
    public abstract String getAnimalType();

    public abstract void displayDetails();

    // Encapsulation: Getters and Setters
    public int getId() {
        return id;
    }

    public String getBreed() {
        return breed;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPurchaseCost() {
        return totalPurchaseCost;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public void setTotalPurchaseCost(double cost) {
        this.totalPurchaseCost = cost;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }
}