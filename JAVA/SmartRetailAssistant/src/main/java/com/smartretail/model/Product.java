
package com.smartretail.model;

public abstract class Product {

    private int productId;
    private String name;
    private String brand;
    private double price;
    private String color;
    private int stockQuantity;

    public Product(
            int productId,
            String name,
            String brand,
            double price,
            String color,
            int stockQuantity) {

        this.productId = productId;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.color = color;
        this.stockQuantity = stockQuantity;
    }

    // Getters
    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public String getColor() {
        return color;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    // Abstract method
    public abstract String getProductType();

    // Common method
    public void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Price: RM " + price);
        System.out.println("Color: " + color);
        System.out.println("Stock: " + stockQuantity);
        System.out.println("Type: " + getProductType());
    }
}
