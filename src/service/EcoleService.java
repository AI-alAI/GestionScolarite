package service;

import java.util.ArrayList;
import java.util.List;

import dao.EnseignantDao;
import dao.EtudiantDao;
import dao.MatiereDao;
import dao.NoteDao;

import daoimpl.EnseignantDaoImpl;
import daoimpl.EtudiantDaoImpl;
import daoimpl.MatiereDaoImpl;
import daoimpl.NoteDaoImpl;

import exception.DonneeInvalideException;
import exception.DoublonException;
import exception.PersistanceException;
import exception.ScolariteException;

import modele.Enseignant;
import modele.Etudiant;
import modele.Matiere;
import modele.Note;


public class EcoleService {

    private final EtudiantDao etudiantDao = new EtudiantDaoImpl();
    private final EnseignantDao enseignantDao = new EnseignantDaoImpl();
    private final MatiereDao matiereDao = new MatiereDaoImpl();
    private final NoteDao noteDao = new NoteDaoImpl();

    private List<Etudiant> etudiants;
    private List<Enseignant> enseignants;
    private List<Matiere> matieres;

    public EcoleService() {
        this.etudiants = new ArrayList<>();
        this.enseignants = new ArrayList<>();
        this.matieres = new ArrayList<>();
    }

    
    public void charger() throws PersistanceException {
        etudiants.clear();
        enseignants.clear();
        matieres.clear();

        enseignants.addAll(enseignantDao.listerTous());

        matieres.addAll(matiereDao.listerTous());

        
        etudiants.addAll(etudiantDao.listerTous());

        
        for (Etudiant e : etudiants) {
            List<Note> notesEtudiant = noteDao.listerParEtudiant(e.getId());
            e.setNotes(notesEtudiant);
        }
    }

    public void sauvegarder() throws PersistanceException {
        }
    private Etudiant trouverEtudiant(String id) {
        for (Etudiant e : etudiants) {
            if (e.getId().equals(id)) return e;
        }
        return null;
    }

    private Matiere trouverMatiere(String code) {
        for (Matiere m : matieres) {
            if (m.getCode().equals(code)) return m;
        }
        return null;
    }

    private void verifierNonVide(String valeur, String nomChamp) throws DonneeInvalideException {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new DonneeInvalideException("Le champ '" + nomChamp + "' est obligatoire.");
        }
    }

    private void verifierNote(double valeur) throws DonneeInvalideException {
        if (valeur < 0 || valeur > 20) {
            throw new DonneeInvalideException("La note doit être entre 0 et 20.");
        }
    }

    

    public List<Etudiant> getEtudiants() {
        return etudiants;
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
        if (original == null || d == null) {
            throw new DonneeInvalideException("Données de modification invalides.");
        }
        verifierNonVide(d.getNom(), "Nom");
        verifierNonVide(d.getPrenom(), "Prénom");
        verifierNonVide(d.getFiliere(), "Filière");

        if (!etudiants.contains(original)) {
            throw new DonneeInvalideException("Étudiant introuvable pour la modification.");
        }

        original.setNom(d.getNom());
        original.setPrenom(d.getPrenom());
        original.setEmail(d.getEmail());
        original.setFiliere(d.getFiliere());
        original.setNiveau(d.getNiveau());

        etudiantDao.modifier(original);
    }

    public void supprimerEtudiant(Etudiant e) throws ScolariteException {
        if (e == null || !etudiants.contains(e)) {
            throw new DonneeInvalideException("Impossible de supprimer : étudiant introuvable.");
        }

        etudiantDao.supprimer(e.getId());
        etudiants.remove(e);
    }


    public List<Enseignant> getEnseignants() {
        return enseignants;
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
        if (original == null || d == null) {
            throw new DonneeInvalideException("Données de modification invalides.");
        }
        verifierNonVide(d.getNom(), "Nom");
        verifierNonVide(d.getSpecialite(), "Spécialité");

        if (!enseignants.contains(original)) {
            throw new DonneeInvalideException("Enseignant introuvable pour la modification.");
        }

        original.setNom(d.getNom());
        original.setPrenom(d.getPrenom());
        original.setEmail(d.getEmail());
        original.setSpecialite(d.getSpecialite());

        enseignantDao.modifier(original);
    }

    public void supprimerEnseignant(Enseignant e) throws ScolariteException {
        if (e == null || !enseignants.contains(e)) {
            throw new DonneeInvalideException("Impossible de supprimer : enseignant introuvable.");
        }

        enseignantDao.supprimer(e.getId());
        enseignants.remove(e);
    }

    // ==================== MATIERES ====================

    public List<Matiere> getMatieres() {
        return matieres;
    }

    public void ajouterMatiere(Matiere m) throws ScolariteException {
        if (m == null) throw new DonneeInvalideException("Matière nulle.");
        verifierNonVide(m.getCode(), "Code");
        verifierNonVide(m.getIntitule(), "Intitulé");
        if (m.getCoefficient() <= 0) {
            throw new DonneeInvalideException("Le coefficient doit être positif.");
        }

        for (Matiere existante : matieres) {
            if (existante.getCode().equalsIgnoreCase(m.getCode())) {
                throw new DoublonException("Une matière avec le code " + m.getCode() + " existe déjà.");
            }
        }

        matiereDao.ajouter(m);
        matieres.add(m);
    }

    public void modifierMatiere(Matiere original, Matiere d) throws ScolariteException {
        if (original == null || d == null) {
            throw new DonneeInvalideException("Données de modification invalides.");
        }
        verifierNonVide(d.getIntitule(), "Intitulé");
        if (d.getCoefficient() <= 0) {
            throw new DonneeInvalideException("Le coefficient doit être positif.");
        }

        if (!matieres.contains(original)) {
            throw new DonneeInvalideException("Matière introuvable pour la modification.");
        }

        original.setIntitule(d.getIntitule());
        original.setCoefficient(d.getCoefficient());
        original.setEnseignant(d.getEnseignant());

        matiereDao.modifier(original);
    }

    public void supprimerMatiere(Matiere m) throws ScolariteException {
        if (m == null || !matieres.contains(m)) {
            throw new DonneeInvalideException("Impossible de supprimer : matière introuvable.");
        }

        matiereDao.supprimer(m.getCode());
        matieres.remove(m);
    }

   

    public Note ajouterNote(Etudiant e, Matiere m, double valeur) throws ScolariteException {
        if (e == null || m == null) {
            throw new DonneeInvalideException("Étudiant ou matière manquant.");
        }
        verifierNote(valeur);

        Note note = e.ajouterNote(m, valeur);
        noteDao.ajouter(note, e.getId());
        return note;
    }

    /**
     * Pour la modification / suppression d'une note depuis NotePanel.
     * (NotePanel appelle service.sauvegarder() après modification/suppression d'une note en mémoire)
     * On synchronise alors toutes les notes via le DAO.
     */
    public void synchroniserNotes() throws PersistanceException {
        noteDao.viderToutes();
        for (Etudiant e : etudiants) {
            for (Note n : e.getNotes()) {
                noteDao.ajouter(n, e.getId());
            }
        }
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