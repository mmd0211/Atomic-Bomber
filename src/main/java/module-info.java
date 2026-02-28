module graphic {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;

    exports View;
    opens View to javafx.fxml;
    exports Controller;
    opens Controller to javafx.fxml;
    exports Model;
    opens Model to javafx.fxml;

}