import javafx.application.Application;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.paint.*;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.effect.*;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.media.*;
import java.io.File;
import javafx.scene.layout.*;

public class ShapesMediaApp extends Application{
    
    
    private boolean glowEnabled=false;
    private boolean blurEnabled=false;
    private boolean dropEnabled=false;

    Circle circle = new Circle(60);

    Rectangle rectangle = new Rectangle(140,80);

    Polygon triangle = new Polygon(0,100,50,0,100,100);

    Glow glow = new Glow(0.8);
    DropShadow dropShadow = new DropShadow();
    MotionBlur blur = new MotionBlur();
    

    @Override
    public void start(Stage primaryStage){
        
        circle.setFill(Color.CRIMSON);
        rectangle.setFill(Color.BURLYWOOD);

        LinearGradient gradient = new LinearGradient(0, 0, 1, 1, true, CycleMethod.NO_CYCLE, new Stop(0, Color.DARKCYAN), new Stop(1, Color.ALICEBLUE));
        triangle.setFill(gradient);
        
        Button toggleGlow = new Button("Glow");
        Button toggleBlur = new Button("Motion Blur");
        Button toggleDropShadow = new Button("Drop Shadow");
        

        toggleDropHandler toggledrop = new toggleDropHandler();
        toggleDropShadow.setOnAction(toggledrop);

        toggleGlowHandler toggleglow = new toggleGlowHandler();
        toggleGlow.setOnAction(toggleglow);

        toggleBlurHandler toggleblur = new toggleBlurHandler();
        toggleBlur.setOnAction(toggleblur);
        

        Label circleSize = new Label("Circle Size");
        Slider sizeSlider = new Slider(10,80,150); 
        circle.radiusProperty().bind(sizeSlider.valueProperty());

        File mediaFile = new File("media/Santeria.mp3");
        Media media = new Media(mediaFile.toURI().toString()); 
        MediaPlayer mediaPlayer = new MediaPlayer(media);

        Button playButton = new Button("Play");
        Button pauseButton = new Button("Pause");
        Button stopButton = new Button("Stop");
        playButton.setOnAction(event -> mediaPlayer.play()); 
        pauseButton.setOnAction(event -> mediaPlayer.pause()); 
        stopButton.setOnAction(event -> mediaPlayer.stop());
    
        HBox mediaRow = new HBox(10, playButton, pauseButton, stopButton);

        HBox shapes = new HBox(300, circle, rectangle, triangle);

        HBox effectRow = new HBox(350, toggleGlow, toggleDropShadow, toggleBlur);
        HBox slider = new HBox(50, sizeSlider);

        VBox vbox = new  VBox(50, mediaRow, shapes, effectRow, circleSize, slider);

        Scene scene = new Scene(vbox,1280,720);       //window size
        primaryStage.setScene(scene);
        primaryStage.setTitle("Shapes & Media");        //app title
        primaryStage.show();



    }

    public class toggleGlowHandler implements EventHandler<ActionEvent>{
        @Override
        public void handle(ActionEvent event) {
             
            if(glowEnabled==false){
                circle.setEffect(glow);
                glowEnabled = true;
            }
            else {
                circle.setEffect(null);
                glowEnabled= false;
            }
        }
    }
    public class toggleDropHandler implements EventHandler<ActionEvent>{
        @Override
        public void handle(ActionEvent event) {
            
            if(dropEnabled==false){
                rectangle.setEffect(dropShadow);
                dropEnabled = true;
            }
            else {
                    rectangle.setEffect(null);
                    dropEnabled = false;
            }
        }
    
    }
    public class toggleBlurHandler implements EventHandler<ActionEvent>{
        @Override
        public void handle(ActionEvent event) {

            if(blurEnabled==false){
                triangle.setEffect(blur);
                blurEnabled = true;
            }
            else {
                    triangle.setEffect(null);
                    blurEnabled = false;
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    
}
