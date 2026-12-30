package modele;

import java.io.Serializable;

public abstract class Personne implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String id;
    protected String nom;
    protected String prenom;
    protected String email;

    public Personne() {
    }

    public Personne(String id, String nom, String prenom, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return getNomComplet() + " [" + id + "]";
    }
}