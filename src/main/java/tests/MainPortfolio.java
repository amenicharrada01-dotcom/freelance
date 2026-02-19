package tests;

import entities.Portfolio;
import services.ServicePortfolio;

import java.sql.SQLException;
import java.sql.Timestamp;

public class MainPortfolio {
    public static void main(String[] args) {
        ServicePortfolio service = new ServicePortfolio();
        Timestamp createdAt = Timestamp.valueOf("2026-02-19 17:00:00");

        Portfolio portfolio = new Portfolio(
                0,
                2,
                "Site E-commerce Tunisien",
                "Développement full stack avec paiement en ligne",
                "https://github.com/mkhalifi/ecommerce",
                createdAt
        );

        Portfolio portfolio1 = new Portfolio(
                1,
                2,
                "Application Mobile RH",
                "Gestion des congés et missions",
                "https://github.com/mkhalifi/mobile-rh",
                createdAt
        );

        Portfolio portfolioASupprimer = new Portfolio(
                1,
                2,
                "Projet temporaire",
                "À supprimer",
                "https://github.com/temp",
                createdAt
        );

        try {
            service.ajouter(portfolio);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.modifier(portfolio1);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        try {
            service.supprimer(portfolioASupprimer);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}