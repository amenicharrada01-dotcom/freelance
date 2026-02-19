package services;

import entities.Candidatures;
import utils.MyDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceCandidatures implements IService<Candidatures> {

    private final Connection connection;

    public ServiceCandidatures() {
        connection = MyDatabase.getInstance().getConnection();
    }

    @Override
    public void ajouter(Candidatures c) throws SQLException {
        String sql = "INSERT INTO candidatures(mission_id, freelance_id, message, statut, created_at) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, c.getMission_id());
            stmt.setInt(2, c.getFreelance_id());
            stmt.setString(3, c.getMessage());
            stmt.setString(4, c.getStatut());
            stmt.setTimestamp(5, c.getCreated_at());
            stmt.executeUpdate();
            System.out.println("Candidature ajoutée ");
        }
    }

    @Override
    public void modifier(Candidatures c) throws SQLException {
        String sql = "UPDATE candidatures SET mission_id=?, freelance_id=?, message=?, statut=?, created_at=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, c.getMission_id());
            stmt.setInt(2, c.getFreelance_id());
            stmt.setString(3, c.getMessage());
            stmt.setString(4, c.getStatut());
            stmt.setTimestamp(5, c.getCreated_at());
            stmt.setInt(6, c.getId());
            stmt.executeUpdate();
            System.out.println("Candidature modifiée ");
        }
    }

    @Override
    public void supprimer(Candidatures c) throws SQLException {
        String sql = "DELETE FROM candidatures WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, c.getId());
            stmt.executeUpdate();
            System.out.println("Candidature supprimée ");
        }
    }

    @Override
    public List<Candidatures> recuperer() throws SQLException {
        List<Candidatures> list = new ArrayList<>();
        String sql = "SELECT * FROM candidatures";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Candidatures(
                        rs.getInt("id"),
                        rs.getInt("mission_id"),
                        rs.getInt("freelance_id"),
                        rs.getString("message"),
                        rs.getString("statut"),
                        rs.getTimestamp("created_at")
                ));
            }
        }
        return list;
    }
}
