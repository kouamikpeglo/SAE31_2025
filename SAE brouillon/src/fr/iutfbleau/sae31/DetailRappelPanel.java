package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

public class DetailRappelPanel extends JPanel {
    private PapillonFrame parent;
    private Rappel rappel;

    public DetailRappelPanel(PapillonFrame parent, Rappel r) {
        this.parent = parent;
        this.rappel = r;
        setLayout(new GridLayout(6, 2, 5, 5));

        JTextField champTitre = new JTextField(rappel.getTitre());
        JTextArea champContenu = new JTextArea(rappel.getContenu());
        JComboBox<Integer> comboTheme = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        comboTheme.setSelectedIndex(rappel.getTheme() - 1);
        JSpinner spinnerRang = new JSpinner(new SpinnerNumberModel(rappel.getRang(), 1, 100, 1));

        JButton boutonEnregistrer = new JButton("Enregistrer");
        boutonEnregistrer.addActionListener(e -> {
            rappel.setTitre(champTitre.getText());
            rappel.setContenu(champContenu.getText());
            rappel.setTheme(comboTheme.getSelectedIndex() + 1);
            rappel.setRang((int) spinnerRang.getValue());
            parent.modifierRappel(rappel);
            CardLayout cl = (CardLayout) getParent().getLayout();
            cl.show(getParent(), "LISTE_RAPPELS");
        });

        JButton boutonAnnuler = new JButton("Annuler");
        boutonAnnuler.addActionListener(e -> {
            CardLayout cl = (CardLayout) getParent().getLayout();
            cl.show(getParent(), "LISTE_RAPPELS");
        });

        JButton btnRetour = new JButton("Retour");
        btnRetour.addActionListener(e -> parent.showListe());

        add(new JLabel("Titre :"));
        add(champTitre);
        add(new JLabel("Contenu :"));
        add(new JScrollPane(champContenu));
        add(new JLabel("Thème :"));
        add(comboTheme);
        add(new JLabel("Rang :"));
        add(spinnerRang);
        add(btnRetour);
        add(boutonEnregistrer);
        add(boutonAnnuler);
    }
}