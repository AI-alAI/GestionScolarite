package service;

import java.util.List;

import dao.NoteDao;
import daoimpl.NoteDaoImpl;
import exception.DonneeInvalideException;
import exception.PersistanceException;
import exception.ScolariteException;
import modele.Etudiant;
import modele.Matiere;
import modele.Note;

public class NoteService {

    private final NoteDao noteDao = new NoteDaoImpl();
    private final EtudiantService etudiantService;

    public NoteService(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    private void verifierNote(double valeur) throws DonneeInvalideException {
        if (valeur < 0 || valeur > 20)
            throw new DonneeInvalideException("La note doit être entre 0 et 20.");
    }

    public void chargerNotes() throws PersistanceException {
        List<Etudiant> etudiants = etudiantService.getEtudiants();
        for (Etudiant e : etudiants) {
            e.setNotes(noteDao.listerParEtudiant(e.getId()));
        }
    }

    public Note ajouterNote(Etudiant e, Matiere m, double valeur) throws ScolariteException {
        if (e == null || m == null)
            throw new DonneeInvalideException("Étudiant ou matière manquant.");
        verifierNote(valeur);

        Note note = e.ajouterNote(m, valeur);
        noteDao.ajouter(note, e.getId());
        return note;
    }

    public void synchroniserNotes() throws PersistanceException {
        noteDao.viderToutes();
        for (Etudiant e : etudiantService.getEtudiants()) {
            for (Note n : e.getNotes()) {
                noteDao.ajouter(n, e.getId());
            }
        }
    }
}