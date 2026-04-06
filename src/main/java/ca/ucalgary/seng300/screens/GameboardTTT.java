package ca.ucalgary.seng300.screens;

import javafx.application.Application;
import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GameboardTTT extends Application {

    private int ROWS = 3;
    private int COLS = 3;
    private StackPane[][] board = new StackPane[ROWS][COLS];

    @Override
    public void start(Stage primaryStage){
        Font.loadFont(getClass().getResourceAsStream("/fonts/Inter.ttf"), 14);

        //Title
        Label title = new Label("Tic-Tac-Toe");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 48px; -fx-font-weight: bold; -fx-font-family: 'Inter';");

        //Sub-Title
        Label subTitle = new Label("Your turn");
        subTitle.setStyle("-fx-text-fill: white; -fx-font-size: 32px; -fx-font-family: 'Inter';");

        //Labels VBox
        VBox titleBox = new VBox(title, subTitle);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setSpacing(5);

        //Continue Button
        Button continueBtn = new Button("Continue");
        continueBtn.setStyle(
            "-fx-background-color: #6b7280; -fx-text-fill: white; -fx-font-size: 18px; -fx-font-family: 'Inter'; " +
            "-fx-background-radius: 999; -fx-padding: 12 80 12 80; -fx-cursor: hand;"
        );

        VBox bottomBox = new VBox(continueBtn);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(20, 0, 30, 0));

        // Dynamic cell size: fits the grid within ~55% of whichever dimension is smaller
        DoubleBinding cellSize = new DoubleBinding() {
            { super.bind(primaryStage.widthProperty(), primaryStage.heightProperty()); }
            @Override
            protected double computeValue() {
                double byWidth  = primaryStage.getWidth()  * 0.55 / COLS;
                double byHeight = primaryStage.getHeight() * 0.55 / ROWS;
                return Math.min(byWidth, byHeight);
            }
        };

        //Grid
        GridPane grid = createGrid(cellSize);

        //User Streaks - X and O
        VBox streakX = createPlayerCurrentStreakX(ROWS, cellSize);
        streakX.setAlignment(Pos.BOTTOM_CENTER);
        streakX.setPadding(new Insets(0, 20, 30, 20));

        VBox streakO = createPlayerCurrentStreakO(ROWS, cellSize);
        streakO.setAlignment(Pos.BOTTOM_CENTER);
        streakO.setPadding(new Insets(0, 20, 30, 20));

        //Main Layout
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #0f172b, #1d293d);");
        BorderPane.setMargin(titleBox, new Insets(30, 40, 40, 40));

        mainLayout.setTop(titleBox);
        mainLayout.setCenter(grid);
        mainLayout.setLeft(streakX);
        mainLayout.setRight(streakO);
        mainLayout.setBottom(bottomBox);

        //Root & Scene
        StackPane root = new StackPane(mainLayout);
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Tic-Tac-Toe");
        primaryStage.resizableProperty().setValue(true);
        primaryStage.show();

        //Dynamic resizing
        primaryStage.widthProperty().addListener((o, old, newW) -> root.requestLayout());
        primaryStage.heightProperty().addListener((o, old, newH) -> root.requestLayout());
    }

    private GridPane createGrid(DoubleBinding cellSize){
        GridPane gameBoard = new GridPane();
        gameBoard.setAlignment(Pos.CENTER);
        gameBoard.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        gameBoard.setHgap(10);
        gameBoard.setVgap(10);
        gameBoard.setStyle("-fx-background-color: #6b7280; -fx-background-radius: 10;");
        gameBoard.setPadding(new Insets(10));

        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                StackPane cell = new StackPane();
                cell.prefWidthProperty().bind(cellSize);
                cell.prefHeightProperty().bind(cellSize);
                cell.setStyle("-fx-background-color: white; -fx-padding: 2;");
                gameBoard.add(cell, j, i);
                board[i][j] = cell;
            }
        }
        return gameBoard;
    }

    private VBox createPlayerCurrentStreakO(int tiles, DoubleBinding cellSize){
        VBox streak = new VBox();
        streak.spacingProperty().bind(cellSize.multiply(0.1));

        for(int j = 0; j < tiles; j++){
            Circle circle = new Circle();
            circle.radiusProperty().bind(cellSize.multiply(0.4));
            circle.setFill(Color.GREY);
            StackPane cell = new StackPane(circle);
            cell.prefWidthProperty().bind(cellSize.multiply(0.8));
            cell.prefHeightProperty().bind(cellSize.multiply(0.8));
            streak.getChildren().add(cell);
        }
        return streak;
    }

    private VBox createPlayerCurrentStreakX(int tiles, DoubleBinding cellSize){
        VBox streak = new VBox();
        streak.spacingProperty().bind(cellSize.multiply(0.1));

        for(int j = 0; j < tiles; j++){
            StackPane x = createX(cellSize);
            streak.getChildren().add(x);
        }
        return streak;
    }

    private StackPane createX(DoubleBinding cellSize){
        Line l1 = new Line();
        l1.startXProperty().bind(cellSize.multiply(-0.35));
        l1.startYProperty().bind(cellSize.multiply(-0.35));
        l1.endXProperty().bind(cellSize.multiply(0.35));
        l1.endYProperty().bind(cellSize.multiply(0.35));
        l1.setStroke(Color.GREY);
        l1.setStrokeWidth(4);

        Line l2 = new Line();
        l2.startXProperty().bind(cellSize.multiply(0.35));
        l2.startYProperty().bind(cellSize.multiply(-0.35));
        l2.endXProperty().bind(cellSize.multiply(-0.35));
        l2.endYProperty().bind(cellSize.multiply(0.35));
        l2.setStroke(Color.GREY);
        l2.setStrokeWidth(4);

        StackPane pane = new StackPane(l1, l2);
        pane.prefWidthProperty().bind(cellSize.multiply(0.8));
        pane.prefHeightProperty().bind(cellSize.multiply(0.8));
        return pane;
    }
}
