package entities;

import java.sql.Timestamp;

public class Missions {
    private int id;
    private String titre;
    private String description;
    private String specialite_requise;
    private double budget;
    private Timestamp date_debut;
    private int duree_jours;
    private String statut;
    private int created_by;
    private Integer assigned_to; // Nullable
    private Timestamp created_at;

    public Missions() {}

    public Missions(int id, String titre, String description, String specialite_requise, double budget, Timestamp date_debut, int duree_jours, String statut, int created_by, Integer assigned_to, Timestamp created_at) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.specialite_requise = specialite_requise;
        this.budget = budget;
        this.date_debut = date_debut;
        this.duree_jours = duree_jours;
        this.statut = statut;
        this.created_by = created_by;
        this.assigned_to = assigned_to;
        this.created_at = created_at;
    }

    public Missions(String titre, String description, String specialite_requise, double budget, Timestamp date_debut, int duree_jours, String statut, int created_by, Integer assigned_to, Timestamp created_at) {
        this.titre = titre;
        this.description = description;
        this.specialite_requise = specialite_requise;
        this.budget = budget;
        this.date_debut = date_debut;
        this.duree_jours = duree_jours;
        this.statut = statut;
        this.created_by = created_by;
        this.assigned_to = assigned_to;
        this.created_at = created_at;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSpecialite_requise() { return specialite_requise; }
    public void setSpecialite_requise(String specialite_requise) { this.specialite_requise = specialite_requise; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public Timestamp getDate_debut() { return date_debut; }
    public void setDate_debut(Timestamp date_debut) { this.date_debut = date_debut; }
    public int getDuree_jours() { return duree_jours; }
    public void setDuree_jours(int duree_jours) { this.duree_jours = duree_jours; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public int getCreated_by() { return created_by; }
    public void setCreated_by(int created_by) { this.created_by = created_by; }
    public Integer getAssigned_to() { return assigned_to; }
    public void setAssigned_to(Integer assigned_to) { this.assigned_to = assigned_to; }
    public Timestamp getCreated_at() { return created_at; }
    public void setCreated_at(Timestamp created_at) { this.created_at = created_at; }

    @Override
    public String toString() {
        return "Mission{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", specialite_requise='" + specialite_requise + '\'' +
                ", budget=" + budget +
                ", statut='" + statut + '\'' +
                '}';
    }
}
