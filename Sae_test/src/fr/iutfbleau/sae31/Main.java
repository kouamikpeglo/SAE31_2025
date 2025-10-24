package fr.iutfbleau.sae31;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                PapillonFrame frame = new PapillonFrame();
                frame.setVisible(true);
            }
        });
    }
}