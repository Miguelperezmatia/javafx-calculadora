module com.miguelpm.altum {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires atlantafx.base;

    opens com.miguelpm.altum to javafx.fxml;
    exports com.miguelpm.altum;
}