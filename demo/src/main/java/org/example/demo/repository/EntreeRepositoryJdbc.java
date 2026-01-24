package org.example.demo.repository;



import org.example.demo.models.Entree;
import org.example.demo.repository.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntreeRepositoryJdbc implements EntreeRepository {

    @Override
    public void save(Entree entree) {
        String sql = "INSERT INTO entree (nom, score) VALUES (?, ?)";

        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, entree.getNom());
            ps.setInt(2, entree.getScore());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Entree> findAll() {
        List<Entree> result = new ArrayList<>();
        String sql = "SELECT * FROM entree";

        try (Connection c = DatabaseConfig.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                result.add(new Entree(
                        rs.getString("nom"),
                        rs.getInt("score")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    @Override
    public Entree findBest() {
        String sql = "SELECT * FROM entree ORDER BY score DESC LIMIT 1";

        try (Connection c = DatabaseConfig.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                return new Entree(
                        rs.getString("nom"),
                        rs.getInt("score")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

