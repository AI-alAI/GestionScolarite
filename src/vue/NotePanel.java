package vue;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import exception.PersistanceException;
import exception.ScolariteException;
import modele.Etudiant;
import modele.Matiere;
import modele.Note;
import service.EtudiantService;
import service.MatiereService;
import service.NoteService;

public class NotePanel extends CrudPanel<Note> {

    private static final long serialVersionUID = 1L;

    private final NoteService noteService;
    private final EtudiantService etudiantService;
    private final MatiereService matiereService;

    private JComboBox<String> cbEtudiant;
    private JComboBox<String> cbMatiere;
    private JTextField txtValeur;

    private List<Etudiant> listeEtudiants = new ArrayList<>();
    private List<Matiere> listeMatieres = new ArrayList<>();
    private Etudiant etudiantSelectionne;

    public NotePanel(NoteService noteService,
                     EtudiantService etudiantService,
                     MatiereService matiereService) {
        super();
        this.noteService = noteService;
        this.etudiantService = etudiantService;
        this.matiereService = matiereService;
        rafraichir();
    }

    @Override
    protected JPanel getFormulairePanel() {
        JPanel form = new JPanel(new GridLayout(2, 6, 5, 5));

        form.add(new JLabel("Étudiant :"));
        cbEtudiant = new JComboBox<>();
        form.add(cbEtudiant);

        form.add(new JLabel("Matière :"));
        cbMatiere = new JComboBox<>();
        form.add(cbMatiere);

        form.add(new JLabel("Valeur (/20) :"));
        txtValeur = new JTextField();
        form.add(txtValeur);

        for (int i = 0; i < 6; i++) {
            form.add(new JLabel(""));
        }

        return form;
    }

    @Override
    public void rafraichir() {
        if (cbEtudiant != null && cbMatiere != null) {
            cbEtudiant.removeAllItems();
            listeEtudiants = new ArrayList<>(etudiantService.getEtudiants());
            for (Etudiant e : listeEtudiants) {
                cbEtudiant.addItem(e.getNomComplet() + " [" + e.getId() + "]");
            }

            cbMatiere.removeAllItems();
            listeMatieres = new ArrayList<>(matiereService.getMatieres());
            for (Matiere m : listeMatieres) {
                cbMatiere.addItem(m.getCode() + " - " + m.getIntitule());
            }
        }
        super.rafraichir();
    }

    @Override
    protected String[] getColonnes() {
        return new String[] { "Étudiant", "Matière", "Valeur (/20)" };
    }

    private Etudiant trouverProprietaire(Note note) {
        for (Etudiant e : etudiantService.getEtudiants()) {
            if (e.getNotes().contains(note)) {
                return e;
            }
        }
        return null;
    }

    @Override
    protected Object[] versLigne(Note n) {
        Etudiant prop = trouverProprietaire(n);
        String nomEt = (prop != null) ? prop.getNomComplet() : "Inconnu";
        String mat = (n.getMatiere() != null) ? n.getMatiere().getIntitule() : "Inconnue";
        return new Object[] { nomEt, mat, n.getValeur() };
    }

    @Override
    public List<Note> charger() {
        List<Note> toutes = new ArrayList<>();
        for (Etudiant e : etudiantService.getEtudiants()) {
            toutes.addAll(e.getNotes());
        }
        return toutes;
    }

    @Override
    public List<Note> rechercher(String motCle) {
        List<Note> toutes = charger();
        List<Note> res = new ArrayList<>();
        if (motCle == null || motCle.trim().isEmpty()) return toutes;

        String mc = motCle.trim().toLowerCase();
        for (Note n : toutes) {
            Etudiant prop = trouverProprietaire(n);
            boolean matchEt = prop != null && (
                    prop.getId().toLowerCase().contains(mc)
                    || prop.getNom().toLowerCase().contains(mc)
                    || prop.getPrenom().toLowerCase().contains(mc));
            boolean matchMat = n.getMatiere() != null && (
                    n.getMatiere().getCode().toLowerCase().contains(mc)
                    || n.getMatiere().getIntitule().toLowerCase().contains(mc));
            if (matchEt || matchMat) res.add(n);
        }
        return res;
    }

    @Override
    public List<Note> filtrer(String critere) {
        List<Note> toutes = charger();
        List<Note> res = new ArrayList<>();
        if (critere == null || critere.trim().isEmpty()) return toutes;

        String c = critere.trim().toLowerCase();
        for (Note n : toutes) {
            Etudiant prop = trouverProprietaire(n);
            boolean matchFiliere = prop != null && prop.getFiliere() != null
                    && prop.getFiliere().toLowerCase().contains(c);
            boolean matchCodeMat = n.getMatiere() != null
                    && n.getMatiere().getCode().toLowerCase().contains(c);
            if (matchFiliere || matchCodeMat) res.add(n);
        }
        return res;
    }

    @Override
    protected Note lireFormulaire() throws ScolariteException {
        int idxEt = cbEtudiant.getSelectedIndex();
        int idxMat = cbMatiere.getSelectedIndex();

        if (idxEt < 0 || idxMat < 0) {
            throw new ScolariteException("Veuillez sélectionner un étudiant et une matière.");
        }

        this.etudiantSelectionne = listeEtudiants.get(idxEt);
        Matiere m = listeMatieres.get(idxMat);

        double val;
        try {
            val = Double.parseDouble(txtValeur.getText().trim());
        } catch (NumberFormatException ex) {
            throw new ScolariteException("La valeur de la note doit être un nombre.");
        }

        return new Note(m, val);
    }

    @Override
    protected void creer(Note n) throws ScolariteException {
        noteService.ajouterNote(etudiantSelectionne, n.getMatiere(), n.getValeur());
    }

    @Override
    protected void modifier(Note original, Note nouvelles) throws ScolariteException {
        original.setMatiere(nouvelles.getMatiere());
        original.setValeur(nouvelles.getValeur());
        try {
            noteService.synchroniserNotes();
        } catch (PersistanceException ex) {
            throw new ScolariteException(ex.getMessage(), ex);
        }
    }

    @Override
    protected void supprimer(Note n) throws ScolariteException {
        Etudiant prop = trouverProprietaire(n);
        if (prop != null) {
            prop.supprimerNote(n);
            try {
                noteService.synchroniserNotes();
            } catch (PersistanceException ex) {
                throw new ScolariteException(ex.getMessage(), ex);
            }
        }
    }

    @Override
    protected void remplirFormulaire(Note n) {
        if (n == null) return;

        Etudiant prop = trouverProprietaire(n);
        if (prop != null) {
            int idxEt = listeEtudiants.indexOf(prop);
            if (idxEt >= 0) cbEtudiant.setSelectedIndex(idxEt);
            cbEtudiant.setEnabled(false);
        }

        if (n.getMatiere() != null) {
            int idxMat = listeMatieres.indexOf(n.getMatiere());
            if (idxMat >= 0) cbMatiere.setSelectedIndex(idxMat);
        }

        txtValeur.setText(String.valueOf(n.getValeur()));
    }

    @Override
    protected void viderFormulaire() {
        if (txtValeur == null) return;
        cbEtudiant.setEnabled(true);
        if (cbEtudiant.getItemCount() > 0) cbEtudiant.setSelectedIndex(0);
        if (cbMatiere.getItemCount() > 0) cbMatiere.setSelectedIndex(0);
        txtValeur.setText("");
    }
}