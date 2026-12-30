package vue;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import exception.ScolariteException;
import modele.Matiere;
import service.EcoleService;

public class MatierePanel extends CrudPanel<Matiere> {

    private static final long serialVersionUID = 1L;

    private JTextField txtCode;
    private JTextField txtIntitule;
    private JTextField txtCoefficient;

    public MatierePanel(EcoleService service) {
        super(service);
        rafraichir();
    }

    @Override
    protected JPanel getFormulairePanel() {
        JPanel form = new JPanel(new GridLayout(2, 3, 5, 5));

        form.add(new JLabel("Code :"));
        txtCode = new JTextField();
        form.add(txtCode);

        form.add(new JLabel("Intitulé :"));
        txtIntitule = new JTextField();
        form.add(txtIntitule);

        form.add(new JLabel("Coefficient :"));
        txtCoefficient = new JTextField();
        form.add(txtCoefficient);

        return form;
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
        return service.getMatieres();
    }

    @Override
    public List<Matiere> rechercher(String motCle) {
        return service.rechercherMatieres(motCle);
    }

    @Override
    public List<Matiere> filtrer(String critere) {
        List<Matiere> res = new ArrayList<>();
        if (critere == null || critere.trim().isEmpty()) {
            res.addAll(service.getMatieres());
            return res;
        }
        try {
            double coef = Double.parseDouble(critere.trim());
            for (Matiere m : service.getMatieres()) {
                if (m.getCoefficient() == coef) {
                    res.add(m);
                }
            }
        } catch (NumberFormatException ex) {
            res.addAll(service.rechercherMatieres(critere));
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
        return new Matiere(
                txtCode.getText().trim(),
                txtIntitule.getText().trim(),
                coef
        );
    }

    @Override
    protected void creer(Matiere m) throws ScolariteException {
        service.ajouterMatiere(m);
    }

    @Override
    protected void modifier(Matiere original, Matiere nouvelles) throws ScolariteException {
        service.modifierMatiere(original, nouvelles);
    }

    @Override
    protected void supprimer(Matiere m) throws ScolariteException {
        service.supprimerMatiere(m);
    }

    @Override
    protected void remplirFormulaire(Matiere m) {
        if (m == null) return;
        txtCode.setText(m.getCode());
        txtCode.setEditable(false);
        txtIntitule.setText(m.getIntitule());
        txtCoefficient.setText(String.valueOf(m.getCoefficient()));
    }

    @Override
    protected void viderFormulaire() {
        if (txtCode == null) return;
        txtCode.setText("");
        txtCode.setEditable(true);
        txtIntitule.setText("");
        txtCoefficient.setText("");
    }
}