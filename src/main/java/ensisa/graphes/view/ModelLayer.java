package ensisa.graphes.view;
import ensisa.graphes.model.Node;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import java.util.HashMap;
import java.util.Map;

public class ModelLayer extends Pane{
    private final Map<Node, Circle> nodes = new HashMap<>();

    public ModelLayer(ObservableList<Node> nodes) {
        // Ce n'est pas cette vue qui traite les événements utilisateur
        setMouseTransparent(true);
        // État initial (si le modèle contient déjà des segments)
        nodes.forEach(this::addNode);
        // Synchronisation continue avec le modèle
        nodes.addListener((ListChangeListener<Node>) change -> {
            while (change.next()) {
                change.getRemoved().forEach(this::removeNode);
                change.getAddedSubList().forEach(this::addNode);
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
    public void addNode(Node node) {
        Circle circle = new Circle();
        bind(circle, node);
        nodes.put(node, circle);
        getChildren().add(circle);
    }
    public void removeNode(Node node){
        Circle circle = nodes.remove(node);
        if (circle != null) {
            unbind(circle);
            getChildren().remove(circle);
        }
    }
}
