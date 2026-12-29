package ensisa.graphes;

import ensisa.graphes.model.Document;
import ensisa.graphes.model.Edge;
import ensisa.graphes.model.Node;
import ensisa.graphes.view.DrawingSurface;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.BorderPane;

import java.util.HashSet;
import java.util.Set;

public class MainController {
    private final Document document;
    private final Selection selection;
    private DrawingSurface surface;
    @FXML
    public BorderPane rootPane;
    @FXML
    private RadioButton selectToolButton;
    @FXML
    private RadioButton drawToolButton;
    @FXML
    private MenuItem deleteMenuItem;

    public MainController() {
        this.document = new Document();
        this.selection = new Selection();
    }

    public void initialize() {
        surface = new DrawingSurface(document, selection);
        rootPane.setCenter(surface);
        initializeToolPalette();
        initializeMenus();

        document.getNodes().addListener((ListChangeListener<Node>) change -> {
            while (change.next()) {
                change.getRemoved().forEach(selection::deselectNode);
            }
        });
        document.getEdges().addListener((ListChangeListener<Edge>) change -> {
            while (change.next()) {
                change.getRemoved().forEach(selection::deselectEdge);
            }
        });
    }

    public Document getDocument() {
        return document;
    }

    @FXML
    private void quitMenuAction() {
        Platform.exit();
    }

    @FXML
    private void deleteMenuItemAction() {
        Set<Node> nodesToDelete = new HashSet<>(selection.getSelectedNodes());
        Set<Edge> edgesToDelete = new HashSet<>(selection.getSelectedEdges());
        selection.deselectAll();
        edgesToDelete.forEach(document::removeEdge);
        nodesToDelete.forEach(document::removeNode);
    }

    private void initializeToolPalette() {
        // Change style class to not paint the round button
        selectToolButton.getStyleClass().remove("radio-button");
        selectToolButton.getStyleClass().add("toggle-button");
        drawToolButton.getStyleClass().remove("radio-button");
        drawToolButton.getStyleClass().add("toggle-button");
    }

    private void initializeMenus() {
        deleteMenuItem.disableProperty().bind(Bindings.createBooleanBinding(
                selection::isEmpty,
                selection.getSelectedNodes(),
                selection.getSelectedEdges()
        ));
    }

    @FXML
    private void selectToolAction() {
        surface.setCurrentTool(surface.selectTool);
    }

    @FXML
    private void drawToolAction() {
        surface.setCurrentTool(surface.drawTool);
    }
}
