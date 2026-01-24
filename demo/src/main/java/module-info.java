module org.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.mongodb.bson;
    requires org.mongodb.driver.sync.client;
    requires org.mongodb.driver.core;

    // Drivers JDBC (modules automatiques)
    requires org.postgresql.jdbc;

    opens org.example.demo to javafx.fxml;
    exports org.example.demo;
}