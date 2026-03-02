package comp.minesweeper.View;

import comp.minesweeper.Controller.Controller;
import comp.minesweeper.Model.Field.Blank;
import comp.minesweeper.Model.Field.Bomb;
import comp.minesweeper.Model.Field.Piece;
import comp.minesweeper.Model.Field.Posn;
import comp.minesweeper.Model.Model;
import javafx.event.ActionEvent;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;

public class GameView implements FXComponent{
    private Model model;
    private Controller controller;

    public GameView(Model m, Controller c) {
        this.model = m;
        this.controller = c;
    }

    @Override
    public Parent render() {
        Pane root = new VBox();
        root.getStyleClass().add("root");

        HBox UI = new HBox();
        UI.setSpacing(5);
        UI.getStyleClass().add("interface");
        Button easy = new Button("EASY");
        easy.getStyleClass().add("easy");
        Button medium = new Button("MEDIUM");
        medium.getStyleClass().add("medium");
        Button hard = new Button("HARD");
        hard.getStyleClass().add("hard");
        easy.setOnAction(
                (ActionEvent event) -> {
                    controller.startGame(10, 10, 10);
                });
        medium.setOnAction(
                (ActionEvent event) -> {
                    controller.startGame(16, 16, 40);
                });
        hard.setOnAction(
                (ActionEvent event) -> {
                    controller.startGame(22, 22, 100);
                });

        HBox track = new HBox();
        track.setSpacing(3);
        track.getStyleClass().add("interface");
        ImageView flag = new ImageView(new Image("flag.png"));
        Label flags = new Label("" + model.getTotalFlags());
        track.getChildren().addAll(flag, flags);

        UI.getChildren().addAll(easy, medium, hard, track);

        StackPane grids = new StackPane();
        grids.getStyleClass().add("grids");
        GridPane cover = new GridPane();
        cover.getStyleClass().add("grids");
        for (int i = 0; i < model.getHeight(); i++) {
            for (int j = 0; j < model.getWidth(); j++) {
                Posn pos = new Posn(i, j);
                ImageView imageView;
                imageView = new ImageView(new Image(model.getTile(pos).getResourcePath()));
                imageView.setOnMousePressed((ActionEvent) -> {
                    if (ActionEvent.getButton() == MouseButton.PRIMARY) controller.click(pos);
                    if (ActionEvent.getButton() == MouseButton.SECONDARY) controller.flag(pos);
                });
                imageView.setPreserveRatio(true);
                imageView.setFitHeight(32);
                imageView.setFitWidth(32);
                imageView.setSmooth(false);
                cover.add(imageView, j, i);
            }
        }
        GridPane field = new GridPane();
        field.getStyleClass().add("grids");
        for (int i = 0; i < model.getHeight(); i++) {
            for (int j = 0; j < model.getWidth(); j++) {
                Posn pos = new Posn(i, j);
                Piece piece = model.getPiece(pos);
                ImageView imageView;
                if (piece instanceof Bomb || piece instanceof Blank) {
                    imageView = new ImageView(new Image(piece.getResourcePath()));
                } else {
                    imageView = new ImageView(new Image("base_revealed.png"));
                }
                imageView.setPreserveRatio(true);
                imageView.setFitHeight(32);
                imageView.setFitWidth(32);
                imageView.setSmooth(false);
                field.add(imageView, j, i);
            }
        }
        grids.getChildren().addAll(field, cover);

        root.getChildren().addAll(UI, grids);
        return root;
    }
}
