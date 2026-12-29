package ensisa.graphes.view;

import ensisa.graphes.Selection;
import ensisa.graphes.model.Document;
import ensisa.graphes.tool.DrawTool;
import ensisa.graphes.tool.SelectTool;
import ensisa.graphes.tool.Tool;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

public class DrawingSurface extends StackPane {
    private final ObjectProperty<Tool> currentTool;
    public final DrawTool drawTool;
    public final SelectTool selectTool;

    public DrawingSurface(Document model, Selection selection) {
        getStyleClass().add("drawing-surface");
        setPrefSize(800, 600);
        setClipping();

        ModelLayer modelLayer = new ModelLayer(model.getNodes(), model.getEdges());
        PreviewLayer previewLayer = new PreviewLayer();
        SelectionLayer selectionLayer = new SelectionLayer(selection);
        getChildren().addAll(modelLayer, previewLayer, selectionLayer);

        selectTool = new SelectTool(model, selectionLayer, selection);
        drawTool = new DrawTool(model, previewLayer, selectionLayer);
        this.currentTool = new SimpleObjectProperty<>(selectTool);

        setOnMousePressed(e -> getCurrentTool().mousePressed(e));
        setOnMouseDragged(e -> getCurrentTool().mouseDragged(e));
        setOnMouseReleased(e -> getCurrentTool().mouseReleased(e));
        setOnMouseEntered(e -> getCurrentTool().mouseEntered(e));
        setOnMouseExited(e -> getCurrentTool().mouseExited(e));
    }

    private void setClipping() {
        final Rectangle clip = new Rectangle();
        setClip(clip);
        layoutBoundsProperty().subscribe(bounds -> {
            clip.setWidth(bounds.getWidth());
            clip.setHeight(bounds.getHeight());
        });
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
