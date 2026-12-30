package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dao.EnseignantDao;
import exception.PersistanceException;
import modele.Enseignant;
import service.DatabaseConnection;


public class EnseignantDaoImpl implements EnseignantDao {

    @Override
    public void ajouter(Enseignant e) throws PersistanceException {
        String sql = "INSERT INTO enseignant(id, nom, prenom, email, specialite) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getId());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setString(4, e.getEmail());
            ps.setString(5, e.getSpecialite());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de l'ajout de l'enseignant", ex);
        }
    }

    @Override
    public void modifier(Enseignant e) throws PersistanceException {
        String sql = "UPDATE enseignant SET nom=?, prenom=?, email=?, specialite=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getSpecialite());
            ps.setString(5, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la modification de l'enseignant", ex);
        }
    }

    @Override
    public void supprimer(String id) throws PersistanceException {
        String sql = "DELETE FROM enseignant WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la suppression de l'enseignant", ex);
        }
    }

    @Override
    public Enseignant trouverParId(String id) throws PersistanceException {
        String sql = "SELECT * FROM enseignant WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Enseignant(
                            rs.getString("id"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("email"),
                            rs.getString("specialite")
                    );
                }
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la recherche de l'enseignant", ex);
        }
        return null;
    }

    @Override
    public List<Enseignant> listerTous() throws PersistanceException {
        List<Enseignant> liste = new ArrayList<>();
        String sql = "SELECT * FROM enseignant";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Enseignant(
                        rs.getString("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("specialite")
                ));
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors du chargement des enseignants", ex);
        }
        return liste;
    }
}