package tests;

import entities.Missions;
import services.ServiceMissions;

import java.sql.SQLException;
import java.sql.Timestamp;

public class MainMissions {
    public static void main(String[] args) {
        ServiceMissions service = new ServiceMissions();
        Timestamp dateDebut = Timestamp.valueOf("2026-03-01 09:00:00");
        Timestamp createdAt = Timestamp.valueOf("2026-02-18 10:00:00");

        Missions mission = new Missions(
                "Développement site web",
                "Création site e-commerce",
                "Développement Web",
                1200.50,
                dateDebut,
                30,
                "ouverte",
                1,
                2,
                createdAt
        );

        Missions mission1 = new Missions(
                1,
                "Dév",
                "Création site",
                "Développement Web",
                1200.50,
                dateDebut,
                30,
                "ouverte",
                1,
                2,
                createdAt
        );

        Missions missionASupprimer = new Missions(
                5,
                "Test Suppression",
                "Mission temporaire",
                "Développement Web",
                500.0,
                dateDebut,
                10,
                "ouverte",
                1,
                2,
                createdAt
        );

        try {
            service.ajouter(mission);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.modifier(mission1);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.supprimer(missionASupprimer);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}