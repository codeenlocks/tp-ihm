package ensisa.graphes.view;
import ensisa.graphes.tool.DrawTool;
import ensisa.graphes.tool.Tool;
import ensisa.graphes.model.Document;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.layout.StackPane;

public class DrawingSurface extends StackPane {
    private final ObjectProperty<Tool> currentTool;

    public DrawingSurface(Document model) {
        getStyleClass().add("drawing-surface");
        setPrefSize(800, 600);
        ModelLayer modelLayer = new ModelLayer(model.getNodes());
        PreviewLayer previewLayer = new PreviewLayer();
        getChildren().addAll(modelLayer, previewLayer);
        this.currentTool = new SimpleObjectProperty<>(new DrawTool(model, previewLayer));
        setOnMousePressed(e -> getCurrentTool().mousePressed(e));
        setOnMouseDragged(e -> getCurrentTool().mouseDragged(e));
        //set the fillColor property after release to ensure the node is drawn with the correct color
        setOnMouseReleased(e -> getCurrentTool().mouseReleased(e));

    }
    public ObjectProperty<Tool> currentToolProperty() {
        return currentTool;
    }
    public Tool getCurrentTool() {
        return currentTool.get();
    }
    public void setCurrentTool(Tool currentTool) {
        this.currentTool.set(currentTool);
    }
}
