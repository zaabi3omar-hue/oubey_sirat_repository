module com.desktop_app {
    requires java.desktop;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.swing;
    requires java.sql;
    requires org.apache.pdfbox;


    opens com.desktop_app to javafx.fxml;
    exports com.desktop_app;
}
