
package com.smartretail;

import com.smartretail.controller.CustomerController;
import com.smartretail.model.Customer;
import com.smartretail.model.Shoe;
import com.smartretail.model.StoreLocation;
import com.smartretail.service.InventoryService;
import com.smartretail.service.RecommendationEngine;
import com.smartretail.view.ShoeCard;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

public class App extends Application {

    private Stage stage;

    private InventoryService inventoryService;
    private RecommendationEngine recommendationEngine;
    private CustomerController customerController;

    @Override
    public void start(Stage stage) {

        this.stage = stage;

        inventoryService = new InventoryService();
        recommendationEngine = new RecommendationEngine();

        customerController = new CustomerController(
                inventoryService,
                recommendationEngine);

        loadSampleShoes();
        showDashboard();
    }

    // SAMPLE INVENTORY

    private void loadSampleShoes() {

        Shoe shoe1 = new Shoe(
                301, "Air Max", "Nike",
                299.90, "Black", 15,
                39.5, "Sports", "Regular");

        shoe1.setStoreLocation(
                new StoreLocation("Aisle B", "Shelf 04", "Sports"));

        Shoe shoe2 = new Shoe(
                302, "Ultraboost", "Adidas",
                350.00, "White", 10,
                39.5, "Running", "Wide");

        shoe2.setStoreLocation(
                new StoreLocation("Aisle C", "Shelf 02", "Running"));

        Shoe shoe3 = new Shoe(
                303, "Classic Runner", "Nike",
                250.00, "Black", 8,
                40.0, "Sports", "Regular");

        shoe3.setStoreLocation(
                new StoreLocation("Aisle B", "Shelf 06", "Sports"));

        inventoryService.addShoe(shoe1);
        inventoryService.addShoe(shoe2);
        inventoryService.addShoe(shoe3);
    }

    // MAIN DASHBOARD

    private void showDashboard() {

        Label brand = new Label("SMART RETAIL");
        brand.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #168C91;");

        Label title = new Label("Find Your Perfect Fit.");
        title.getStyleClass().add("title");

        Label subtitle = new Label(
                "Personalised shoe recommendations, " +
                        "designed around your style and comfort.");
        subtitle.getStyleClass().add("subtitle");

        // Customer card

        Label customerHeading = new Label("Customer Shopping");
        customerHeading.getStyleClass().add("section-title");

        Label customerDescription = new Label(
                "Discover shoes that match your size, " +
                        "preferences and budget.");
        customerDescription.getStyleClass().add("subtitle");
        customerDescription.setWrapText(true);

        Button customerButton = new Button("Start Shopping  →");
        customerButton.getStyleClass().add("primary-button");
        customerButton.setMaxWidth(Double.MAX_VALUE);
        customerButton.setOnAction(e -> showCustomerForm());

        VBox customerCard = new VBox(
                15, customerHeading, customerDescription, customerButton);
        customerCard.getStyleClass().add("card");
        customerCard.setPrefWidth(280);

        // Administrator card

        Label adminHeading = new Label("Administration");
        adminHeading.getStyleClass().add("section-title");

        Label adminDescription = new Label(
                "Manage products, stock levels and store locations.");
        adminDescription.getStyleClass().add("subtitle");
        adminDescription.setWrapText(true);

        Button adminButton = new Button("Admin Dashboard  →");
        adminButton.getStyleClass().add("secondary-button");
        adminButton.setMaxWidth(Double.MAX_VALUE);

        adminButton.setOnAction(e -> showMessage("Administrator section is coming soon."));

        VBox adminCard = new VBox(
                15, adminHeading, adminDescription, adminButton);
        adminCard.getStyleClass().add("card");
        adminCard.setPrefWidth(280);

        HBox cards = new HBox(22, customerCard, adminCard);
        cards.setAlignment(Pos.CENTER);

        Label footer = new Label(
                "SMART RETAIL ASSISTANT  |  JAVA OOP PROJECT");
        footer.setStyle(
                "-fx-font-size: 10px;" +
                        "-fx-text-fill: #94A3B8;");

        VBox layout = new VBox(
                15, brand, title, subtitle, cards, footer);

        layout.getStyleClass().add("page");
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(35));

        Scene scene = new Scene(layout, 900, 600);
        applyStylesheet(scene);

        stage.setTitle("Smart Retail Assistant");
        stage.setScene(scene);
        stage.show();
    }

    // CUSTOMER SHOPPING FORM

    private void showCustomerForm() {

        Label title = new Label("Find Your Perfect Shoes");
        title.getStyleClass().add("title");

        Label subtitle = new Label(
                "Tell us what you are looking for.");
        subtitle.getStyleClass().add("subtitle");

        // Input fields

        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");

        TextField budgetField = new TextField();
        budgetField.setPromptText("Example: 400");

        TextField sizeField = new TextField();
        sizeField.setPromptText("Example: 39.5");

        ComboBox<String> colorBox = new ComboBox<>();
        colorBox.getItems().addAll(
                "Black", "White", "Blue", "Brown", "Red");
        colorBox.setPromptText("Choose colour");
        colorBox.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> categoryBox = new ComboBox<>();
        categoryBox.getItems().addAll(
                "Sports", "Running", "Casual", "Formal");
        categoryBox.setPromptText("Choose category");
        categoryBox.setMaxWidth(Double.MAX_VALUE);

        ComboBox<String> brandBox = new ComboBox<>();
        brandBox.getItems().addAll(
                "Nike", "Adidas", "Puma", "New Balance");
        brandBox.setPromptText("Choose brand");
        brandBox.setMaxWidth(Double.MAX_VALUE);

        // Form layout

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(14);

        form.addRow(0, new Label("Full Name"), nameField);
        form.addRow(1, new Label("Email Address"), emailField);
        form.addRow(2, new Label("Budget (RM)"), budgetField);
        form.addRow(3, new Label("Shoe Size"), sizeField);
        form.addRow(4, new Label("Preferred Colour"), colorBox);
        form.addRow(5, new Label("Shoe Category"), categoryBox);
        form.addRow(6, new Label("Preferred Brand"), brandBox);

        ColumnConstraints labelColumn = new ColumnConstraints(130);
        ColumnConstraints inputColumn = new ColumnConstraints();
        inputColumn.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(
                labelColumn, inputColumn);

        // Buttons

        Button findButton = new Button("Find My Shoes  →");
        findButton.getStyleClass().add("primary-button");

        Button backButton = new Button("Back");
        backButton.getStyleClass().add("secondary-button");

        HBox buttons = new HBox(12, findButton, backButton);
        buttons.setAlignment(Pos.CENTER_LEFT);

        // Recommendation heading and product cards area

        Label resultsTitle = new Label("Recommended For You");
        resultsTitle.getStyleClass().add("section-title");

        Label resultsSubtitle = new Label(
                "Your matching shoes will appear below.");
        resultsSubtitle.getStyleClass().add("subtitle");

        FlowPane productCards = new FlowPane();
        productCards.setHgap(18);
        productCards.setVgap(18);
        productCards.setPrefWrapLength(780);
        productCards.setAlignment(Pos.TOP_LEFT);

        Label emptyMessage = new Label(
                "Enter your preferences and select Find My Shoes.");
        emptyMessage.getStyleClass().add("subtitle");

        VBox resultsCard = new VBox(
                12,
                resultsTitle,
                resultsSubtitle,
                emptyMessage,
                productCards);
        resultsCard.getStyleClass().add("card");

        // Form card

        VBox formCard = new VBox(
                18, title, subtitle, form, buttons);
        formCard.getStyleClass().add("card");

        // FIND SHOES ACTION

        findButton.setOnAction(e -> {

            try {

                String name = nameField.getText().trim();
                String email = emailField.getText().trim();

                if (name.isEmpty() || email.isEmpty() ||
                        budgetField.getText().isBlank() ||
                        sizeField.getText().isBlank() ||
                        colorBox.getValue() == null ||
                        categoryBox.getValue() == null ||
                        brandBox.getValue() == null) {

                    showMessage("Please complete all fields.");
                    return;
                }

                double budget = Double.parseDouble(
                        budgetField.getText().trim());

                double shoeSize = Double.parseDouble(
                        sizeField.getText().trim());

                if (!Double.isFinite(budget) ||
                        !Double.isFinite(shoeSize) ||
                        budget < 0 || shoeSize <= 0) {

                    showMessage(
                            "Enter a valid budget and positive shoe size.");
                    return;
                }

                List<Shoe> recommendations = customerController.findShoes(
                        name,
                        email,
                        budget,
                        colorBox.getValue(),
                        shoeSize,
                        categoryBox.getValue(),
                        brandBox.getValue());

                productCards.getChildren().clear();
                emptyMessage.setVisible(false);
                emptyMessage.setManaged(false);

                if (recommendations.isEmpty()) {

                    emptyMessage.setText(
                            "No matching shoes found. " +
                                    "Try changing your preferences.");

                    emptyMessage.setVisible(true);
                    emptyMessage.setManaged(true);
                    return;
                }

                Customer customer = new Customer(
                        101,
                        name,
                        email,
                        budget,
                        colorBox.getValue(),
                        shoeSize,
                        categoryBox.getValue(),
                        brandBox.getValue());

                for (Shoe shoe : recommendations) {

                    int score = recommendationEngine.calculateScore(
                            customer, shoe);

                    ShoeCard shoeCard = new ShoeCard(shoe, score);

                    productCards.getChildren().add(shoeCard);
                }

                resultsSubtitle.setText(
                        recommendations.size() +
                                " matching shoes found for " + name + ".");

            } catch (NumberFormatException ex) {

                showMessage(
                        "Please enter valid numbers for budget and shoe size.");
            }
        });

        backButton.setOnAction(e -> showDashboard());

        // Main layout

        VBox layout = new VBox(
                22, formCard, resultsCard);
        layout.getStyleClass().add("page");

        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        Scene scene = new Scene(scrollPane, 950, 850);
        applyStylesheet(scene);

        stage.setTitle("Customer Shopping");
        stage.setScene(scene);
        stage.show();
    }

    // LOAD CSS

    private void applyStylesheet(Scene scene) {

        var stylesheet = getClass().getResource("/styles.css");

        if (stylesheet != null) {
            scene.getStylesheets().add(
                    stylesheet.toExternalForm());
        }
    }

    // ALERT MESSAGE

    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Smart Retail Assistant");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
