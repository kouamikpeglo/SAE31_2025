package fr.iutfbleau.sae31;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ModifierRappelListener implements ActionListener {
    private ListeRappelsPanel panel;
    private PapillonFrame parent;

    public ModifierRappelListener(ListeRappelsPanel panel, PapillonFrame parent) {
        this.panel = panel;
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Rappel selected = panel.getSelectedRappel();
        if (selected != null) {
            parent.afficherDetailRappel(selected);
        }
    }
}