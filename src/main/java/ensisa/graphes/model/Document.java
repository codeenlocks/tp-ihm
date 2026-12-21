package ensisa.graphes.model;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Document {
    private final ObservableList<Node> nodes;

    public Document() {
        this.nodes = FXCollections.observableArrayList();
    }

    public ObservableList<Node> getNodes() {
        return nodes;
    }

    public void addNode(Node node) {
        nodes.add(node);
    }

    public void removeNode(Node node) {
        nodes.remove(node);
    }
}
