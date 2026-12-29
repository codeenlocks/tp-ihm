package ensisa.graphes.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.paint.Color;

public class Edge {
    private final ObjectProperty<Node> source;
    private final ObjectProperty<Node> target;
    private final DoubleProperty strokeWidth;
    private final ObjectProperty<Color> color;

    public Edge(Node source, Node target) {
        this.source = new SimpleObjectProperty<>(source);
        this.target = new SimpleObjectProperty<>(target);
        this.strokeWidth = new SimpleDoubleProperty(2.0);
        this.color = new SimpleObjectProperty<>(Color.BLACK);
    }

    public Node getSource() {
        return source.get();
    }

    public ObjectProperty<Node> sourceProperty() {
        return source;
    }

    public void setSource(Node source) {
        this.source.set(source);
    }

    public Node getTarget() {
        return target.get();
    }

    public ObjectProperty<Node> targetProperty() {
        return target;
    }

    public void setTarget(Node target) {
        this.target.set(target);
    }

    public double getStrokeWidth() {
        return strokeWidth.get();
    }

    public DoubleProperty strokeWidthProperty() {
        return strokeWidth;
    }

    public void setStrokeWidth(double strokeWidth) {
        this.strokeWidth.set(strokeWidth);
    }

    public Color getColor() {
        return color.get();
    }

    public ObjectProperty<Color> colorProperty() {
        return color;
    }

    public void setColor(Color color) {
        this.color.set(color);
    }
}
