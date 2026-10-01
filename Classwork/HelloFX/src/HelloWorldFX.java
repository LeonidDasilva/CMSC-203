
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Label;
import javafx.geometry.Pos;

public class HelloWorldFX extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			// Create a root layout pane
			BorderPane root = new BorderPane();
			
			// Create a label with the Hello World message
			Label label = new Label("Hello World JavaFX!");
			root.setCenter(label);
			
			// Create a scene with a specific size (width, height)
			Scene scene = new Scene(root, 400, 400);
			
			// Set the title and attach the scene to the primary stage
			primaryStage.setTitle("JavaFX Test");
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}