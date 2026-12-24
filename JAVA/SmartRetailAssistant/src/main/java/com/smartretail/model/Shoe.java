
package com.smartretail.model;

public class Shoe extends Product {

    private double shoeSize;
    private String category;
    private String widthCompatibility;
    private StoreLocation storeLocation;

    public Shoe(
            int productId,
            String name,
            String brand,
            double price,
            String color,
            int stockQuantity,
            double shoeSize,
            String category,
            String widthCompatibility) {

        super(productId, name, brand, price, color, stockQuantity);

        this.shoeSize = shoeSize;
        this.category = category;
        this.widthCompatibility = widthCompatibility;
    }

    // Getters
    public double getShoeSize() {
        return shoeSize;
    }

    public String getCategory() {
        return category;
    }

    public String getWidthCompatibility() {
        return widthCompatibility;
    }

    public StoreLocation getStoreLocation() {
        return storeLocation;
    }

    public void setStoreLocation(StoreLocation storeLocation) {
        this.storeLocation = storeLocation;
    }

    // Setters
    public void setShoeSize(double shoeSize) {
        this.shoeSize = shoeSize;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setWidthCompatibility(String widthCompatibility) {
        this.widthCompatibility = widthCompatibility;
    }

    @Override
    public String getProductType() {
        return "Shoe";
    }

    @Override
    public void displayProduct() {
        super.displayProduct();

        System.out.println("Shoe Size: " + shoeSize);
        System.out.println("Category: " + category);
        System.out.println("Width Compatibility: " + widthCompatibility);

        // here?
        if (storeLocation != null) {
            storeLocation.displayLocation();
        }
    }
}
