package main;

import entities.Freelances;
import services.ServiceFreelances;

import java.sql.SQLException;
import java.sql.Timestamp;

public class MainFreelance {
    public static void main(String[] args) {
        ServiceFreelances service = new ServiceFreelances();
        Timestamp createdAt = Timestamp.valueOf("2026-02-19 14:30:00");

        Freelances freelance = new Freelances(
                10,
                "Développement Java",
                2500.00,
                "https://github.com/freelance",
                "immediate",
                createdAt
        );

        Freelances freelance1 = new Freelances(
                10,
                "Développement Full Stack",
                3000.00,
                "https://github.com/freelance/portfolio",
                "1_semaine",
                createdAt
        );

        Freelances freelanceASupprimer = new Freelances(
                10,
                "Test Suppression",
                0.0,
                null,
                "immediate",
                createdAt
        );

        try {
            service.ajouter(freelance);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.modifier(freelance1);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.supprimer(freelanceASupprimer);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}