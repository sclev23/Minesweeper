package comp.minesweeper.View;

import comp.minesweeper.Controller.Controller;
import comp.minesweeper.Model.Model;
import comp.minesweeper.Model.Observer;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class View implements FXComponent, Observer {
    private Model model;
    private Controller controller;
    private final Stage stage;
    private final GameView gv;

    public View(Model m, Controller c, Stage s) {
        this.model = m;
        this.controller = c;
        this.stage = s;
        this.gv = new GameView(model, controller);
    }

    @Override
    public void update() {
        Scene scene = null;
        String mode = model.getMode();
        int scale = 400;
        switch (mode) {
            case "easy" -> scale = 400;
            case "medium" -> scale = 600;
            case "hard" -> scale = 800;
        }
        scene = new Scene(gv.render(), scale, scale);
        scene.getStylesheets().add("minesweep.css");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public Parent render() {
        return gv.render();
    }
}
