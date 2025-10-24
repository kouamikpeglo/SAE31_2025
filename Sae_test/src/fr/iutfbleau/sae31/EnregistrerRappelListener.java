package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EnregistrerRappelListener implements ActionListener {
    private DetailRappelPanel panel;
    private Rappel rappel;
    private PapillonFrame parent;
    private JTextField champTitre;
    private JTextArea champContenu;
    private JComboBox<Integer> comboTheme;
    private JSpinner spinnerRang;

    public EnregistrerRappelListener(
        DetailRappelPanel panel, Rappel rappel, PapillonFrame parent,
                                    JTextField champTitre, JTextArea champContenu,
                                    JComboBox<Integer> comboTheme, JSpinner spinnerRang) {
        this.panel = panel;
        this.rappel = rappel;
        this.parent = parent;
        this.champTitre = champTitre;
        this.champContenu = champContenu;
        this.comboTheme = comboTheme;
        this.spinnerRang = spinnerRang;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        rappel.setTitre(champTitre.getText());
        rappel.setContenu(champContenu.getText());
        rappel.setTheme(comboTheme.getSelectedIndex() + 1);
        rappel.setRang((int) spinnerRang.getValue());
        parent.modifierRappel(rappel);
        CardLayout cl = (CardLayout) panel.getParent().getLayout();
        cl.show(panel.getParent(), "LISTE_RAPPELS");
    }
}
