package modele;

import java.io.Serializable;

public class Matiere implements Serializable {

    private static final long serialVersionUID = 1L;

    private String code;
    private String intitule;
    private double coefficient;
    private Enseignant enseignant;

    public Matiere() {
    }

    public Matiere(String code, String intitule, double coefficient) {
        this.code = code;
        this.intitule = intitule;
        this.coefficient = coefficient;
    }

    public Matiere(String code, String intitule, double coefficient, Enseignant enseignant) {
        this.code = code;
        this.intitule = intitule;
        this.coefficient = coefficient;
        this.enseignant = enseignant;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getIntitule() { return intitule; }
    public void setIntitule(String intitule) { this.intitule = intitule; }

    public double getCoefficient() { return coefficient; }
    public void setCoefficient(double coefficient) { this.coefficient = coefficient; }

    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }

    @Override
    public String toString() {
        return code + " - " + intitule;
    }
}