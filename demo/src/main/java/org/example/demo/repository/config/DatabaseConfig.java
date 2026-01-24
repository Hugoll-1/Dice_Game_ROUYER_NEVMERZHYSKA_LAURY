package org.example.demo.repository.config;


import org.example.demo.repository.DatabaseManager;
import org.example.demo.repository.DatabaseType;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {


    public static Connection getConnection() throws SQLException {
        DatabaseType currentType = DatabaseManager.getInstance().getCurrentType();

        String url;
        String user;
        String password;

        switch (currentType) {
            case POSTGRES:
                url = "jdbc:postgresql://localhost:5432/jeu";
                user = "admin";
                password = "admin";
                break;

            case MYSQL:
                url = "jdbc:mysql://localhost:3306/jeu";
                user = "admin";
                password = "admin";
                break;

            case SQLITE:
                url = "jdbc:sqlite:jeu.db";
                user = null;
                password = null;
                break;

            default:
                throw new IllegalStateException("Type de base de données JDBC non supporté: " + currentType);
        }

        if (user != null && password != null) {
            return DriverManager.getConnection(url, user, password);
        } else {
            return DriverManager.getConnection(url);
        }
    }
}


