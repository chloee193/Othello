package othello;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;

/**
  * This is the  main class where your Othello game will start.
  * The main method of this application calls the App constructor. You
  * will need to fill in the constructor to instantiate your game.
  *
 * The App class extends Application. it is in charge of setting up the scene for the whole game and
 * showing it. It initializes the pane organizer which lets you see everything, and sizes the scene.
  */

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // Create top-level object, set up the scene, and show the stage here.
        PaneOrganizer organizer = new PaneOrganizer();
        Scene scene = new Scene(organizer.getRoot(), Constants.SCENE_WIDTH +
                Constants.CONTROLS_WIDTH, Constants.SCENE_WIDTH);
        stage.setScene(scene);
        stage.setTitle("Othello");
        stage.show();
    }

    /*
    * Here is the mainline! No need to change this.
    */
    public static void main(String[] argv) {
        // launch is a method inherited from Application
        launch(argv);
    }
}
