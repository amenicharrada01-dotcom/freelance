package services;

import entities.Freelances;
import utils.MyDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceFreelances implements IService<Freelances> {

    private final Connection connection;

    public ServiceFreelances() {
        connection = MyDatabase.getInstance().getConnection();
    }

    @Override
    public void ajouter(Freelances f) throws SQLException {
        String sql = "INSERT INTO freelances(user_id, specialite, tarif_journalier, portfolio_url, disponibilite, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, f.getUser_id());
            stmt.setString(2, f.getSpecialite());
            stmt.setDouble(3, f.getTarif_journalier());
            stmt.setString(4, f.getPortfolio_url());
            stmt.setString(5, f.getDisponibilite());
            stmt.setTimestamp(6, f.getCreated_at());
            stmt.executeUpdate();
            System.out.println("Freelance ajouté ✅");
        }
    }

    @Override
    public void modifier(Freelances f) throws SQLException {
        String sql = "UPDATE freelances SET specialite=?, tarif_journalier=?, portfolio_url=?, disponibilite=?, created_at=? WHERE user_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, f.getSpecialite());
            stmt.setDouble(2, f.getTarif_journalier());
            stmt.setString(3, f.getPortfolio_url());
            stmt.setString(4, f.getDisponibilite());
            stmt.setTimestamp(5, f.getCreated_at());
            stmt.setInt(6, f.getUser_id());
            stmt.executeUpdate();
            System.out.println("Freelance modifié ✅");
        }
    }

    @Override
    public void supprimer(Freelances f) throws SQLException {
        String sql = "DELETE FROM freelances WHERE user_id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, f.getUser_id());
            stmt.executeUpdate();
            System.out.println("Freelance supprimé ✅");
        }
    }

    @Override
    public List<Freelances> recuperer() throws SQLException {
        List<Freelances> list = new ArrayList<>();
        String sql = "SELECT * FROM freelances";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Freelances(
                        rs.getInt("user_id"),
                        rs.getString("specialite"),
                        rs.getDouble("tarif_journalier"),
                        rs.getString("portfolio_url"),
                        rs.getString("disponibilite"),
                        rs.getTimestamp("created_at")
                ));
            }
        }
        return list;
    }
}
