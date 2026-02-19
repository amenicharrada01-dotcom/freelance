package entities;

import java.sql.Timestamp;

public class Candidatures {

    private int id;
    private int mission_id;
    private int freelance_id;
    private String message;
    private String statut;
    private Timestamp created_at;

    public Candidatures() {}

    public Candidatures(int id, int mission_id, int freelance_id, String message, String statut, Timestamp created_at) {
        this.id = id;
        this.mission_id = mission_id;
        this.freelance_id = freelance_id;
        this.message = message;
        this.statut = statut;
        this.created_at = created_at;
    }

    public Candidatures(int mission_id, int freelance_id, String message, String statut, Timestamp created_at) {
        this.mission_id = mission_id;
        this.freelance_id = freelance_id;
        this.message = message;
        this.statut = statut;
        this.created_at = created_at;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getMission_id() { return mission_id; }
    public void setMission_id(int mission_id) { this.mission_id = mission_id; }
    public int getFreelance_id() { return freelance_id; }
    public void setFreelance_id(int freelance_id) { this.freelance_id = freelance_id; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public Timestamp getCreated_at() { return created_at; }
    public void setCreated_at(Timestamp created_at) { this.created_at = created_at; }

    @Override
    public String toString() {
        return "Candidature{" +
                "id=" + id +
                ", mission_id=" + mission_id +
                ", freelance_id=" + freelance_id +
                ", statut='" + statut + '\'' +
                '}';
    }
}
