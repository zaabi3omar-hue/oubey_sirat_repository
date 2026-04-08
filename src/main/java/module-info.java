module com.desktop_app {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens com.desktop_app to javafx.fxml;
    exports com.desktop_app;
}
