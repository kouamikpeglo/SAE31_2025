package fr.iutfbleau.sae31;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnnulerRappelListener implements ActionListener {
    private DetailRappelPanel panel;

    public AnnulerRappelListener(DetailRappelPanel panel) {
        this.panel = panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        CardLayout cl = (CardLayout) panel.getParent().getLayout();
        cl.show(panel.getParent(), "LISTE_RAPPELS");
    }
}