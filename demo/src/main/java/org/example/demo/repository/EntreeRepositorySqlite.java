package org.example.demo.repository;

import org.example.demo.repository.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class EntreeRepositorySqlite extends AbstractEntreeRepositoryJdbc {

    public EntreeRepositorySqlite() {
        initializeTable();
    }

    @Override
    protected String getTableName() {
        return "entree";
    }

    private void initializeTable() {
        try (Connection c = DatabaseConfig.getConnection();
             Statement stmt = c.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS entree (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nom VARCHAR(50), " +
                    "score INTEGER)";

            stmt.execute(sql);
            System.out.println("[SQLite] Table 'entree' vérifiée/créée avec succès");

        } catch (SQLException e) {
            System.err.println("[SQLite] Erreur lors de l'initialisation de la table: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

