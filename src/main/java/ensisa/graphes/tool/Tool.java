package ensisa.graphes.tool;
import javafx.scene.input.MouseEvent;


public interface Tool {
    default void mouseClicked(MouseEvent event) {}
    default void mousePressed(MouseEvent event) {}
    default void mouseDragged(MouseEvent event) {}
    default void mouseReleased(MouseEvent event) {}
}
