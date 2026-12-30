package dao;

import java.util.List;
import exception.PersistanceException;
import modele.Etudiant;

/**
 * Interface DAO pour la gestion des étudiants en base de données.
 */
public interface EtudiantDao {

    void ajouter(Etudiant e) throws PersistanceException;

    void modifier(Etudiant e) throws PersistanceException;

    void supprimer(String id) throws PersistanceException;

    Etudiant trouverParId(String id) throws PersistanceException;

    List<Etudiant> listerTous() throws PersistanceException;
}