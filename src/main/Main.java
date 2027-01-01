package main;

import javax.swing.SwingUtilities;

import service.EtudiantService;
import service.EnseignantService;
import service.MatiereService;
import service.NoteService;
import vue.MainFrame;
import vue.Theme;

public class Main {

    public static void main(String[] args) {
        Theme.applyGlobalTheme();

        SwingUtilities.invokeLater(() -> {
            EtudiantService etudiantService = new EtudiantService();
            EnseignantService enseignantService = new EnseignantService();
            MatiereService matiereService = new MatiereService();
            NoteService noteService = new NoteService(etudiantService);

            MainFrame frame = new MainFrame(etudiantService, enseignantService,
                                            matiereService, noteService);
            frame.setVisible(true);
        });
    }
}