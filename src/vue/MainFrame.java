package vue;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;
import javax.swing.border.LineBorder;

import exception.PersistanceException;
import service.EnseignantService;
import service.EtudiantService;
import service.MatiereService;
import service.NoteService;

public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    public MainFrame(EtudiantService etudiantService,
                     EnseignantService enseignantService,
                     MatiereService matiereService,
                     NoteService noteService) {

        setTitle("Gestion de Scolarité");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Theme.WHITE);

        try {
            etudiantService.charger();
            enseignantService.charger();
            matiereService.charger();
            noteService.chargerNotes();
        } catch (PersistanceException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Erreur de chargement", JOptionPane.ERROR_MESSAGE);
        }

        JTabbedPane onglets = new JTabbedPane();
        onglets.setBackground(Theme.GREEN_LIGHT);
        onglets.setForeground(Theme.GREEN_DARK);
        onglets.setFont(new Font("Segoe UI", Font.BOLD, 14));
        onglets.setBorder(new LineBorder(Theme.GREEN_MAIN, 1));

        onglets.addTab("Étudiants", new EtudiantPanel(etudiantService));
        onglets.addTab("Enseignants", new EnseignantPanel(enseignantService));
        onglets.addTab("Matières", new MatierePanel(matiereService, enseignantService));
        onglets.addTab("Notes", new NotePanel(noteService, etudiantService, matiereService));

        onglets.addChangeListener(e -> {
            java.awt.Component comp = onglets.getSelectedComponent();
            if (comp instanceof Rafraichissable) {
                ((Rafraichissable) comp).rafraichir();
            }
        });

        add(onglets, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
    }
}