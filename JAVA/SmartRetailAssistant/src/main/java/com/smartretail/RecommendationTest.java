
package com.smartretail;

import com.smartretail.model.Customer;
import com.smartretail.model.Shoe;
import com.smartretail.service.InventoryService;
import com.smartretail.service.RecommendationEngine;

import java.util.List;

public class RecommendationTest {

    public static void main(String[] args) {

        // Create a customer profile
        Customer customer = new Customer(
                101,
                "Fatima",
                "fatima@example.com",
                400.00,
                "Black",
                39.5,
                "Sports",
                "Nike");

        // Create inventory
        InventoryService inventory = new InventoryService();

        Shoe shoe1 = new Shoe(
                301, "Air Max", "Nike",
                299.90, "Black", 15,
                39.5, "Sports", "Regular");

        Shoe shoe2 = new Shoe(
                302, "Ultraboost", "Adidas",
                350.00, "White", 10,
                39.5, "Running", "Wide");

        Shoe shoe3 = new Shoe(
                303, "Classic Runner", "Nike",
                250.00, "Black", 8,
                40.0, "Sports", "Regular");

        inventory.addShoe(shoe1);
        inventory.addShoe(shoe2);
        inventory.addShoe(shoe3);

        // Generate recommendations
        RecommendationEngine engine = new RecommendationEngine();

        List<Shoe> recommendations = engine.recommendShoes(
                customer,
                inventory.getAllShoes());

        // Display results
        System.out.println("\nCustomer: " + customer.getFullName());
        System.out.println("Budget: RM " + customer.getBudget());
        System.out.println("Shoe Size: " + customer.getShoeSize());

        engine.displayRecommendations(customer, recommendations);
    }
}
