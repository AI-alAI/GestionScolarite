package vue;

import java.awt.GridLayout;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import exception.ScolariteException;
import modele.Etudiant;
import service.EtudiantService;

public class EtudiantPanel extends CrudPanel<Etudiant> {

    private static final long serialVersionUID = 1L;

    private final EtudiantService service;

    private JTextField txtId;
    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtEmail;
    private JTextField txtFiliere;
    private JTextField txtNiveau;

    public EtudiantPanel(EtudiantService service) {
        super();
        this.service = service;
        rafraichir();
    }

    @Override
    protected JPanel getFormulairePanel() {
        JPanel form = new JPanel(new GridLayout(2, 6, 5, 5));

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

        form.add(new JLabel("Filière :"));
        txtFiliere = new JTextField();
        form.add(txtFiliere);

        form.add(new JLabel("Niveau :"));
        txtNiveau = new JTextField();
        form.add(txtNiveau);

        return form;
    }

    @Override
    protected String[] getColonnes() {
        return new String[] { "ID", "Nom", "Prénom", "Email", "Filière", "Niveau", "Moyenne" };
    }

    @Override
    protected Object[] versLigne(Etudiant e) {
        return new Object[] {
                e.getId(),
                e.getNom(),
                e.getPrenom(),
                e.getEmail(),
                e.getFiliere(),
                e.getNiveau(),
                String.format("%.2f", e.calculerMoyenne())
        };
    }

    @Override
    public List<Etudiant> charger() {
        return service.getEtudiants();
    }

    @Override
    public List<Etudiant> rechercher(String motCle) {
        return service.rechercherEtudiants(motCle);
    }

    @Override
    public List<Etudiant> filtrer(String critere) {
        return service.filtrerEtudiantsParFiliere(critere);
    }

    @Override
    protected Etudiant lireFormulaire() throws ScolariteException {
        return new Etudiant(
                txtId.getText().trim(),
                txtNom.getText().trim(),
                txtPrenom.getText().trim(),
                txtEmail.getText().trim(),
                txtFiliere.getText().trim(),
                txtNiveau.getText().trim()
        );
    }

    @Override
    protected void creer(Etudiant e) throws ScolariteException {
        service.ajouterEtudiant(e);
    }

    @Override
    protected void modifier(Etudiant original, Etudiant nouvelles) throws ScolariteException {
        service.modifierEtudiant(original, nouvelles);
    }

    @Override
    protected void supprimer(Etudiant e) throws ScolariteException {
        service.supprimerEtudiant(e);
    }

    @Override
    protected void remplirFormulaire(Etudiant e) {
        if (e == null) return;
        txtId.setText(e.getId());
        txtId.setEditable(false);
        txtNom.setText(e.getNom());
        txtPrenom.setText(e.getPrenom());
        txtEmail.setText(e.getEmail());
        txtFiliere.setText(e.getFiliere());
        txtNiveau.setText(e.getNiveau());
    }

    @Override
    protected void viderFormulaire() {
        if (txtId == null) return;
        txtId.setText("");
        txtId.setEditable(true);
        txtNom.setText("");
        txtPrenom.setText("");
        txtEmail.setText("");
        txtFiliere.setText("");
        txtNiveau.setText("");
    }
}