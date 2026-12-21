module ensisa.graphes {
    requires javafx.controls;
    requires javafx.fxml;


    opens ensisa.graphes to javafx.fxml;
    exports ensisa.graphes;
    exports ensisa.graphes.model;
}