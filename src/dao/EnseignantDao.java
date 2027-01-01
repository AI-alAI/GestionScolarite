package dao;

import java.util.List;
import exception.PersistanceException;
import modele.Enseignant;


public interface EnseignantDao {

    void ajouter(Enseignant e) throws PersistanceException;

    void modifier(Enseignant e) throws PersistanceException;

    void supprimer(String id) throws PersistanceException;

    Enseignant trouverParId(String id) throws PersistanceException;

    List<Enseignant> listerTous() throws PersistanceException;
}