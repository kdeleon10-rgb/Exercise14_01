import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Exercise14_01 extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Load images from the image folder
        Image image1 = new Image("image/flag1.gif");
        Image image2 = new Image("image/flag2.gif");
        Image image3 = new Image("image/flag6.gif");
        Image image4 = new Image("image/flag7.gif");

        // Create ImageViews
        ImageView iv1 = new ImageView(image1);
        ImageView iv2 = new ImageView(image2);
        ImageView iv3 = new ImageView(image3);
        ImageView iv4 = new ImageView(image4);

        // Optional: resize images so they look nice
        iv1.setFitWidth(200);
        iv1.setFitHeight(120);

        iv2.setFitWidth(200);
        iv2.setFitHeight(120);

        iv3.setFitWidth(200);
        iv3.setFitHeight(120);

        iv4.setFitWidth(200);
        iv4.setFitHeight(120);

        // Create GridPane
        GridPane pane = new GridPane();

        // Add images to grid (row, column)
        pane.add(iv1, 0, 0);
        pane.add(iv2, 1, 0);
        pane.add(iv3, 0, 1);
        pane.add(iv4, 1, 1);

        // Create scene
        Scene scene = new Scene(pane, 420, 260);

        primaryStage.setTitle("Display Images");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}