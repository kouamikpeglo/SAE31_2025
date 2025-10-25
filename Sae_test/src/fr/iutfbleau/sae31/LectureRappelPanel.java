package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class LectureRappelPanel extends JPanel {
    private PapillonFrame parent;
    private JTextField txtTitre;
    private JTextArea txtContenu;
    private JComboBox<Integer> cbTheme;
    private JSpinner spRang;
    private JButton btnRetour;

    public LectureRappelPanel(PapillonFrame parent, Rappel rappel) {
        this.parent = parent;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Titre (non modifiable)
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Titre :"), gbc);

        gbc.gridx = 1;
        txtTitre = new JTextField(rappel.getTitre(), 20);
        txtTitre.setEditable(false);
        txtTitre.setBorder(new LineBorder(Color.GRAY, 1));
        add(txtTitre, gbc);

        // Contenu (non modifiable)
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Contenu :"), gbc);

        gbc.gridx = 1;
        txtContenu = new JTextArea(rappel.getContenu(), 5, 20);
        txtContenu.setEditable(false);
        txtContenu.setLineWrap(true);
        txtContenu.setWrapStyleWord(true);
        txtContenu.setBorder(new LineBorder(Color.GRAY, 1));
        add(new JScrollPane(txtContenu), gbc);

        // Thème (non modifiable)
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Thème :"), gbc);

        gbc.gridx = 1;
        cbTheme = new JComboBox<>(new Integer[]{0, 1, 2, 3, 4});
        cbTheme.setSelectedItem(rappel.getTheme());
        cbTheme.setEnabled(false);
        add(cbTheme, gbc);

        // Rang (non modifiable)
        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Rang :"), gbc);

        gbc.gridx = 1;
        spRang = new JSpinner(new SpinnerNumberModel(rappel.getRang(), 1, 100, 1));
        spRang.setEnabled(false);
        add(spRang, gbc);

        // Bouton "Retour"
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;

        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRetour = new JButton("Retour");
        btnRetour.addActionListener(e -> parent.showListe());
        boutons.add(btnRetour);
        add(boutons, gbc);
    }
}