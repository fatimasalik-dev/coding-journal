
package com.smartretail.model;

public class Customer extends User {

    private double budget;
    private String preferredColor;
    private double shoeSize;
    private String preferredCategory;
    private String preferredBrand;

    // Original constructor
    public Customer(
            int userId,
            String fullName,
            String email,
            double budget,
            String preferredColor) {

        this(userId, fullName, email, budget, preferredColor,
             0, "", "");
    }

    // Full constructor
    public Customer(
            int userId,
            String fullName,
            String email,
            double budget,
            String preferredColor,
            double shoeSize,
            String preferredCategory,
            String preferredBrand) {

        super(userId, fullName, email);

        this.budget = budget;
        this.preferredColor = preferredColor;
        this.shoeSize = shoeSize;
        this.preferredCategory = preferredCategory;
        this.preferredBrand = preferredBrand;
    }

    public double getBudget() {
        return budget;
    }

    public String getPreferredColor() {
        return preferredColor;
    }

    public double getShoeSize() {
        return shoeSize;
    }

    public String getPreferredCategory() {
        return preferredCategory;
    }

    public String getPreferredBrand() {
        return preferredBrand;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public void setPreferredColor(String preferredColor) {
        this.preferredColor = preferredColor;
    }

    public void setShoeSize(double shoeSize) {
        this.shoeSize = shoeSize;
    }

    public void setPreferredCategory(String preferredCategory) {
        this.preferredCategory = preferredCategory;
    }

    public void setPreferredBrand(String preferredBrand) {
        this.preferredBrand = preferredBrand;
    }

    @Override
    public String getRole() {
        return "Customer";
    }
}
