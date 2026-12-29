package ensisa.graphes;

import ensisa.graphes.model.Edge;
import ensisa.graphes.model.Node;
import javafx.collections.FXCollections;
import javafx.collections.ObservableSet;

public class Selection {
    private final ObservableSet<Node> selectedNodes;
    private final ObservableSet<Edge> selectedEdges;

    public Selection() {
        selectedNodes = FXCollections.observableSet();
        selectedEdges = FXCollections.observableSet();
    }

    public ObservableSet<Node> getSelectedNodes() {
        return selectedNodes;
    }

    public ObservableSet<Edge> getSelectedEdges() {
        return selectedEdges;
    }

    public void selectNode(Node node, boolean keepSelection) {
        if (!keepSelection) {
            deselectAll();
        }
        selectedNodes.add(node);
    }

    public void selectEdge(Edge edge, boolean keepSelection) {
        if (!keepSelection) {
            deselectAll();
        }
        selectedEdges.add(edge);
    }

    public void deselectNode(Node node) {
        selectedNodes.remove(node);
    }

    public void deselectEdge(Edge edge) {
        selectedEdges.remove(edge);
    }

    public void deselectAll() {
        selectedNodes.clear();
        selectedEdges.clear();
    }

    public boolean isEmpty() {
        return selectedNodes.isEmpty() && selectedEdges.isEmpty();
    }
}
