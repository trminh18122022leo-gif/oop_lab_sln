package hust.soict.dsai.javafx;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
public class PainterController {
    @FXML private Pane drawingAreaPane;
    @FXML private RadioButton eraser;
    @FXML private void drawingAreaMouseDragged(MouseEvent e) {
        boolean erase=eraser.isSelected();
        drawingAreaPane.getChildren().add(new Circle(e.getX(),e.getY(),erase?8:3,erase?Color.WHITE:Color.BLACK));
    }
    @FXML private void clearButtonPressed() {
        drawingAreaPane.getChildren().clear();
    }
}
