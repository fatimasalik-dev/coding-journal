
package com.smartretail.controller;

import com.smartretail.model.Customer;
import com.smartretail.model.Shoe;
import com.smartretail.service.InventoryService;
import com.smartretail.service.RecommendationEngine;

import java.util.List;

public class CustomerController {

    private InventoryService inventoryService;
    private RecommendationEngine recommendationEngine;

    public CustomerController(
            InventoryService inventoryService,
            RecommendationEngine recommendationEngine) {

        this.inventoryService = inventoryService;
        this.recommendationEngine = recommendationEngine;
    }

    public List<Shoe> findShoes(
            String name,
            String email,
            double budget,
            String color,
            double shoeSize,
            String category,
            String brand) {

        Customer customer = new Customer(
                101,
                name,
                email,
                budget,
                color,
                shoeSize,
                category,
                brand);

        return recommendationEngine.recommendShoes(
                customer,
                inventoryService.getAllShoes());
    }
}
