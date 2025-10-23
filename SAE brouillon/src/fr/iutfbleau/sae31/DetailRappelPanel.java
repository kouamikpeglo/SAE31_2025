package fr.iutfbleau.sae31;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

public class DetailRappelPanel extends JPanel {
    private PapillonFrame parent;
    private Rappel rappel;
    private JTextField champTitre;
    private JTextArea champContenu;
    private JComboBox<Integer> comboTheme;
    private JSpinner spinnerRang;
    private JButton boutonEnregistrer;

    public DetailRappelPanel(PapillonFrame parent, Rappel r) {
        this.parent = parent;
        this.rappel = r;
        setLayout(new BorderLayout());

        // Panel principal pour les champs
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new EmptyBorder(5, 5, 5, 5)); // Marges réduites
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2); // Marges intérieures réduites
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Titre
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Titre *:"), gbc);
        gbc.gridx = 1;
        champTitre = new JTextField(rappel.getTitre(), 15); // Taille réduite
        champTitre.getDocument().addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) { validerFormulaire(); }
            public void removeUpdate(DocumentEvent e) { validerFormulaire(); }
            public void insertUpdate(DocumentEvent e) { validerFormulaire(); }
        });
        champTitre.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) { /* Rien à faire */ }

            @Override
            public void focusLost(FocusEvent e) {
                validerChampTitre();
            }
        });
        formPanel.add(champTitre, gbc);

        // Contenu
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Contenu:"), gbc);
        gbc.gridx = 1;
        champContenu = new JTextArea(rappel.getContenu(), 3, 15); // Taille réduite
        champContenu.setLineWrap(true);
        champContenu.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(champContenu), gbc);

        // Thème
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Thème:"), gbc);
        gbc.gridx = 1;
        comboTheme = new JComboBox<>();
        for (int i = 0; i < 5; i++) {
            comboTheme.addItem(i);
        }
        comboTheme.setRenderer(new ColorComboBoxRenderer());
        comboTheme.setSelectedIndex(rappel.getTheme());
        formPanel.add(comboTheme, gbc);

        // Rang
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Rang:"), gbc);
        gbc.gridx = 1;
        spinnerRang = new JSpinner(new SpinnerNumberModel(rappel.getRang(), 1, 100, 1));
        formPanel.add(spinnerRang, gbc);

        // Label d'information
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JLabel lblInfo = new JLabel("* Champs obligatoires");
        lblInfo.setForeground(Color.GRAY);
        lblInfo.setFont(lblInfo.getFont().deriveFont(Font.ITALIC, 10f)); // Taille de police réduite
        formPanel.add(lblInfo, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Panel pour les boutons
        JPanel boutonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5)); // Espacement réduit
        boutonEnregistrer = new JButton("Enregistrer");
        boutonEnregistrer.addActionListener(e -> {
            String titre = champTitre.getText().trim();
            String contenu = champContenu.getText().trim();
            int theme = comboTheme.getSelectedIndex();
            int rang = (int) spinnerRang.getValue();

            if (titre.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Le titre est obligatoire pour enregistrer le rappel.",
                    "Champ manquant",
                    JOptionPane.WARNING_MESSAGE);
                champTitre.requestFocusInWindow();
                return;
            }
            try {
                rappel.setTitre(titre);
                rappel.setContenu(contenu);
                rappel.setTheme(theme);
                rappel.setRang(rang);
                parent.modifierRappel(rappel);
                CardLayout cl = (CardLayout) getParent().getLayout();
                cl.show(getParent(), "LISTE_RAPPELS");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Erreur lors de la modification du rappel : " + ex.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            }
        });
        boutonEnregistrer.setEnabled(!champTitre.getText().trim().isEmpty());

        JButton boutonAnnuler = new JButton("Annuler");
        boutonAnnuler.addActionListener(e -> {
            CardLayout cl = (CardLayout) getParent().getLayout();
            cl.show(getParent(), "LISTE_RAPPELS");
        });

        boutonsPanel.add(boutonEnregistrer);
        boutonsPanel.add(boutonAnnuler);
        add(boutonsPanel, BorderLayout.SOUTH);

        // Validation initiale
        validerFormulaire();
    }

    private void validerFormulaire() {
        String titre = champTitre.getText().trim();
        boolean titreValide = !titre.isEmpty();
        boutonEnregistrer.setEnabled(titreValide);
        validerChampTitre();
    }

    private void validerChampTitre() {
        String titre = champTitre.getText().trim();
        if (titre.isEmpty()) {
            champTitre.setBorder(new LineBorder(Color.RED, 2));
            champTitre.setToolTipText("Le titre est obligatoire");
        } else {
            champTitre.setBorder(new LineBorder(Color.GRAY, 1));
            champTitre.setToolTipText(null);
        }
    }
}