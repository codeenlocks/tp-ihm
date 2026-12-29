package ensisa.graphes.tool;

import ensisa.graphes.model.Document;
import ensisa.graphes.model.Edge;
import ensisa.graphes.model.Node;
import ensisa.graphes.view.PreviewLayer;
import ensisa.graphes.view.SelectionLayer;
import javafx.scene.Cursor;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

import java.util.List;

public class DrawTool implements Tool {
    private final Document document;
    private final PreviewLayer preview;
    private final SelectionLayer selectionLayer;

    /** Sommet spéculatif du geste en cours. {@code null} hors geste. */
    private Node draftNode;
    /** Sommet source lors du tracé d'une arête. {@code null} hors geste. */
    private Node sourceNode;

    public DrawTool(Document document, PreviewLayer preview, SelectionLayer selectionLayer) {
        this.document = document;
        this.preview = preview;
        this.selectionLayer = selectionLayer;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        if (event.getButton() != MouseButton.PRIMARY) {
            return;
        }
        Node hitNode = findNodeAt(event.getX(), event.getY());
        if (hitNode != null) {
            sourceNode = hitNode;
            preview.showPreviewEdge(sourceNode, event.getX(), event.getY());
        } else {
            draftNode = new Node();
            draftNode.setCenterX(event.getX());
            draftNode.setCenterY(event.getY());
            preview.showPreviewCircle(draftNode);
        }
    }

    @Override
    public void mouseDragged(MouseEvent event) {
        if (!event.isPrimaryButtonDown()) {
            return;
        }
        if (sourceNode != null) {
            preview.updatePreviewEdge(event.getX(), event.getY());
        } else if (draftNode != null) {
            draftNode.setCenterX(event.getX());
            draftNode.setCenterY(event.getY());
        }
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        if (event.getButton() != MouseButton.PRIMARY) {
            return;
        }
        if (sourceNode != null) {
            preview.clearPreviewEdge();
            Node targetNode = findNodeAt(event.getX(), event.getY());
            if (targetNode != null && targetNode != sourceNode) {
                document.addEdge(new Edge(sourceNode, targetNode));
            }
            sourceNode = null;
        } else if (draftNode != null) {
            preview.clearPreviewCircle();
            document.addNode(draftNode);
            draftNode = null;
        }
    }

    @Override
    public void mouseEntered(MouseEvent event) {
        preview.getParent().setCursor(Cursor.CROSSHAIR);
    }

    @Override
    public void mouseExited(MouseEvent event) {
        preview.getParent().setCursor(Cursor.DEFAULT);
    }

    private Node findNodeAt(double x, double y) {
        List<Node> nodes = document.getNodes();
        for (int i = nodes.size() - 1; i >= 0; i--) {
            Node node = nodes.get(i);
            if (selectionLayer.isPointInNode(x, y, node)) {
                return node;
            }
        }
        return null;
    }
}
