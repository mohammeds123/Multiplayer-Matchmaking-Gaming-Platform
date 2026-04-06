package ca.ucalgary.seng300.screens;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class GameboardC4 extends Application{

    private int ROWS = 6;
    private int COLS = 7;
    private int CONSECUTIVE = 4;
    private StackPane[][] cells = new StackPane[ROWS][COLS];

    @Override
    public void start(Stage primaryStage){
        //Title Label
        Label title = new Label("Connect 4");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 48px; -fx-font-weight: bold;");

        //Subtitle Label
        Label subTitle = new Label("Your turn");
        subTitle.setStyle("-fx-text-fill: white; -fx-font-size: 32px;");

        //VBox for labels
        VBox titleBox = new VBox(title, subTitle);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setSpacing(5);

        //Continue Button
        Button continueBtn = new Button("Continue");
        continueBtn.setStyle(
            "-fx-background-color: #6b7280; -fx-text-fill: white; -fx-font-size: 18px; " +
            "-fx-background-radius: 999; -fx-padding: 12 80 12 80; -fx-cursor: hand;"
        );
        VBox bottomBox = new VBox(continueBtn);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(20, 0, 30, 0));

        // Dynamic cell radius: fits the grid within ~55% of whichever dimension is smaller
        DoubleBinding cellRad = new DoubleBinding() {
            { super.bind(primaryStage.widthProperty(), primaryStage.heightProperty()); }
            @Override
            protected double computeValue() {
                double byWidth  = primaryStage.getWidth()  * 0.55 / COLS / 2;
                double byHeight = primaryStage.getHeight() * 0.55 / ROWS / 2;
                return Math.min(byWidth, byHeight);
            }
        };

        //Create the gameboard grid
        VBox grid = createGrid(ROWS, COLS, cells, cellRad);

        //Create both user streak panels
        VBox streakUserLeft = createPlayerCurrentTiles(CONSECUTIVE, cellRad);
        streakUserLeft.setAlignment(Pos.BOTTOM_LEFT);
        VBox streakUserRight = createPlayerCurrentTiles(CONSECUTIVE, cellRad);
        streakUserRight.setAlignment(Pos.BOTTOM_RIGHT);

        //BorderPane
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #0f172b, #1d293d);");
        mainLayout.setTop(titleBox);
        BorderPane.setAlignment(titleBox, Pos.CENTER);
        BorderPane.setMargin(titleBox, new Insets(30, 40, 40, 40));

        mainLayout.setLeft(streakUserLeft);
        BorderPane.setAlignment(streakUserLeft, Pos.BOTTOM_RIGHT);

        mainLayout.setRight(streakUserRight);
        BorderPane.setAlignment(streakUserRight, Pos.BOTTOM_CENTER);

        mainLayout.setCenter(grid);
        mainLayout.setBottom(bottomBox);
        mainLayout.setPadding(new Insets(20));

        //Root
        StackPane root = new StackPane(mainLayout);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 800, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Connect 4");
        primaryStage.resizableProperty().setValue(true);
        primaryStage.show();

        //Gameboard border — padding scales with cell size
        grid.setBackground(new Background(new BackgroundFill(Color.web("#6b7280"), new CornerRadii(15), Insets.EMPTY)));
        grid.paddingProperty().bind(Bindings.createObjectBinding(
            () -> new Insets(cellRad.get() * 0.5), cellRad
        ));
        grid.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

        //Dynamic resizing
        primaryStage.widthProperty().addListener((o, old, newW) -> root.requestLayout());
        primaryStage.heightProperty().addListener((o, old, newH) -> root.requestLayout());
    }

    private VBox createGrid(int rows, int cols, StackPane[][] grid, DoubleBinding cellRad){
        VBox outer = new VBox();
        outer.setAlignment(Pos.CENTER);
        outer.spacingProperty().bind(cellRad.multiply(0.1));

        for(int i = 0; i < rows; i++){
            HBox row = new HBox();
            row.setAlignment(Pos.CENTER);
            row.spacingProperty().bind(cellRad.multiply(0.1));
            for(int j = 0; j < cols; j++){
                Circle circle = new Circle();
                circle.radiusProperty().bind(cellRad);
                circle.setFill(Color.GHOSTWHITE);
                StackPane cell = new StackPane(circle);
                cell.prefWidthProperty().bind(cellRad.multiply(2));
                cell.prefHeightProperty().bind(cellRad.multiply(2));

                row.getChildren().add(cell);
                grid[i][j] = cell;
            }
            outer.getChildren().add(row);
        }
        return outer;
    }

    /**
     * Displays the consecutive tiles streak the player needs to win.
     */
    private VBox createPlayerCurrentTiles(int tiles, DoubleBinding cellRad){
        VBox streak = new VBox();
        streak.spacingProperty().bind(cellRad.multiply(0.1));

        for(int j = 0; j < tiles; j++){
            Circle circle = new Circle();
            circle.radiusProperty().bind(cellRad);
            circle.setFill(Color.GREY);
            StackPane cell = new StackPane(circle);
            cell.prefWidthProperty().bind(cellRad.multiply(2));
            cell.prefHeightProperty().bind(cellRad.multiply(2));
            streak.getChildren().add(cell);
        }
        return streak;
    }

    public static void main(String[] args){
        launch(args);
    }
}
