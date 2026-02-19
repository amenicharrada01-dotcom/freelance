package tests;

import entities.Candidatures;
import services.ServiceCandidatures;

import java.sql.SQLException;
import java.sql.Timestamp;

public class MainCandidatures {
    public static void main(String[] args) {
        ServiceCandidatures service = new ServiceCandidatures();
        Timestamp createdAt = Timestamp.valueOf("2026-02-19 15:00:00");

        Candidatures candidature = new Candidatures(
                0,
                2,
                2,
                "Je suis intéressé par cette mission",
                "en_attente",
                createdAt
        );

        Candidatures candidature1 = new Candidatures(
                1,
                2,
                2,
                "Message modifié",
                "acceptee",
                createdAt
        );

        Candidatures candidatureASupprimer = new Candidatures(
                1,
                1,
                2,
                "Candidature temporaire",
                "en_attente",
                createdAt
        );

        try {
            service.ajouter(candidature);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.modifier(candidature1);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.supprimer(candidatureASupprimer);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}