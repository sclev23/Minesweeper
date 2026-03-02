package comp.minesweeper.View;

import comp.minesweeper.Controller.Controller;
import comp.minesweeper.Controller.ControllerImpl;
import comp.minesweeper.Model.Model;
import comp.minesweeper.Model.ModelImpl;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppLauncher extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Minesweeper");

        Model model = new ModelImpl();
        Controller controller = new ControllerImpl(model);
        View view = new View(model, controller, stage);
        model.addObserver(view);

        Scene scene = new Scene(view.render(), 400, 400);
        scene.getStylesheets().add("minesweep.css");

        stage.setScene(scene);
        stage.show();
    }
}
