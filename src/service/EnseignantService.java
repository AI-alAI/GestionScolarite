package service;

import java.util.ArrayList;
import java.util.List;

import dao.EnseignantDao;
import daoimpl.EnseignantDaoImpl;
import exception.DonneeInvalideException;
import exception.DoublonException;
import exception.PersistanceException;
import exception.ScolariteException;
import modele.Enseignant;

public class EnseignantService {

    private final EnseignantDao enseignantDao = new EnseignantDaoImpl();
    private List<Enseignant> enseignants = new ArrayList<>();

    public void charger() throws PersistanceException {
        enseignants.clear();
        enseignants.addAll(enseignantDao.listerTous());
    }

    public List<Enseignant> getEnseignants() {
        return enseignants;
    }

    private void verifierNonVide(String valeur, String nomChamp) throws DonneeInvalideException {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new DonneeInvalideException("Le champ '" + nomChamp + "' est obligatoire.");
        }
    }

    public void ajouterEnseignant(Enseignant e) throws ScolariteException {
        if (e == null) throw new DonneeInvalideException("Enseignant nul.");
        verifierNonVide(e.getId(), "ID");
        verifierNonVide(e.getNom(), "Nom");
        verifierNonVide(e.getSpecialite(), "Spécialité");

        for (Enseignant existant : enseignants) {
            if (existant.getId().equalsIgnoreCase(e.getId())) {
                throw new DoublonException("Un enseignant avec l'ID " + e.getId() + " existe déjà.");
            }
        }

        enseignantDao.ajouter(e);
        enseignants.add(e);
    }

    public void modifierEnseignant(Enseignant original, Enseignant d) throws ScolariteException {
        if (original == null || d == null)
            throw new DonneeInvalideException("Données de modification invalides.");
        verifierNonVide(d.getNom(), "Nom");
        verifierNonVide(d.getSpecialite(), "Spécialité");

        if (!enseignants.contains(original))
            throw new DonneeInvalideException("Enseignant introuvable pour la modification.");

        original.setNom(d.getNom());
        original.setPrenom(d.getPrenom());
        original.setEmail(d.getEmail());
        original.setSpecialite(d.getSpecialite());

        enseignantDao.modifier(original);
    }

    public void supprimerEnseignant(Enseignant e) throws ScolariteException {
        if (e == null || !enseignants.contains(e))
            throw new DonneeInvalideException("Impossible de supprimer : enseignant introuvable.");

        enseignantDao.supprimer(e.getId());
        enseignants.remove(e);
    }

    public List<Enseignant> rechercherEnseignants(String motCle) {
        List<Enseignant> resultat = new ArrayList<>();
        if (motCle == null || motCle.trim().isEmpty()) {
            resultat.addAll(enseignants);
            return resultat;
        }
        String mc = motCle.toLowerCase();
        for (Enseignant e : enseignants) {
            if (e.getId().toLowerCase().contains(mc)
                    || e.getNom().toLowerCase().contains(mc)
                    || e.getPrenom().toLowerCase().contains(mc)
                    || (e.getSpecialite() != null && e.getSpecialite().toLowerCase().contains(mc))) {
                resultat.add(e);
            }
        }
        return resultat;
    }
}