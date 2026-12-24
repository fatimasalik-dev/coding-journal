
package com.smartretail;

import com.smartretail.model.Product;
import com.smartretail.model.Shoe;

public class ProductTest {

    public static void main(String[] args) {

        Shoe shoe = new Shoe(
                301,
                "Air Max",
                "Nike",
                299.90,
                "Black",
                15,
                39.5,
                "Sports",
                "Regular");

        // Parent-class reference holding a Shoe object
        Product product = shoe;

        product.displayProduct();
    }
}
