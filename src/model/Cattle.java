package model;

public class Cattle extends Animal {

    public Cattle(int id, String breed, int quantity,
                  double cost, String date) {

        super(id, breed, quantity, cost, date);
    }

    @Override
    public String getAnimalType() {
        return "Cattle";
    }

    @Override
    public void displayDetails() {

        System.out.println("Animal Type: " + getAnimalType());
        System.out.println("ID: " + getId());
        System.out.println("Breed: " + getBreed());
        System.out.println("Quantity: " + getQuantity());
        System.out.println("Purchase Cost: " + getTotalPurchaseCost());
        System.out.println("Purchase Date: " + getPurchaseDate());
    }
}