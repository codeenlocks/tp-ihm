package ensisa.graphes.model;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.paint.Color;

public class Node {
    private final  DoubleProperty centerX;
    private final DoubleProperty centerY;
    private final DoubleProperty radius;
    private final ObjectProperty<String> label;
    private final ObjectProperty<Color> color;
    private final ObjectProperty<Color> fillColor;

    public Node() {
        this.centerX = new SimpleDoubleProperty(0);
        this.centerY = new SimpleDoubleProperty(0);
        this.radius = new SimpleDoubleProperty(20); // Default radius
        this.label = new SimpleObjectProperty<>( "");
        this.color = new SimpleObjectProperty<>(Color.BLACK); // Default color
        this.fillColor = new SimpleObjectProperty<>(Color.LIGHTGREY); // Default fill color
    }

    // Getters for the properties and their values
    //start
    public double getCenterX() {
        return centerX.get();
    }
    public DoubleProperty centerXProperty() {
        return centerX;
    }

    public double getCenterY() {
        return centerY.get();
    }
    public DoubleProperty centerYProperty() {
        return centerY;
    }

    public double getRadius() {
        return radius.get();
    }
    public DoubleProperty radiusProperty() {
        return radius;
    }

    //label
    public String getLabel() {
        return label.get();
    }

    public ObjectProperty<String> labelProperty() {
        return label;
    }

    public void setLabel(String label) {
        this.label.set(label);
    }
    //color
    public Color getColor() {
        return color.get();
    }

    public ObjectProperty<Color> colorProperty() {
        return color;
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    // Setters for the properties
    public void setCenterX(double centerX) {
        this.centerX.set(centerX);}
    public void setCenterY(double centerY) {
        this.centerY.set(centerY);}
    public void setRadius(double radius) {
        this.radius.set(radius);
    }

    //fillColor
    public Color getFillColor() {
        return fillColor.get();
    }
    public ObjectProperty<Color> fillColorProperty() {
        return fillColor;
    }
    public void setFillColor(Color fillColor) {
        this.fillColor.set(fillColor);
    }

    public void offset(double dx, double dy) {
        setCenterX(getCenterX() + dx);
        setCenterY(getCenterY() + dy);
    }

}
