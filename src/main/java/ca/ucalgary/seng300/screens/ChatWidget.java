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

        //title
        Label title = new Label("Match Chat");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        HBox header = new HBox(title);
        header.setPadding(new Insets(12));
        header.setStyle("-fx-background-color: rgba(0,0,0,0.25);");
        header.setAlignment(Pos.CENTER_LEFT);

        messagesBox = new VBox(10); // vertical spacing
        messagesBox.setPadding(new Insets(10));

        ScrollPane scroll = new ScrollPane(messagesBox);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        VBox.setVgrow(scroll, Priority.ALWAYS);

        TextField input = new TextField();
        input.setPromptText("Type a message...");
        input.setStyle(
                "-fx-background-color: #020b1c;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: #90a1b9;" +
                        "-fx-font-size: 14px;"
        );

        Button send = new Button("➤");
        send.setStyle(
                "-fx-background-color: #00c8ff;" +
                        "-fx-text-fill: white;" +
                        "-fx-cursor: hand;"
        );

        // send message on click OR enter
        send.setOnAction(e -> sendMessage(input));
        input.setOnAction(e -> sendMessage(input));

        HBox inputBox = new HBox(8, input, send);
        inputBox.setPadding(new Insets(10));
        HBox.setHgrow(input, Priority.ALWAYS);

        container.getChildren().addAll(header, scroll, inputBox);

        return container;
    }

    private void sendMessage(TextField input) {
        String text = input.getText().trim(); // clean input
        if (text.isEmpty()) return;

        addUserMessage(text); // display
        input.clear(); // reset
    }

    private void addUserMessage(String text) {

        String time = LocalTime.now().format(timeFormatter);

        Label msg = new Label(text);
        msg.setWrapText(true);
        msg.setMaxWidth(250); // prevents stretching
        msg.setStyle(
                "-fx-background-color: #00c8ff;" +
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 14px;"
        );

        Label timeLabel = new Label(time);
        timeLabel.setStyle("-fx-text-fill: #90a1b9; -fx-font-size: 10px;");

        VBox messageBlock = new VBox(msg, timeLabel); // message + time
        messageBlock.setSpacing(3);
        messageBlock.setAlignment(Pos.CENTER_RIGHT);

        HBox container = new HBox(messageBlock);
        container.setAlignment(Pos.CENTER_RIGHT);
        container.setPadding(new Insets(2, 5, 2, 50));

        messagesBox.getChildren().add(container);
    }

    private void addOpponentMessage(String username, String text) {

        String time = LocalTime.now().format(timeFormatter);

        Label name = new Label(username);
        name.setStyle("-fx-text-fill: #00e676; -fx-font-size: 11px;");

        Label msg = new Label(text);
        msg.setWrapText(true);
        msg.setMaxWidth(250);
        msg.setStyle(
                "-fx-background-color: #2c3e50;" +
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 14px;"
        );

        Label timeLabel = new Label(time);
        timeLabel.setStyle("-fx-text-fill: #90a1b9; -fx-font-size: 10px;");

        VBox messageBlock = new VBox(name, msg, timeLabel);
        messageBlock.setSpacing(3);
        messageBlock.setAlignment(Pos.CENTER_LEFT);

        HBox container = new HBox(messageBlock);
        container.setAlignment(Pos.CENTER_LEFT);
        container.setPadding(new Insets(2, 50, 2, 5));

        messagesBox.getChildren().add(container);
    }
}