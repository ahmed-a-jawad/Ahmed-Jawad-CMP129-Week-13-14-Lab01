import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/** Draws a house using fixed JavaFX coordinates. */
public class CoordinateHouse extends Application {
    @Override
    public void start(Stage stage) {
        // The drawing starts at the upper-left corner (0, 0).
        // Increasing x moves right. Increasing y moves down.

        // Circle arguments are centerX, centerY, radius, and fill color.
        Circle sun = new Circle(265, 48, 20, Color.web("#FBBF24"));

        // Rectangle arguments are x, y, width, and height.
        // The house starts at (110, 105), ends at x = 210,
        // and reaches the ground at y = 105 + 65 = 170.
        Rectangle house = new Rectangle(110, 105, 100, 65);
        house.setFill(Color.web("#F7E3C3"));

        // A polygon takes x, y pairs. JavaFX closes the last edge for us.
        Polygon roof = new Polygon(95, 105, 160, 55, 225, 105);
        roof.setFill(Color.web("#AD4539"));

        // These rectangles use the same scene origin as the house.
        // The bottom of the door is also at y = 133 + 37 = 170.
        Rectangle door = new Rectangle(151, 133, 18, 37);
        door.setFill(Color.web("#725037"));

        Rectangle leftWindow = new Rectangle(124, 122, 20, 16);
        Rectangle rightWindow = new Rectangle(177, 122, 20, 16);
        leftWindow.setFill(Color.web("#6EB6D4"));
        rightWindow.setFill(Color.web("#6EB6D4"));

        // Both endpoints have y = 170, so the line is horizontal.
        Line ground = new Line(30, 170, 290, 170);
        ground.setStroke(Color.web("#487650"));
        ground.setStrokeWidth(2);

        // Later shapes appear in front of earlier shapes in this Pane.
        Pane drawing = new Pane(sun, house, roof, door, leftWindow, rightWindow, ground);
        Scene scene = new Scene(drawing, 320, 210, Color.web("#EAF5FA"));

        stage.setTitle("Drawing with JavaFX Coordinates");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
