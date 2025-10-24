package fr.iutfbleau.sae31;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NouveauRappelListener implements ActionListener {
    private PapillonFrame parent;

    public NouveauRappelListener(PapillonFrame parent) {
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        parent.showPanel("NOUVEAU_RAPPEL", new NouveauRappelPanel(parent));
    }
}