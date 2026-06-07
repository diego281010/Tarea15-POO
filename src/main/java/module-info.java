module com.example.tareafx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.tareafx to javafx.fxml;
    exports com.example.tareafx;
}