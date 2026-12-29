package ensisa.graphes.view;

import ensisa.graphes.model.Node;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

/**
 * Couche de feedback (au-dessus du rendu du modèle) où l'outil affiche la
 * prévisualisation du sommet ou de l'arête en cours de tracé.
 */
public class PreviewLayer extends Pane {
    private Circle previewCircle;
    private Line previewEdge;

    public PreviewLayer() {
        setMouseTransparent(true);
    }

    /**
     * Affiche la prévisualisation du sommet en cours de tracé.
     * @param draftNode le sommet « brouillon » du modèle
     */
    public void showPreviewCircle(Node draftNode) {
        previewCircle = new Circle();
        previewCircle.centerXProperty().bind(draftNode.centerXProperty());
        previewCircle.centerYProperty().bind(draftNode.centerYProperty());
        previewCircle.radiusProperty().bind(draftNode.radiusProperty());
        previewCircle.strokeProperty().bind(draftNode.colorProperty());
        previewCircle.setFill(null);
        getChildren().add(previewCircle);
    }

    /**
     * Supprime la prévisualisation du sommet au commit ou à l'annulation du tracé.
     */
    public void clearPreviewCircle() {
        if (previewCircle != null) {
            previewCircle.centerXProperty().unbind();
            previewCircle.centerYProperty().unbind();
            previewCircle.radiusProperty().unbind();
            previewCircle.strokeProperty().unbind();
            getChildren().remove(previewCircle);
            previewCircle = null;
        }
    }

    public void showPreviewEdge(Node source, double endX, double endY) {
        previewEdge = new Line();
        previewEdge.startXProperty().bind(source.centerXProperty());
        previewEdge.startYProperty().bind(source.centerYProperty());
        previewEdge.setEndX(endX);
        previewEdge.setEndY(endY);
        previewEdge.setStroke(Color.BLACK);
        previewEdge.setStrokeWidth(2.0);
        getChildren().add(previewEdge);
    }

    public void updatePreviewEdge(double endX, double endY) {
        if (previewEdge != null) {
            previewEdge.setEndX(endX);
            previewEdge.setEndY(endY);
        }
    }

    public void clearPreviewEdge() {
        if (previewEdge != null) {
            previewEdge.startXProperty().unbind();
            previewEdge.startYProperty().unbind();
            getChildren().remove(previewEdge);
            previewEdge = null;
        }
    }

    public Circle getPreviewCircle() {
        return previewCircle;
    }
}
