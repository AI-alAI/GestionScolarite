package modele;

import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Personne {

    private static final long serialVersionUID = 1L;

    private String filiere;
    private String niveau;
    private List<Note> notes;

    public Etudiant() {
        super();
        this.notes = new ArrayList<>();
    }

    public Etudiant(String id, String nom, String prenom, String email,
                    String filiere, String niveau) {
        super(id, nom, prenom, email);
        this.filiere = filiere;
        this.niveau = niveau;
        this.notes = new ArrayList<>();
    }

    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public List<Note> getNotes() { return notes; }
    public void setNotes(List<Note> notes) {
        this.notes = (notes != null) ? notes : new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Etudiant";
    }

    // --- Méthodes métier simples liées à l'étudiant ---
    public Note ajouterNote(Matiere matiere, double valeur) {
        Note note = new Note(matiere, valeur);
        notes.add(note);
        return note;
    }

    public void supprimerNote(Note note) {
        notes.remove(note);
    }

    public double calculerMoyenne() {
        double total = 0.0;
        double totalCoef = 0.0;
        for (Note n : notes) {
            double coef = (n.getMatiere() != null) ? n.getMatiere().getCoefficient() : 1.0;
            total += n.getValeur() * coef;
            totalCoef += coef;
        }
        return totalCoef == 0.0 ? 0.0 : total / totalCoef;
    }

    @Override
    public String toString() {
        return "Etudiant [" + id + "] : " + getNomComplet();
    }
}