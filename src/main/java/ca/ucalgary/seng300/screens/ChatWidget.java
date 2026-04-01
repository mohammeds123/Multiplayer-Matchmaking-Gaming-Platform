package ca.ucalgary.seng300.screens;

// Core JavaFX UI stuff
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

// time handling
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Main chat widget class
public class ChatWidget extends StackPane {

    private VBox chatPopup; // popup container
    private VBox messagesBox; // message list
    private boolean isOpen = false; // open state

    // used to format timestamps like 4:17 PM
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a");

    public ChatWidget() {

        setPickOnBounds(false); // clicks pass through empty space

        Button chatButton = createChatButton(); // floating button
        chatPopup = createChatPopup(); // popup UI
        chatPopup.setVisible(false); // hidden initially

        getChildren().addAll(chatPopup, chatButton); // add to stack

        // Position chat button bottom right
        StackPane.setAlignment(chatButton, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(chatButton, new Insets(20));

        // Position popup above it
        StackPane.setAlignment(chatPopup, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(chatPopup, new Insets(20));

        chatButton.setOnAction(e -> {
            isOpen = !isOpen;
            chatPopup.setVisible(isOpen);

            // simulate opponent sending message when opened (will fix later)
            if (isOpen && messagesBox.getChildren().isEmpty()) {
                addOpponentMessage("Opponent123", "yo ready?");
            }
        });

    }

    private Button createChatButton() {
        Button btn = new Button("💬"); // chat icon

        btn.setStyle(
                "-fx-background-color: linear-gradient(#00d3f3, #0088a3);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-background-radius: 50%;" + // circle
                        "-fx-min-width: 55px;" +
                        "-fx-min-height: 55px;" +
                        "-fx-max-width: 55px;" +
                        "-fx-max-height: 55px;" +
                        "-fx-cursor: hand;"
        );

        return btn;
    }

    private VBox createChatPopup() {
        VBox container = new VBox(); // main container

        // responsive size (roughly 40% height)
        container.prefWidthProperty().bind(widthProperty().multiply(0.35));
        container.prefHeightProperty().bind(heightProperty().multiply(0.4));

        container.setMaxWidth(400); // cap width

        container.setStyle(
                "-fx-background-color: linear-gradient(#0f172b,#1d293d);" +
                        "-fx-background-radius: 12;"
        );

        Label title = new Label("Match Chat");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        HBox header = new HBox(title);
        header.setPadding(new Insets(12));
        header.setStyle("-fx-background-color: rgba(0,0,0,0.25);");
        header.setAlignment(Pos.CENTER_LEFT);

        messagesBox = new VBox(10); // vertical spacing
        messagesBox.setPadding(new Insets(10));

        return container;
    }

    private void addOpponentMessage(String username, String text) {
        return;
    }
}