
package com.smartretail.service;

import com.smartretail.model.Shoe;
import java.util.ArrayList;
import java.util.List;

public class InventoryService {

    private List<Shoe> shoes;

    // Constructor
    public InventoryService() {
        shoes = new ArrayList<>();
    }

    // Add a shoe
    public void addShoe(Shoe shoe) {
        shoes.add(shoe);
        System.out.println(shoe.getName() + " added to inventory.");
    }

    // Display all shoes
    public void displayAllShoes() {

        if (shoes.isEmpty()) {
            System.out.println("No shoes available.");
            return;
        }

        for (Shoe shoe : shoes) {
            System.out.println("--------------------");
            shoe.displayProduct();
        }
    }

    // Search by product ID
    public Shoe findShoeById(int productId) {

        for (Shoe shoe : shoes) {
            if (shoe.getProductId() == productId) {
                return shoe;
            }
        }

        return null;
    }

    // Update stock quantity
    public boolean updateStock(int productId, int newQuantity) {

        Shoe shoe = findShoeById(productId);

        if (shoe != null && newQuantity >= 0) {
            shoe.setStockQuantity(newQuantity);
            return true;
        }

        return false;
    }

    // Get all shoes
    public List<Shoe> getAllShoes() {
        return new ArrayList<>(shoes);
    }
}
