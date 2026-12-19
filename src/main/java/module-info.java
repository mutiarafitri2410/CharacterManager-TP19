
module com.unpri.charactermanager {

    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    exports com.unpri.charactermanager;
    exports com.unpri.charactermanager.model;

    opens com.unpri.charactermanager.view to javafx.fxml;
}
