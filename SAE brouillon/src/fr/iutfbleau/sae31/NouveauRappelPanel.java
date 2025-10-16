package fr.iutfbleau.sae31;

import javax.swing.*;
import java.awt.*;

public class NouveauRappelPanel extends JPanel {
    private PapillonFrame parent;
    private JTextField txtTitre;
    private JTextArea txtContenu;
    private JComboBox<Integer> cbTheme;
    private JSpinner spRang;

    public NouveauRappelPanel(PapillonFrame parent) {
        this.parent = parent;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Titre
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Titre :"), gbc);

        gbc.gridx = 1;
        txtTitre = new JTextField(20);
        add(txtTitre, gbc);

        // Contenu
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Contenu :"), gbc);

        gbc.gridx = 1;
        txtContenu = new JTextArea(5, 20);
        add(new JScrollPane(txtContenu), gbc);

        // Thème
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Thème :"), gbc);

        gbc.gridx = 1;
        cbTheme = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4});
        add(cbTheme, gbc);

        // Rang
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Rang :"), gbc);

        gbc.gridx = 1;
        spRang = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        add(spRang, gbc);

        // Boutons
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel boutons = new JPanel(new FlowLayout());
        JButton btnValider = new JButton("Enregistrer");
        btnValider.addActionListener(e -> {
            String titre = txtTitre.getText();
            String contenu = txtContenu.getText();
            int theme = (int) cbTheme.getSelectedItem();
            int rang = (int) spRang.getValue();
            Rappel nouveau = new Rappel(0, titre, contenu, theme, rang);
            parent.ajouterNouveauRappel(nouveau); // Appel méthode avec un Rappel
            parent.showListe();                    // Retour à la liste
        });

       
        JButton btnAnnuler = new JButton("Annuler");
        btnAnnuler.addActionListener(e -> parent.showListe());

        JButton btnRetour = new JButton("Retour"); // Bouton Retour
        btnRetour.addActionListener(e -> parent.showListe());
                
        boutons.add(btnRetour);
        boutons.add(btnValider);
        boutons.add(btnAnnuler);
        add(boutons, gbc);
    }
}