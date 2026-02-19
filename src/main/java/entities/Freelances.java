package entities;

import java.sql.Timestamp;

public class Freelances {

    private int user_id;
    private String specialite;
    private double tarif_journalier;
    private String portfolio_url;
    private String disponibilite;
    private Timestamp created_at;

    public Freelances() {}

    public Freelances(int user_id, String specialite, double tarif_journalier, String portfolio_url, String disponibilite, Timestamp created_at) {
        this.user_id = user_id;
        this.specialite = specialite;
        this.tarif_journalier = tarif_journalier;
        this.portfolio_url = portfolio_url;
        this.disponibilite = disponibilite;
        this.created_at = created_at;
    }

    public Freelances(String specialite, double tarif_journalier, String portfolio_url, String disponibilite, Timestamp created_at) {
        this.specialite = specialite;
        this.tarif_journalier = tarif_journalier;
        this.portfolio_url = portfolio_url;
        this.disponibilite = disponibilite;
        this.created_at = created_at;
    }

    // Getters & Setters
    public int getUser_id() { return user_id; }
    public void setUser_id(int user_id) { this.user_id = user_id; }
    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    public double getTarif_journalier() { return tarif_journalier; }
    public void setTarif_journalier(double tarif_journalier) { this.tarif_journalier = tarif_journalier; }
    public String getPortfolio_url() { return portfolio_url; }
    public void setPortfolio_url(String portfolio_url) { this.portfolio_url = portfolio_url; }
    public String getDisponibilite() { return disponibilite; }
    public void setDisponibilite(String disponibilite) { this.disponibilite = disponibilite; }
    public Timestamp getCreated_at() { return created_at; }
    public void setCreated_at(Timestamp created_at) { this.created_at = created_at; }

    @Override
    public String toString() {
        return "Freelance{" +
                "user_id=" + user_id +
                ", specialite='" + specialite + '\'' +
                ", tarif_journalier=" + tarif_journalier +
                '}';
    }
}

