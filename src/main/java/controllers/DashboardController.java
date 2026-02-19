package controllers;

import entities.Missions;
import entities.Evaluations;
import javafx.scene.chart.XYChart;
import services.ServiceMissions;
import services.ServiceEvaluations;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.SQLException;
import java.util.List;

public class DashboardController {
    @FXML private Label activeMissionsLabel;
    @FXML private Label revenueLabel;
    @FXML private Label scoreLabel;
    @FXML private Label profileCompletionLabel;
    @FXML private ProgressBar profileCompletionBar;
    @FXML private ListView<String> recentActivityListView;
    @FXML private BarChart<String, Number> revenueChart;
    @FXML private PieChart statusChart;

    private final ServiceMissions missionService = new ServiceMissions();
    private final ServiceEvaluations evaluationService = new ServiceEvaluations();

    @FXML
    public void initialize() throws SQLException {
        // Charger les données
        loadDashboardData();
        loadRecentActivity();
        loadPerformanceCharts();
    }

    private void loadDashboardData() throws SQLException {
        // 1. Missions actives
        List<Missions> activeMissions = missionService.getActiveMissions();
        activeMissionsLabel.setText(String.valueOf(activeMissions.size()));

        // 2. Revenus (ex: somme des budgets des missions terminées)
        double totalRevenue = missionService.getTotalRevenue();
        revenueLabel.setText(String.format("%.0f DT", totalRevenue));

        // 3. Score (moyenne des évaluations)
        double avgScore = evaluationService.getAverageScore();
        scoreLabel.setText(String.format("%.1f/5", avgScore));

        // 4. Progression du profil (ex: 95%)
        profileCompletionBar.setProgress(0.95);
        profileCompletionLabel.setText("95%");

    }

    private void loadRecentActivity() throws SQLException {
        List<Missions> recentMissions = missionService.getRecentMissions();
        ObservableList<String> activityItems = FXCollections.observableArrayList();

        for (Missions mission : recentMissions) {
            activityItems.add(String.format("Mission '%s' livrée", mission.getTitre()));
        }

        recentActivityListView.setItems(activityItems);
    }

    private void loadPerformanceCharts() {
        // Exemple : Remplir le graphique des revenus par mois
        revenueChart.getData().add(new XYChart.Series<>());
        // ... (logique métier pour les données)
    }
}