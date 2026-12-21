package ensisa.graphes;

import ensisa.graphes.model.Document;
import ensisa.graphes.model.Node;
import ensisa.graphes.view.DrawingSurface;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;

public class MainController {
    private final Document document;
    private DrawingSurface surface;
    @FXML
    public BorderPane rootPane;

    public MainController() {
        this.document = new Document();
    }
    public void initialize() {
        surface = new DrawingSurface(document);
        rootPane.setCenter(surface);
    }
    public Document getDocument() {
        return document;
    }
    @FXML
    private void quitMenuAction() {
        Platform.exit();
    }
}
