package tests;

import entities.Evaluations;
import services.ServiceEvaluations;

import java.sql.SQLException;
import java.sql.Timestamp;

public class MainEvaluations {
    public static void main(String[] args) {
        ServiceEvaluations service = new ServiceEvaluations();
        Timestamp createdAt = Timestamp.valueOf("2026-02-19 16:00:00");

        Evaluations evaluation = new Evaluations(
                0,
                2,
                2,
                5,
                "Excellent travail, livraison en avance",
                createdAt
        );

        Evaluations evaluation1 = new Evaluations(
                1,
                2,
                2,
                4,
                "Bon travail avec quelques améliorations",
                createdAt
        );

        Evaluations evaluationASupprimer = new Evaluations(
                1,
                2,
                2,
                5,
                "Evaluation temporaire",
                createdAt
        );

        try {
            service.ajouter(evaluation);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.modifier(evaluation1);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.supprimer(evaluationASupprimer);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}