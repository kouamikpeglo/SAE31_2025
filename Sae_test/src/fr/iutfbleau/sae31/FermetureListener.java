package fr.iutfbleau.sae31;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class FermetureListener extends WindowAdapter {
    private PapillonFrame frame;

    public FermetureListener(PapillonFrame frame) {
        this.frame = frame;
    }

    @Override
    public void windowClosing(WindowEvent e) {
        frame.fermerApplication();
    }
}

