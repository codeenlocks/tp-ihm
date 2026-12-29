package ensisa.graphes.view;

import ensisa.graphes.Selection;
import ensisa.graphes.model.Edge;
import ensisa.graphes.model.Node;
import javafx.collections.SetChangeListener;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SelectionLayer extends Pane {
    private static final int SELECTION_SQUARE_WIDTH = 6;
    private static final double HIT_MARGIN = 4.0;
    private final Map<Node, List<Rectangle>> nodeSelectionSquares = new HashMap<>();
    private final Map<Edge, List<Rectangle>> edgeSelectionSquares = new HashMap<>();

    public SelectionLayer(Selection selection) {
        // La couche ne capte pas la souris : les événements vont à la zone de dessin.
        setMouseTransparent(true);

        selection.getSelectedNodes().forEach(this::selectNode);
        selection.getSelectedEdges().forEach(this::selectEdge);

        selection.getSelectedNodes().addListener((SetChangeListener<Node>) change -> {
            if (change.wasRemoved()) {
                deselectNode(change.getElementRemoved());
            }
            if (change.wasAdded()) {
                selectNode(change.getElementAdded());
            }
        });
        selection.getSelectedEdges().addListener((SetChangeListener<Edge>) change -> {
            if (change.wasRemoved()) {
                deselectEdge(change.getElementRemoved());
            }
            if (change.wasAdded()) {
                selectEdge(change.getElementAdded());
            }
        });
    }

    private Rectangle createSelectionSquare() {
        var square = new Rectangle(SELECTION_SQUARE_WIDTH, SELECTION_SQUARE_WIDTH);
        square.setFill(Color.WHITE);
        square.setStroke(Color.BLACK);
        return square;
    }

    private void bindCorner(Rectangle square, Node node, int dxSign, int dySign) {
        double half = SELECTION_SQUARE_WIDTH / 2.0;
        var offsetX = node.radiusProperty().multiply(dxSign);
        var offsetY = node.radiusProperty().multiply(dySign);
        square.xProperty().bind(node.centerXProperty().add(offsetX).subtract(half));
        square.yProperty().bind(node.centerYProperty().add(offsetY).subtract(half));
    }

    public void selectNode(Node node) {
        if (nodeSelectionSquares.containsKey(node)) {
            return;
        }
        Rectangle topLeft = createSelectionSquare();
        Rectangle topRight = createSelectionSquare();
        Rectangle bottomLeft = createSelectionSquare();
        Rectangle bottomRight = createSelectionSquare();

        bindCorner(topLeft, node, -1, -1);
        bindCorner(topRight, node, 1, -1);
        bindCorner(bottomLeft, node, -1, 1);
        bindCorner(bottomRight, node, 1, 1);

        List<Rectangle> handles = List.of(topLeft, topRight, bottomLeft, bottomRight);
        nodeSelectionSquares.put(node, handles);
        getChildren().addAll(handles);
    }

    public void deselectNode(Node node) {
        List<Rectangle> handles = nodeSelectionSquares.remove(node);
        if (handles != null) {
            for (Rectangle square : handles) {
                square.xProperty().unbind();
                square.yProperty().unbind();
            }
            getChildren().removeAll(handles);
        }
    }

    public void selectEdge(Edge edge) {
        if (edgeSelectionSquares.containsKey(edge)) {
            return;
        }
        double half = SELECTION_SQUARE_WIDTH / 2.0;
        Rectangle startSquare = createSelectionSquare();
        Rectangle endSquare = createSelectionSquare();
        startSquare.xProperty().bind(edge.getSource().centerXProperty().subtract(half));
        startSquare.yProperty().bind(edge.getSource().centerYProperty().subtract(half));
        endSquare.xProperty().bind(edge.getTarget().centerXProperty().subtract(half));
        endSquare.yProperty().bind(edge.getTarget().centerYProperty().subtract(half));

        List<Rectangle> handles = List.of(startSquare, endSquare);
        edgeSelectionSquares.put(edge, handles);
        getChildren().addAll(handles);
    }

    public void deselectEdge(Edge edge) {
        List<Rectangle> handles = edgeSelectionSquares.remove(edge);
        if (handles != null) {
            for (Rectangle square : handles) {
                square.xProperty().unbind();
                square.yProperty().unbind();
            }
            getChildren().removeAll(handles);
        }
    }

    public boolean isPointInNode(double x, double y, Node node) {
        double maxDist = node.getRadius() + HIT_MARGIN;
        return squaredDistance(x, y, node.getCenterX(), node.getCenterY()) <= maxDist * maxDist;
    }

    public boolean isPointInEdge(double x, double y, Edge edge) {
        return squaredDistanceToSegment(x, y,
                edge.getSource().getCenterX(), edge.getSource().getCenterY(),
                edge.getTarget().getCenterX(), edge.getTarget().getCenterY()) < 16;
    }

    public static double squaredDistanceToSegment(double x, double y, double startX, double startY, double endX, double endY) {
        if (startX == endX && startY == endY) return squaredDistance(startX, startY, x, y);
        double sx = endX - startX;
        double sy = endY - startY;
        double ux = x - startX;
        double uy = y - startY;
        double dp = sx * ux + sy * uy;
        if (dp < 0) return squaredDistance(startX, startY, x, y);
        double sn2 = sx * sx + sy * sy;
        if (sn2 <= dp) return squaredDistance(endX, endY, x, y);
        double b = dp / sn2;
        return squaredDistance(startX + b * sx, startY + b * sy, x, y);
    }

    public static double squaredDistance(double p1X, double p1Y, double p2X, double p2Y) {
        return (p2X - p1X) * (p2X - p1X) + (p2Y - p1Y) * (p2Y - p1Y);
    }
}
