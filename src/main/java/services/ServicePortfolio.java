package services;

import entities.Portfolio;
import utils.MyDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicePortfolio implements IService<Portfolio> {

    private final Connection connection;

    public ServicePortfolio() {
        connection = MyDatabase.getInstance().getConnection();
    }

    @Override
    public void ajouter(Portfolio p) throws SQLException {
        String sql = "INSERT INTO portfolio(freelance_id, titre, description, url_demo, created_at) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, p.getFreelance_id());
            stmt.setString(2, p.getTitre());
            stmt.setString(3, p.getDescription());
            stmt.setString(4, p.getUrl_demo());
            stmt.setTimestamp(5, p.getCreated_at());
            stmt.executeUpdate();
            System.out.println("Portfolio ajouté ✅");
        }
    }

    @Override
    public void modifier(Portfolio p) throws SQLException {
        String sql = "UPDATE portfolio SET freelance_id=?, titre=?, description=?, url_demo=?, created_at=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, p.getFreelance_id());
            stmt.setString(2, p.getTitre());
            stmt.setString(3, p.getDescription());
            stmt.setString(4, p.getUrl_demo());
            stmt.setTimestamp(5, p.getCreated_at());
            stmt.setInt(6, p.getId());
            stmt.executeUpdate();
            System.out.println("Portfolio modifié ✅");
        }
    }

    @Override
    public void supprimer(Portfolio p) throws SQLException {
        String sql = "DELETE FROM portfolio WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, p.getId());
            stmt.executeUpdate();
            System.out.println("Portfolio supprimé ✅");
        }
    }

    @Override
    public List<Portfolio> recuperer() throws SQLException {
        List<Portfolio> list = new ArrayList<>();
        String sql = "SELECT * FROM portfolio";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Portfolio(
                        rs.getInt("id"),
                        rs.getInt("freelance_id"),
                        rs.getString("titre"),
                        rs.getString("description"),
                        rs.getString("url_demo"),
                        rs.getTimestamp("created_at")
                ));
            }
        }
        return list;
    }
}
