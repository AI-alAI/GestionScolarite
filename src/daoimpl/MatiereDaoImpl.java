package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import dao.MatiereDao;
import exception.PersistanceException;
import modele.Enseignant;
import modele.Matiere;
import service.DatabaseConnection;

/**
 * Implémentation JDBC de MatiereDao.
 */
public class MatiereDaoImpl implements MatiereDao {

    @Override
    public void ajouter(Matiere m) throws PersistanceException {
        String sql = "INSERT INTO matiere(code, intitule, coefficient, id_enseignant) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getCode());
            ps.setString(2, m.getIntitule());
            ps.setDouble(3, m.getCoefficient());
            if (m.getEnseignant() != null) {
                ps.setString(4, m.getEnseignant().getId());
            } else {
                ps.setNull(4, Types.VARCHAR);
            }
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de l'ajout de la matière", ex);
        }
    }

    @Override
    public void modifier(Matiere m) throws PersistanceException {
        String sql = "UPDATE matiere SET intitule=?, coefficient=?, id_enseignant=? WHERE code=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getIntitule());
            ps.setDouble(2, m.getCoefficient());
            if (m.getEnseignant() != null) {
                ps.setString(3, m.getEnseignant().getId());
            } else {
                ps.setNull(3, Types.VARCHAR);
            }
            ps.setString(4, m.getCode());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la modification de la matière", ex);
        }
    }

    @Override
    public void supprimer(String code) throws PersistanceException {
        String sql = "DELETE FROM matiere WHERE code=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la suppression de la matière", ex);
        }
    }

    @Override
    public Matiere trouverParCode(String code) throws PersistanceException {
        String sql = "SELECT m.*, e.nom AS e_nom, e.prenom AS e_prenom, e.email AS e_email, e.specialite AS e_spec "
                + "FROM matiere m LEFT JOIN enseignant e ON m.id_enseignant = e.id WHERE m.code=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Matiere m = new Matiere(
                            rs.getString("code"),
                            rs.getString("intitule"),
                            rs.getDouble("coefficient")
                    );
                    String ensId = rs.getString("id_enseignant");
                    if (ensId != null) {
                        Enseignant ens = new Enseignant(
                                ensId,
                                rs.getString("e_nom"),
                                rs.getString("e_prenom"),
                                rs.getString("e_email"),
                                rs.getString("e_spec")
                        );
                        m.setEnseignant(ens);
                    }
                    return m;
                }
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la recherche de la matière", ex);
        }
        return null;
    }

    @Override
    public List<Matiere> listerTous() throws PersistanceException {
        List<Matiere> liste = new ArrayList<>();
        String sql = "SELECT m.*, e.nom AS e_nom, e.prenom AS e_prenom, e.email AS e_email, e.specialite AS e_spec "
                + "FROM matiere m LEFT JOIN enseignant e ON m.id_enseignant = e.id";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Matiere m = new Matiere(
                        rs.getString("code"),
                        rs.getString("intitule"),
                        rs.getDouble("coefficient")
                );
                String ensId = rs.getString("id_enseignant");
                if (ensId != null) {
                    Enseignant ens = new Enseignant(
                            ensId,
                            rs.getString("e_nom"),
                            rs.getString("e_prenom"),
                            rs.getString("e_email"),
                            rs.getString("e_spec")
                    );
                    m.setEnseignant(ens);
                }
                liste.add(m);
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors du chargement des matières", ex);
        }
        return liste;
    }
}