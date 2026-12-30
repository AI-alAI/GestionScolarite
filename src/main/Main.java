package main;

import javax.swing.SwingUtilities;

import service.EcoleService;
import vue.MainFrame;


public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EcoleService service = new EcoleService();
            MainFrame frame = new MainFrame(service);
            frame.setVisible(true);
        });
    }
}