package vue;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import exception.ScolariteException;
import modele.Enseignant;
import service.EcoleService;

public class EnseignantPanel extends CrudPanel<Enseignant> {

    private static final long serialVersionUID = 1L;

    private JTextField txtId;
    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtEmail;
    private JTextField txtSpecialite;

    public EnseignantPanel(EcoleService service) {
        super(service);
        rafraichir();
    }

    @Override
    protected JPanel getFormulairePanel() {
        JPanel form = new JPanel(new GridLayout(2, 4, 5, 5));

        form.add(new JLabel("ID :"));
        txtId = new JTextField();
        form.add(txtId);

        form.add(new JLabel("Nom :"));
        txtNom = new JTextField();
        form.add(txtNom);

        form.add(new JLabel("Prénom :"));
        txtPrenom = new JTextField();
        form.add(txtPrenom);

        form.add(new JLabel("Email :"));
        txtEmail = new JTextField();
        form.add(txtEmail);

        form.add(new JLabel("Spécialité :"));
        txtSpecialite = new JTextField();
        form.add(txtSpecialite);

        return form;
    }

    @Override
    protected String[] getColonnes() {
        return new String[] { "ID", "Nom", "Prénom", "Email", "Spécialité" };
    }

    @Override
    protected Object[] versLigne(Enseignant e) {
        return new Object[] {
                e.getId(), e.getNom(), e.getPrenom(), e.getEmail(), e.getSpecialite()
        };
    }

    @Override
    public List<Enseignant> charger() {
        return service.getEnseignants();
    }

    @Override
    public List<Enseignant> rechercher(String motCle) {
        return service.rechercherEnseignants(motCle);
    }

    @Override
    public List<Enseignant> filtrer(String critere) {
        List<Enseignant> res = new ArrayList<>();
        if (critere == null || critere.trim().isEmpty()) {
            res.addAll(service.getEnseignants());
            return res;
        }
        String c = critere.trim().toLowerCase();
        for (Enseignant e : service.getEnseignants()) {
            if (e.getSpecialite() != null && e.getSpecialite().toLowerCase().contains(c)) {
                res.add(e);
            }
        }
        return res;
    }

    @Override
    protected Enseignant lireFormulaire() throws ScolariteException {
        return new Enseignant(
                txtId.getText().trim(),
                txtNom.getText().trim(),
                txtPrenom.getText().trim(),
                txtEmail.getText().trim(),
                txtSpecialite.getText().trim()
        );
    }

    @Override
    protected void creer(Enseignant e) throws ScolariteException {
        service.ajouterEnseignant(e);
    }

    @Override
    protected void modifier(Enseignant original, Enseignant nouvelles) throws ScolariteException {
        service.modifierEnseignant(original, nouvelles);
    }

    @Override
    protected void supprimer(Enseignant e) throws ScolariteException {
        service.supprimerEnseignant(e);
    }

    @Override
    protected void remplirFormulaire(Enseignant e) {
        if (e == null) return;
        txtId.setText(e.getId());
        txtId.setEditable(false);
        txtNom.setText(e.getNom());
        txtPrenom.setText(e.getPrenom());
        txtEmail.setText(e.getEmail());
        txtSpecialite.setText(e.getSpecialite());
    }

    @Override
    protected void viderFormulaire() {
        if (txtId == null) return;
        txtId.setText("");
        txtId.setEditable(true);
        txtNom.setText("");
        txtPrenom.setText("");
        txtEmail.setText("");
        txtSpecialite.setText("");
    }
}