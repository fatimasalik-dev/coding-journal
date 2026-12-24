
package com.smartretail.model;

public class StoreLocation {

    private String aisle;
    private String shelf;
    private String section;

    public StoreLocation(String aisle, String shelf, String section) {
        this.aisle = aisle;
        this.shelf = shelf;
        this.section = section;
    }

    public String getAisle() {
        return aisle;
    }

    public String getShelf() {
        return shelf;
    }

    public String getSection() {
        return section;
    }

    public void setAisle(String aisle) {
        this.aisle = aisle;
    }

    public void setShelf(String shelf) {
        this.shelf = shelf;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public void displayLocation() {
        System.out.println("Section: " + section);
        System.out.println("Aisle: " + aisle);
        System.out.println("Shelf: " + shelf);
    }
}
