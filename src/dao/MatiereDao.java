package dao;

import java.util.List;
import exception.PersistanceException;
import modele.Matiere;

public interface MatiereDao {

    void ajouter(Matiere m) throws PersistanceException;

    void modifier(Matiere m) throws PersistanceException;

    void supprimer(String code) throws PersistanceException;

    Matiere trouverParCode(String code) throws PersistanceException;

    List<Matiere> listerTous() throws PersistanceException;
}