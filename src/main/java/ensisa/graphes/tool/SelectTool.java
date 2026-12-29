package ensisa.graphes.tool;

import ensisa.graphes.Selection;
import ensisa.graphes.model.Document;
import ensisa.graphes.model.Edge;
import ensisa.graphes.model.Node;
import ensisa.graphes.view.SelectionLayer;
import javafx.scene.Cursor;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

import java.util.List;

public class SelectTool implements Tool {
    enum State { initial, selection }

    private State state;
    private final Document document;
    private final SelectionLayer selectionLayer;
    private final Selection selection;
    private double lastX;
    private double lastY;

    public SelectTool(Document document, SelectionLayer selectionLayer, Selection selection) {
        this.document = document;
        this.selectionLayer = selectionLayer;
        this.selection = selection;
        this.state = State.initial;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        if (event.getButton() != MouseButton.PRIMARY) {
            return;
        }
        lastX = event.getX();
        lastY = event.getY();

        Node hitNode = findNodeForPoint(event.getX(), event.getY());
        if (hitNode != null) {
            state = State.selection;
            selection.selectNode(hitNode, false);
            return;
        }

        Edge hitEdge = findEdgeForPoint(event.getX(), event.getY());
        if (hitEdge != null) {
            state = State.selection;
            selection.selectEdge(hitEdge, false);
            return;
        }

        state = State.initial;
        selection.deselectAll();
    }

    @Override
    public void mouseDragged(MouseEvent event) {
        if (event.isPrimaryButtonDown() && state == State.selection) {
            double deltaX = event.getX() - lastX;
            double deltaY = event.getY() - lastY;
            for (Node node : selection.getSelectedNodes()) {
                node.offset(deltaX, deltaY);
            }
            lastX = event.getX();
            lastY = event.getY();
        }
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        state = State.initial;
    }

    @Override
    public void mouseEntered(MouseEvent event) {
        selectionLayer.getParent().setCursor(Cursor.DEFAULT);
    }

    private Node findNodeForPoint(double x, double y) {
        List<Node> nodes = document.getNodes();
        for (int i = nodes.size() - 1; i >= 0; i--) {
            Node node = nodes.get(i);
            if (selectionLayer.isPointInNode(x, y, node)) {
                return node;
            }
        }
        return null;
    }

    private Edge findEdgeForPoint(double x, double y) {
        List<Edge> edges = document.getEdges();
        for (int i = edges.size() - 1; i >= 0; i--) {
            Edge edge = edges.get(i);
            if (selectionLayer.isPointInEdge(x, y, edge)) {
                return edge;
            }
        }
        return null;
    }
}
