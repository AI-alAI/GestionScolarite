package service;

import java.util.ArrayList;
import java.util.List;

import dao.MatiereDao;
import daoimpl.MatiereDaoImpl;
import exception.DonneeInvalideException;
import exception.DoublonException;
import exception.PersistanceException;
import exception.ScolariteException;
import modele.Matiere;

public class MatiereService {

    private final MatiereDao matiereDao = new MatiereDaoImpl();
    private List<Matiere> matieres = new ArrayList<>();

    public void charger() throws PersistanceException {
        matieres.clear();
        matieres.addAll(matiereDao.listerTous());
    }

    public List<Matiere> getMatieres() {
        return matieres;
    }

    private void verifierNonVide(String valeur, String nomChamp) throws DonneeInvalideException {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new DonneeInvalideException("Le champ '" + nomChamp + "' est obligatoire.");
        }
    }

    public void ajouterMatiere(Matiere m) throws ScolariteException {
        if (m == null) throw new DonneeInvalideException("Matière nulle.");
        verifierNonVide(m.getCode(), "Code");
        verifierNonVide(m.getIntitule(), "Intitulé");
        if (m.getCoefficient() <= 0)
            throw new DonneeInvalideException("Le coefficient doit être positif.");

        for (Matiere existante : matieres) {
            if (existante.getCode().equalsIgnoreCase(m.getCode()))
                throw new DoublonException("Une matière avec le code " + m.getCode() + " existe déjà.");
        }

        matiereDao.ajouter(m);
        matieres.add(m);
    }

    public void modifierMatiere(Matiere original, Matiere d) throws ScolariteException {
        if (original == null || d == null)
            throw new DonneeInvalideException("Données de modification invalides.");
        verifierNonVide(d.getIntitule(), "Intitulé");
        if (d.getCoefficient() <= 0)
            throw new DonneeInvalideException("Le coefficient doit être positif.");

        if (!matieres.contains(original))
            throw new DonneeInvalideException("Matière introuvable pour la modification.");

        original.setIntitule(d.getIntitule());
        original.setCoefficient(d.getCoefficient());
        original.setEnseignant(d.getEnseignant());

        matiereDao.modifier(original);
    }

    public void supprimerMatiere(Matiere m) throws ScolariteException {
        if (m == null || !matieres.contains(m))
            throw new DonneeInvalideException("Impossible de supprimer : matière introuvable.");

        matiereDao.supprimer(m.getCode());
        matieres.remove(m);
    }

    public List<Matiere> rechercherMatieres(String motCle) {
        List<Matiere> resultat = new ArrayList<>();
        if (motCle == null || motCle.trim().isEmpty()) {
            resultat.addAll(matieres);
            return resultat;
        }
        String mc = motCle.toLowerCase();
        for (Matiere m : matieres) {
            if (m.getCode().toLowerCase().contains(mc)
                    || m.getIntitule().toLowerCase().contains(mc)) {
                resultat.add(m);
            }
        }
        return resultat;
    }
}