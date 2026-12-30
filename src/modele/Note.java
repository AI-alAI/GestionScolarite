package modele;

import java.io.Serializable;

public class Note implements Serializable {

    private static final long serialVersionUID = 1L;

    private double valeur;
    private Matiere matiere;

    public Note() {
    }

    public Note(Matiere matiere, double valeur) {
        this.matiere = matiere;
        this.valeur = valeur;
    }

    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }

    public Matiere getMatiere() { return matiere; }
    public void setMatiere(Matiere matiere) { this.matiere = matiere; }

    @Override
    public String toString() {
        String mat = (matiere != null) ? matiere.getIntitule() : "Matière inconnue";
        return mat + " : " + valeur + "/20";
    }
}