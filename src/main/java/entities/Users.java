package entities;

import java.sql.Timestamp;

public class Users {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String mdp;
    private String role;
    private int telephone;
    private String photo;
    private Timestamp date_creation;

    // Constructeur par défaut
    public Users() {}

    // Constructeur avec TOUS les attributs
    public Users(int id, String nom, String prenom, String email, String mdp, String role, int telephone, String photo, Timestamp date_creation) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdp = mdp;
        this.role = role;
        this.telephone = telephone;
        this.photo = photo;
        this.date_creation = date_creation;
    }

    // Constructeur SANS l'id (pour les insertions)
    public Users(String nom, String prenom, String email, String mdp, String role, int telephone, String photo, Timestamp date_creation) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.mdp = mdp;
        this.role = role;
        this.telephone = telephone;
        this.photo = photo;
        this.date_creation = date_creation;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMdp() { return mdp; }
    public void setMdp(String mdp) { this.mdp = mdp; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public int getTelephone() { return telephone; }
    public void setTelephone(int telephone) { this.telephone = telephone; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
    public Timestamp getDate_creation() { return date_creation; }
    public void setDate_creation(Timestamp date_creation) { this.date_creation = date_creation; }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
