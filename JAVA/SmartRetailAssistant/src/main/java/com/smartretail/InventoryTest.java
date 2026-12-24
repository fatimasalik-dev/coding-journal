
package com.smartretail;

import com.smartretail.model.Shoe;
import com.smartretail.model.StoreLocation;
import com.smartretail.service.InventoryService;

public class InventoryTest {

    public static void main(String[] args) {

        // Create inventory service
        InventoryService inventory = new InventoryService();

        // Create shoe objects
        Shoe shoe1 = new Shoe(
                301, "Air Max", "Nike",
                299.90, "Black", 15,
                39.5, "Sports", "Regular");

        Shoe shoe2 = new Shoe(
                302, "Ultraboost", "Adidas",
                350.00, "White", 10,
                40.0, "Running", "Wide");

        // Assign store locations
        shoe1.setStoreLocation(
                new StoreLocation("A", "04", "Sports Shoes"));

        shoe2.setStoreLocation(
                new StoreLocation("B", "02", "Running Shoes"));

        // Add shoes to inventory
        inventory.addShoe(shoe1);
        inventory.addShoe(shoe2);

        // Display inventory
        System.out.println("\n--- CURRENT INVENTORY ---");
        inventory.displayAllShoes();

        // Search for a shoe
        System.out.println("\n--- SEARCH RESULT ---");

        Shoe foundShoe = inventory.findShoeById(301);

        if (foundShoe != null) {
            foundShoe.displayProduct();
        } else {
            System.out.println("Shoe not found.");
        }

        // Update stock
        System.out.println("\n--- STOCK UPDATE ---");

        boolean updated = inventory.updateStock(301, 20);

        if (updated) {
            System.out.println("Stock updated successfully.");
        } else {
            System.out.println("Stock update failed.");
        }

        System.out.println(
                "New stock: " +
                        inventory.findShoeById(301).getStockQuantity());
    }
}
