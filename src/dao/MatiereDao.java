package dao;

import java.util.List;
import exception.PersistanceException;
import modele.Matiere;

/**
 * Interface DAO pour la gestion des matières en base de données.
 */
public interface MatiereDao {

    void ajouter(Matiere m) throws PersistanceException;

    void modifier(Matiere m) throws PersistanceException;

    void supprimer(String code) throws PersistanceException;

    Matiere trouverParCode(String code) throws PersistanceException;

    List<Matiere> listerTous() throws PersistanceException;
}