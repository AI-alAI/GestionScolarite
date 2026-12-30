package vue;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import exception.ScolariteException;
import service.EcoleService;

public abstract class CrudPanel<T> extends JPanel implements Rafraichissable {

    private static final long serialVersionUID = 1L;

    protected EcoleService service;

    protected JTable table;
    protected DefaultTableModel tableModel;

    protected JTextField txtRecherche;
    protected JTextField txtFiltre;

    protected JButton btnRechercher;
    protected JButton btnFiltrer;
    protected JButton btnActualiser;
    protected JButton btnAjouter;
    protected JButton btnModifier;
    protected JButton btnSupprimer;
    protected JButton btnVider;

    protected List<T> donneesAffichees;

    public CrudPanel(EcoleService service) {
        this.service = service;
        setLayout(new BorderLayout(10, 10));
        setBackground(Theme.WHITE);
        setBorder(new EmptyBorder(10, 10, 10, 10));

        initBarreRecherche();
        initTable();
        initBas();
    }

    private void initBarreRecherche() {
        JPanel haut = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        haut.setBackground(Theme.GREEN_LIGHT);

        haut.add(new JLabel("Recherche :"));
        txtRecherche = new JTextField(15);
        haut.add(txtRecherche);

        btnRechercher = new JButton("Rechercher");
        haut.add(btnRechercher);

        haut.add(new JLabel("Filtre :"));
        txtFiltre = new JTextField(15);
        haut.add(txtFiltre);

        btnFiltrer = new JButton("Filtrer");
        haut.add(btnFiltrer);

        btnActualiser = new JButton("Actualiser");
        haut.add(btnActualiser);

        Theme.styleForm(haut);
        Theme.styleButton(btnRechercher);
        Theme.styleButton(btnFiltrer);
        Theme.styleSecondaryButton(btnActualiser);

        add(haut, BorderLayout.NORTH);

        btnRechercher.addActionListener(e -> {
            donneesAffichees = rechercher(txtRecherche.getText());
            afficherDonnees(donneesAffichees);
        });

        btnFiltrer.addActionListener(e -> {
            donneesAffichees = filtrer(txtFiltre.getText());
            afficherDonnees(donneesAffichees);
        });

        btnActualiser.addActionListener(e -> rafraichir());
    }

    private void initTable() {
        tableModel = new DefaultTableModel(getColonnes(), 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        Theme.styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Theme.WHITE);
        scroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER_GREEN));
        add(scroll, BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                T selection = donneesAffichees.get(table.getSelectedRow());
                remplirFormulaire(selection);
            }
        });
    }

    private void initBas() {
        JPanel bas = new JPanel(new BorderLayout(10, 10));
        bas.setBackground(Theme.WHITE);

        JPanel panelFormulaire = getFormulairePanel();
        if (panelFormulaire != null) {
            Theme.styleForm(panelFormulaire);
            bas.add(panelFormulaire, BorderLayout.CENTER);
        }

        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        boutons.setBackground(Theme.WHITE);

        btnAjouter = new JButton("Ajouter");
        btnModifier = new JButton("Modifier");
        btnSupprimer = new JButton("Supprimer");
        btnVider = new JButton("Vider");

        Theme.styleButton(btnAjouter);
        Theme.styleButton(btnModifier);
        Theme.styleButton(btnSupprimer);
        Theme.styleSecondaryButton(btnVider);

        boutons.add(btnAjouter);
        boutons.add(btnModifier);
        boutons.add(btnSupprimer);
        boutons.add(btnVider);

        bas.add(boutons, BorderLayout.SOUTH);
        add(bas, BorderLayout.SOUTH);

        btnAjouter.addActionListener(e -> {
            try {
                T nouvelObjet = lireFormulaire();
                creer(nouvelObjet);
                rafraichir();
                viderFormulaire();
            } catch (ScolariteException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnModifier.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Sélectionnez une ligne à modifier.",
                        "Information", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                T original = donneesAffichees.get(row);
                T nouvellesDonnees = lireFormulaire();
                modifier(original, nouvellesDonnees);
                rafraichir();
                viderFormulaire();
            } catch (ScolariteException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSupprimer.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this,
                        "Sélectionnez une ligne à supprimer.",
                        "Information", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirmation = JOptionPane.showConfirmDialog(this,
                    "Confirmer la suppression ?", "Suppression",
                    JOptionPane.YES_NO_OPTION);
            if (confirmation == JOptionPane.YES_OPTION) {
                try {
                    T selection = donneesAffichees.get(row);
                    supprimer(selection);
                    rafraichir();
                    viderFormulaire();
                } catch (ScolariteException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(),
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnVider.addActionListener(e -> {
            table.clearSelection();
            viderFormulaire();
        });
    }

    protected void afficherDonnees(List<T> liste) {
        tableModel.setRowCount(0);
        if (liste != null) {
            for (T item : liste) {
                tableModel.addRow(versLigne(item));
            }
        }
    }

    @Override
    public void rafraichir() {
        donneesAffichees = charger();
        afficherDonnees(donneesAffichees);
        viderFormulaire();
    }

    public abstract List<T> charger();
    public abstract List<T> rechercher(String motCle);
    public abstract List<T> filtrer(String critere);

    protected abstract T lireFormulaire() throws ScolariteException;
    protected abstract void creer(T t) throws ScolariteException;
    protected abstract void modifier(T original, T nouvelles) throws ScolariteException;
    protected abstract void supprimer(T t) throws ScolariteException;

    protected abstract String[] getColonnes();
    protected abstract Object[] versLigne(T item);
    protected abstract JPanel getFormulairePanel();
    protected abstract void remplirFormulaire(T item);
    protected abstract void viderFormulaire();
}