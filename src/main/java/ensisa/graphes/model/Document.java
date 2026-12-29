package ensisa.graphes.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Document {
    private final ObservableList<Node> nodes;
    private final ObservableList<Edge> edges;

    public Document() {
        this.nodes = FXCollections.observableArrayList();
        this.edges = FXCollections.observableArrayList();
    }

    public ObservableList<Node> getNodes() {
        return nodes;
    }

    public ObservableList<Edge> getEdges() {
        return edges;
    }

    public void addNode(Node node) {
        nodes.add(node);
    }

    public void removeNode(Node node) {
        edges.removeIf(edge -> edge.getSource() == node || edge.getTarget() == node);
        nodes.remove(node);
    }

    public void addEdge(Edge edge) {
        edges.add(edge);
    }

    public void removeEdge(Edge edge) {
        edges.remove(edge);
    }
}
