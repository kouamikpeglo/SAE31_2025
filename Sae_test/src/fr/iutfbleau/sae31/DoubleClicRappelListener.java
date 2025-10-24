package fr.iutfbleau.sae31;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DoubleClicRappelListener extends MouseAdapter {
    private ListeRappelsPanel panel;
    private PapillonFrame parent;

    public DoubleClicRappelListener(ListeRappelsPanel panel, PapillonFrame parent) {
        this.panel = panel;
        this.parent = parent;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2 && panel.hasSelectedRappel()) {
            Rappel selectedRappel = panel.getSelectedRappel();
            parent.afficherDetailRappel(selectedRappel);
        }
    }
}