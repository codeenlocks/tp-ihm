package ensisa.graphes.view;

import ensisa.graphes.model.Edge;
import ensisa.graphes.model.Node;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

import java.util.HashMap;
import java.util.Map;

public class ModelLayer extends Pane {
    private final Map<Node, Circle> nodes = new HashMap<>();
    private final Map<Edge, Line> edges = new HashMap<>();
    private final Pane edgesGroup = new Pane();
    private final Pane nodesGroup = new Pane();

    public ModelLayer(ObservableList<Node> modelNodes, ObservableList<Edge> modelEdges) {
        // Ce n'est pas cette vue qui traite les événements utilisateur
        setMouseTransparent(true);
        edgesGroup.setMouseTransparent(true);
        nodesGroup.setMouseTransparent(true);
        // Les arêtes sont dessinées sous les sommets
        getChildren().addAll(edgesGroup, nodesGroup);

        // État initial
        modelEdges.forEach(this::addEdge);
        modelNodes.forEach(this::addNode);

        // Synchronisation continue avec le modèle
        modelNodes.addListener((ListChangeListener<Node>) change -> {
            while (change.next()) {
                change.getRemoved().forEach(this::removeNode);
                change.getAddedSubList().forEach(this::addNode);
            }
        });
        modelEdges.addListener((ListChangeListener<Edge>) change -> {
            while (change.next()) {
                change.getRemoved().forEach(this::removeEdge);
                change.getAddedSubList().forEach(this::addEdge);
            }
        });
    }

    private void bind(Circle circle, Node node) {
        circle.centerXProperty().bind(node.centerXProperty());
        circle.centerYProperty().bind(node.centerYProperty());
        circle.radiusProperty().bind(node.radiusProperty());
        circle.strokeProperty().bind(node.colorProperty());
        circle.fillProperty().bind(node.fillColorProperty());
    }

    private void unbind(Circle circle) {
        circle.centerXProperty().unbind();
        circle.centerYProperty().unbind();
        circle.radiusProperty().unbind();
        circle.strokeProperty().unbind();
        circle.fillProperty().unbind();
    }

    private void bindEdge(Line line, Edge edge) {
        line.startXProperty().bind(edge.getSource().centerXProperty());
        line.startYProperty().bind(edge.getSource().centerYProperty());
        line.endXProperty().bind(edge.getTarget().centerXProperty());
        line.endYProperty().bind(edge.getTarget().centerYProperty());
        line.strokeWidthProperty().bind(edge.strokeWidthProperty());
        line.strokeProperty().bind(edge.colorProperty());
    }

    private void unbindEdge(Line line) {
        line.startXProperty().unbind();
        line.startYProperty().unbind();
        line.endXProperty().unbind();
        line.endYProperty().unbind();
        line.strokeWidthProperty().unbind();
        line.strokeProperty().unbind();
    }

    public void addNode(Node node) {
        Circle circle = new Circle();
        bind(circle, node);
        nodes.put(node, circle);
        nodesGroup.getChildren().add(circle);
    }

    public void removeNode(Node node) {
        Circle circle = nodes.remove(node);
        if (circle != null) {
            unbind(circle);
            nodesGroup.getChildren().remove(circle);
        }
    }

    public void addEdge(Edge edge) {
        Line line = new Line();
        bindEdge(line, edge);
        edges.put(edge, line);
        edgesGroup.getChildren().add(line);
    }

    public void removeEdge(Edge edge) {
        Line line = edges.remove(edge);
        if (line != null) {
            unbindEdge(line);
            edgesGroup.getChildren().remove(line);
        }
    }
}
