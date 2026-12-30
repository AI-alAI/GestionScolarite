package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dao.EtudiantDao;
import exception.PersistanceException;
import modele.Etudiant;
import service.DatabaseConnection;

/**
 * Implémentation JDBC de EtudiantDao.
 */
public class EtudiantDaoImpl implements EtudiantDao {

    @Override
    public void ajouter(Etudiant e) throws PersistanceException {
        String sql = "INSERT INTO etudiant(id, nom, prenom, email, filiere, niveau) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getId());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setString(4, e.getEmail());
            ps.setString(5, e.getFiliere());
            ps.setString(6, e.getNiveau());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de l'ajout de l'étudiant", ex);
        }
    }

    @Override
    public void modifier(Etudiant e) throws PersistanceException {
        String sql = "UPDATE etudiant SET nom=?, prenom=?, email=?, filiere=?, niveau=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getFiliere());
            ps.setString(5, e.getNiveau());
            ps.setString(6, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la modification de l'étudiant", ex);
        }
    }

    @Override
    public void supprimer(String id) throws PersistanceException {
        String sql = "DELETE FROM etudiant WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la suppression de l'étudiant", ex);
        }
    }

    @Override
    public Etudiant trouverParId(String id) throws PersistanceException {
        String sql = "SELECT * FROM etudiant WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Etudiant(
                            rs.getString("id"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("email"),
                            rs.getString("filiere"),
                            rs.getString("niveau")
                    );
                }
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la recherche de l'étudiant", ex);
        }
        return null;
    }

    @Override
    public List<Etudiant> listerTous() throws PersistanceException {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM etudiant";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Etudiant(
                        rs.getString("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("filiere"),
                        rs.getString("niveau")
                ));
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors du chargement des étudiants", ex);
        }
        return liste;
    }
}