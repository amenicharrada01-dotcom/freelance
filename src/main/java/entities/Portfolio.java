package entities;

import java.sql.Timestamp;

public class Portfolio {
    private int id;
    private int freelance_id;
    private String titre;
    private String description;
    private String url_demo;
    private Timestamp created_at;

    public Portfolio() {}

    public Portfolio(int id, int freelance_id, String titre, String description, String url_demo, Timestamp created_at) {
        this.id = id;
        this.freelance_id = freelance_id;
        this.titre = titre;
        this.description = description;
        this.url_demo = url_demo;
        this.created_at = created_at;
    }

    public Portfolio(int freelance_id, String titre, String description, String url_demo, Timestamp created_at) {
        this.freelance_id = freelance_id;
        this.titre = titre;
        this.description = description;
        this.url_demo = url_demo;
        this.created_at = created_at;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getFreelance_id() { return freelance_id; }
    public void setFreelance_id(int freelance_id) { this.freelance_id = freelance_id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getUrl_demo() { return url_demo; }
    public void setUrl_demo(String url_demo) { this.url_demo = url_demo; }
    public Timestamp getCreated_at() { return created_at; }
    public void setCreated_at(Timestamp created_at) { this.created_at = created_at; }

    @Override
    public String toString() {
        return "Portfolio{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", url_demo='" + url_demo + '\'' +
                '}';
    }
}
