import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.geometry.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class HashtraysApp extends Application {

    ArrayList<String> cart = new ArrayList<>();
    VBox cartItems = new VBox(10);
    Label totalLabel = new Label("Total: $0");
    int total = 0;

    public void start(Stage stage) {

        TabPane tabs = new TabPane();

        Tab shopTab = new Tab("Shop");
        Tab cartTab = new Tab("Cart");
        Tab aiTab = new Tab("AI Stylist");

        shopTab.setClosable(false);
        cartTab.setClosable(false);
        aiTab.setClosable(false);

        shopTab.setContent(createShop());
        cartTab.setContent(createCart());
        aiTab.setContent(createAI());

        tabs.getTabs().addAll(shopTab, cartTab, aiTab);

        Scene scene = new Scene(tabs, 1000, 650);
        stage.setTitle("Hashtrays Thrift App");
        stage.setScene(scene);
        stage.show();
    }

    VBox createShop() {

        VBox layout = new VBox(30);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #f8f8f8;");

        Label title = new Label("HASH TRAYS");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");

        HBox products = new HBox(25);
        products.getChildren().addAll(
                productCard("Vintage Jacket", 45, "jacket"),
                productCard("Retro Hoodie", 30, "hoodie"),
                productCard("Cargo Pants", 35, "cargo")
        );

        layout.getChildren().addAll(title, products);

        return layout;
    }

    VBox productCard(String name, int price, String type) {

        VBox card = new VBox(12);
        card.setPadding(new Insets(15));
        card.setPrefWidth(220);

        card.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-border-radius: 15; -fx-border-color: #e0e0e0;");

        // IMAGE (ABSOLUTE PATH - WORKING)
        Image img;

        if (type.equals("jacket")) {
            img = new Image("file:C:/Users/abidi/Downloads/Hashtrays/src/main/resources/images/jacket.jpg");
        } else if (type.equals("hoodie")) {
            img = new Image("file:C:/Users/abidi/Downloads/Hashtrays/src/main/resources/images/hoodie.jpg");
        } else {
            img = new Image("file:C:/Users/abidi/Downloads/Hashtrays/src/main/resources/images/cargo.jpg");
        }

        ImageView imageView = new ImageView(img);
        imageView.setFitWidth(180);
        imageView.setFitHeight(150);

        Label nameLabel = new Label(name);
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Label priceLabel = new Label("$" + price);

        ComboBox<String> colors = new ComboBox<>();
        colors.getItems().addAll("Black", "White", "Blue", "Beige");
        colors.setPromptText("Color");

        Button add = new Button("Add to Cart");
        add.setStyle("-fx-background-color: black; -fx-text-fill: white;");

        add.setOnAction(e -> {

            String color = colors.getValue();
            if (color == null) color = "Default";

            HBox itemRow = new HBox(10);

            Label itemLabel = new Label(name + " - " + color);

            Button deleteBtn = new Button("X");
            deleteBtn.setStyle("-fx-background-color: red; -fx-text-fill: white;");

            deleteBtn.setOnAction(ev -> {
                cartItems.getChildren().remove(itemRow);
                total -= price;
                totalLabel.setText("Total: $" + total);
            });

            itemRow.getChildren().addAll(itemLabel, deleteBtn);
            cartItems.getChildren().add(itemRow);

            total += price;
            totalLabel.setText("Total: $" + total);
        });

        card.getChildren().addAll(imageView, nameLabel, priceLabel, colors, add);

        return card;
    }

    VBox createCart() {

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));

        Label title = new Label("Your Cart");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Button checkout = new Button("Checkout");
        checkout.setStyle("-fx-background-color: black; -fx-text-fill: white;");

        checkout.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Placed");
            alert.setHeaderText("Success");
            alert.setContentText("Your order has been placed!");
            alert.show();

            cart.clear();
            cartItems.getChildren().clear();
            total = 0;
            totalLabel.setText("Total: $0");
        });

        layout.getChildren().addAll(title, cartItems, totalLabel, checkout);

        return layout;
    }

    VBox createAI() {

        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));

        Label title = new Label("AI Stylist");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Button suggest = new Button("Generate Outfit");
        Button regenerate = new Button("Regenerate");

        Label result = new Label();

        suggest.setOnAction(e -> result.setText(getRandomOutfit()));
        regenerate.setOnAction(e -> result.setText(getRandomOutfit()));

        layout.getChildren().addAll(title, suggest, regenerate, result);

        return layout;
    }

    String getRandomOutfit() {

        String[] outfits = {
            "• Black Jacket\n• White Hoodie\n• Cargo Pants\n• Sneakers",
            "• Beige Jacket\n• Blue Hoodie\n• Black Pants\n• Trainers",
            "• Vintage Jacket\n• White Tee\n• Cargo Pants\n• Boots",
            "• Hoodie\n• Cargo Pants\n• Sneakers\n• Cap"
        };

        int index = (int)(Math.random() * outfits.length);
        return "Recommended Outfit:\n\n" + outfits[index];
    }

    public static void main(String[] args) {
        launch();
    }
}