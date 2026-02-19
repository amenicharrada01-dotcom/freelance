package services;

import entities.Missions;
import utils.MyDatabase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceMissions implements IService<Missions> {

    private Connection connection;

    public ServiceMissions() {
        connection = MyDatabase.getInstance().getConnection();
    }


    @Override
    public void ajouter(Missions missions) throws SQLException {
        String req = "INSERT INTO `missions`(`titre`, `description`, `specialite_requise`, `budget`, `date_debut`, `duree_jours`, `statut`, `created_by`, `assigned_to`, `created_at`) " +
                "VALUES ('" + missions.getTitre() + "','" + missions.getDescription() + "','" + missions.getSpecialite_requise() + "','" + missions.getBudget() + "','" + missions.getDate_debut() + "','" + missions.getDuree_jours() + "','" + missions.getStatut() + "','" + missions.getCreated_by() + "','" + missions.getAssigned_to() + "','" + missions.getCreated_at() + "')";

        Statement stmt = connection.createStatement();
        stmt.executeUpdate(req);
    }


    @Override
    public void modifier(Missions missions) throws SQLException {
        String requette = "update missions set titre = ?, description = ?, specialite_requise = ?, budget= ?, date_debut= ?, duree_jours= ?, statut= ?, created_by= ?, assigned_to= ?, created_at= ? where id = ?";

        PreparedStatement stmt = connection.prepareStatement(requette);

        stmt.setString(1, missions.getTitre());
        stmt.setString(2, missions.getDescription());
        stmt.setString(3, missions.getSpecialite_requise());
        stmt.setDouble(4, missions.getBudget());
        stmt.setTimestamp(5, missions.getDate_debut());
        stmt.setInt(6, missions.getDuree_jours());
        stmt.setString(7, missions.getStatut());
        stmt.setInt(8, missions.getCreated_by());
        stmt.setInt(9, missions.getAssigned_to());
        stmt.setTimestamp(10, missions.getCreated_at());
        stmt.setInt(11, missions.getId());

        stmt.executeUpdate();

        System.out.println("mission modifiée");
    }


    @Override
    public void supprimer(Missions missions) throws SQLException {
        // Préparer la requête DELETE avec PreparedStatement
        String req = "DELETE FROM missions WHERE id = ?";
        PreparedStatement stmt = connection.prepareStatement(req);
        stmt.setInt(1, missions.getId()); // utiliser l'id de la mission à supprimer

        int lignes = stmt.executeUpdate(); // exécuter la suppression

        if (lignes > 0) {
            System.out.println("Mission supprimée avec succès !");
        } else {
            System.out.println("Aucune mission trouvée avec cet ID.");
        }
    }


    @Override
    public List<Missions> recuperer() throws SQLException {
        List<Missions> missions = new ArrayList<>();

        String req = "SELECT * FROM `missions` WHERE id = ?";
        PreparedStatement stmt = connection.prepareStatement(req);
        stmt.setInt(1, 1); // exemple id =1

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            int id = rs.getInt("id");
            String titre = rs.getString("titre");
            String description = rs.getString("description");
            String specialite_requise = rs.getString("specialite_requise");
            double budget = rs.getDouble("budget");
            Timestamp date_debut = rs.getTimestamp("date_debut");
            int duree_jours = rs.getInt("duree_jours");
            String statut = rs.getString("statut");
            int created_by = rs.getInt("created_by");
            int assigned_to = rs.getInt("assigned_to");
            Timestamp created_at = rs.getTimestamp("created_at");

            Missions missions1 = new Missions(
                    id,
                    titre,
                    description,
                    specialite_requise,
                    budget,
                    date_debut,
                    duree_jours,
                    statut,
                    created_by,
                    assigned_to,
                    created_at
            );

            missions.add(missions1);
        }

        return missions;
    }

    public List<Missions> getActiveMissions() throws SQLException {
        List<Missions> missions = new ArrayList<>();
        String sql = "SELECT * FROM missions WHERE statut IN ('ouverte', 'pourvue') ORDER BY date_debut ASC";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                missions.add(new Missions(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("description"),
                        rs.getString("specialite_requise"),
                        rs.getDouble("budget"),
                        rs.getTimestamp("date_debut"),
                        rs.getInt("duree_jours"),
                        rs.getString("statut"),
                        rs.getInt("created_by"),
                        rs.getInt("assigned_to"),
                        rs.getTimestamp("created_at")
                ));
            }
        }
        return missions;
    }


    public double getTotalRevenue() throws SQLException {
        String sql = "SELECT SUM(budget) AS total FROM missions WHERE statut = 'terminee'";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("total");
            }
        }
        return 0.0;
    }

    public List<Missions> getRecentMissions() throws SQLException {
        List<Missions> missions = new ArrayList<>();
        String sql = "SELECT * FROM missions ORDER BY created_at DESC LIMIT 5";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                missions.add(new Missions(
                        rs.getInt("id"),
                        rs.getString("titre"),
                        rs.getString("description"),
                        rs.getString("specialite_requise"),
                        rs.getDouble("budget"),
                        rs.getTimestamp("date_debut"),
                        rs.getInt("duree_jours"),
                        rs.getString("statut"),
                        rs.getInt("created_by"),
                        rs.getInt("assigned_to"),
                        rs.getTimestamp("created_at")
                ));
            }
        }
        return missions;
    }


}
