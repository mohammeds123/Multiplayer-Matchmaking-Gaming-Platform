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

    // Constructor: sets up entire chat system (button + popup + behavior)
    public ChatWidget() {

        setPickOnBounds(false); // allows clicks to pass through empty areas

        Button chatButton = createChatButton(); // floating button (bottom right)
        chatPopup = createChatPopup(); // full chat UI
        chatPopup.setVisible(false); // hidden at start

        getChildren().addAll(chatPopup, chatButton); // stack popup + button

        //position chat button bottom right
        StackPane.setAlignment(chatButton, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(chatButton, new Insets(20)); //spacng from edges

        //Position popup above it
        StackPane.setAlignment(chatPopup, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(chatPopup, new Insets(20));

        chatButton.setOnAction(e -> {
            isOpen = !isOpen; // toggle state
            chatPopup.setVisible(isOpen); //show/hide popup

            // simulate opponent sending message when opened (will fix later)
            if (isOpen && messagesBox.getChildren().isEmpty()) {
                addOpponentMessage("Opponent123", "yo ready?");
            }
        });

    }

    // Creates the circular chat button
    private Button createChatButton() {
        Button btn = new Button("💬"); // chat icon

        btn.setStyle(
                "-fx-background-color: linear-gradient(#00d3f3, #0088a3);" + // gradient look
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-background-radius: 50%;" + // circle shape
                        "-fx-min-width: 55px;" +
                        "-fx-min-height: 55px;" +
                        "-fx-max-width: 55px;" +
                        "-fx-max-height: 55px;" +
                        "-fx-cursor: hand;"
        );

        return btn; //return fully styled button
    }

    // Builds the entire popup chat UI (header + messages + input)
    private VBox createChatPopup() {
        VBox container = new VBox(); // root container

        // responsive size (roughly 40% height)
        container.prefWidthProperty().bind(widthProperty().multiply(0.35));
        container.prefHeightProperty().bind(heightProperty().multiply(0.4));

        container.setMaxWidth(400); // prevent it from getting too wide

        container.setStyle(
                "-fx-background-color: linear-gradient(#0f172b,#1d293d);" +
                        "-fx-background-radius: 12;"
        );

        //title
        Label title = new Label("Match Chat");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        HBox header = new HBox(title); // top bar
        header.setPadding(new Insets(12));
        header.setStyle("-fx-background-color: rgba(0,0,0,0.25);");
        header.setAlignment(Pos.CENTER_LEFT);

        messagesBox = new VBox(10); // holds all messages vertically
        messagesBox.setPadding(new Insets(10));

        ScrollPane scroll = new ScrollPane(messagesBox); //enables scrolling
        scroll.setFitToWidth(true); // messages take full width
        scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        VBox.setVgrow(scroll, Priority.ALWAYS); // makes scroll fill space

        TextField input = new TextField(); // user input box
        input.setPromptText("Type a message...");
        input.setStyle(
                "-fx-background-color: #020b1c;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: #90a1b9;" +
                        "-fx-font-size: 14px;"
        );


        input.setOnAction(e -> sendMessage(input)); // enter key trigger

        HBox inputBox = new HBox(input);
        inputBox.setPadding(new Insets(10));
        HBox.setHgrow(input, Priority.ALWAYS);

        container.getChildren().addAll(header, scroll, inputBox); // assemble UI

        return container;
    }

    // Handles sending a message from the input box
    private void sendMessage(TextField input) {
        String text = input.getText().trim(); // remove extra spaces
        if (text.isEmpty()) return; // ignore empty messages

        addUserMessage(text); // display message
        input.clear(); // reset input field
    }

    // Adds a message from the current user (right side)
    private void addUserMessage(String text) {

        String time = LocalTime.now().format(timeFormatter); // current timestamp

        Label msg = new Label(text);
        msg.setWrapText(true); // allows multi-line messages
        msg.setMaxWidth(250); // prevents stretching across screen
        msg.setStyle(
                "-fx-background-color: #00c8ff;" + // blue bubble
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 14px;"
        );

        Label timeLabel = new Label(time); // timestamp under message
        timeLabel.setStyle("-fx-text-fill: #90a1b9; -fx-font-size: 10px;");

        VBox messageBlock = new VBox(msg, timeLabel); // group message + time
        messageBlock.setSpacing(3);
        messageBlock.setAlignment(Pos.CENTER_RIGHT); // align to right

        HBox container = new HBox(messageBlock); // wrapper for positioning
        container.setAlignment(Pos.CENTER_RIGHT);
        container.setPadding(new Insets(2, 5, 2, 50)); // push away from left side

        messagesBox.getChildren().add(container); // add to chat
    }

    // Adds a message from opponent (left side + username)
    private void addOpponentMessage(String username, String text) {

        String time = LocalTime.now().format(timeFormatter);

        Label name = new Label(username); // show sender name
        name.setStyle("-fx-text-fill: #00e676; -fx-font-size: 11px;");

        Label msg = new Label(text);
        msg.setWrapText(true);
        msg.setMaxWidth(250);
        msg.setStyle(
                "-fx-background-color: #2c3e50;" + // darker bubble
                        "-fx-text-fill: white;" +
                        "-fx-padding: 10;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 14px;"
        );

        Label timeLabel = new Label(time);
        timeLabel.setStyle("-fx-text-fill: #90a1b9; -fx-font-size: 10px;");

        VBox messageBlock = new VBox(name, msg, timeLabel); // name + msg + time
        messageBlock.setSpacing(3);
        messageBlock.setAlignment(Pos.CENTER_LEFT);

        HBox container = new HBox(messageBlock);
        container.setAlignment(Pos.CENTER_LEFT);
        container.setPadding(new Insets(2, 50, 2, 5)); // push away from right side

        messagesBox.getChildren().add(container); // add to chat
    }
}
//