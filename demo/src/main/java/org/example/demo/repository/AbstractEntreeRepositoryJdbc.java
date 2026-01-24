package org.example.demo.repository;

import org.example.demo.models.Entree;
import org.example.demo.repository.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractEntreeRepositoryJdbc implements EntreeRepository {

    protected abstract String getTableName();

    @Override
    public void save(Entree entree) {
        String sql = "INSERT INTO " + getTableName() + " (nom, score) VALUES (?, ?)";

        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, entree.getNom());
            ps.setInt(2, entree.getScore());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Entree> findAll() {
        List<Entree> list = new ArrayList<>();
        String sql = "SELECT nom, score FROM " + getTableName();

        try (Connection c = DatabaseConfig.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Entree(
                        rs.getString("nom"),
                        rs.getInt("score")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public Entree findBest() {
        String sql = "SELECT nom, score FROM " + getTableName() +
                " ORDER BY score DESC LIMIT 1";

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
            throw new RuntimeException(e);
        }
        return null;
    }
}

