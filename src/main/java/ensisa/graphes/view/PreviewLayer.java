package ensisa.graphes.view;

import ensisa.graphes.model.Node;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

/**
 * Couche de feedback (au-dessus du rendu du modèle) où l'outil af che la
 * prévisualisation du segment en cours de tracé.
 * La ligne de prévisualisation est liée aux mêmes propriétés que le segment
 * de domaine « brouillon ». Elle est donc géométriquement identique à ce que
 * sera l'objet nal (WYSIWYG).
 */

public class PreviewLayer extends Pane {
    private Circle previewCircle;

    public PreviewLayer() {
        setMouseTransparent(true);

    }
    /**
     * Affiche la prévisualisation du segment en cours de tracé.
     * @param draftNode le segment « brouillon » du modèle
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
     * Supprime la prévisualisation au commit ou à l'annulation du tracé.
     */
    public  void clearPreviewCircle() {
        if (previewCircle != null) {
            previewCircle.centerXProperty().unbind();
            previewCircle.centerYProperty().unbind();
            previewCircle.radiusProperty().unbind();
            previewCircle.strokeProperty().unbind();
            getChildren().remove(previewCircle);
            previewCircle = null;
        }
    }

    public Circle getPreviewCircle() {
        return previewCircle;
    }
}
