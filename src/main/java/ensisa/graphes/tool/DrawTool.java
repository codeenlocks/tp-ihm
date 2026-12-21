package ensisa.graphes.tool;
import ensisa.graphes.model.Document;
import ensisa.graphes.model.Node;
import ensisa.graphes.view.PreviewLayer;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class DrawTool implements Tool {
    private final Document document;
    /**Below this length (in pixels), the gesture is considered as degenerate and will be ignored. */
    private static final double MIN_GESTURE_LENGTH = 5.0;
    private final PreviewLayer preview;

    /*Segment spéculatif du geste en cours. {@code null} hors geste.*/
    private Node draftNode;

    public DrawTool(Document document, PreviewLayer preview) {
        this.document = document;
        this.preview = preview;
    }

    @Override
    public void mouseClicked(MouseEvent event) {
        // Create a new node at the mouse click position
        Node newNode = new Node();
        newNode.setCenterX(event.getX());
        newNode.setCenterY(event.getY());
        document.addNode(newNode);
    }
    @Override
    public void mousePressed(MouseEvent event) {
        draftNode = new Node();
        draftNode.setCenterX(event.getX());
        draftNode.setCenterY(event.getY());
        preview.showPreviewCircle(draftNode);
    }
    @Override
    public void mouseDragged(MouseEvent event) {
        if (draftNode == null || !event.isPrimaryButtonDown()) {
            return ;
        }
        draftNode.setCenterX(event.getX());
        draftNode.setCenterY(event.getY());

    }
    @Override
    public void mouseReleased(MouseEvent event) {
        if (draftNode == null) {
            return;
        }
        double dx = event.getX() - draftNode.getCenterX();
        double dy = event.getY() - draftNode.getCenterY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance >= MIN_GESTURE_LENGTH) {
            document.addNode(draftNode);
        }
        draftNode = null;
    }
}
