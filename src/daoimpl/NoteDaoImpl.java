package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dao.NoteDao;
import exception.PersistanceException;
import modele.Matiere;
import modele.Note;
import service.DatabaseConnection;

/**
 * Implémentation JDBC de NoteDao.
 */
public class NoteDaoImpl implements NoteDao {

    @Override
    public void ajouter(Note n, String idEtudiant) throws PersistanceException {
        String sql = "INSERT INTO note(id_etudiant, id_matiere, valeur) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idEtudiant);
            ps.setString(2, n.getMatiere().getCode());
            ps.setDouble(3, n.getValeur());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de l'ajout de la note", ex);
        }
    }

    @Override
    public void modifier(double nouvelleValeur, String idEtudiant, String codeMatiere) throws PersistanceException {
        String sql = "UPDATE note SET valeur=? WHERE id_etudiant=? AND id_matiere=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nouvelleValeur);
            ps.setString(2, idEtudiant);
            ps.setString(3, codeMatiere);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la modification de la note", ex);
        }
    }

    @Override
    public void supprimer(String idEtudiant, String codeMatiere) throws PersistanceException {
        String sql = "DELETE FROM note WHERE id_etudiant=? AND id_matiere=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idEtudiant);
            ps.setString(2, codeMatiere);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors de la suppression de la note", ex);
        }
    }

    @Override
    public List<Note> listerParEtudiant(String idEtudiant) throws PersistanceException {
        List<Note> liste = new ArrayList<>();
        String sql = "SELECT n.valeur, m.code, m.intitule, m.coefficient "
                + "FROM note n JOIN matiere m ON n.id_matiere = m.code "
                + "WHERE n.id_etudiant=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idEtudiant);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Matiere mat = new Matiere(
                            rs.getString("code"),
                            rs.getString("intitule"),
                            rs.getDouble("coefficient")
                    );
                    liste.add(new Note(mat, rs.getDouble("valeur")));
                }
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors du chargement des notes de l'étudiant", ex);
        }
        return liste;
    }

    @Override
    public List<Note> listerToutes() throws PersistanceException {
        List<Note> liste = new ArrayList<>();
        String sql = "SELECT n.valeur, m.code, m.intitule, m.coefficient "
                + "FROM note n JOIN matiere m ON n.id_matiere = m.code";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Matiere mat = new Matiere(
                        rs.getString("code"),
                        rs.getString("intitule"),
                        rs.getDouble("coefficient")
                );
                liste.add(new Note(mat, rs.getDouble("valeur")));
            }
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors du chargement de toutes les notes", ex);
        }
        return liste;
    }

    @Override
    public void viderToutes() throws PersistanceException {
        String sql = "DELETE FROM note";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        } catch (SQLException ex) {
            throw new PersistanceException("Erreur SQL lors du vidage des notes", ex);
        }
    }
}