
package com.smartretail.service;

import com.smartretail.model.Customer;
import com.smartretail.model.Shoe;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RecommendationEngine {

    // Calculate the matching score
    public int calculateScore(Customer customer, Shoe shoe) {

        // Exclude unavailable or wrong-size shoes
        if (shoe.getStockQuantity() <= 0 ||
            Double.compare(customer.getShoeSize(),
                           shoe.getShoeSize()) != 0) {
            return -1;
        }

        int score = 40; // Correct shoe size

        // Budget: 25 points
        if (shoe.getPrice() <= customer.getBudget()) {
            score += 25;
        }

        // Preferred colour: 15 points
        if (shoe.getColor().equalsIgnoreCase(
                customer.getPreferredColor())) {
            score += 15;
        }

        // Preferred category: 15 points
        if (shoe.getCategory().equalsIgnoreCase(
                customer.getPreferredCategory())) {
            score += 15;
        }

        // Preferred brand: 5 points
        if (shoe.getBrand().equalsIgnoreCase(
                customer.getPreferredBrand())) {
            score += 5;
        }

        return score;
    }

    // Generate recommendations
    public List<Shoe> recommendShoes(
            Customer customer,
            List<Shoe> shoes) {

        List<Shoe> recommendations = new ArrayList<>();

        for (Shoe shoe : shoes) {

            int score = calculateScore(customer, shoe);

            if (score >= 0) {
                recommendations.add(shoe);
            }
        }

        // Sort from highest score to lowest
        recommendations.sort(
            Comparator.comparingInt(
                (Shoe shoe) -> calculateScore(customer, shoe)
            ).reversed()
        );

        return recommendations;
    }

    // Display recommendations
    public void displayRecommendations(
            Customer customer,
            List<Shoe> recommendations) {

        if (recommendations.isEmpty()) {
            System.out.println("No matching shoes found.");
            return;
        }

        System.out.println("\n--- RECOMMENDED SHOES ---");

        for (Shoe shoe : recommendations) {

            int score = calculateScore(customer, shoe);

            System.out.println("--------------------");
            shoe.displayProduct();
            System.out.println("Match Score: " + score + "%");
        }
    }
}
