package dao;

import java.util.List;
import exception.PersistanceException;
import modele.Enseignant;

/**
 * Interface DAO pour la gestion des enseignants en base de données.
 */
public interface EnseignantDao {

    void ajouter(Enseignant e) throws PersistanceException;

    void modifier(Enseignant e) throws PersistanceException;

    void supprimer(String id) throws PersistanceException;

    Enseignant trouverParId(String id) throws PersistanceException;

    List<Enseignant> listerTous() throws PersistanceException;
}