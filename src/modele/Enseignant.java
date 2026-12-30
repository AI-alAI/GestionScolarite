package modele;

public class Enseignant extends Personne {

    private static final long serialVersionUID = 1L;

    private String specialite;

    public Enseignant() {
        super();
    }

    public Enseignant(String id, String nom, String prenom, String email, String specialite) {
        super(id, nom, prenom, email);
        this.specialite = specialite;
    }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    @Override
    public String getRole() {
        return "Enseignant";
    }

    @Override
    public String toString() {
        return "Enseignant [" + id + "] : " + getNomComplet() + " - " + specialite;
    }
}