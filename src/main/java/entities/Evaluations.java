package entities;

import java.sql.Timestamp;

public class Evaluations {
    private int id;
    private int freelance_id;
    private int mission_id;
    private int note;
    private String commentaire;
    private Timestamp created_at;

    public Evaluations() {}

    public Evaluations(int id, int freelance_id, int mission_id, int note, String commentaire, Timestamp created_at) {
        this.id = id;
        this.freelance_id = freelance_id;
        this.mission_id = mission_id;
        this.note = note;
        this.commentaire = commentaire;
        this.created_at = created_at;
    }

    public Evaluations(int freelance_id, int mission_id, int note, String commentaire, Timestamp created_at) {
        this.freelance_id = freelance_id;
        this.mission_id = mission_id;
        this.note = note;
        this.commentaire = commentaire;
        this.created_at = created_at;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getFreelance_id() { return freelance_id; }
    public void setFreelance_id(int freelance_id) { this.freelance_id = freelance_id; }
    public int getMission_id() { return mission_id; }
    public void setMission_id(int mission_id) { this.mission_id = mission_id; }
    public int getNote() { return note; }
    public void setNote(int note) { this.note = note; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
    public Timestamp getCreated_at() { return created_at; }
    public void setCreated_at(Timestamp created_at) { this.created_at = created_at; }

    @Override
    public String toString() {
        return "Evaluation{" +
                "id=" + id +
                ", freelance_id=" + freelance_id +
                ", note=" + note +
                ", commentaire='" + commentaire + '\'' +
                '}';
    }
}
