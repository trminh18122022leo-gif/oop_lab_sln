package hust.soict.dsai.javafx;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class Painter extends Application {
    public void start(Stage stage)throws Exception {
        stage.setTitle("Painter");
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("Painter.fxml"))));
        stage.show();
    }
    public static void main(String[]args) {
        launch(args);
    }
}
