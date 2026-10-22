
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * This panel is the basic panel, inside which other panels are placed. Before
 * beginning to implement, design the structure of your GUI in order to
 * understand what panels go inside which ones, and what buttons or other
 * components go in which panels.
 * 
 * @author ralexander
 *
 */
//make the main panel's layout be a VBox
public class FXMainPane extends VBox {

	// student Task #2:
	Button button1;
	Button button2;
	Button button3;
	Button button4;
	Button button5;

	Label label;
	TextField textField;

	HBox topRow;
	HBox bottomRow;

	// student Task #4:
	DataManager dataM;

	/**
	 * The MainPanel constructor sets up the entire GUI in this approach. Remember
	 * to wait to add a component to its containing component until the container
	 * has been created. This is the only constraint on the order in which the
	 * following statements appear.
	 */
	FXMainPane() {

		// Create buttons
		button1 = new Button("Hello");
		button2 = new Button("Howdy");
		button3 = new Button("Chinese");
		button4 = new Button("Clear");
		button5 = new Button("Exit");

		// Create label and text field
		label = new Label("Feedback:");
		textField = new TextField();
		textField.setPrefWidth(250);

		// Create rows
		topRow = new HBox();
		bottomRow = new HBox();

		// Create DataManager
		dataM = new DataManager();

		// Connect buttons to event handler
		button1.setOnAction(new ButtonHandler());
		button2.setOnAction(new ButtonHandler());
		button3.setOnAction(new ButtonHandler());
		button4.setOnAction(new ButtonHandler());
		button5.setOnAction(new ButtonHandler());

		// Configure layout
		topRow.setAlignment(Pos.CENTER);
		bottomRow.setAlignment(Pos.CENTER);

		topRow.setSpacing(10);
		bottomRow.setSpacing(10);

		setSpacing(20);

		// Add components to rows
		topRow.getChildren().addAll(button1, button2, button3, button4, button5);

		bottomRow.getChildren().addAll(label, textField);

		// Add rows to main VBox
		getChildren().addAll(topRow, bottomRow);
	}

	// Task #4: Inner class to handle button clicks
	private class ButtonHandler implements EventHandler<ActionEvent> {

		@Override
		public void handle(ActionEvent event) {

			Object source = event.getTarget();

			if (source == button1) {
				textField.setText(dataM.getHello());

			} 
			else if (source == button2) {
				textField.setText(dataM.getHowdy());

			} 
			else if (source == button3) {
				textField.setText(dataM.getChinese());

			} 
			else if (source == button4) {
				textField.setText("");

			} 
			else if (source == button5) {
				System.exit(0);
			}
		}
	}

}