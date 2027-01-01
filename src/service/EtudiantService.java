package service;

import java.util.ArrayList;
import java.util.List;

import dao.EtudiantDao;
import daoimpl.EtudiantDaoImpl;
import exception.DonneeInvalideException;
import exception.DoublonException;
import exception.PersistanceException;
import exception.ScolariteException;
import modele.Etudiant;

public class EtudiantService {

    private final EtudiantDao etudiantDao = new EtudiantDaoImpl();
    private List<Etudiant> etudiants = new ArrayList<>();

    public void charger() throws PersistanceException {
        etudiants.clear();
        etudiants.addAll(etudiantDao.listerTous());
    }

    public List<Etudiant> getEtudiants() {
        return etudiants;
    }

    private void verifierNonVide(String valeur, String nomChamp) throws DonneeInvalideException {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new DonneeInvalideException("Le champ '" + nomChamp + "' est obligatoire.");
        }
    }

    public void ajouterEtudiant(Etudiant e) throws ScolariteException {
        if (e == null) throw new DonneeInvalideException("Étudiant nul.");
        verifierNonVide(e.getId(), "ID");
        verifierNonVide(e.getNom(), "Nom");
        verifierNonVide(e.getPrenom(), "Prénom");
        verifierNonVide(e.getFiliere(), "Filière");

        for (Etudiant existant : etudiants) {
            if (existant.getId().equalsIgnoreCase(e.getId())) {
                throw new DoublonException("Un étudiant avec l'ID " + e.getId() + " existe déjà.");
            }
        }

        etudiantDao.ajouter(e);
        etudiants.add(e);
    }

    public void modifierEtudiant(Etudiant original, Etudiant d) throws ScolariteException {
        if (original == null || d == null)
            throw new DonneeInvalideException("Données de modification invalides.");
        verifierNonVide(d.getNom(), "Nom");
        verifierNonVide(d.getPrenom(), "Prénom");
        verifierNonVide(d.getFiliere(), "Filière");

        if (!etudiants.contains(original))
            throw new DonneeInvalideException("Étudiant introuvable pour la modification.");

        original.setNom(d.getNom());
        original.setPrenom(d.getPrenom());
        original.setEmail(d.getEmail());
        original.setFiliere(d.getFiliere());
        original.setNiveau(d.getNiveau());

        etudiantDao.modifier(original);
    }

    public void supprimerEtudiant(Etudiant e) throws ScolariteException {
        if (e == null || !etudiants.contains(e))
            throw new DonneeInvalideException("Impossible de supprimer : étudiant introuvable.");

        etudiantDao.supprimer(e.getId());
        etudiants.remove(e);
    }

    public List<Etudiant> rechercherEtudiants(String motCle) {
        List<Etudiant> resultat = new ArrayList<>();
        if (motCle == null || motCle.trim().isEmpty()) {
            resultat.addAll(etudiants);
            return resultat;
        }
        String mc = motCle.toLowerCase();
        for (Etudiant e : etudiants) {
            if (e.getId().toLowerCase().contains(mc)
                    || e.getNom().toLowerCase().contains(mc)
                    || e.getPrenom().toLowerCase().contains(mc)
                    || (e.getFiliere() != null && e.getFiliere().toLowerCase().contains(mc))
                    || (e.getNiveau() != null && e.getNiveau().toLowerCase().contains(mc))) {
                resultat.add(e);
            }
        }
        return resultat;
    }

    public List<Etudiant> filtrerEtudiantsParFiliere(String filiere) {
        List<Etudiant> resultat = new ArrayList<>();
        if (filiere == null || filiere.trim().isEmpty()) {
            resultat.addAll(etudiants);
            return resultat;
        }
        for (Etudiant e : etudiants) {
            if (e.getFiliere() != null && e.getFiliere().equalsIgnoreCase(filiere.trim())) {
                resultat.add(e);
            }
        }
        return resultat;
    }
}