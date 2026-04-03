module com.tidiany.jfxmavendb {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires jbcrypt;
    requires MaterialFX;

    // 👉 autoriser JavaFX à accéder au controller (REFLECTION)
    opens com.tidiany.jfxmavendb.controller to javafx.fxml;

    opens com.tidiany.jfxmavendb to javafx.fxml;
    exports com.tidiany.jfxmavendb;
}