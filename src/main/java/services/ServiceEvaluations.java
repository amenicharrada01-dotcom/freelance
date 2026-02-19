package services;

import entities.Evaluations;
import utils.MyDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceEvaluations implements IService<Evaluations> {

    private final Connection connection;

    public ServiceEvaluations() {
        connection = MyDatabase.getInstance().getConnection();
    }

    @Override
    public void ajouter(Evaluations e) throws SQLException {
        String sql = "INSERT INTO evaluations(freelance_id, mission_id, note, commentaire, created_at) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, e.getFreelance_id());
            stmt.setInt(2, e.getMission_id());
            stmt.setInt(3, e.getNote());
            stmt.setString(4, e.getCommentaire());
            stmt.setTimestamp(5, e.getCreated_at());
            stmt.executeUpdate();
            System.out.println("Evaluation ajoutée ✅");
        }
    }

    @Override
    public void modifier(Evaluations e) throws SQLException {
        String sql = "UPDATE evaluations SET freelance_id=?, mission_id=?, note=?, commentaire=?, created_at=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, e.getFreelance_id());
            stmt.setInt(2, e.getMission_id());
            stmt.setInt(3, e.getNote());
            stmt.setString(4, e.getCommentaire());
            stmt.setTimestamp(5, e.getCreated_at());
            stmt.setInt(6, e.getId());
            stmt.executeUpdate();
            System.out.println("Evaluation modifiée ✅");
        }
    }

    @Override
    public void supprimer(Evaluations e) throws SQLException {
        String sql = "DELETE FROM evaluations WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, e.getId());
            stmt.executeUpdate();
            System.out.println("Evaluation supprimée ✅");
        }
    }

    @Override
    public List<Evaluations> recuperer() throws SQLException {
        List<Evaluations> list = new ArrayList<>();
        String sql = "SELECT * FROM evaluations";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Evaluations(
                        rs.getInt("id"),
                        rs.getInt("freelance_id"),
                        rs.getInt("mission_id"),
                        rs.getInt("note"),
                        rs.getString("commentaire"),
                        rs.getTimestamp("created_at")
                ));
            }
        }
        return list;
    }

    public double getAverageScore() throws SQLException {
        String sql = "SELECT AVG(note) AS moyenne FROM evaluations WHERE freelance_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            int freelanceId = 2;
            stmt.setInt(2, freelanceId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("moyenne");
                }
            }
        }
        return 0.0;
    }
}

