package vue;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import exception.ScolariteException;
import modele.Enseignant;
import modele.Matiere;
import service.EnseignantService;
import service.MatiereService;

public class MatierePanel extends CrudPanel<Matiere> {

    private static final long serialVersionUID = 1L;

    private final MatiereService matiereService;
    private final EnseignantService enseignantService;

    private JTextField txtCode;
    private JTextField txtIntitule;
    private JTextField txtCoefficient;
    private JComboBox<String> cbEnseignant;

    private List<Enseignant> listeEnseignants = new ArrayList<>();

    public MatierePanel(MatiereService matiereService, EnseignantService enseignantService) {
        super();
        this.matiereService = matiereService;
        this.enseignantService = enseignantService;
        rafraichir();
    }

    @Override
    protected JPanel getFormulairePanel() {
        JPanel form = new JPanel(new GridLayout(2, 8, 5, 5));

        form.add(new JLabel("Code :"));
        txtCode = new JTextField();
        form.add(txtCode);

        form.add(new JLabel("Intitulé :"));
        txtIntitule = new JTextField();
        form.add(txtIntitule);

        form.add(new JLabel("Coefficient :"));
        txtCoefficient = new JTextField();
        form.add(txtCoefficient);

        form.add(new JLabel("Enseignant :"));
        cbEnseignant = new JComboBox<>();
        form.add(cbEnseignant);

        for (int i = 0; i < 8; i++) {
            form.add(new JLabel(""));
        }

        return form;
    }

    @Override
    public void rafraichir() {
        if (cbEnseignant != null) {
            cbEnseignant.removeAllItems();
            cbEnseignant.addItem("- Aucun -");
            listeEnseignants = new ArrayList<>(enseignantService.getEnseignants());
            for (Enseignant e : listeEnseignants) {
                cbEnseignant.addItem(e.getNomComplet() + " [" + e.getId() + "]");
            }
        }
        super.rafraichir();
    }

    @Override
    protected String[] getColonnes() {
        return new String[] { "Code", "Intitulé", "Coefficient", "Enseignant" };
    }

    @Override
    protected Object[] versLigne(Matiere m) {
        String ens = (m.getEnseignant() != null) ? m.getEnseignant().getNomComplet() : "-";
        return new Object[] { m.getCode(), m.getIntitule(), m.getCoefficient(), ens };
    }

    @Override
    public List<Matiere> charger() {
        return matiereService.getMatieres();
    }

    @Override
    public List<Matiere> rechercher(String motCle) {
        return matiereService.rechercherMatieres(motCle);
    }

    @Override
    public List<Matiere> filtrer(String critere) {
        List<Matiere> res = new ArrayList<>();
        if (critere == null || critere.trim().isEmpty()) {
            res.addAll(matiereService.getMatieres());
            return res;
        }
        try {
            double coef = Double.parseDouble(critere.trim());
            for (Matiere m : matiereService.getMatieres()) {
                if (m.getCoefficient() == coef) {
                    res.add(m);
                }
            }
        } catch (NumberFormatException ex) {
            res.addAll(matiereService.rechercherMatieres(critere));
        }
        return res;
    }

    @Override
    protected Matiere lireFormulaire() throws ScolariteException {
        double coef;
        try {
            coef = Double.parseDouble(txtCoefficient.getText().trim());
        } catch (NumberFormatException ex) {
            throw new ScolariteException("Le coefficient doit être un nombre valide.");
        }

        Matiere m = new Matiere(
                txtCode.getText().trim(),
                txtIntitule.getText().trim(),
                coef
        );

        int idx = cbEnseignant.getSelectedIndex();
        if (idx > 0 && idx - 1 < listeEnseignants.size()) {
            m.setEnseignant(listeEnseignants.get(idx - 1));
        }

        return m;
    }

    @Override
    protected void creer(Matiere m) throws ScolariteException {
        matiereService.ajouterMatiere(m);
    }

    @Override
    protected void modifier(Matiere original, Matiere nouvelles) throws ScolariteException {
        matiereService.modifierMatiere(original, nouvelles);
    }

    @Override
    protected void supprimer(Matiere m) throws ScolariteException {
        matiereService.supprimerMatiere(m);
    }

    @Override
    protected void remplirFormulaire(Matiere m) {
        if (m == null) return;
        txtCode.setText(m.getCode());
        txtCode.setEditable(false);
        txtIntitule.setText(m.getIntitule());
        txtCoefficient.setText(String.valueOf(m.getCoefficient()));

        if (m.getEnseignant() != null) {
            int idx = listeEnseignants.indexOf(m.getEnseignant());
            if (idx >= 0) {
                cbEnseignant.setSelectedIndex(idx + 1);
            } else {
                cbEnseignant.setSelectedIndex(0);
            }
        } else {
            cbEnseignant.setSelectedIndex(0);
        }
    }

    @Override
    protected void viderFormulaire() {
        if (txtCode == null) return;
        txtCode.setText("");
        txtCode.setEditable(true);
        txtIntitule.setText("");
        txtCoefficient.setText("");
        if (cbEnseignant.getItemCount() > 0) {
            cbEnseignant.setSelectedIndex(0);
        }
    }
}