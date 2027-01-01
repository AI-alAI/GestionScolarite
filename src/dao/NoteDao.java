package dao;

import java.util.List;
import exception.PersistanceException;
import modele.Note;

public interface NoteDao {

    void ajouter(Note n, String idEtudiant) throws PersistanceException;

    void modifier(double nouvelleValeur, String idEtudiant, String codeMatiere) throws PersistanceException;

    void supprimer(String idEtudiant, String codeMatiere) throws PersistanceException;

    List<Note> listerParEtudiant(String idEtudiant) throws PersistanceException;

    List<Note> listerToutes() throws PersistanceException;

    void viderToutes() throws PersistanceException;
}