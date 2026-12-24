
package com.smartretail.view;

import com.smartretail.model.Shoe;
import com.smartretail.model.StoreLocation;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ShoeCard extends VBox {

    public ShoeCard(Shoe shoe, int matchScore) {

        getStyleClass().add("shoe-card");
        setSpacing(12);
        setPadding(new Insets(16));
        setPrefWidth(250);
        setMaxWidth(250);

        // Product image placeholder

        Label shoeImage = new Label("👟");
        shoeImage.getStyleClass().add("shoe-image");
        shoeImage.setMaxWidth(Double.MAX_VALUE);
        shoeImage.setAlignment(Pos.CENTER);

        // Best match label

        Label matchLabel = new Label(
            matchScore >= 90 ? "BEST MATCH" : "RECOMMENDED"
        );

        matchLabel.getStyleClass().add(
            matchScore >= 90 ? "best-match" : "match-label"
        );

        // Product information

        Label name = new Label(shoe.getName());
        name.getStyleClass().add("shoe-name");

        Label brand = new Label(shoe.getBrand());
        brand.getStyleClass().add("shoe-brand");

        Label price = new Label(
            String.format("RM %.2f", shoe.getPrice())
        );
        price.getStyleClass().add("shoe-price");

        Label size = new Label(
            "Size: " + shoe.getShoeSize()
        );

        Label stock = new Label(
            "Available stock: " + shoe.getStockQuantity()
        );

        // Match score

        Label score = new Label(matchScore + "% Match");
        score.getStyleClass().add("shoe-score");

        // Store location

        StoreLocation location = shoe.getStoreLocation();

        Label aisle = new Label(
            location != null
                ? location.getAisle()
                : "Location unavailable"
        );

        Label shelf = new Label(
            location != null
                ? location.getShelf()
                : ""
        );

        VBox locationBox = new VBox(
            4,
            new Label("FIND THIS SHOE"),
            aisle,
            shelf
        );

        locationBox.getStyleClass().add("location-box");

        // Product heading

        VBox productInfo = new VBox(
            4,
            name,
            brand
        );

        HBox heading = new HBox(
            productInfo,
            new javafx.scene.layout.Region()
        );

        HBox.setHgrow(
            heading.getChildren().get(1),
            Priority.ALWAYS
        );

        VBox details = new VBox(
            7,
            price,
            size,
            stock,
            score
        );

        getChildren().addAll(
            matchLabel,
            shoeImage,
            heading,
            details,
            locationBox
        );
    }
}
